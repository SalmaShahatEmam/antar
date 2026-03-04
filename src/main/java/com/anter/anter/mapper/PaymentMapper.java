package com.anter.anter.mapper;

import com.anter.anter.dto.order.PaymentDto;
import com.anter.anter.model.order.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    PaymentDto toDto(Payment payment);

    @Mapping(target = "order", ignore = true)
    Payment toEntity(PaymentDto paymentDto);
}
