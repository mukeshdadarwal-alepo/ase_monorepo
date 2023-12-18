/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.security;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Hex;
import org.apache.commons.lang.StringUtils;

import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class DES_Algo is used for the purpose of encryption.
 */
public class DES_Algo extends EncoderAlgo
{

    /** The Constant UNICODE_FORMAT. */
    // private static Log _log = LogFactoryUtil.getLog(DES_Algo.class);
    private static final String UNICODE_FORMAT = "UTF-8";
    /** The key part1. */
    private final byte[] keyPart1 =
    {0x61, 0x6c, 0x65, 0x70, 0x6f, 0x31, 0x32, 0x33};
    /** The cipher. */
    private final Cipher cipher;
    /** The key. */
    private final SecretKey key;


    /**
     * Instantiates a new DES algo.
     *
     * @param objectType the object type
     * @throws Exception the exception
     */
    public DES_Algo(String objectType) throws Exception
    {
        byte[] encryptionKey = getPasswordEncryptionKey(getUserDefinedKey(objectType));
        if (encryptionKey == null)
        {
            throw new IllegalArgumentException("encryption key was null");
        }
        key = new SecretKeySpec(encryptionKey, "DESede");
        cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
    }


    /*
     * Encrypts the string.
     * 
     * @see com.alepo.security.EncoderAlgoIntf#encrypt(java.lang.String)
     */
    public String encrypt(String plainText)
    {
        if (StringUtils.isBlank(plainText))
        {
            return "";
        }
        try
        {
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] utf8 = plainText.getBytes(UNICODE_FORMAT);
            byte[] ciphertext = cipher.doFinal(utf8); // Encryp
            return new String(Hex.encodeHex(ciphertext));
        }
        catch (UnsupportedEncodingException e)
        {
            return null;
        }
        catch (InvalidKeyException e)
        {
            return null;
        }
        catch (IllegalBlockSizeException e)
        {
            return null;
        }
        catch (BadPaddingException e)
        {
            return null;
        }
    }


    /*
     * Decrypts the string.
     * 
     * @see com.alepo.security.EncoderAlgoIntf#decrypt(java.lang.String)
     */
    public String decrypt(String encryptedString)
    {
        if (StringUtils.isBlank(encryptedString))
        {
            return "";
        }
        try
        {
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] cleartext = Hex.decodeHex(encryptedString.toCharArray());
            byte[] plainText = cipher.doFinal(cleartext);
            return new String(plainText, Charset.defaultCharset());
        }
        catch (Exception e)
        {
            LogFactoryUtil.getLog(DES_Algo.class).error(e.getMessage());
            return null;
        }
    }


    /**
     * Returns the password encryption key.
     * 
     * @param userDefinedKey the user defined key
     * @return the password encryption key
     */
    private byte[] getPasswordEncryptionKey(String userDefinedKey)
    {
        try
        {
            byte[] key =
            {0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20,
                    0x20};
            byte[] keyPart2 = null;
            if (userDefinedKey.length() > 16)
            {
                keyPart2 = userDefinedKey.substring(0, 16).getBytes(UNICODE_FORMAT);
            }
            else
            {
                keyPart2 = userDefinedKey.getBytes(UNICODE_FORMAT);
            }
            System.arraycopy(keyPart1, 0, key, 0, keyPart1.length);
            if (keyPart2 != null)
            {
                System.arraycopy(keyPart2, 0, key, keyPart1.length, keyPart2.length);
            }
            return key;
        }
        catch (UnsupportedEncodingException e)
        {
            // TODO Auto-generated catch block
            return null;
        }
    }
}
