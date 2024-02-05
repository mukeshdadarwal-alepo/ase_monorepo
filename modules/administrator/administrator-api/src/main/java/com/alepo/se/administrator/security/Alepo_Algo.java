/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.security;

import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.nio.charset.Charset;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class Alepo_Algo is used for the purpose of encryption.
 * 
 */
public class Alepo_Algo extends EncoderAlgo
{

    /** The key. */
    private byte[] key;
    /** The Cipher algo. */
    private static volatile Alepo_Algo CipherAlgo;
    /** The mutex. */
    private static Object mutex = new Object();


    /**
     * Returns the single instance of Alepo algo.
     * 
     * @param key the key
     * @return single instance of Alepo_Algo
     */
    public static Alepo_Algo getInstance(byte[] key)
    {
        if (CipherAlgo == null)
        {
            synchronized (mutex)
            {
                CipherAlgo = new Alepo_Algo(key);
            }
        }
        return CipherAlgo;
    }


    /**
     * Instantiates a new Alepo algo.
     * 
     * @param key the key
     */
    public Alepo_Algo(byte[] key)
    {
        try
        {
            this.key = key.clone();
        }
        catch (Exception e)
        {
            LogFactoryUtil.getLog(Alepo_Algo.class).error(e);
        }
    }


    /**
     * Encodes a string.
     * 
     * @param plainText the plain text
     * @return the string
     */
    public String encrypt(String plainText)
    {
        if (StringUtils.isBlank(plainText))
        {
            return "";
        }
        byte m_cData[] = plainText.getBytes(Charset.defaultCharset());
        byte m_cKey[] = key;
        int keyPointer = 0;
        for (int i = 0; i < m_cData.length; i++)
        {
            m_cData[i] ^= m_cKey[keyPointer];
            keyPointer += m_cData[i];
            keyPointer %= m_cKey.length;
        }
        return new String(m_cData, Charset.defaultCharset());
    }


    /**
     * Decodes a string.
     * 
     * @param encryptedtext the encryptedtext
     * @return the string
     */
    public String decrypt(String encryptedtext)
    {
        if (StringUtils.isBlank(encryptedtext))
        {
            return "";
        }
        byte m_cData[] = encryptedtext.getBytes(Charset.defaultCharset());
        byte m_cKey[] = key;
        // This was a little interesting to code, because by the time
        // we increase the keyPointer, what we have to increase it by
        // is already destroyed by the line above it. Therefore, we
        // have to set keyPointerAdd before we decrypt the byte that
        // holds what's added to the pointer.
        int keyPointer = 0;
        byte keyPointerAdd = 0;
        for (int i = 0; i < m_cData.length; i++)
        {
            keyPointerAdd = m_cData[i];
            m_cData[i] ^= m_cKey[keyPointer];
            keyPointer += keyPointerAdd;
            keyPointer %= m_cKey.length;
        }
        return new String(m_cData, Charset.defaultCharset());
    }


    /**
     * Returns the encryption type.
     * 
     * @return the encryption type
     */
    public String getEncryptionType()
    {
        // TODO Auto-generated method stub
        return null;
    }
}
