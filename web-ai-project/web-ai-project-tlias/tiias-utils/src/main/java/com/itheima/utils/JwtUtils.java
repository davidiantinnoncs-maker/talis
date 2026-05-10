package com.itheima.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtils {
    // 签名密钥
    private static String signKey = "itheima";
    // 过期时间 12小时
    private static Long expire = 43200000L;

    /**
     * 生成JWT令牌
     * @param claims JWT第二部分负载 payload 中存储的内容
     * @return JWT令牌
     */
    public static String generateJwt(Map<String, Object> claims){
        String jwt = Jwts.builder()
                // 自定义信息（载荷）
                .addClaims(claims)
                // 签名算法和密钥
                .signWith(SignatureAlgorithm.HS256, signKey)
                // 过期时间
                .setExpiration(new Date(System.currentTimeMillis() + expire))
                .compact();
        return jwt;
    }

    /**
     * 解析JWT令牌
     * @param jwt JWT令牌
     * @return JWT第二部分负载 payload 中存储的内容
     */
    public static Claims parseJWT(String jwt){
        Claims claims = Jwts.parser()
                // 指定签名密钥
                .setSigningKey(signKey)
                // 指定令牌Token
                .parseClaimsJws(jwt)
                .getBody();
        return claims;
    }
}
