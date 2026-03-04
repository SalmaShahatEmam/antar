package com.anter.anter.controller.dosageController;

import com.anter.anter.dto.products.DosageDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.dosageService.DosageService;
import org.aspectj.apache.bcel.generic.RET;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.*;

@RestController
@RequestMapping("/dosage")
public class DosageController {
    private DosageService dosageService;
    @Autowired
    DosageController(DosageService dosageService){
        this.dosageService = dosageService;
    }
    @PostMapping("/create_dosage")
    public ResponseEntity<MessageToAll> createDosage(@RequestBody DosageDto dto){
    return  ResponseEntity.created(URI.create("/dosage/create_dosage")).body(dosageService.createDosage(dto));
    }
    @PutMapping("/update_dosage")
    public ResponseEntity<MessageToAll> updateDosage(@RequestBody DosageDto dto){
    return  ResponseEntity.created(URI.create("/dosage/update_dosage")).body(dosageService.updateDosage(dto));
    }
    @GetMapping("/get_dosages")
    public ResponseEntity<Map<String,List<DosageDto>>>getDosage(){
        return ResponseEntity.ok(Map.of("dosages",dosageService.getDosage()));
    }
    @GetMapping("/get_dosage/{id}")
    public ResponseEntity<Map<String,DosageDto>>getDosage(@PathVariable Long id){
        return ResponseEntity.ok(Map.of("dosage",dosageService.getDosageById(id)));
    }
    @DeleteMapping("/delete_dosage/{id}")
    public ResponseEntity<MessageToAll> deleteDosage(@PathVariable Long id){
        return ResponseEntity.ok(dosageService.deleteDosage(id));

    }
}
