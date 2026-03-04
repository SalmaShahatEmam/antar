package com.anter.anter.service.productVrsService;

import com.anter.anter.dto.products.productEventDto.ProductVrsDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;

public interface ProductVrsService {
MessageToAll verifyRxProduct(Long id);
}
