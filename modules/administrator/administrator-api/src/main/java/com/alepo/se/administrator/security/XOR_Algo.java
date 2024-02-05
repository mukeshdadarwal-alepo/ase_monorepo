/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.security;

import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.UnsupportedEncodingException;

import org.apache.commons.codec.binary.Hex;


// TODO: Auto-generated Javadoc
/**
 * The class XOR_Algo is used to encrypt and decrypt the password.
 */
public class XOR_Algo extends EncoderAlgo
{

    /** The Constant UNICODE_FORMAT. */
    private static final String UNICODE_FORMAT = "UTF8";
    /** The key. */
    private byte[] key = new byte[]{};


    /**
     * Instantiates a new XOR algo.
     * 
     * @param objectType the object type
     */
    public XOR_Algo(String objectType)
    {
        try
        {
            this.key = getPasswordEncryptionKey(getUserDefinedKey(objectType));
        }
        catch (Exception e)
        {
            LogFactoryUtil.getLog(XOR_Algo.class).error(e);
        }
    }


    /*
     * Decrypts the string.
     * 
     * @see com.alepo.security.EncoderAlgoIntf#decrypt(java.lang.String)
     */
    public String decrypt(String encryptedText) throws Exception
    {
        byte[] data = Hex.decodeHex(encryptedText.toCharArray());
        byte[] digest = data;
        try
        {
            digest = new byte[data.length];
            for (int i = 0; i < data.length; i++)
                digest[i] = Integer.valueOf(key[i % key.length] ^ data[i]).byteValue();
            // wipe the arrays for security.
            // Arrays.fill(key, (byte) 0x00);
            // Arrays.fill(data, (byte) 0x00);
            // to get the decrypted value use new String(digest);
        }
        catch (Throwable t)
        {
            digest = data;
        }
        String returnPassword = new String(digest, UNICODE_FORMAT);
        return returnPassword;
    }


    /*
     * Encrypts the string.
     * 
     * @see com.alepo.security.EncoderAlgoIntf#encrypt(java.lang.String)
     */
    public String encrypt(String plainText) throws Exception
    {
        byte[] data = plainText.getBytes(UNICODE_FORMAT);
        byte[] digest = data;
        try
        {
            digest = new byte[data.length];
            for (int i = 0; i < data.length; i++)
                digest[i] = Integer.valueOf(key[i % key.length] ^ data[i]).byteValue();
            // wipe the arrays for security.
            // Arrays.fill(key, (byte) 0x00);
            // Arrays.fill(data, (byte) 0x00);
            // to get the decrypted value use new String(digest);
        }
        catch (Throwable t)
        {
            digest = data;
        }
        String returnPassword = new String(Hex.encodeHex(digest));
        return returnPassword;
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
            return userDefinedKey.getBytes(UNICODE_FORMAT);
        }
        catch (UnsupportedEncodingException e)
        {
            // TODO Auto-generated catch block
            return null;
        }
    }
}
