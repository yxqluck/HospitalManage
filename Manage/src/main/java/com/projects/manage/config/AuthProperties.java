package com.projects.manage.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "auth.jwt")
public class AuthProperties {

    /**
     * JWT 签名密钥，至少 32 个字符。
     */
    private String secret;

    /**
     * 有效期，单位小时。
     */
    private long expireHours = 24;
}
