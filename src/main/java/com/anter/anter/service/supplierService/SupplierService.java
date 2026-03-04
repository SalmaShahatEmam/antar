package com.anter.anter.service.supplierService;

import com.anter.anter.dto.products.PrefferredSupplierDto;
import com.anter.anter.dto.products.SupplierCreateDto;
import com.anter.anter.dto.response.CustomPageResponse;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.dto.user.profile.AccountSupplierDto;
import com.anter.anter.model.licences.BusinessLicence;
import com.anter.anter.model.licences.DeaCertificate;
import com.anter.anter.model.licences.ResaleCertificate;
import com.anter.anter.model.licences.StatePharmacyLicence;
import com.anter.anter.model.users.Account;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
public interface SupplierService {
    MessageToAll createSupplier(AccountSupplierDto dto) throws IOException;

    MessageToAll updateSupplier(AccountSupplierDto dto);

    List<PrefferredSupplierDto> getSupplier();

    PrefferredSupplierDto getSupplierById(Long id,int page ,int size);
    PrefferredSupplierDto getSupplierByDuns(String duns);

    MessageToAll deleteSupplier(Long id);
    BusinessLicence convertMultiPartFileToBusinessFile(MultipartFile multipartFile, Account account) throws IOException;
    DeaCertificate convertMultiPartFileToDea(MultipartFile multipartFile, Account account) throws IOException;
    StatePharmacyLicence convertMultiPartFileToStatePharmacy(MultipartFile multipartFile, Account account) throws IOException;
    ResaleCertificate convertMultiPartFileToResale(MultipartFile multipartFile, Account account) throws IOException;
}
