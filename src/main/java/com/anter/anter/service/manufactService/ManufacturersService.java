package com.anter.anter.service.manufactService;

import com.anter.anter.dto.products.ManufacturerDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import java.util.*;
public interface ManufacturersService {

    MessageToAll createManufacturer(ManufacturerDto dto);

    MessageToAll updateManufacturer(ManufacturerDto dto);

    List<ManufacturerDto> getManufacturer();

    ManufacturerDto getManufacturerById(Long id);

    MessageToAll deleteManu(Long id);
}
