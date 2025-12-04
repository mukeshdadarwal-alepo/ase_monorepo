/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.util;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.apache.commons.codec.binary.Hex;
import org.apache.commons.lang.StringUtils;


public class EncryptUtil
{

    public static String encryptValue(String hashMethod, String hashValue)
    {
        if (StringUtils.isEmpty(hashValue) || StringUtils.isEmpty(hashMethod))
            return hashValue;
        if (hashMethod.equalsIgnoreCase("MD5"))
        {
            return encrypt("MD5", hashValue);
        }
        else if (hashMethod.equalsIgnoreCase("SHA-1"))
        {
            return encrypt("SHA-1", hashValue);
        }
        else if (hashMethod.equalsIgnoreCase("SHA-256"))
        {
            return encrypt("SHA-256", hashValue);
        }
        else if (hashMethod.equalsIgnoreCase("SHA-384"))
        {
            return encrypt("SHA-384", hashValue);
        }
        else if (hashMethod.equalsIgnoreCase("SHA-512"))
        {
            return encrypt("SHA-512", hashValue);
        }
        return hashValue;
    }


    public static String encrypt(String algorithm, String encryptValue)
    {
        try
        {
            MessageDigest md = MessageDigest.getInstance(algorithm);
            byte[] digesta = md.digest(encryptValue.getBytes(Charset.defaultCharset()));
            return new String(Hex.encodeHex(digesta));
        }
        catch (NoSuchAlgorithmException e)
        {
        }
        return encryptValue;
    }
}