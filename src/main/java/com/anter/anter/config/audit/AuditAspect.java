package com.anter.anter.config.audit;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.config.mapper.GenericDtoToEntityMapper;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.audit.AuditableEntity;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.Optional;

@Component
@Aspect
public class AuditAspect {
    @Autowired
    private AuditableListener auditableListener;
    @Autowired
    private GenericDtoToEntityMapper genericDtoToEntityMapper;


    @Around("@annotation(audited)")
    public Object around(ProceedingJoinPoint joinPoint, Audited audited) throws Throwable {
        String reason = null, actionType = null;
        boolean success = false;
        Object entity = null;
        Object entityId = null;
        Object result;

        try {
            result = joinPoint.proceed();
            entity = extractEntityFromResultOrArgs(joinPoint, result);
            entityId = extractEntityId(joinPoint, result);
            reason = evaluateSpEL(joinPoint, audited.successGetReason());
            actionType = audited.successActionType();
            success = true;
            return result;
        } catch (Throwable ex) {
            reason = evaluateSpEL(joinPoint, audited.failureGetReason());
            actionType = audited.failedActionType();
            success = false;
            entity = extractEntityFromResultOrArgs(joinPoint, null);
            entityId = extractEntityId(joinPoint, null);
            fillAuditableFieldsIfNeeded(entity);
            throw ex;
        } finally {
            auditableListener.log(
                    entity != null ? entity : "Unknown",
                    actionType,
                    reason,
                    success,
                    entityId != null ? entityId.toString() : "N/A"
            );
        }
    }

    private Optional<Object> tryConvertDtoToEntity(Object possibleDto) {
        return genericDtoToEntityMapper.mapToEntity(possibleDto);
    }

    private Object extractEntityFromResultOrArgs(JoinPoint joinPoint, Object result) {
        if (result instanceof MessageToAll<?>) {
            Object data = ((MessageToAll<?>) result).getData();
            if (data != null && hasField(data, "id")) {
                return tryConvertDtoToEntity(data).orElse(data);
            }
        }

        if (result != null && hasField(result, "id")) {
            return tryConvertDtoToEntity(result).orElse(result);
        }

        return extractEntityFromArgs(joinPoint);
    }
    private Object extractEntityFromArgs(JoinPoint joinPoint) {
        for (Object arg : joinPoint.getArgs()) {
            if (arg == null) continue;
            if (arg.getClass().getSimpleName().endsWith("Dto") || hasField(arg, "id")) {
                return arg;
            }
        }
        return null;
    }
  
    private boolean hasField(Object obj, String fieldName) {
        Class<?> clazz = obj.getClass();
        while (clazz != null) {
            for (Field field : clazz.getDeclaredFields()) {
                if (field.getName().equals(fieldName)) {
                    return true;
                }
            }
            clazz = clazz.getSuperclass();
        }
        return false;
    }




    private Object extractEntityId(JoinPoint joinPoint, Object result) {
        if (result instanceof MessageToAll<?>) {
            Object data = ((MessageToAll<?>) result).getData();
            return tryExtractId(data);
        }

        return tryExtractId(result) != null ? tryExtractId(result) : extractIdFromArgs(joinPoint);
    }

    private Object extractIdFromArgs(JoinPoint joinPoint) {
        for (Object arg : joinPoint.getArgs()) {
            if (arg == null) continue;
            Object id = tryExtractId(arg);
            if (id != null) return id;
        }
        return null;
    }

    private Object tryExtractId(Object obj) {
        if (obj == null) return null;
        try {
            Field field = obj.getClass().getDeclaredField("id");
            field.setAccessible(true);
            return field.get(obj);
        } catch (NoSuchFieldException | IllegalAccessException ignored) {}
        return null;
    }



    private String evaluateSpEL(JoinPoint joinPoint, String expr) {
        if (expr == null || expr.isEmpty()) return "";
        StandardEvaluationContext context = new StandardEvaluationContext();
        Object[] args = joinPoint.getArgs();
        String[] names = ((MethodSignature) joinPoint.getSignature()).getParameterNames();
        for (int i = 0; i < names.length; i++) context.setVariable(names[i], args[i]);
        return new SpelExpressionParser().parseExpression(expr).getValue(context, String.class);
    }

    private Field getFieldIncludingSuperclass(Object obj, String fieldName) {
        Class<?> clazz = obj.getClass();
        while (clazz != null) {
            try {
                return clazz.getDeclaredField(fieldName);
            } catch (NoSuchFieldException e) {
                clazz = clazz.getSuperclass();
            }
        }
        return null;
    }
    private void fillAuditableFieldsIfNeeded(Object entity) {
        if (entity == null) return;

        trySetField(entity, "createdAt", LocalDateTime.now());
        trySetField(entity, "updatedAt", LocalDateTime.now());
        trySetField(entity, "createdBy", AuditUtils.getCurrentUsername());
        trySetField(entity, "updatedBy", AuditUtils.getCurrentUsername());
    }

    private void trySetField(Object obj, String fieldName, Object value) {
        try {
            Field field = getFieldIncludingSuperclass(obj, fieldName);
            if (field != null) {
                field.setAccessible(true);
                Object existing = field.get(obj);
                if (existing == null) {
                    field.set(obj, value);
                }
            }
        } catch (Exception ignored) {}
    }


}
