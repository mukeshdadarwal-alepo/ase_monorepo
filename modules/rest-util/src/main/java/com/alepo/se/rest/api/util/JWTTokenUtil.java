package com.alepo.se.rest.api.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JWTTokenUtil {
    
    private static final Log _log = LogFactoryUtil.getLog(JWTTokenUtil.class);
    
    private static final String CLAIM_SUBSCRIBER_ID = "subscriberId";
    private static final String CLAIM_COMPANY_ID = "companyId";
    private static final String CLAIM_EMAIL = "email";
    private static final String CLAIM_TOKEN_TYPE = "tokenType";
    
    private static final String TOKEN_TYPE_ACCESS = "access";
    private static final String TOKEN_TYPE_REFRESH = "refresh";
    
    private static final long ACCESS_TOKEN_VALIDITY_MILLIS = 60 * 60 * 1000; // 1 hour
    private static final long REFRESH_TOKEN_VALIDITY_MILLIS = 7 * 24 * 60 * 60 * 1000; // 7 days
    
    private static KeyPair keyPair;
    
    static {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048);
            keyPair = keyPairGenerator.generateKeyPair();
        } catch (NoSuchAlgorithmException e) {
            _log.error("Error initializing RSA key pair", e);
        }
    }
    
    public static String generateAccessToken(String subscriberId, String companyId, String email) {
        return generateToken(subscriberId, companyId, email, TOKEN_TYPE_ACCESS, ACCESS_TOKEN_VALIDITY_MILLIS);
    }
    
    public static String generateRefreshToken(String subscriberId, String companyId, String email) {
        return generateToken(subscriberId, companyId, email, TOKEN_TYPE_REFRESH, REFRESH_TOKEN_VALIDITY_MILLIS);
    }
    
    private static String generateToken(String subscriberId, String companyId, String email, String tokenType, long validityMillis) {
        Map<String, Object> claims = new HashMap<>();
        claims.put(CLAIM_SUBSCRIBER_ID, subscriberId);
        claims.put(CLAIM_COMPANY_ID, companyId);
        claims.put(CLAIM_EMAIL, email);
        claims.put(CLAIM_TOKEN_TYPE, tokenType);
        
        Date now = new Date();
        Date expiry = new Date(now.getTime() + validityMillis);
        
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subscriberId)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(getPrivateKey(), SignatureAlgorithm.RS256)
                .compact();
    }
    
    public static Claims validateToken(String token) throws ExpiredJwtException, MalformedJwtException, 
            UnsupportedJwtException, SignatureException {
        return Jwts.parserBuilder()
                .setSigningKey(getPublicKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    
    public static boolean isTokenExpired(String token) {
        try {
            Claims claims = validateToken(token);
            return claims.getExpiration().before(new Date());
        } catch (ExpiredJwtException e) {
            return true;
        } catch (Exception e) {
            _log.error("Error checking token expiry", e);
            return true;
        }
    }
    
    public static String getSubscriberIdFromToken(String token) {
        try {
            Claims claims = validateToken(token);
            return claims.get(CLAIM_SUBSCRIBER_ID, String.class);
        } catch (Exception e) {
            _log.error("Error extracting subscriber ID from token", e);
            return null;
        }
    }
    
    public static String getCompanyIdFromToken(String token) {
        try {
            Claims claims = validateToken(token);
            return claims.get(CLAIM_COMPANY_ID, String.class);
        } catch (Exception e) {
            _log.error("Error extracting company ID from token", e);
            return null;
        }
    }
    
    public static String getEmailFromToken(String token) {
        try {
            Claims claims = validateToken(token);
            return claims.get(CLAIM_EMAIL, String.class);
        } catch (Exception e) {
            _log.error("Error extracting email from token", e);
            return null;
        }
    }
    
    public static boolean isAccessToken(String token) {
        try {
            Claims claims = validateToken(token);
            return TOKEN_TYPE_ACCESS.equals(claims.get(CLAIM_TOKEN_TYPE, String.class));
        } catch (Exception e) {
            _log.error("Error checking token type", e);
            return false;
        }
    }
    
    public static boolean isRefreshToken(String token) {
        try {
            Claims claims = validateToken(token);
            return TOKEN_TYPE_REFRESH.equals(claims.get(CLAIM_TOKEN_TYPE, String.class));
        } catch (Exception e) {
            _log.error("Error checking token type", e);
            return false;
        }
    }
    
    private static PrivateKey getPrivateKey() {
        return keyPair.getPrivate();
    }
    
    private static PublicKey getPublicKey() {
        return keyPair.getPublic();
    }
}