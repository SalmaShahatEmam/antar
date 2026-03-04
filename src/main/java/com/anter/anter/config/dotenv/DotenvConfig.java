package com.anter.anter.config.dotenv;

import com.cloudinary.Cloudinary;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DotenvConfig {
    private final Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

    @Bean
    public String getStorageStrategy() {
        return dotenv.get("STORAGE_STRATEGY","CLOUDINARY");
    }
    @Bean
    public Cloudinary cloudinary(){
        return new Cloudinary(dotenv.get("CLOUDINARY_URL"));
    }
}
