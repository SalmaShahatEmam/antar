package com.anter.anter.service.dosageService.impl;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.dto.products.DosageDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.DosageMapper;
import com.anter.anter.model.products.Dosage;
import com.anter.anter.jpaRepo.DosageRepo;
import com.anter.anter.service.dosageService.DosageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
public class DosageServiceImpl implements DosageService {
    private DosageRepo dosageRepo;
    private DosageMapper dosageMapper;
    private AuditableListener auditableListener;

    @Autowired
    DosageServiceImpl(DosageRepo dosageRepo, DosageMapper dosageMapper, AuditableListener auditableListener) {
        this.dosageRepo = dosageRepo;
        this.dosageMapper = dosageMapper;
        this.auditableListener = auditableListener;
    }

    @Override
    @Audited(
            successActionType = "CREATE DOSAGE",
            successGetReason = "'Created dosage with name: ' + #dto.dosageName",
            failureGetReason = "'Tried to create duplicated dosage: ' + #dto.dosageName",
            failedActionType = "FAILED CREATE DOSAGE")
    public MessageToAll createDosage(DosageDto dto) {

        Optional<Dosage> dosage1 = dosageRepo.findByDosageName(dto.getDosageName());
        if (dosage1.isEmpty()) {
            Dosage dosage = dosageMapper.toCore(dto);
      Dosage saved=  dosageRepo.save(dosage);

            return new MessageToAll("Created dosage",saved);
        } else {

            throw new RuntimeException("You have the same dosage");

        }
    }

    @Override
    @Audited( failedActionType = "FAILED_UPDATE",
            successActionType = "UPDATE",
            successGetReason = "'Update dosage with name: ' + #dto.dosageName",
            failureGetReason = "'Tried to update non-existed dosage: ' + #dto.dosageName"
    )
    public MessageToAll updateDosage(DosageDto dto) {
        try {
            dosageRepo.findById(dto.getId()).orElseThrow(() -> new RuntimeException("Don\'t find dosage"));
            Dosage dosage = dosageMapper.toCore(dto);
          Dosage saved =  dosageRepo.save(dosage);

            return new MessageToAll("updated dosage",saved);
        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<DosageDto> getDosage() {
        List<Dosage> dosageList = dosageRepo.findAll();
        List<DosageDto> dto = dosageMapper.toListDto(dosageList);
        if (dto.isEmpty()) throw new RuntimeException("Don\'t find dosages");
        return dto;
    }

    @Override
    public DosageDto getDosageById(Long id) {
        Dosage dosage = dosageRepo.findById(id).orElseThrow(() -> new RuntimeException("Don\'t find dosages"));
        return dosageMapper.toDto(dosage);
    }

    @Override
    @Audited(successActionType = "DELETE",
            failedActionType = "FAILED_DELETE",
            successGetReason = "'Delete dosage'",
            failureGetReason = "'Tried to delete non-existed dosage'"
    )
    public MessageToAll deleteDosage(Long id) {
        try {
            Dosage dosage = dosageRepo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Don't find dosage"));
              if(dosage.getProducts().isEmpty()){

            dosageRepo.deleteById(id);
              }else{
                  throw new RuntimeException("You can't delete dosage have products");
              }
            return new MessageToAll("Deleted dosage");

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

}



