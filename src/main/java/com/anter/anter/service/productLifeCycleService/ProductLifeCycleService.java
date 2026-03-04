package com.anter.anter.service.productLifeCycleService;

import com.anter.anter.dto.products.productEventDto.ProductLifeCycleEventDto;

public interface ProductLifeCycleService {
    public void processLifecycleEvent(ProductLifeCycleEventDto event);
}
