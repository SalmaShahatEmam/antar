package com.anter.anter.service.dosageService;

import com.anter.anter.dto.products.DosageDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import java.util.*;
public interface DosageService {
    MessageToAll createDosage(DosageDto dto);

    MessageToAll updateDosage(DosageDto dto);

    List<DosageDto> getDosage();

    DosageDto getDosageById(Long id);

    MessageToAll deleteDosage(Long id);
}
