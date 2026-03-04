package com.anter.anter;

import com.anter.anter.setting.TokenManagement;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;
@SpringBootApplication(exclude = {
		org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration.class
})
//@SpringBootApplication
@EnableConfigurationProperties(TokenManagement.class)
@EnableJpaAuditing
@EnableCaching
@EnableScheduling
public class AntarApplication {
	public static void main(String[] args) {
		SpringApplication.run(AntarApplication.class, args);
	}
}
