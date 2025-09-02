package com.example.job_platform.Security;  
import org.springframework.context.annotation.Configuration;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;



@Configuration
public class CloudinaryConfig {


  @value("${cloudinary.cloud-name}")
    private String cloudName;

    @value("${cloudinary.api_key}")
    private String apiKey;
    @value("${cloudinary.api_secret}")
    private String apiSecret;

   @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", cloudName,
                "api_key", apiKey,
                "api_secret", apiSecret));
    }

    
}
