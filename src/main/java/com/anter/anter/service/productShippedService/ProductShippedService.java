package com.anter.anter.service.productShippedService;

import com.anter.anter.dto.products.productEventDto.ProductShippedEvent;

public interface ProductShippedService {
    public void processShippedEvent(ProductShippedEvent event);
}
