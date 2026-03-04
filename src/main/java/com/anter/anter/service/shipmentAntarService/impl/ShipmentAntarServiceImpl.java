package com.anter.anter.service.shipmentAntarService.impl;

import com.anter.anter.dto.ShipmentAntarDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.order.ShipmentAntar;
import com.anter.anter.jpaRepo.ShipmentAntarRepo;
import com.anter.anter.service.shipmentAntarService.ShipmentAntarService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShipmentAntarServiceImpl implements ShipmentAntarService {
    @Autowired
    private ShipmentAntarRepo shipmentAntarRepo;
    @Override
    @Transactional
    public MessageToAll addAmount(ShipmentAntarDto shipmentAntarDto) {
        try{
            ShipmentAntar shipmentAntar =  shipmentAntarRepo.findById(shipmentAntarDto.getId()).orElseThrow(() -> new RuntimeException("Don't find shipment"));
            shipmentAntar.setBalance(shipmentAntarDto.getBalance());
            shipmentAntar.setLastCost(shipmentAntarDto.getLastCost());
            shipmentAntarRepo.saveAndFlush(shipmentAntar);
            return new MessageToAll<>("Success changed balance");
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public ShipmentAntarDto getShipmentAntar(Long id) {
        ShipmentAntar shipmentAntar= shipmentAntarRepo.findById(id).orElseThrow(() -> new RuntimeException("Don't find shipment"));
        return new ShipmentAntarDto(shipmentAntar.getId(), shipmentAntar.getBalance(),shipmentAntar.getLastCost());
    }
}
