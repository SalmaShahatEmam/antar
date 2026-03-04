package com.anter.anter.service.productPatchService;

import com.anter.anter.dto.products.ProductBatchesDto;
import com.anter.anter.model.products.Batch;
import java.util.*;
public interface ProductBatchService {
  void  createProductBatch(List<ProductBatchesDto> productBatchesDto, Batch batch);
}
