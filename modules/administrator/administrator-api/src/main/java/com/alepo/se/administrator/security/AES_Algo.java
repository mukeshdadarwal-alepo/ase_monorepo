package com.alepo.se.administrator.security;

import java.util.Arrays;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Hex;
import org.apache.commons.lang.StringUtils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The AES_Algo class extends the EncoderAlgo class and provides AES-256-CBC encryption
 * and decryption functionalities.
 *
 * It encapsulates the logic for the Advanced Encryption Standard (AES) algorithm with CBC
 * mode, allowing for secure encryption and decryption of strings. This class is typically
 * used for protecting sensitive information like passwords or personal data.
 *
 * @AIGeneratedComment.
 *
 * @author aditi.sardeshpande
 */
public class AES_Algo extends EncoderAlgo
{

    private static final Log _log = LogFactoryUtil.getLog(AES_Algo.class);
    private static final String UNICODE_FORMAT = "UTF-8";
    private static final byte[] FIXED_KEY = {0x61, 0x6c, 0x65, 0x70, 0x6f, 0x32, 0x30, 0x32, 0x35, 0x41, 0x45, 0x53, 0x32, 0x43, 0x42, 0x43};
    private Cipher cipher;
    private SecretKey secretKey;
    private IvParameterSpec ivSpec;
    private byte[] key; // 32 bytes for AES-256
    private byte[] iv; // 16 bytes for IV
    private static final int KEY_SIZE = 32;
    private static final int IV_SIZE = 16;


    /**
     * Constructor for the AES_Algo class, initializes the encryption algorithm with with
     * XOR-based key generation. It sets up the necessary parameters for the AES
     * encryption operations.
     *
     * @param objectType The type of object that determines the configuration of the AES
     *            algorithm.
     * @throws Exception If there is an error during the initialization of the encryption
     *             parameters.
     *
     * @AIGeneratedComment.
     */
    public AES_Algo(String objectType)
    {
        try
        {
            String userKey = getUserDefinedKey(objectType);
            _log.debug("Initializing with user key: " + userKey);
            initializeKeyAndIV(userKey);
            if (this.key != null)
            {
                this.secretKey = new SecretKeySpec(this.key, "AES");
                this.ivSpec = new IvParameterSpec(this.iv);
                this.cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            }
            else
            {
                _log.error("Failed to generate AES encryption key");
            }
        }
        catch (Exception e)
        {
            _log.error("Failed to initialize AES encryption", e);
        }
    }


    public void setKey(byte[] key)
    {
        this.key = key;
    }


    public byte[] getKey()
    {
        return key;
    }


    /**
     * Initializes the encryption key and IV using XOR-based key generation
     *
     * @AIGeneratedComment.
     */
    private void initializeKeyAndIV(String userKey)
    {
        try
        {
            // Initialize key array (32 bytes) and IV array (16 bytes)
            this.key = new byte[KEY_SIZE];
            this.iv = new byte[IV_SIZE];
            generateKeyAndIV(userKey, this.key, this.iv);
        }
        catch (Exception e)
        {
            _log.error("Failed to initialize key and IV: " + e.getMessage(), e);
        }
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
        if (StringUtils.isBlank(plainText) || this.secretKey == null || this.cipher == null)
        {
            return "";
        }
        try
        {
            this.cipher.init(Cipher.ENCRYPT_MODE, this.secretKey, this.ivSpec);
            byte[] utf8 = plainText.getBytes(UNICODE_FORMAT);
            byte[] ciphertext = this.cipher.doFinal(utf8);
            return new String(Hex.encodeHex(ciphertext));
        }
        catch (Exception e)
        {
            _log.error("Encryption failed: " + e.getMessage(), e);
            return null;
        }
    }


    /**
     * Encrypts the provided plain text using AES/CBC/PKCS5Padding algorithm with a custom
     * key. This method generates a temporary key and initialization vector (IV) from the
     * custom key string, performs the encryption, and returns the result as a hexadecimal
     * string.
     * 
     * The method handles null or blank input by returning an empty string. If encryption
     * fails for any reason, the error is logged and null is returned.
     * 
     * After encryption, the method securely clears the temporary key from memory.
     * 
     * @param plainText The text to be encrypted. If null or blank, an empty string is
     *            returned.
     * @param customKeyString The string used to generate the encryption key and IV. If
     *            null, an empty string is returned.
     * @return The encrypted text as a hexadecimal string, an empty string if input is
     *         invalid, or null if encryption fails.
     * @AIGeneratedComment
     */
    public String encrypt(String plainText, String customKeyString)
    {
        if (StringUtils.isBlank(plainText) || customKeyString == null)
        {
            return "";
        }
        try
        {
            // Create temporary key and IV
            byte[] tempKey = new byte[KEY_SIZE];
            byte[] tempIV = new byte[IV_SIZE];
            // Use the existing key generation logic with our custom key
            generateKeyAndIV(customKeyString, tempKey, tempIV);
            // Create temporary encryption components
            SecretKey tempSecretKey = new SecretKeySpec(tempKey, "AES");
            IvParameterSpec tempIvSpec = new IvParameterSpec(tempIV);
            Cipher tempCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            // Initialize cipher and encrypt
            tempCipher.init(Cipher.ENCRYPT_MODE, tempSecretKey, tempIvSpec);
            byte[] utf8 = plainText.getBytes(UNICODE_FORMAT);
            byte[] ciphertext = tempCipher.doFinal(utf8);
            // Clean up sensitive data
            Arrays.fill(tempKey, (byte) 0);
            return new String(Hex.encodeHex(ciphertext));
        }
        catch (Exception e)
        {
            _log.error("Encryption with custom key failed: " + e.getMessage(), e);
            return null;
        }
    }


    /**
     * Generates a secure encryption key and initialization vector (IV) based on a
     * user-provided key string. The method creates a composite key by combining a fixed
     * internal key with the user key, and initializes the IV buffer with zeros.
     * 
     * The key generation process works as follows: 1. First half of the key buffer is
     * filled with the fixed key 2. Second half is derived by XORing a processed version
     * of the user key with the fixed key 3. The IV buffer is initialized to all zeros
     * 
     * The method implements proper secure practices by clearing sensitive data from
     * temporary buffers after use.
     *
     * @param userKey The user-provided key string used to customize the encryption key
     * @param keyBuffer The pre-allocated buffer where the generated key will be stored
     * @param ivBuffer The pre-allocated buffer where the initialization vector will be
     *            stored
     * @AIGeneratedComment
     */
    private void generateKeyAndIV(String userKey, byte[] keyBuffer, byte[] ivBuffer)
    {
        try
        {
            // Convert user key directly to bytes using UTF-8
            byte[] keyBytes = userKey.getBytes(UNICODE_FORMAT);
            // Copy fixed part to first half of the key
            System.arraycopy(FIXED_KEY, 0, keyBuffer, 0, IV_SIZE);
            // Process user key for second half
            byte[] tempKey = new byte[IV_SIZE];
            if (keyBytes.length > 0)
            {
                // If key is shorter than 16 bytes, repeat it
                for (int i = 0; i < IV_SIZE; i++)
                {
                    tempKey[i] = keyBytes[i % keyBytes.length];
                }
            }
            else
            {
                // If no key provided, fill with spaces
                Arrays.fill(tempKey, (byte) 0x20);
            }
            // XOR with fixed key for second half of final key
            for (int i = 0; i < IV_SIZE; i++)
            {
                keyBuffer[IV_SIZE + i] = (byte) (tempKey[i] ^ FIXED_KEY[i]);
            }
            // Initialize IV to zeros
            Arrays.fill(ivBuffer, (byte) 0);
            // Secure cleanup of temporary buffers
            Arrays.fill(keyBytes, (byte) 0);
            Arrays.fill(tempKey, (byte) 0);
        }
        catch (Exception e)
        {
            _log.error("Failed to generate key and IV: " + e.getMessage(), e);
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
        if (StringUtils.isBlank(encryptedString) || this.secretKey == null || this.cipher == null)
        {
            return "";
        }
        try
        {
            this.cipher.init(Cipher.DECRYPT_MODE, this.secretKey, this.ivSpec);
            byte[] cleartext = Hex.decodeHex(encryptedString.toCharArray());
            byte[] plainText = this.cipher.doFinal(cleartext);
            return new String(plainText, UNICODE_FORMAT);
        }
        catch (Exception e)
        {
            _log.error("Decryption failed: " + e.getMessage(), e);
            return null;
        }
    }
}