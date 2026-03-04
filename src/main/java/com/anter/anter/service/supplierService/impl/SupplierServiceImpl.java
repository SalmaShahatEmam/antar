package com.anter.anter.service.supplierService.impl;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.config.audit.AuditableListener;
import com.anter.anter.dto.products.PrefferredSupplierDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.dto.user.profile.AccountSupplierDto;
import com.anter.anter.mapper.SupplierMapper;
import com.anter.anter.model.licences.*;
import com.anter.anter.model.products.PrefferedSupplier;
import com.anter.anter.model.users.Account;
import com.anter.anter.jpaRepo.AccountRepo;
import com.anter.anter.jpaRepo.PrefferedupplierRepo;
import com.anter.anter.jpaRepo.ProductsRepo;
import com.anter.anter.jpaRepo.WarehouseRepo;
import com.anter.anter.service.fileService.FileService;
import com.anter.anter.service.supplierService.SupplierService;
import com.anter.anter.setting.exception.SameEmailException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class SupplierServiceImpl implements SupplierService {
    private PrefferedupplierRepo prefferedupplierRepo;
    private SupplierMapper supplierMapper;
     private AccountRepo accountRepo;
    private WarehouseRepo warehouseRepo;
    private ProductsRepo productsRepo;
    private AuditableListener auditableListener;

    private FileService fileService;

    @Autowired
    SupplierServiceImpl(AuditableListener auditableListener,
                        PrefferedupplierRepo prefferedupplierRepo,
                        SupplierMapper supplierMapper, WarehouseRepo warehouseRepo,
                        ProductsRepo productsRepo, FileService fileService, AccountRepo accountRepo) {
        this.prefferedupplierRepo = prefferedupplierRepo;
        this.supplierMapper = supplierMapper;
        this.warehouseRepo = warehouseRepo;
        this.productsRepo = productsRepo;
        this.auditableListener = auditableListener;
        this.fileService = fileService;
        this.accountRepo=accountRepo;

    }

    @Transactional
    @Override
    @Audited(successActionType = "CREATE",
            failedActionType = "FAILED_CREATE",
            successGetReason = "'Created supplier with name: ' + #dto.businessName",
            failureGetReason = "'Tried to create duplicated supplier: ' + #dto.businessName")
    public MessageToAll createSupplier(AccountSupplierDto dto) throws IOException {
         Optional<PrefferedSupplier> prefferedSupplier=   prefferedupplierRepo.findByEmail(dto.getEmail());
          if(prefferedSupplier.isEmpty()){
              PrefferedSupplier supplier = supplierMapper.toCore(dto);
              Account account= supplier.getAccount();
              BusinessLicence businessLicence = convertMultiPartFileToBusinessFile(dto.getBusinessLicence(), account);
              StatePharmacyLicence statePharmacyLicence = convertMultiPartFileToStatePharmacy(dto.getStatePharmacyLicence(), account);
              DeaCertificate deaCertificate = convertMultiPartFileToDea(dto.getDeaCertificate(), account);
              ResaleCertificate resaleCertificate = convertMultiPartFileToResale(dto.getResaleCertificate(), account);
              account.setBusinessLicence(businessLicence);
              account.setStatePharmacyLicence(statePharmacyLicence);
              account.setDeaCertificate(deaCertificate);
              account.setResaleCertificate(resaleCertificate);
              PrefferedSupplier saved = prefferedupplierRepo.save(supplier);
            PrefferredSupplierDto prefferredSupplierDto =   supplierMapper.toDto(saved);
              return new MessageToAll("Created supplier",prefferredSupplierDto);
          }else{
           throw new SameEmailException("Find same supplier in system");
          }

    }

    @Transactional
    @Override
    @Audited(successActionType = "UPDATE",
            failedActionType = "FAILED_UPDATE",
            successGetReason = "'Updated supplier with name: ' + #dto.businessName",
            failureGetReason = "'Tried to update non-existed supplier: ' + #dto.businessName")
    public MessageToAll updateSupplier(AccountSupplierDto dto) {
        try {
            PrefferedSupplier     supplier =
                    prefferedupplierRepo.findById(dto.getId()).orElseThrow(() ->
                            new RuntimeException("Don\'t find supplier"));

                supplier = supplierMapper.updateSupplierFromDto(dto,supplier);

            prefferedupplierRepo.save(supplier);
            PrefferredSupplierDto supplierDto = supplierMapper.toDto(supplier);
            return new MessageToAll("updated supplier",supplierDto);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<PrefferredSupplierDto> getSupplier() {
        List<PrefferedSupplier> supplier = prefferedupplierRepo.findAll();
        List<PrefferredSupplierDto> dto = supplierMapper.toListDto(supplier);
        if (dto.isEmpty()) throw new RuntimeException("Don\'t find suppliers");
        return dto;
    }

    @Override
    public PrefferredSupplierDto getSupplierById(Long id, int page, int size) {

        PrefferedSupplier supplier =
                prefferedupplierRepo.findById(id).orElseThrow(() -> new RuntimeException("Don\'t find suppliers"));
       Account account =  accountRepo.findById(supplier.getAccount().getAccountId()).orElseThrow(() -> new UsernameNotFoundException("Don\'t find user"));
         if(account!=null)supplier.setAccount(account);
       PrefferredSupplierDto supplierDto= supplierMapper.toDto(supplier);
        return supplierDto;
    }

    @Override
    public PrefferredSupplierDto getSupplierByDuns(String duns) {
        PrefferedSupplier supplier =
                prefferedupplierRepo.findByDunsNumber(duns).orElseThrow(() -> new RuntimeException("Don\'t find suppliers"));
        PrefferredSupplierDto supplierDto= supplierMapper.toDto(supplier);
        return supplierDto;
    }

    @Override
    @Audited(
            successActionType = "DELETE_SUPPLIER",
            successGetReason = "'Supplier with ID ' + #id + ' deleted successfully'",
            failedActionType = "'DELETE_SUPPLIER_FAILED'",
            failureGetReason = "'Failed to delete supplier with ID ' + #id"
    )
    public MessageToAll deleteSupplier(Long id) {
        try {
            PrefferedSupplier supplier = prefferedupplierRepo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Supplier not found with ID: " + id));

            boolean hasWarehouses = supplier.getBatches() != null && !supplier.getBatches().isEmpty();
            //boolean hasShipments = shipmentRepository.existsBySupplier(supplier);

            if (hasWarehouses) {
                throw new IllegalStateException("Cannot delete supplier with active references (products or shipments).");
            }

            prefferedupplierRepo.delete(supplier);
            return new MessageToAll("Supplier deleted successfully");

        } catch (Exception e) {
            throw new RuntimeException("Delete failed: " + e.getMessage());
        }
    }

    @Override
    public BusinessLicence convertMultiPartFileToBusinessFile(MultipartFile multipartFile, Account account) throws IOException {
        PhotoFile photoFile =   fileService.saveFile(multipartFile);
        BusinessLicence businessLicence = new BusinessLicence();
        businessLicence.setAccount(account);
        businessLicence.setPhotoFile(photoFile);
        return businessLicence;
    }

    @Override
    public DeaCertificate convertMultiPartFileToDea(MultipartFile multipartFile, Account account) throws IOException {
        if(multipartFile==null)return null;
        PhotoFile photoFile =   fileService.saveFile(multipartFile);


        DeaCertificate deaCertificate = new DeaCertificate();
        deaCertificate.setAccount(account);


        deaCertificate.setPhotoFile(photoFile);

        return deaCertificate;
    }

    @Override
    public StatePharmacyLicence convertMultiPartFileToStatePharmacy(MultipartFile multipartFile, Account account) throws IOException {
        if(multipartFile==null)return null;
        PhotoFile photoFile =   fileService.saveFile(multipartFile);

        StatePharmacyLicence statePharmacyLicence = new StatePharmacyLicence();
        statePharmacyLicence.setAccount(account);


        statePharmacyLicence.setPhotoFile(photoFile);

        return statePharmacyLicence;
    }

    @Override
    public ResaleCertificate convertMultiPartFileToResale(MultipartFile multipartFile, Account account) throws IOException {
        PhotoFile photoFile =   fileService.saveFile(multipartFile);
        ResaleCertificate resaleCertificate = new ResaleCertificate();
        resaleCertificate.setAccount(account);


        resaleCertificate.setPhotoFile(photoFile);

        return resaleCertificate;
    }

}
