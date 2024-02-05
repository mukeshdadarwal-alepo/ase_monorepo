/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.security;

// TODO: Auto-generated Javadoc
/**
 * The class PlainAlgo is used to instantiate, encrypt and decrypt the plain algo object.
 */
public class PlainAlgo extends EncoderAlgo
{

    /**
     * Instantiates a new plain algo.
     *
     * @param objectType the object type
     */
    public PlainAlgo(String objectType)
    {
    }


    /*
     * Decrypts the string.
     * 
     * @see com.alepo.security.EncoderAlgoIntf#decrypt(java.lang.String)
     */
    public String decrypt(String encryptedText) throws Exception
    {
        if (encryptedText == null || encryptedText.trim().length() == 0)
            return "";
        return encryptedText;
    }


    /*
     * Encrypts the string.
     * 
     * @see com.alepo.security.EncoderAlgoIntf#encrypt(java.lang.String)
     */
    public String encrypt(String plainText) throws Exception
    {
        if (plainText == null || plainText.trim().length() == 0)
            return "";
        return plainText;
    }
}
