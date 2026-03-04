package com.anter.anter.mapper;

import com.anter.anter.dto.order.ShipmentDto;
import com.anter.anter.model.order.Shipment;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import java.util.*;
@Mapper(componentModel = "spring",uses = {SaleOrderLightMapper.class, SaleOrderMapper.class})
public interface ShipmentMapper {
    @Named("toShipmentDto")
    @Mapping(target = "salesOrder",ignore = true)
    ShipmentDto toDto(Shipment shipment);
    @Named("toListShipmentDto")
    @IterableMapping(qualifiedByName = "toShipmentDto")
    List<ShipmentDto> toListDto(List<Shipment> shipment);
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "salesOrder",ignore = true)
    Shipment toEntity(ShipmentDto dto);
}