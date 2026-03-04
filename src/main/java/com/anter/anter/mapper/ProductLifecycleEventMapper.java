package com.anter.anter.mapper;

import com.anter.anter.dto.products.productEventDto.ProductLifeCycleEventDto;
import com.anter.anter.dto.products.productEventDto.ProductRecievedEvent;
import com.anter.anter.dto.products.productEventDto.ProductShippedEvent;
import com.anter.anter.model.products.ProductLifecycleEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductLifecycleEventMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBatch", ignore = true)
    @Mapping(source = "shipmentDate", target = "eventTimestamp")

    ProductLifecycleEvent toProductLifecycleEvent(ProductShippedEvent event);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBatch", ignore = true)
    @Mapping(source = "receivedDate", target = "eventTimestamp")
    ProductLifecycleEvent toProductLifecycleEvent(ProductRecievedEvent event);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBatch", ignore = true)
    @Mapping(target = "product", ignore = true)
    @Mapping(target = "eventTimestamp", expression = "java(java.time.LocalDateTime.now())") // يمكن تعيين الوقت الحالي
    ProductLifecycleEvent toProductLifecycleEvent(ProductLifeCycleEventDto event);
}

