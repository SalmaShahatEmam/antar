package com.anter.anter.config.audit;

import com.anter.anter.model.audit.AuditLog;
import com.anter.anter.jpaRepo.AuditRepo;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class AuditableListener {

    private final AuditRepo auditRepo;
    private final ObjectMapper mapper;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void log(Object entity, String actionType, String reason, boolean success, String id) {
        AuditLog log = new AuditLog();
        log.setUsername(AuditUtils.getCurrentUsername());
        log.setActionType(actionType);
        log.setEntityType(entity.getClass().getSimpleName());
        log.setEntityId(id);
        log.setReason(reason);
        log.setStatus(success ? "SUCCESS" : "FAILED");
        log.setIpAddress(AuditContextHolder.getIpAddress());
        log.setDeviceInfo(AuditContextHolder.getDeviceInfo());
        log.setCorrelationId(AuditContextHolder.getCorrelationId());
        log.setActionDate(LocalDateTime.now());

        try {
            mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
            mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
            mapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);
            log.setRequestDetails(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(entity));
        } catch (JsonProcessingException e) {
            log.setRequestDetails("Error serializing object");
        }

        auditRepo.save(log);
        AuditContextHolder.clear();
    }
}

