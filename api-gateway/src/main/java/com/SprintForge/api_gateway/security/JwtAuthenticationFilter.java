package com.SprintForge.api_gateway.security;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();

        System.out.println();
        System.out.println("======================================");
        System.out.println("       GATEWAY JWT FILTER");
        System.out.println("======================================");

        System.out.println(
                "Request : "
                + request.getMethod()
                + " "
                + path
        );

        // ==================================================
        // 1. PUBLIC AUTH APIs
        // ==================================================

        if (path.startsWith("/api/auth/")) {

            System.out.println(
                    "PUBLIC AUTH API -> JWT SKIPPED"
            );

            filterChain.doFilter(request, response);
            return;
        }

        // ==================================================
        // 2. GET AUTHORIZATION HEADER
        // ==================================================

        String authHeader =
                request.getHeader(HttpHeaders.AUTHORIZATION);

        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            System.out.println(
                    "NO JWT TOKEN"
            );

            filterChain.doFilter(request, response);
            return;
        }

        // ==================================================
        // 3. EXTRACT TOKEN
        // ==================================================

        String token = authHeader.substring(7);

        try {

            // ==================================================
            // 4. VALIDATE TOKEN
            // ==================================================

            if (!jwtService.isTokenValid(token)) {

                System.out.println(
                        "JWT INVALID OR EXPIRED"
                );

                sendUnauthorized(
                        response,
                        "Invalid or expired token"
                );

                return;
            }

            // ==================================================
            // 5. EXTRACT JWT DATA
            // ==================================================

            String username =
                    jwtService.extractUsername(token);

            String role =
                    jwtService.extractRole(token);

            Long userId =
                    jwtService.extractUserId(token);

            System.out.println(
                    "JWT VALID"
            );

            System.out.println(
                    "Username : " + username
            );

            System.out.println(
                    "User ID  : " + userId
            );

            System.out.println(
                    "Role     : " + role
            );

            // ==================================================
            // 6. SPRING SECURITY AUTHENTICATION
            // ==================================================

            SimpleGrantedAuthority authority =
                    new SimpleGrantedAuthority(
                            "ROLE_" + role
                    );

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            username,
                            null,
                            List.of(authority)
                    );

            authentication.setDetails(userId);

            SecurityContextHolder
                    .getContext()
                    .setAuthentication(authentication);

            System.out.println(
                    "Gateway Authentication stored"
            );

            // ==================================================
            // 7. ADD USER INFORMATION TO DOWNSTREAM REQUEST
            // ==================================================

            HttpServletRequestWrapper wrappedRequest =
                    new HttpServletRequestWrapper(request) {

                        @Override
                        public String getHeader(String name) {

                            if ("X-User-Id".equalsIgnoreCase(name)) {
                                return String.valueOf(userId);
                            }

                            if ("X-User-Role".equalsIgnoreCase(name)) {
                                return role;
                            }

                            if ("X-Username".equalsIgnoreCase(name)) {
                                return username;
                            }

                            return super.getHeader(name);
                        }

                        @Override
                        public java.util.Enumeration<String> getHeaders(
                                String name) {

                            if ("X-User-Id".equalsIgnoreCase(name)) {

                                return java.util.Collections.enumeration(
                                        List.of(String.valueOf(userId))
                                );
                            }

                            if ("X-User-Role".equalsIgnoreCase(name)) {

                                return java.util.Collections.enumeration(
                                        List.of(role)
                                );
                            }

                            if ("X-Username".equalsIgnoreCase(name)) {

                                return java.util.Collections.enumeration(
                                        List.of(username)
                                );
                            }

                            return super.getHeaders(name);
                        }

                        @Override
                        public java.util.Enumeration<String> getHeaderNames() {

                            List<String> headers =
                                    java.util.Collections.list(
                                            super.getHeaderNames()
                                    );

                            if (!headers.contains("X-User-Id")) {
                                headers.add("X-User-Id");
                            }

                            if (!headers.contains("X-User-Role")) {
                                headers.add("X-User-Role");
                            }

                            if (!headers.contains("X-Username")) {
                                headers.add("X-Username");
                            }

                            return java.util.Collections.enumeration(
                                    headers
                            );
                        }
                    };

            System.out.println(
                    "X-User-Id added : " + userId
            );

            System.out.println(
                    "X-User-Role added : " + role
            );

            System.out.println(
                    "X-Username added : " + username
            );

            // ==================================================
            // 8. SEND MODIFIED REQUEST TO SERVICE
            // ==================================================

            filterChain.doFilter(
                    wrappedRequest,
                    response
            );

        } catch (Exception e) {

            System.out.println(
                    "JWT PROCESSING ERROR : "
                    + e.getMessage()
            );

            sendUnauthorized(
                    response,
                    "Invalid JWT token"
            );

        } finally {

            SecurityContextHolder.clearContext();
        }
    }

    // ==================================================
    // UNAUTHORIZED RESPONSE
    // ==================================================

    private void sendUnauthorized(
            HttpServletResponse response,
            String message)
            throws IOException {

        response.setStatus(
                HttpServletResponse.SC_UNAUTHORIZED
        );

        response.setContentType(
                "application/json"
        );

        response.getWriter().write(
                "{\"error\":\"" + message + "\"}"
        );
    }
}