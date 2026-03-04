package com.anter.anter.controller.batchController;

import com.anter.anter.dto.products.BatchDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.batchService.BatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RequestMapping("/batches")
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@RestController
public class BatchController {
    private final BatchService batchService;
    @Autowired
    BatchController (BatchService batchService){
        this.batchService = batchService;
    }

    @PostMapping("/add-batch")
    public ResponseEntity<MessageToAll> addBatch(@RequestBody BatchDto batchDto){
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(batchService.addBatch(batchDto));

        }catch (Exception e){
            throw new RuntimeException("hi"+e);
        }
    }



}
