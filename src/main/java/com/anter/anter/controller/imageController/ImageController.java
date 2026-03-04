package com.anter.anter.controller.imageController;

import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.service.imagesServices.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


@RestController
@RequestMapping("/image")
public class ImageController {
    @Autowired
    private ImageService imageService;

    @PatchMapping("/business_licence/{id}")
    ResponseEntity<MessageToAll> updateBusinessLicence(@PathVariable Long id, @ModelAttribute MultipartFile file) throws IOException {
        return ResponseEntity.ok(imageService.updateBusinessLicence(file, id));
    }

    @PatchMapping("/dea_certificate/{id}")
    ResponseEntity<MessageToAll> updateDeaCertificate(@PathVariable Long id, @ModelAttribute MultipartFile file) throws IOException {
        return ResponseEntity.ok(imageService.updateDeaCertificate(file, id));
    }

    @PatchMapping("/resale_certificate/{id}")
    ResponseEntity<MessageToAll> updateResaleCertificate(@PathVariable Long id, @ModelAttribute MultipartFile file) throws IOException {
        return ResponseEntity.ok(imageService.updateResaleCertificate(file, id));
    }

    @PatchMapping("/State_business_licence/{id}")
    ResponseEntity<MessageToAll> updateStateBusinessLicence(@PathVariable Long id, @ModelAttribute MultipartFile file) throws IOException {
        return ResponseEntity.ok(imageService.updateStateBusinessLicence(file, id));
    }


}
