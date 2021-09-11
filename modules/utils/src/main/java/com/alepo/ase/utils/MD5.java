/*
 * Alepo Copyright
 */
package com.alepo.ase.utils;

import java.security.MessageDigest;
import java.security.SecureRandom;

import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class MD5 groups the utility methods for MD5 computation.
 * <p>
 * 
 * NOTE: When this class is first loaded, it creates and initializes a random generator that can be used to create random keys. We create and
 * initialize the generator once because it can be a time consuming process. Better policies might be implemented in the future.
 * 
 * @version $Id: MD5.java,v 1.4 2007-06-19 08:16:16 luigiafassina Exp $
 */
public final class MD5
{

    /** The random. */
    private static SecureRandom random;
    /** The md. */
    private static MessageDigest md;


    /**
     * Creates a new instance of MD5.
     */
    private MD5()
    {
    }


    /**
     * Returns a new nonce to be used for MD5 authentication. The nonce bytes are guaranteed to be in the printable range from ascii 32 to 128.
     * 
     * @return a new 16 bytes long nonce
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
     * Returns the MD5 data.
     *
     * @param data the data to be digested
     * @return the byte[]
     */
    public static byte[] digest(byte[] data)
    {
        md.reset();
        return md.digest(data);
    }


    /**
     * Creates and initializes the random generator. 
     *
     * @throws NoSuchAlgorithmException the no such algorithm exception
     */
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
