package com.anter.anter.controller.shipmentAntarController;

import com.anter.anter.dto.ShipmentAntarDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.order.ShipmentAntar;
import com.anter.anter.service.shipmentAntarService.ShipmentAntarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RequestMapping("/shipments")
@RestController
public class ShipmentAntarController {
    @Autowired
    private ShipmentAntarService shipmentAntarService;

    @PatchMapping("/add/amount")
    public ResponseEntity<MessageToAll> addAmount(@RequestBody ShipmentAntarDto shipmentAntarDto){
        return ResponseEntity.ok(shipmentAntarService.addAmount(shipmentAntarDto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Map<String,ShipmentAntarDto>> getShipmentAntar(@PathVariable Long id){
        return ResponseEntity.ok(Map.of("Shipment",shipmentAntarService.getShipmentAntar(id)));
    }

}
