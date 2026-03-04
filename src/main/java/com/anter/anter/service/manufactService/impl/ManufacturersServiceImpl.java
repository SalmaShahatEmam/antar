package com.anter.anter.service.manufactService.impl;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.dto.products.ManufacturerDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.ManufacturerMapper;
import com.anter.anter.model.products.Manufacturer;
import com.anter.anter.jpaRepo.ManufacturerRepo;
import com.anter.anter.model.products.Products;
import com.anter.anter.service.manufactService.ManufacturersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ManufacturersServiceImpl implements ManufacturersService {
    private ManufacturerRepo manufacturerRepo;
    private ManufacturerMapper manufacturerMapper;
    private AuditableListener auditableListener;

    @Autowired
    ManufacturersServiceImpl(AuditableListener auditableListener, ManufacturerRepo manufacturerRepo, ManufacturerMapper manufacturerMapper) {
        this.manufacturerRepo = manufacturerRepo;
        this.manufacturerMapper = manufacturerMapper;
        this.auditableListener = auditableListener;
    }


    @Override
    @Audited(successActionType = "CREATE",
            failedActionType = "FAILED_CREATE",
            successGetReason = "'Created manufacturer with name: ' + #dto.name",
            failureGetReason = "'Tried to create duplicated Manufacturer: ' + #dto.name"
    )
    public MessageToAll createManufacturer(ManufacturerDto dto) {
        Optional<Manufacturer> manufacturer = manufacturerRepo.findByName(dto.getName());
        if (manufacturer.isEmpty()) {
            Manufacturer manufacturer1 = manufacturerMapper.toCore(dto);
         Manufacturer saved =    manufacturerRepo.save(manufacturer1);

            return new MessageToAll("Created manufacturer",saved);
        }

        throw new RuntimeException("Find same manufacturer in your system ");

    }

    @Override
    @Audited(successActionType = "UPDATE",
            failedActionType = "FAILED_UPDATE",
            successGetReason = "'Update manufacturer with name: ' + #dto.name",
            failureGetReason = "'Tried to update non-existed manufacturer: ' + #dto.name"
    )
    public MessageToAll updateManufacturer(ManufacturerDto dto) {
        try {
            manufacturerRepo.findById(dto.getId()).orElseThrow(() -> new RuntimeException("Don\'t find manufacturer "));
            Manufacturer manufacturer = manufacturerMapper.toCore(dto);
      Manufacturer saved=      manufacturerRepo.save(manufacturer);

            return new MessageToAll("Updated manufacturer",saved);
        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<ManufacturerDto> getManufacturer() {
        List<Manufacturer> manufacturers = manufacturerRepo.findAll();
        List<ManufacturerDto> manufacturerDto = manufacturerMapper.toListManufacturerDto(manufacturers);
        if (manufacturerDto.isEmpty()) throw new RuntimeException("Don\'t find manufacturer ");
        return manufacturerDto;
    }

    @Override
    public ManufacturerDto getManufacturerById(Long id) {
        Manufacturer manufacturer = manufacturerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Don\'t find manufacturer"));
        return manufacturerMapper.toDto(manufacturer);
    }

    @Override
    @Audited(successActionType = "DELETE",
            failedActionType = "FAILED_DELETE",
            successGetReason = "'Delete manufacturer'",
            failureGetReason = "'Tried to delete non-existed manufacturer'"
    )

    public MessageToAll deleteManu(Long id) {
        try {

            Manufacturer menu = manufacturerRepo.findById(id).orElseThrow(() -> new RuntimeException("Don\'t find manufacturer"));
            for (Products product : menu.getProducts()) {
                product.getManufacturers().remove(menu);
            }

            manufacturerRepo.delete(menu);
            return new MessageToAll("Deleted manufacturer",null);
        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());
        }
    }
}
