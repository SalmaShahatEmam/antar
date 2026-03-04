package com.anter.anter.service.inventoryService;

import com.anter.anter.dto.products.InventoryTransactionsDto;

public interface InventoryService {
    public void processEvent(InventoryTransactionsDto ev);
}
