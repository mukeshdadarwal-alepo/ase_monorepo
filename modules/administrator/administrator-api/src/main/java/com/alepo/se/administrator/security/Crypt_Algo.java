package com.alepo.se.administrator.security;

import org.apache.commons.codec.digest.Crypt;
import org.apache.log4j.Logger;


public class Crypt_Algo extends EncoderAlgo
{

    private static final String CRYPT_ENCRYPT_STRING = "Crypt encrypted password";
    private Logger _log = Logger.getLogger(Crypt_Algo.class);


    public Crypt_Algo(String objectType)
    {
    }


    @Override
    public boolean matches(String enteredPassword, String encryptedPassword) throws Exception
    {
        return encryptedPassword.equals(encrypt(enteredPassword, encryptedPassword));
    }


    public String encrypt(String plainText)
    {
        if (plainText != null && !(plainText.equals(getAlgoConstantString()) && !plainText.equals("")))
        {
            return crypt(plainText);
        }
        return plainText;
    }


    public String encrypt(String plainText, String encryptedPassword)
    {
        /*
         * if (plainText != null && !(plainText.equals(getAlgoConstantString()) &&
         * !plainText.equals(""))) { return crypt(plainText, encryptedPassword); }
         */
        return plainText;
    }


    public String crypt(String password)
    {
        String salt = EncoderFactory.getPasswordSalt();
        final String passwordHash = Crypt.crypt(password, salt);
        return passwordHash;
    }


    public String decrypt(String encryptedString)
    {
        return getAlgoConstantString();
    }


    @Override
    public String getAlgoConstantString()
    {
        return CRYPT_ENCRYPT_STRING;
    }
}
