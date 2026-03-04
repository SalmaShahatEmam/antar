package com.anter.anter.service.shipmentAntarService;

import com.anter.anter.dto.ShipmentAntarDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;

public interface ShipmentAntarService {
    MessageToAll addAmount(ShipmentAntarDto shipmentAntarDto);

    ShipmentAntarDto getShipmentAntar(Long id);
}
