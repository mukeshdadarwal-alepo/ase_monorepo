package com.alepo.se.administrator.security;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Hex;
import org.apache.commons.lang.StringUtils;

import com.liferay.portal.kernel.log.LogFactoryUtil;

/**
 * The AES_Algo class extends the EncoderAlgo class and provides AES-256-CBC encryption 
 * and decryption functionalities.
 *
 * It encapsulates the logic for the Advanced Encryption Standard (AES) algorithm with
 * CBC mode, allowing for secure encryption and decryption of strings. This class is 
 * typically used for protecting sensitive information like passwords or personal data.
 *
 * @AIGeneratedComment.
 *
 * @author aditi.sardeshpande
 */
public class AES_Algo extends EncoderAlgo
{
    private static final String UNICODE_FORMAT = "UTF-8";
    private static final byte[] ENCRYPTION_KEY = {
        (byte)0xf1, (byte)0xda, (byte)0xa8, (byte)0xe8,
        (byte)0x83, (byte)0xe0, (byte)0xf2, (byte)0xd7,
        (byte)0x4d, (byte)0x59, (byte)0x58, (byte)0x5d,
        (byte)0xfb, (byte)0x87, (byte)0xe7, (byte)0xb2,
        (byte)0xba, (byte)0x8a, (byte)0xaa, (byte)0xe9,
        (byte)0x0e, (byte)0xce, (byte)0x83, (byte)0x15,
        (byte)0xef, (byte)0x4c, (byte)0x73, (byte)0x4c,
        (byte)0x0b, (byte)0x25, (byte)0x74, (byte)0x3c
    };
    
    private static final byte[] ZERO_IV = new byte[16];
    private final Cipher cipher;
    private final SecretKey key;
    private final IvParameterSpec ivSpec;

    /**
     * Constructor for the AES_Algo class, initializes the encryption algorithm with a
     * specific object type. It sets up the necessary parameters for the AES encryption 
     * operations.
     *
     * @param objectType The type of object that determines the configuration of the AES
     *            algorithm.
     * @throws Exception If there is an error during the initialization of the encryption
     *             parameters.
     *
     * @AIGeneratedComment.
     */
    public AES_Algo(String objectType) throws Exception
    {
        key = new SecretKeySpec(ENCRYPTION_KEY, "AES");
        ivSpec = new IvParameterSpec(ZERO_IV);
        cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
    }

    /**
     * Encrypts a plaintext string and returns the encrypted result. This method applies
     * the AES encryption algorithm using the encryption key to transform the plaintext
     * into an encrypted format.
     *
     * @param plainText The original text that needs to be encrypted.
     * @return The encrypted string representation of the plaintext in hexadecimal format.
     *
     * @AIGeneratedComment.
     */
    public String encrypt(String plainText)
    {
        if (StringUtils.isBlank(plainText))
        {
            return "";
        }
        try
        {
            cipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);
            byte[] utf8 = plainText.getBytes(UNICODE_FORMAT);
            byte[] ciphertext = cipher.doFinal(utf8);
            return new String(Hex.encodeHex(ciphertext));
        }
        catch (UnsupportedEncodingException | InvalidKeyException | InvalidAlgorithmParameterException |
               IllegalBlockSizeException | BadPaddingException e)
        {
            LogFactoryUtil.getLog(AES_Algo.class).error(e.getMessage());
            return null;
        }
    }

    /**
     * Decrypts an encrypted string and returns the original plaintext. This method uses
     * the encryption key and the AES algorithm to convert the encrypted string back to
     * its original form.
     *
     * @param encryptedString The string that was previously encrypted and is to be
     *            decrypted.
     * @return The decrypted plaintext string.
     *
     * @AIGeneratedComment.
     */
    public String decrypt(String encryptedString)
    {
        if (StringUtils.isBlank(encryptedString))
        {
            return "";
        }
        try
        {
            cipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
            byte[] cleartext = Hex.decodeHex(encryptedString.toCharArray());
            byte[] plainText = cipher.doFinal(cleartext);
            return new String(plainText, Charset.defaultCharset());
        }
        catch (Exception e)
        {
            LogFactoryUtil.getLog(AES_Algo.class).error(e.getMessage());
            return null;
        }
    }
}