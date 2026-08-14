package com.SprintForge.notification_service.client;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.SprintForge.notification_service.dto.CreateAuditRequest;

@FeignClient(
        name = "AUDIT-SERVICE",
        fallback = AuditClientFallback.class
)
public interface AuditClient {

    @PostMapping("/api/audits")
    Object createAudit(
            @RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-Username") String username,
            @RequestBody CreateAuditRequest request
    );
}