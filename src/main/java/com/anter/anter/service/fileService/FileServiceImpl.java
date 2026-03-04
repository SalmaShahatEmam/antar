package com.anter.anter.service.fileService;

import com.anter.anter.model.licences.PhotoFile;
import com.anter.anter.jpaRepo.PhotoFileRepo;
import com.anter.anter.service.fileService.strategy.FileServiceFactory;
import com.anter.anter.service.fileService.strategy.FileServiceStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class FileServiceImpl implements FileService {
@Autowired
private PhotoFileRepo photoFileRepo;
@Autowired
private FileServiceFactory fileServiceFactory;
    @Override
    public PhotoFile saveFile(MultipartFile file) throws IOException {
     FileServiceStrategy fileServiceStrategy= fileServiceFactory.getFileServiceStrategy();
        String path = fileServiceStrategy.storeFile(file);
        PhotoFile photoFile = new PhotoFile();
        photoFile.setFileName(file.getOriginalFilename());
        photoFile.setFileType(file.getContentType());
        photoFile.setFileSize(file.getSize());
        photoFile.setPhotoPath(path);
        photoFileRepo.save(photoFile);
       return photoFile;
    }
    public void deleteFile(Long id) throws IOException {
        FileServiceStrategy fileServiceStrategy=   fileServiceFactory.getFileServiceStrategy();
        PhotoFile old = photoFileRepo.findById(id).orElseThrow(() -> new RuntimeException("Photo not found"));
        fileServiceStrategy.deleteFile(old.getPhotoPath());
        photoFileRepo.delete(old);
    }


}
