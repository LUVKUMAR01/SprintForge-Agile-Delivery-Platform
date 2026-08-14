package com.SprintForge.notification_service.client;



import com.SprintForge.notification_service.dto.CreateAuditRequest;

import org.springframework.stereotype.Component;

@Component
public class AuditClientFallback implements AuditClient {

    @Override
    public Object createAudit(
            Long userId,
            String username,
            CreateAuditRequest request) {

        System.out.println(
                "AUDIT SERVICE DOWN - NOTIFICATION AUDIT FALLBACK"
        );

        return null;
    }
}
