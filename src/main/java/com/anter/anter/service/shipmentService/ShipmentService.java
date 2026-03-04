package com.anter.anter.service.shipmentService;

import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.order.Shipment;
import com.anter.anter.model.products.ProductBatch;

public interface ShipmentService {
    public Shipment createAndPrepareShipment(SalesOrder salesOrder, ProductBatch batch, String adminEmail);
}
