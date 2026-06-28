package org.javi.app.security;

import org.springframework.beans.factory.annotation.Value;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class TokenJwtConfig {
    @Value("${jwt.secret}")
    private static String SECRET_STRING;
    public static final SecretKey SECRET_KEY = new SecretKeySpec(SECRET_STRING.getBytes(), "HmacSHA256");
    public static final String PREFIX_TOKEN = "Bearer ";
    public static final String HEARDER_AUTHORIZATION = "Authorization";
    public static final String CONTENT_TYPE = "application/json";
}
