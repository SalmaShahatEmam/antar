package com.anter.anter.service.fileService.strategy;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

public interface FileServiceStrategy {
    String storeFile(MultipartFile file) throws IOException;
    void deleteFile(String fileId) throws IOException;
    String storePdf(InputStream inputStream,String fileName) throws IOException;
}
