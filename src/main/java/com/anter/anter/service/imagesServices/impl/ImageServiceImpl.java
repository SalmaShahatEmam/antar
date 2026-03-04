package com.anter.anter.service.imagesServices.impl;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.dto.images.BusinessLicenceDto;
import com.anter.anter.dto.images.DeaCertificateDto;
import com.anter.anter.dto.images.ResaleCertificateDto;
import com.anter.anter.dto.images.StatePharmacyLicenceDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.BusinessLicenceMapper;
import com.anter.anter.mapper.DeaCertificateMapper;
import com.anter.anter.mapper.ResaleCertificateMapper;
import com.anter.anter.mapper.StatePharmacyCertificateMapper;
import com.anter.anter.model.licences.*;
import com.anter.anter.jpaRepo.BusinessLicenceRepo;
import com.anter.anter.jpaRepo.DeaCertificateRepo;
import com.anter.anter.jpaRepo.ResaleCertificateRepo;
import com.anter.anter.jpaRepo.StatePharmacyLicenceRepo;
import com.anter.anter.service.fileService.FileService;
import com.anter.anter.service.imagesServices.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ImageServiceImpl implements ImageService {
    @Autowired
    private FileService fileService;
    @Autowired
    private BusinessLicenceRepo businessLicenceRepo;
    @Autowired
    private StatePharmacyLicenceRepo statePharmacyLicenceRepo;
    @Autowired
    private DeaCertificateRepo deaCertificateRepo;
    @Autowired
    private ResaleCertificateRepo resaleCertificateRepo;

    @Transactional
    @Audited(successActionType = "UPDATE", failedActionType = "FAILED_UPDATE", successGetReason = "'Updated Image with id: ' + #id", failureGetReason = "'Tried to update non-existed image: ' + #id")
    @Override
    public MessageToAll updateBusinessLicence(MultipartFile file, Long id) throws IOException {
        BusinessLicence businessLicence = businessLicenceRepo.findById(id).orElseThrow(() -> new RuntimeException("Don\'t find image"));
        fileService.deleteFile(businessLicence.getPhotoFile().getId());
        PhotoFile photoFile = fileService.saveFile(file);
        businessLicence.setPhotoFile(photoFile);
        businessLicenceRepo.save(businessLicence);
        BusinessLicenceDto businessLicenceDto = BusinessLicenceMapper.INSTANCE.toDto(businessLicence);
        return new MessageToAll<>("Updated image", businessLicenceDto);
    }

    @Override
    public MessageToAll updateStateBusinessLicence(MultipartFile file, Long id) throws IOException {
        StatePharmacyLicence statePharmacyLicence = statePharmacyLicenceRepo.findById(id).orElseThrow(() -> new RuntimeException("Don\'t find image"));
        fileService.deleteFile(statePharmacyLicence.getPhotoFile().getId());
        PhotoFile photoFile = fileService.saveFile(file);
        statePharmacyLicence.setPhotoFile(photoFile);
        statePharmacyLicenceRepo.save(statePharmacyLicence);
        StatePharmacyLicenceDto statePharmacyLicenceDto = StatePharmacyCertificateMapper.INSTANCE.toDto(statePharmacyLicence);
        return new MessageToAll<>("Updated image", statePharmacyLicenceDto);
    }

    @Override
    public MessageToAll updateDeaCertificate(MultipartFile file, Long id) throws IOException {
        DeaCertificate deaCertificate = deaCertificateRepo.findById(id).orElseThrow(() -> new RuntimeException("Don\'t find image"));
        fileService.deleteFile(deaCertificate.getPhotoFile().getId());
        PhotoFile photoFile = fileService.saveFile(file);
        deaCertificate.setPhotoFile(photoFile);
        deaCertificateRepo.save(deaCertificate);
        DeaCertificateDto deaCertificateDto = DeaCertificateMapper.INSTANCE.toDto(deaCertificate);
        return new MessageToAll<>("Updated image", deaCertificateDto);
    }

    @Override
    public MessageToAll updateResaleCertificate(MultipartFile file, Long id) throws IOException {
        ResaleCertificate resaleCertificate = resaleCertificateRepo.findById(id).orElseThrow(() -> new RuntimeException("Don\'t find image"));
        fileService.deleteFile(resaleCertificate.getPhotoFile().getId());
        PhotoFile photoFile = fileService.saveFile(file);
        resaleCertificate.setPhotoFile(photoFile);
        resaleCertificateRepo.save(resaleCertificate);
        ResaleCertificateDto resaleCertificateDto = ResaleCertificateMapper.INSTANCE.toDto(resaleCertificate);
        return new MessageToAll<>("Updated image", resaleCertificateDto);
    }
}
