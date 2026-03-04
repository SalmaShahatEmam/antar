package com.anter.anter.service.palletService;

import com.anter.anter.dto.products.PalletsDto;
import com.anter.anter.model.products.Pallets;

public interface PalletService {
   Pallets createPallet(PalletsDto palletsDto);
}
