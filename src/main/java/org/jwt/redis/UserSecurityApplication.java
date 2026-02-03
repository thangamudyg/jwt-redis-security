package org.jwt.redis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;


@SpringBootApplication
@EnableCaching
@EnableWebSecurity
@EntityScan
public class UserSecurityApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserSecurityApplication.class, args);
    }
}
