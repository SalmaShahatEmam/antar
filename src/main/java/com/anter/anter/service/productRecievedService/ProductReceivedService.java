package com.anter.anter.service.productRecievedService;

import com.anter.anter.dto.products.productEventDto.ProductRecievedEvent;

public interface ProductReceivedService {
    public void processReceivedEvent(ProductRecievedEvent event);
}
