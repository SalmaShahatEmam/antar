package com.anter.anter.controller.warehouseController;

import com.anter.anter.dto.products.WarehouseDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.warehouseService.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/warehouse")
public class WarehouseController {
private WarehouseService warehouseService;
@Autowired
WarehouseController
        (WarehouseService warehouseService){
    this.warehouseService = warehouseService;
}
    @PostMapping("/create_warehouse")
    public ResponseEntity<MessageToAll> createWarehouse(@RequestBody WarehouseDto dto){
        return  ResponseEntity.created(URI.create("/warehouse/create_warehouse")).body(warehouseService.createWarehouse(dto));
    }
    @PutMapping("/update_warehouse")
    public ResponseEntity<MessageToAll> updateWarehouse(@RequestBody WarehouseDto dto){
        return  ResponseEntity.created(URI.create("/warehouse/update_warehouse")).body(warehouseService.updateWarehouse(dto));
    }
    @GetMapping("/get_warehouses")
    public ResponseEntity<Map<String, List<WarehouseDto>>>getWarehouse(){
        return ResponseEntity.ok(Map.of("warehouses",warehouseService.getWarehouse()));
    }
    @GetMapping("/get_warehouse/warehouseId={id}")
    public ResponseEntity<Map<String,WarehouseDto>>getWarehouse(@PathVariable Long id){
        return ResponseEntity.ok(Map.of("warehouse",warehouseService.getWarehouseById(id)));
    }
@DeleteMapping("/delete_warehouse/{id}")
    public ResponseEntity<MessageToAll> deleteMessage(@PathVariable Long id){
    return  ResponseEntity.ok(warehouseService.deleteWareHouse(id));
}

}
