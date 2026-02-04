package com.x6.x6_notification.config;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "app.rabbitmq")
public class RabbitConfigProperties {
    private String queue;
    private String exchange;
}
