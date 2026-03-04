package com.anter.anter.dto.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartDto {
    private Long id;
    private String userEmail;
    private List<CartItemDto> items;
    private BigDecimal totalAmount; // ممكن تحسبها في الـ Service
    private Integer totalItems;
}
