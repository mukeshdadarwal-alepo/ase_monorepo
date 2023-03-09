/*
 * Alepo Copyright
 */
package com.alepo.product.ase.paymentgateway.util;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Hex;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class PaymentGatewayDESDecrypter implements PaymentGatewayEncoder
{

    // private static Log _log = LogFactoryUtil.getLog(DES_Algo.class);
    private static final String UNICODE_FORMAT = "UTF-8";
    private byte[] keyPart1 =
    {0x61, 0x6c, 0x65, 0x70, 0x6f, 0x31, 0x32, 0x33};
    private Cipher cipher;
    private SecretKey key;
    private static Log logger_ = LogFactoryUtil.getLog(PaymentGatewayDESDecrypter.class);


    public PaymentGatewayDESDecrypter(String encryptionKeyStr)
    {
        try
        {
            byte[] encryptionKey = getPasswordEncryptionKey(encryptionKeyStr);
            if (encryptionKey == null)
                throw new IllegalArgumentException("encryption key was null");
            key = new SecretKeySpec(encryptionKey, "DESede");
            cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        }
        catch (RuntimeException exception)
        {
            logger_.error(exception);
        }
        catch (Exception exception)
        {
            logger_.error(exception);
        }
    }


    public String encrypt(String plainText)
    {
        if (plainText == null || plainText.trim().length() == 0)
            return plainText;
        try
        {
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] utf8 = plainText.getBytes(UNICODE_FORMAT);
            byte[] ciphertext = cipher.doFinal(utf8); // Encryp
            return new String(Hex.encodeHex(ciphertext));
        }
        catch (RuntimeException e)
        {
            return plainText;
        }
        catch (Exception e)
        {
            return plainText;
        }
    }


    public String decrypt(String encryptedString)
    {
        if (encryptedString == null || encryptedString.trim().length() == 0)
            return "";
        try
        {
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] cleartext = Hex.decodeHex(encryptedString.toCharArray());
            byte[] plainText = cipher.doFinal(cleartext);
            return new String(plainText, Charset.defaultCharset());
        }
        catch (Exception e)
        {
            LogFactoryUtil.getLog(PaymentGatewayDESDecrypter.class).debug(e.getMessage());
            return encryptedString;
        }
    }


    private byte[] getPasswordEncryptionKey(String userDefinedKey)
    {
        try
        {
            // _log.info("DESede.getPasswordEncryptionKey()=>"+userDefinedKey.length());
            // _log.info("keyPart1 =>"+new String(keyPart1));
            byte[] key =
            {0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20,
                    0x20};
            byte[] keyPart2;
            if (userDefinedKey.length() > 16)
            {
                keyPart2 = userDefinedKey.substring(0, 16).getBytes(UNICODE_FORMAT);
            }
            else
            {
                keyPart2 = userDefinedKey.getBytes(UNICODE_FORMAT);
            }
            System.arraycopy(keyPart1, 0, key, 0, keyPart1.length);
            System.arraycopy(keyPart2, 0, key, keyPart1.length, keyPart2.length);
            // _log.info("Final des key "+new String(key));
            return key;
        }
        catch (UnsupportedEncodingException e)
        {
            // TODO Auto-generated catch block
            return null;
        }
    }
}
