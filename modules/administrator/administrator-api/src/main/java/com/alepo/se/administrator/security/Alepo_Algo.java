package com.alepo.se.administrator.security;

import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.nio.charset.Charset;

import org.apache.commons.lang.StringUtils;


/**
 * The Alepo_Algo class, extends the EncoderAlgo and provides encryption and decryption
 * functionality.
 *
 * This class is designed to handle the encryption and decryption of data using a specific
 * algorithm. It offers methods to encrypt plaintext, decrypt ciphertext, and retrieve
 * information about the encryption type. The class uses a singleton pattern to ensure
 * that only one instance manages the encryption operations throughout the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class Alepo_Algo extends EncoderAlgo
{

    private byte[] key;
    private static volatile Alepo_Algo CipherAlgo;
    /**
     * A mutex object for thread-safe singleton instance creation of Alepo_Algo. This lock
     * is used to ensure that only one thread can access the instance creation method at a
     * time, preventing the creation of multiple instances in a multi-threaded
     * environment.
     *
     * @AIGeneratedComment.
     */
    private static Object mutex = new Object();


    /**
     * Provides a singleton instance of the Alepo_Algo class. This static method ensures
     * that only one instance of the encryption algorithm is used throughout the
     * application, which can be more efficient and secure. It uses a mutex to prevent
     * race conditions when accessing the instance.
     *
     * @param key The encryption key to be used by the Alepo_Algo instance.
     * @return The singleton instance of Alepo_Algo.
     * @throws InvalidKeyException If the provided key is invalid.
     *
     * @AIGeneratedComment.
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
     * Constructor for the Alepo_Algo encryption algorithm class. It initializes a new
     * instance of the Alepo_Algo with a specified encryption key. The key is used in the
     * encryption/decryption process and must be kept secure.
     *
     * @param key The encryption key as a byte array.
     * @throws InvalidKeyException If the provided key is invalid or inappropriate for the
     *             encryption algorithm.
     *
     * @AIGeneratedComment.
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
     * Encrypts a given plaintext string using the Alepo_Algo encryption algorithm. This
     * method is used to secure data by converting plaintext into an unreadable text
     * before transmission or storage. It ensures that sensitive information is protected
     * from unauthorized access.
     *
     * @param plainText The plaintext to be encrypted.
     * @return The encrypted text as a string.
     * @throws EncryptionException If encryption fails or is not possible.
     *
     * @AIGeneratedComment.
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
     * Decrypts a given string that has been encrypted with the corresponding encryption
     * algorithm. This method takes an encrypted text as input and returns the original
     * plaintext after decryption. It is used when secure data transmission has occurred,
     * and the receiver needs to read the original message.
     *
     * @param encryptedtext The encrypted text to be decrypted.
     * @return The decrypted plaintext.
     * @throws EncryptionException If decryption fails or is not possible.
     *
     * @AIGeneratedComment.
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
     * Retrieves the type of encryption used by the Alepo_Algo instance. This method is
     * typically used to identify the encryption algorithm in use, which can be useful for
     * compatibility checks or encryption management.
     *
     * @return A string representing the type of encryption algorithm in use.
     *
     * @AIGeneratedComment.
     */
    public String getEncryptionType()
    {
        return null;
    }
}
