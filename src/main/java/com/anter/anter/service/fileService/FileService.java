package com.anter.anter.service.fileService;

import com.anter.anter.model.licences.PhotoFile;
import org.springframework.security.core.parameters.P;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

public interface FileService {
    public PhotoFile saveFile(MultipartFile file) throws IOException;
    public void deleteFile(Long id) throws IOException;
}
