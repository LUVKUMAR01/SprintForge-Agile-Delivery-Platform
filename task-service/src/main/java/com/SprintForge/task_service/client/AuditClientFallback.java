package com.SprintForge.task_service.client;

import org.springframework.stereotype.Component;


@Component
public class AuditClientFallback implements AuditClient {

    @Override
    public Object createAudit(Long userId,String username,CreateAuditRequest request) {

        System.out.println(
                "AUDIT SERVICE DOWN - TASK AUDIT FALLBACK"
        );

        return null;
    }
}