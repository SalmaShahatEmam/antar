package com.anter.anter.config.helperGenericMapper;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
@Component
public class HelperMapper<T> {
    public <T extends HelperIdEntity> T fromId(Long id, Class<T> clazz) {
        if (id == null) return null;
        try {
            T instance = clazz.getDeclaredConstructor().newInstance();
            instance.setId(id);
            return instance;
        } catch (Exception e) {
            throw new RuntimeException("Cannot create instance of " + clazz, e);
        }
    }

    public <T extends HelperIdEntity> List<T> fromIds(List<Long> ids, Class<T> clazz) {
        if (ids == null) return null;
        return ids.stream()
                .map(id -> fromId(id, clazz))
                .collect(Collectors.toList());
    }

    public <T extends HelperIdEntity> List<Long> toIds(List<T> entities) {
        if (entities == null) return null;
        return entities.stream()
                .map(HelperIdEntity::getId)
                .collect(Collectors.toList());
    }
}
