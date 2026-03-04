package com.anter.anter.service.shipmentService.impl;

import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.order.Shipment;
import com.anter.anter.model.order.enums.PaymentStatus;
import com.anter.anter.model.products.ProductBatch;
import com.anter.anter.jpaRepo.ShipmentRepo;
import com.anter.anter.service.kafkaService.producers.LifeCycleProducer;
import com.anter.anter.service.shipmentService.ShipmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Service
@Slf4j
public class ShipmentServiceImpl implements ShipmentService {
    @Autowired
    private ShipmentRepo shipmentRepo;
    @Autowired
    private LifeCycleProducer lifeCycleProducer;
    @Override
    public Shipment createAndPrepareShipment(SalesOrder salesOrder, ProductBatch batch,String adminEmail) {
        Shipment shipment = new Shipment();
        shipment.setSalesOrder(salesOrder);
        shipment.setShipmentDate(LocalDateTime.now()); // Will be set upon actual dispatch
        shipment.setStatus(PaymentStatus.PAID); // Consider using a dedicated ShipmentStatus enum
        // shipment.setCarrier(...) - will be set by FedEx integration
        // shipment.setTrackingNumber(...) - will be set by FedEx integration

        // Integration with FedEx (test placeholder)
//        String trackingNumber = fedExService.prepareShipment(salesOrder);
        shipment.setCarrier("FEDEX");
       shipment.setTrackingNumber("trackingNumber");

//        if (batch != null) {
//            ProductLifeCycleEventDto lifecycleEvent = new ProductLifeCycleEventDto();
//            lifecycleEvent.setProductBatchId(batch.getId());
//            lifecycleEvent.setProductId(batch.getProduct().getId());
//            lifecycleEvent.setEventType(ProductLifecycleEventType.PACKED_FOR_SHIPMENT);
//            lifecycleEvent.setPerformedBy(adminEmail);
//            lifecycleEvent.setEventTimestamp(LocalDateTime.now());
//            lifeCycleProducer.send(lifecycleEvent);
//            log.info("Created PACKED_FOR_SHIPMENT event for batch ID {} in order ID {}", batch.getId(), salesOrder.getId());
//        } else {
//            log.info("Skipping PACKED_FOR_SHIPMENT event for order ID {} as no ProductBatch is available", salesOrder.getId());
//        }
        Shipment shipment1 =  shipmentRepo.save(shipment);
        if(shipment1!=null){
            return shipment1;
        }else{
            throw new RuntimeException("Don't have shipment");
        }
    }
}
