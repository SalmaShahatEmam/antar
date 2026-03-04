package com.anter.anter.service.warehouseService.impl;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.dto.products.WarehouseDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.WarehouseMapper;
import com.anter.anter.model.products.Warehouse;

import com.anter.anter.jpaRepo.WarehouseRepo;
import com.anter.anter.service.warehouseService.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WarehouseServiceImpl  implements WarehouseService {
private WarehouseRepo warehouseRepo;
private WarehouseMapper warehouseMapper;
private AuditableListener auditableListener;

@Autowired
WarehouseServiceImpl(WarehouseRepo warehouseRepo,WarehouseMapper warehouseMapper,
                     AuditableListener auditableListener){
    this.warehouseRepo = warehouseRepo;
    this.warehouseMapper  = warehouseMapper;
    this.auditableListener = auditableListener;
}

    @Override
    @Audited(successActionType = "CREATE",
            failedActionType = "FAILED_CREATE",
            successGetReason = "'Created warehouse with name: ' + #dto.name",
            failureGetReason = "'Tried to create duplicated warehouse: ' + #dto.name"
    )
    public MessageToAll createWarehouse(WarehouseDto dto) {
        Optional<Warehouse> warehouse = warehouseRepo.findByName(dto.getName());
        if (warehouse.isEmpty()) {
            Warehouse warehouse1 = warehouseMapper.toCore(dto);
          Warehouse saved=  warehouseRepo.save(warehouse1);

            return new MessageToAll("Created warehouse",saved);
        } else {

            throw new RuntimeException("Find same warehouse in your system");
        }
    }

    @Override
    @Audited(successActionType = "UPDATE",
            failedActionType = "FAILED_UPDATE",
            successGetReason = "'Updated warehouse with name: ' + #dto.name",
            failureGetReason = "'Tried to updated non-existed warehouse: ' + #dto.name"
    )
    public MessageToAll updateWarehouse(WarehouseDto dto) {
     try{   warehouseRepo.findById(dto.getId()).orElseThrow(() -> new RuntimeException("Don\'t find warehouse "));
        Warehouse warehouse = warehouseMapper.toCore(dto);
    Warehouse saved=    warehouseRepo.save(warehouse);

        return new MessageToAll("Updated warehouse");
    }catch (Exception e){

         throw new RuntimeException(e.getMessage());
     }
}


    @Override
    public List<WarehouseDto> getWarehouse() {
        List<Warehouse> warehouses = warehouseRepo.findAll();
        List<WarehouseDto> warehouseDto = warehouseMapper.toListDto(warehouses);
        if (warehouseDto.isEmpty()) throw new RuntimeException("Don\'t find warehouse ");
        return warehouseDto;
    }

    @Override
    public WarehouseDto getWarehouseById(Long id) {
        Warehouse warehouse = warehouseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Don\'t find warehouse"));
        return warehouseMapper.toDtoWithProductsDto(warehouse);
    }

    @Override
    @Audited(successActionType = "DELETE",
            failedActionType = "FAILED_DELETE",
            successGetReason = "'Deleted warehouse'",
            failureGetReason = "'Tried to delete non-existed warehouse'"
    )
    public MessageToAll deleteWareHouse(Long id) {
       try{ Warehouse warehouse = warehouseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Don\'t find warehouse"));

        warehouseRepo.deleteById(id);
        return  new MessageToAll("Deleted warehouse",null);
    }catch(Exception e){
           throw new RuntimeException(e.getMessage());
       }
}
}
