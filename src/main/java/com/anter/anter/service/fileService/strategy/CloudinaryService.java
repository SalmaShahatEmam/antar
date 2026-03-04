package com.anter.anter.service.fileService.strategy;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.anter.anter.service.fileService.strategy.FileServiceStrategy;
import com.anter.anter.util.OTPUtil;
import com.cloudinary.Cloudinary;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component("CLOUDINARY")
public class CloudinaryService implements FileServiceStrategy {

    @Autowired
    private Cloudinary cloudinary;

    private AmazonS3 amazonS3;
    @Value("")
    private  String bucketName;
    @Override
    public String storeFile(MultipartFile multipartFile) throws IOException {
        // تحويل InputStream إلى byte[] مع ByteArrayOutputStream محدود الحجم
        try (InputStream is = multipartFile.getInputStream();
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[8192];
            int read;
            while ((read = is.read(buffer)) != -1) {
                baos.write(buffer, 0, read);
            }

            Map uploadResult = cloudinary.uploader().upload(
                    baos.toByteArray(), // هديها byte[]
                    ObjectUtils.asMap(
                            "folder", "licences",
                            "quality", "auto:best",
                            "format", "webp",
                            "transformation", new com.cloudinary.Transformation()
                                    .width(800).height(800).crop("limit")
                    )
            );

            return (String) uploadResult.get("secure_url");
        }
    }

    @Override
    public void deleteFile(String publicId) throws IOException {
        cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
    }

    @Override
    public String storePdf(InputStream inputStream, String fileName) {
        String uniqueFileName = OTPUtil.generateOTP() + "_" + fileName;
        amazonS3.putObject(bucketName, uniqueFileName, inputStream, new ObjectMetadata());
        return "s3://" + bucketName + "/" + uniqueFileName;
    }
}
