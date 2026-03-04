package com.anter.anter.service.palletService.impl;

import com.anter.anter.dto.products.PalletsDto;
import com.anter.anter.mapper.PalletMapper;
import com.anter.anter.model.products.Pallets;
import com.anter.anter.jpaRepo.PalletRepo;
import com.anter.anter.service.palletService.PalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Service
public class PalletServiceImpl implements PalletService {
    @Autowired
    private PalletRepo palletRepo;
@Autowired
private PalletMapper palletMapper;
    @Override
    public Pallets createPallet(PalletsDto palletsDto) {
        Pallets pallet = palletMapper.toCore(palletsDto);
        if (pallet.getSscc() == null) {
            throw new IllegalArgumentException("❌ SSCC cannot be null");
        }
        return palletRepo.saveAndFlush(pallet);
    }
}
