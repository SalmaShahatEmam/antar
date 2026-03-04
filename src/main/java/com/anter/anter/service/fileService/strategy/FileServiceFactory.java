package com.anter.anter.service.fileService.strategy;

import com.anter.anter.service.fileService.strategy.CloudinaryService;
import com.anter.anter.service.fileService.strategy.FileServiceStrategy;
import com.anter.anter.service.fileService.strategy.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class FileServiceFactory {
  private CloudinaryService cloudinaryService;
  private FileStorageService fileStorageService;
  @Value("${file.storage.strategy}")
  private String strategy;
  @Autowired
    public FileServiceFactory (@Qualifier("CLOUDINARY") CloudinaryService cloudinaryService,
                               @Qualifier("LOCAL") FileStorageService fileStorageService,
                           String strategy){
      this.cloudinaryService = cloudinaryService;
      this.strategy=strategy;
      this.fileStorageService=fileStorageService;
  }

  public FileServiceStrategy getFileServiceStrategy(){
     FileServiceStrategy file ="CLOUDINARY".equalsIgnoreCase(strategy)?cloudinaryService:fileStorageService;
    if (strategy == null) {
      throw new IllegalStateException("Storage strategy not found: " + strategy);
    }
     return file;
  }
}
