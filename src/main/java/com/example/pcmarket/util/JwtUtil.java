package com.example.pcmarket.util;

import com.example.pcmarket.enums.ProfileRole;
import com.example.pcmarket.payload.JwtDTO;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtUtil {
    private static final int tokenLiveTime = 1000 * 3600 * 24; // 1-day
    @Value("${jwt.secretKey}")
    private static String secretKey;

    /**
     * Auth token yaratish (login qilganda)
     */
    public static String encode(String username, ProfileRole role) {
        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("role", role.name());

        return Jwts
                .builder()
                .setClaims(extraClaims)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + tokenLiveTime))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Token decode qilish (JWT dan username va rolni olish)
     */
    public static JwtDTO decode(String token) {
        Claims claims = Jwts
                .parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        String username = claims.getSubject();
        String roleStr = (String) claims.get("role");
        ProfileRole role = ProfileRole.valueOf(roleStr);

        JwtDTO jwtDTO = new JwtDTO();
        jwtDTO.setUsername(username);
        jwtDTO.setRole(role);
        return jwtDTO;
    }

    /**
     * Ro'yxatdan o'tish tokeni
     */
    public static String encodeForRegistration(String username, Integer code) {
        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("code", code);

        return Jwts
                .builder()
                .setClaims(extraClaims)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + tokenLiveTime))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Ro'yxatdan o'tish tokenini ochish
     */
    public static JwtDTO decodeRegistrationToken(String token) {
        Claims claims = Jwts
                .parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        String username = claims.getSubject();
        Integer code = (Integer) claims.get("code");

        JwtDTO jwtDTO = new JwtDTO();
        jwtDTO.setUsername(username);
        jwtDTO.setCode(code.toString());
        return jwtDTO;
    }

    /**
     * Kalitni olish (256 bitli kalit)
     */
    private static SecretKey getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
