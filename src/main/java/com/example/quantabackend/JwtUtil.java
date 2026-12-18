package com.example.quantabackend;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

public class JwtUtil {
    // 密钥必须至少32位，而且要纯字母+数字，不要带下划线等特殊符号
    private static final String SECRET = "QuantaSecretKey2026ForJwtTokenGeneration";
    // 过期时间：7天
    private static final long EXPIRATION = 7 * 24 * 60 * 60 * 1000L;

    // 把字符串直接变成UTF-8字节，再构建密钥，绝不当Base64解码
    private static SecretKey getSignKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    }

    // 生成 Token
    public static String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(getSignKey())
                .compact();
    }

    // 解析 Token 里的用户名
    public static String getUsernameFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }
}