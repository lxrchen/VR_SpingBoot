package com.chen.controller.utils;

import cn.hutool.core.date.DateUtil;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.chen.domain.VR_DL;
import org.mybatis.logging.Logger;
import org.mybatis.logging.LoggerFactory;

import java.util.Date;

public class TokenUtil {


    private static final Logger logger = LoggerFactory.getLogger(TokenUtil.class);

    // 定义加密密钥，用于签名和验证JWT Token
    private final static String ENCRYPT_KEY = "abc123";

    // 定义发行者（Issuer），标识JWT Token的签发人
    private final static String ISSUR = "VR_YH";

    // 定义Token过期时间，单位为分钟
    private final static int EXPIRE_TIME = 1440; // 24小时

    /**
     * 生成 Token
     * @param user 包含用户信息的对象
     * @return 返回生成的 Token 字符串
     */
    public static String createToken(VR_DL user) {
        try {
            return JWT.create()
                    .withSubject(user.getDl_name()) // 设置 Token 的主题（Subject），这里使用用户名
                    .withIssuer(ISSUR) // 设置 Token 的发行者（Issuer）
                    .withExpiresAt(DateUtil.offsetMinute(new Date(), EXPIRE_TIME)) // 设置 Token 的过期时间，当前时间加上 EXPIRE_TIME 分钟
                    .withClaim("name", user.getDl_name()) // 添加 userId 声明
                    .withClaim("accountNumber", user.getDl_accountNumber()) // 添加 accountNumber 声明
                    .sign(Algorithm.HMAC256(ENCRYPT_KEY)); // 使用 HMAC256 算法和加密密钥对 Token 进行签名
        } catch (Exception e) {
            R.error(400, e.getMessage());
            throw new RuntimeException("Failed to create token", e);
        }
    }



    /**
     * Token 校验
     * @param token 要校验的 Token 字符串
     * @return 如果 Token 合法且未过期则返回 true，否则返回 false
     */
    public static boolean verifyToken(String token) {
        try {
            // 创建 JWT 验证器，使用 HMAC256 算法和加密密钥，并设置发行者
            JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256(ENCRYPT_KEY))
                    .withIssuer(ISSUR)
                    .build();

            // 验证 Token 是否合法且未过期
            jwtVerifier.verify(token);
            return true;
        } catch (Exception e) {
            R.error(400, e.getMessage());
            return false;
        }
    }
}
