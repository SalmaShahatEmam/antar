package com.anter.anter.service.epcisService;

import com.anter.anter.dto.epcis.EPCISDocument;
import com.anter.anter.model.products.ProductBatch;

public interface EpcisService {
    public void processMakeEPCIS(ProductBatch productBatch,String status);
}
