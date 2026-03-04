package com.anter.anter.service.warehouseService;

import com.anter.anter.dto.products.WarehouseDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import java.util.*;
public interface WarehouseService {
    MessageToAll createWarehouse(WarehouseDto dto);

    MessageToAll updateWarehouse(WarehouseDto dto);

    List<WarehouseDto> getWarehouse();

    WarehouseDto getWarehouseById(Long id);

    MessageToAll deleteWareHouse(Long id);
}
