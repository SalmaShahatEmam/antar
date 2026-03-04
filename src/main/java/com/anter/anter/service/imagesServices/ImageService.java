package com.anter.anter.service.imagesServices;

import com.anter.anter.dto.user.messageModel.MessageToAll;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ImageService {
    public MessageToAll updateBusinessLicence(MultipartFile file,Long id) throws IOException;
    public MessageToAll updateStateBusinessLicence(MultipartFile file,Long id) throws IOException;
    public MessageToAll updateDeaCertificate(MultipartFile file,Long id) throws IOException;
    public MessageToAll updateResaleCertificate(MultipartFile file,Long id) throws IOException;
}
