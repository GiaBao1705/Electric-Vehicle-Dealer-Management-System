package org.evm.config.provider;

import lombok.Getter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import vn.payos.PayOS;

@Getter
@Configuration
@ConfigurationProperties(prefix = "payment")
public class PayOsConfig {
    private String clientId;
    private String apiKey;
    private String checksumKey;

    @Bean
    PayOS payOS() {
        return new PayOS(clientId, apiKey, checksumKey);
    }
}