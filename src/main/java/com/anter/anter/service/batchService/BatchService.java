package com.anter.anter.service.batchService;

import com.anter.anter.dto.products.BatchDto;
import com.anter.anter.dto.products.productEventDto.ProductRecievedEvent;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.products.ProductBatch;

public interface BatchService {

    public MessageToAll addBatch(BatchDto batchDto) throws Exception;
    public void handleProductReceivedEvent(ProductRecievedEvent event) ;

}
