package com.alepo.se.administrator.security;

/**
 * The EncoderAlgoIntf interface defines the contract for encoding algorithms.
 *
 * Implementations of this interface are expected to provide concrete algorithms for
 * encoding data. The interface is designed to be flexible enough to accommodate various
 * types of encoding schemes, such as Base64, URL encoding, or custom proprietary
 * encodings.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public interface EncoderAlgoIntf
{

    String PLAIN_ALGO = "0";
    String XOR_ALGO = "6";
    String DES_ALGO = "7";
    String MD5_ALGO = "1";
    String CRYPT_ALGO = "9";
    String AES_256_CBC_ALGO = "10";


    String encrypt(String plainText) throws Exception;


    String decrypt(String encryptedText) throws Exception;


    boolean matches(String enteredPassword, String encryptedPassword) throws Exception;


    default String encryptOrDecrypt_stc(String encryptedOrDecryptedText) throws Exception
    {
        byte[] data = encryptedOrDecryptedText.getBytes("UTF-8");
        byte[] key = new byte[]{(byte) Integer.parseInt("24")};
        byte[] digest = new byte[data.length];
        for (int i = 0; i < data.length; i++)
            digest[i] = Integer.valueOf(key[i % key.length] ^ data[i]).byteValue();
        return new String(digest);
    }
}
