package com.anter.anter.controller.supplierController;

import com.anter.anter.dto.products.PrefferredSupplierDto;
import com.anter.anter.dto.products.SupplierCreateDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.dto.user.profile.AccountSupplierDto;
import com.anter.anter.service.supplierService.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/supplier")
public class SupplierController {
    private SupplierService supplierService;

    @Autowired
    SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }
    @PostMapping("/create_supplier")
    public ResponseEntity<MessageToAll> createSupplier(@ModelAttribute AccountSupplierDto dto) throws IOException {
        return  ResponseEntity.created(URI.create("/supplier/create_supplier")).body(supplierService.createSupplier(dto));
    }
    @PatchMapping("/update_supplier")
    public ResponseEntity<MessageToAll> updateSupplier(@RequestBody AccountSupplierDto dto){
        return  ResponseEntity.ok(supplierService.updateSupplier(dto));
    }
    @GetMapping("/get_suppliers")
    public ResponseEntity<Map<String, List<PrefferredSupplierDto>>>getSupplier(){
        return ResponseEntity.ok(Map.of("suppliers",supplierService.getSupplier()));
    }
    @GetMapping("/get_supplier/{id}")
    public ResponseEntity<Map<String,PrefferredSupplierDto>>getSupplier(@PathVariable Long id,@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "2") int  size){
        return ResponseEntity.ok(Map.of("supplier",supplierService.getSupplierById(id,page,size)));
    }
    @DeleteMapping("/delete_supplier/{id}")
    public ResponseEntity<MessageToAll> deleteSupplier(@PathVariable Long id){
        return ResponseEntity.ok(supplierService.deleteSupplier(id));
    }

}
