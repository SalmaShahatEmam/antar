package com.anter.anter.controller.manufactController;

import com.anter.anter.dto.products.ManufacturerDto;
import com.anter.anter.dto.products.ManufacturerDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.manufactService.ManufacturersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/manufacturers")
public class ManufacturersControllers {
private ManufacturersService  manufacturersService;
@Autowired
ManufacturersControllers(ManufacturersService manufacturersService){
    this.manufacturersService = manufacturersService;
}
@PostMapping("/create_manufacturer")
public ResponseEntity<MessageToAll> createManufacturer(@RequestBody ManufacturerDto dto){
    return  ResponseEntity.created(URI.create("/manufacturers/create_manufacturer")).body(manufacturersService.createManufacturer(dto));
}
    @PutMapping("/update_manufacturer")
    public ResponseEntity<MessageToAll> updateManufacturer(@RequestBody ManufacturerDto dto){
        return  ResponseEntity.created(URI.create("/manufacturers/update_manufacturer")).body(manufacturersService.updateManufacturer(dto));
    }
    @GetMapping("/get_manufacturers")
    public ResponseEntity<Map<String, List<ManufacturerDto>>>getManufacturer(){
        return ResponseEntity.ok(Map.of("manufacturers",manufacturersService.getManufacturer()));
    }
    @GetMapping("/get_manufacturer/{id}")
    public ResponseEntity<Map<String,ManufacturerDto>>getManufacturer(@PathVariable Long id){
        return ResponseEntity.ok(Map.of("manufacturer",manufacturersService.getManufacturerById(id)));
    }
    @DeleteMapping("/delete_manufacturer/{id}")
    public ResponseEntity<MessageToAll> deleteManufacturer(@PathVariable Long id){
    return ResponseEntity.ok(manufacturersService.deleteManu(id));
    }
}
