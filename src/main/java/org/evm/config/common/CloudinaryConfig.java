package org.evm.config.common;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class CloudinaryConfig {
//
//    @Bean
//    public Cloudinary cloudinary() {
//        Map<String, Object> config = new HashMap<>();
//        config.put("cloud_name", "dqlhjgisk");
//        config.put("api_key", "853535456835647");
//        config.put("api_secret", "Dk8pNs6X9XXjqb3BbIOVd-y0U2Q");
//
//        return new Cloudinary(config);
//    }
@Value("${cloudinary.cloud-name}")
private String cloudName;

    @Value("${cloudinary.api-key}")
    private String apiKey;

    @Value("${cloudinary.api-secret}")
    private String apiSecret;

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "dqlhjgisk", cloudName,
                "853535456835647", apiKey,
                "Dk8pNs6X9XXjqb3BbIOVd-y0U2Q", apiSecret,
                "secure", true
        ));
    }
}

