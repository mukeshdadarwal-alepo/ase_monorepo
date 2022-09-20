/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.security;

// TODO: Auto-generated Javadoc
/**
 * This is the interface for EncoderAlgoIntf.
 */
public interface EncoderAlgoIntf
{

    /** The plain algo. */
    String PLAIN_ALGO = "0";
    /** The xor algo. */
    String XOR_ALGO = "6";
    /** The des algo. */
    String DES_ALGO = "7";
    /** The MD5_ algo. */
    String MD5_ALGO = "1";
    String CRYPT_ALGO = "9";


    /**
     * Encrypts the string.
     *
     * @param plainText the plain text
     * @return the string
     * @throws Exception the exception
     */
    String encrypt(String plainText) throws Exception;


    /**
     * Decrypts the string.
     *
     * @param encryptedText the encrypted text
     * @return the string
     * @throws Exception the exception
     */
    String decrypt(String encryptedText) throws Exception;


    /**
     * Matches the password.
     *
     * @param enteredPassword the entered password
     * @param encryptedPassword the encrypted password
     * @return true, if successful
     * @throws Exception the exception
     */
    boolean matches(String enteredPassword, String encryptedPassword) throws Exception;
}
