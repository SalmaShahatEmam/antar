package com.anter.anter.service.fileService.strategy;

import com.anter.anter.service.fileService.strategy.FileServiceStrategy;
import com.anter.anter.util.OTPUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Component("LOCAL")
public class FileStorageService implements FileServiceStrategy {
private final String pathLocation = "uploads/licences";
    @Value("${file.storage.location:/uploads/epics}") // Configurable via application.properties
    private String pathLocationPdf;
@Override
public String storeFile(MultipartFile file) throws IOException {
   String fileName = OTPUtil.generateOTP()+"_"+file.getOriginalFilename();
   Path filePath = Paths.get(pathLocation).resolve(fileName);
   Files.createDirectories(filePath.getParent());
        try (InputStream input = file.getInputStream()) {
            Files.copy(input, filePath, StandardCopyOption.REPLACE_EXISTING);
        }
        return filePath.toString();
}
@Override
    public void deleteFile(String path) {
        try {
            Files.deleteIfExists(Paths.get(path));
        } catch (IOException e) {
            throw new RuntimeException("Error deleting file: " + path);
        }
    }

    @Override
    public String storePdf(InputStream inputStream, String fileName) throws IOException {
        String uniqueFileName = OTPUtil.generateOTP() + "_" + fileName;
        Path filePath = Paths.get(pathLocationPdf).resolve(uniqueFileName);
        Files.createDirectories(filePath.getParent());

        try (inputStream) {
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
        }
        return filePath.toString(); // Return full path for local storage
    }


}

