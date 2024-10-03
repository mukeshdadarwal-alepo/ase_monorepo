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


/**
 * The DES_Algo class extends the EncoderAlgo class and provides DES encryption and
 * decryption functionalities.
 *
 * It encapsulates the logic for the Data Encryption Standard (DES) algorithm, allowing
 * for secure encryption and decryption of strings. This class is typically used for
 * protecting sensitive information like passwords or personal data.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DES_Algo extends EncoderAlgo
{

    // private static Log _log = LogFactoryUtil.getLog(DES_Algo.class);
    private static final String UNICODE_FORMAT = "UTF-8";
    private final byte[] keyPart1 = {0x61, 0x6c, 0x65, 0x70, 0x6f, 0x31, 0x32, 0x33};
    private final Cipher cipher;
    private final SecretKey key;


    /**
     * Constructor for the DES_Algo class, initializes the encryption algorithm with a
     * specific object type. It sets up the necessary parameters based on the object type
     * for the DES encryption operations.
     *
     * @param objectType The type of object that determines the configuration of the DES
     *            algorithm.
     * @throws Exception If there is an error during the initialization of the encryption
     *             parameters.
     *
     * @AIGeneratedComment.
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


    /**
     * Encrypts a plaintext string and returns the encrypted result. This method applies
     * the DES encryption algorithm using the encryption key to transform the plaintext
     * into an encrypted format.
     *
     * @param plainText The original text that needs to be encrypted.
     * @return The encrypted string representation of the plaintext.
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


    /**
     * Decrypts an encrypted string and returns the original plaintext. This method uses
     * the encryption key and the DES algorithm to convert the encrypted string back to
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
     * Generates a byte array to be used as an encryption key based on the user-defined
     * key. This method is used internally to convert the user-defined key into a format
     * suitable for the encryption algorithm.
     *
     * @param userDefinedKey The key provided by the user that will be transformed into an
     *            encryption key.
     * @return A byte array representing the encryption key derived from the user-defined
     *         key.
     *
     * @AIGeneratedComment.
     */
    private byte[] getPasswordEncryptionKey(String userDefinedKey)
    {
        try
        {
            byte[] key = {0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20,
                    0x20, 0x20, 0x20, 0x20};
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
            return null;
        }
    }
}
