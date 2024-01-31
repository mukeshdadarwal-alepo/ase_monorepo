/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.security;

import com.liferay.portal.kernel.util.Base64;

import java.security.MessageDigest;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class SHA_Algo is used for the purpose of encrypting and decrypting the password.
 */
public class SHA_Algo extends EncoderAlgo
{

    /** The Constant UNICODE_FORMAT. */
    private static final String UNICODE_FORMAT = "UTF-8";


    /*
     * Decrypts the string.
     * 
     * @see com.alepo.security.EncoderAlgoIntf#decrypt(java.lang.String)
     */
    public String decrypt(String encryptedText) throws Exception
    {
        try
        {
            return new String(Base64.decode(encrypt("password", "nonce", "2012/12/01")), UNICODE_FORMAT);
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
        return "";
    }


    /**
     * Encrypts the string.
     * 
     * @param password the password
     * @param nonce the nonce
     * @param created the created
     * @return the string
     * @throws Exception the exception
     */
    public String encrypt(String password, String nonce, String created) throws Exception
    {
        try
        {
            byte[] b1 = new byte[]{};
            if (StringUtils.isEmpty(nonce))
            {
                b1 = Base64.decode(nonce);
            }
            byte[] b2 = new byte[]{};
            if (StringUtils.isEmpty(nonce))
            {
                b2 = created.getBytes(UNICODE_FORMAT);
            }
            byte[] b3 = password.getBytes(UNICODE_FORMAT);
            byte[] b4 = new byte[b1.length + b2.length + b3.length];
            int offset = 0;
            System.arraycopy(b1, 0, b4, offset, b1.length);
            offset += b1.length;
            System.arraycopy(b2, 0, b4, offset, b2.length);
            offset += b2.length;
            System.arraycopy(b3, 0, b4, offset, b3.length);
            MessageDigest sha = MessageDigest.getInstance("SHA-1");
            sha.reset();
            sha.update(b4);
            return Base64.encode(sha.digest());
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
        return "";
    }


    /**
     * The main method.
     * 
     * @param args the arguments
     * @throws Exception the exception
     */
    /*
     * public static String getPasswordDigest(String password, String nonce, String
     * created) throws SecurityException { try { byte[] b1 = new byte[] {}; if
     * (StringUtils.isEmpty(nonce)) { b1 = Base64.decode(nonce); } byte[] b2 = new byte[]
     * {}; if (StringUtils.isEmpty(nonce)) { b2 = created.getBytes("UTF-8"); } byte[] b3 =
     * password.getBytes("UTF-8"); byte[] b4 = new byte[b1.length + b2.length +
     * b3.length]; int offset = 0; System.arraycopy(b1, 0, b4, offset, b1.length); offset
     * += b1.length; System.arraycopy(b2, 0, b4, offset, b2.length); offset += b2.length;
     * System.arraycopy(b3, 0, b4, offset, b3.length); MessageDigest sha =
     * MessageDigest.getInstance("SHA-1"); sha.reset(); sha.update(b4); return
     * Base64.encode(sha.digest()); } catch (Exception ex) { ex.printStackTrace(); }
     * return ""; }
     */
    public static void main(String[] args) throws Exception
    {
        System.out.println("sha-1" + new SHA_Algo().decrypt("password"));
    }


    /*
     * Encrypts the string.
     * 
     * @see com.alepo.security.EncoderAlgoIntf#encrypt(java.lang.String)
     */
    public String encrypt(String plainText) throws Exception
    {
        // TODO Auto-generated method stub
        return null;
    }


    /*
     * Matches the password.
     * 
     * @see com.alepo.security.EncoderAlgo#matches(java.lang.String, java.lang.String)
     */
    @Override
    public boolean matches(String enteredPassword, String encryptedPassword) throws Exception
    {
        // TODO Auto-generated method stub
        return false;
    }
}
