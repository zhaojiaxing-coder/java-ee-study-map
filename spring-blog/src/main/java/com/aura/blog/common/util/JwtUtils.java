package com.aura.blog.common.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Map;

/**
 * JWT工具类
 * 提供JWT令牌的生成和验证功能
 */
public class JwtUtils {
    /**
     * 令牌过期时间：7天
     */
    private static final long EXPIRATION_TIME = 7 * 24 * 60 * 60 * 1000; //7天

    /**
     * 密钥字符串
     */
    private static final String secretString = "kIx9zHQe56aRa3D4THlPuj+ruT1yIhTAdgxRz8VLrdA=";

    /**
     * 密钥对象
     */
    private static final Key key = Keys.hmacShaKeyFor(secretString.getBytes(StandardCharsets.UTF_8));

    /**
     * 生成JWT令牌
     *
     * @param map 要包含在令牌中的声明
     * @return 生成的JWT令牌字符串
     */
    public static String genJwt(Map<String, Object> map) {
        return Jwts.builder()
                .setClaims(map)
                .signWith(key, SignatureAlgorithm.HS256)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .compact();
    }

    /**
     * 校验 JWT令牌
     *
     * @param token 要校验的令牌
     * @return 校验结果，true表示有效，false表示无效
     */
    public static Boolean check(String token) {
        if (!StringUtils.hasLength(token)) {
            return false;
        }
        JwtParser build = Jwts.parserBuilder().setSigningKey(key).build();
        try {
            Claims body = build.parseClaimsJws(token).getBody();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
