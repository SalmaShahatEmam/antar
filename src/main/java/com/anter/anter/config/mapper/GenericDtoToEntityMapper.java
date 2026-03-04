package com.anter.anter.config.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.*;
@Component
public class GenericDtoToEntityMapper {
    private final List<Object> mappers;
   @Autowired
    public GenericDtoToEntityMapper(@Lazy List<Object> mappers) {
        this.mappers = mappers;
    }

    public Optional<Object> mapToEntity(Object dto) {
        if (dto == null) return Optional.empty();

        for (Object mapper : mappers) {
            Method[] methods = mapper.getClass().getMethods();
            for (Method method : methods) {
                if (!method.getName().equals("toCore")) continue;

                Class<?>[] paramTypes = method.getParameterTypes();
                if (paramTypes.length == 1 && paramTypes[0].isAssignableFrom(dto.getClass())) {
                    try {
                        return Optional.ofNullable(method.invoke(mapper, dto));
                    } catch (Exception ignored) {}
                }
            }
        }

        return Optional.empty();
    }
}
