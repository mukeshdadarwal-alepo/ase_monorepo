package com.alepo.se.utils;

import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.security.MessageDigest;
import java.security.SecureRandom;


/**
 * The MD5 class provides utilities for generating MD5 message digests. MD5 is a widely
 * used cryptographic hash function that produces a 128-bit (16-byte) hash value. It is
 * commonly used to verify data integrity. This class is final to prevent subclassing.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class MD5
{

    private static SecureRandom random;
    private static MessageDigest md;


    /**
     * Private constructor to prevent instantiation of the utility class. The MD5 class
     * provides static methods and should not be instantiated.
     *
     * @AIGeneratedComment.
     */
    private MD5()
    {
    }


    /**
     * Generates a new cryptographic nonce (number used once) using MD5 hash function.
     * Nonces are used to ensure security during data exchange, particularly to prevent
     * replay attacks.
     *
     * @return A new nonce as a byte array.
     *
     * @AIGeneratedComment.
     */
    public static byte[] getNextNonce()
    {
        byte[] nextNonce = new byte[16];
        random.nextBytes(nextNonce);
        int indexFirst;
        for (int indexSecond = 0; indexSecond < nextNonce.length; ++indexSecond)
        {
            indexFirst = nextNonce[indexSecond] & 0x000000ff;
            if (indexFirst < 32 || indexFirst > 128)
            {
                int modulo = indexFirst % 64;
                int bt = 32 + modulo;
                nextNonce[indexSecond] = (byte) bt;
            }
        }
        return nextNonce;
    }


    /**
     * Computes the MD5 digest for the given byte array data and returns the hash value.
     * This method is used to generate a consistent and unique identifier for data blocks.
     *
     * @param data The input byte array for which the MD5 hash is to be computed.
     * @return The computed MD5 hash as a byte array.
     *
     * @AIGeneratedComment.
     */
    public static byte[] digest(byte[] data)
    {
        md.reset();
        return md.digest(data);
    }


    private static void randomGeneratorInit() throws java.security.NoSuchAlgorithmException
    {
        random = SecureRandom.getInstance("SHA1PRNG");
    }

    static
    {
        try
        {
            randomGeneratorInit();
            md = MessageDigest.getInstance("MD5");
        }
        catch (Exception e)
        {
            LogFactoryUtil.getLog(MD5.class).error(e);
        }
    }
}
