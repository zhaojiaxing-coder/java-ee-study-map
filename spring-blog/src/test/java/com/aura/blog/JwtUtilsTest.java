package com.aura.blog;

import com.aura.blog.common.util.JwtUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtUtilsTest {

//    long EXPIRATION_TIME = 7 * 24 * 60 * 60 * 1000; //7天
    long EXPIRATION_TIME = 5 * 1000; //5s
    String secretString = "kIx9zHQe56aRa3D4THlPuj+ruT1yIhTAdgxRz8VLrdA=";
    Key key = Keys.hmacShaKeyFor(secretString.getBytes(StandardCharsets.UTF_8));

    @Test
    void genJwt(){

        Map<String, Object> map = new HashMap<>();
        map.put("id", 13);
        map.put("name", "zhangsan");

        String compact = Jwts.builder()
                .setClaims(map)
                .signWith(key, SignatureAlgorithm.HS256)
                .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
                .compact();
        System.out.println(compact);
    }

    @Test
    void genKey(){
        SecretKey secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        String encode = Encoders.BASE64.encode(secretKey.getEncoded());
        System.out.println(encode);
    }

    @Test
    void check(){
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoiemhhbmdzYW4iLCJpZCI6MTMsImV4cCI6MTc1MzU4NTM4M30.-38maRy5y1sX8h-7Lyii8VHsFLXe5S-Y0NrXqQkPds";

        JwtParser build = Jwts.parserBuilder().setSigningKey(key).build();
        Claims body = build.parseClaimsJws(token).getBody();
        System.out.println(body);
    }

    @Test
    void test(){
        boolean result = JwtUtils.check("eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoiemhhbmdzYW4iLCJpZCI6MSwiZXhwIjoxNzU0MTk0NTc0fQ.z-fUWHwQX_huJgrRze_z2NMdLjdUHcRSWweXso7LrWM");
        System.out.println(result);
    }
}
