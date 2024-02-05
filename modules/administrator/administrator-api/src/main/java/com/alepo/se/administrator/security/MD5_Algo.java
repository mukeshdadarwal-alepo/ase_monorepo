/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.security;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;


// TODO: Auto-generated Javadoc
/**
 * The class MD5_Algo is used to encrypt the MD5 password.
 */
public class MD5_Algo extends EncoderAlgo
{

    /** The Constant SALTCHARS. */
    static private final String SALTCHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
    /** The Constant MD5_ENCRYPT_STRING. */
    private static final String MD5_ENCRYPT_STRING = "MD5 encrypted password";
    /** The Constant itoa64. */
    // Character set of the encrypted password: A-Za-z0-9./
    static private final String itoa64 = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";


    /**
     * The _log.
     *
     * @param objectType the object type
     */
    /**
     * Instantiates a new MD5 algo.
     * 
     * @param objectType the object type
     */
    public MD5_Algo(String objectType)
    {
        _log.debug(objectType);
    }


    /*
     * Matches the password.
     * 
     * @see com.alepo.security.EncoderAlgo#matches(java.lang.String, java.lang.String)
     */
    @Override
    public boolean matches(String enteredPassword, String encryptedPassword) throws Exception
    {
        return encryptedPassword.equals(encrypt(enteredPassword, encryptedPassword));
    }


    /*
     * Encrypts the string.
     * 
     * @see com.alepo.security.EncoderAlgoIntf#encrypt(java.lang.String)
     */
    public String encrypt(String plainText)
    {
        if (plainText != null && !(plainText.equals(getAlgoConstantString()) && !plainText.equals("")))
        {
            return crypt(plainText);
        }
        return plainText;
    }


    /**
     * Encrypts the string.
     * 
     * @param plainText the plain text
     * @param encryptedPassword the encrypted password
     * @return the string
     */
    public String encrypt(String plainText, String encryptedPassword)
    {
        if (plainText != null && !(plainText.equals(getAlgoConstantString()) && !plainText.equals("")))
        {
            return crypt(plainText, encryptedPassword);
        }
        return plainText;
    }


    /**
     * Crypts the string.
     * 
     * @param password the password
     * @return the string
     */
    public String crypt(String password)
    {
        StringBuffer salt = new StringBuffer();
        java.util.Random rnd = new java.util.Random();
        // build a random 8 chars salt
        while (salt.length() < 8)
        {
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.substring(index, index + 1));
        }
        // crypt
        return crypt(password, salt.toString(), "$1$");
    }


    /*
     * Decrypts the string.
     * 
     * @see com.alepo.security.EncoderAlgoIntf#decrypt(java.lang.String)
     */
    public String decrypt(String encryptedString)
    {
        return getAlgoConstantString();
    }


    /*
     * Returns the encrypted string.
     * 
     * @see com.alepo.security.EncoderAlgo#getAlgoConstantString()
     */
    @Override
    public String getAlgoConstantString()
    {
        return MD5_ENCRYPT_STRING;
    }


    /**
     * Returns the string from set: A-Za-z0-9./
     * 
     * @param v value to be converted
     * @param size Length of the string
     * @return A string of size (size) from the set A-Za-z0-9./
     */
    private final String to64(long v, int size)
    {
        long value = v;
        int codeSize = size;
        StringBuffer result = new StringBuffer();
        while (--codeSize >= 0)
        {
            result.append(itoa64.charAt((int) (value & 0x3f)));
            value >>>= 6;
        }
        return result.toString();
    }


    /**
     * Clears the bits.
     * 
     * @param bits the bits
     */
    private final void clearbits(byte bits[])
    {
        for (int i = 0; i < bits.length; i++)
        {
            bits[i] = 0;
        }
    }


    /**
     * Converts the encoded unsigned byte value to a integer with unsigned value.
     * 
     * @param inp the inp
     * @return the int
     */
    private final int bytes2u(byte inp)
    {
        return inp & 0xff;
    }


    /**
     * LINUX/BSD MD5 crypt function.
     * 
     * @param password Password to be encrypted
     * @param salt Random string used to initialize the MD5 engine
     * @return The encrypted password as an MD5 hash
     */
    private String crypt(String password, String salt)
    {
        return crypt(password, salt, "$1$");
    }


    /**
     * Linux/BSD MD5 crypt function.
     * 
     * @param password user password
     * @param salt 8 byte permutation string
     * @param magic $1$ for Linux/BSB, $apr1$ for Apache crypt
     * @return The encrypted password as an MD5 hash
     */
    private String crypt(String password, String salt, String magic)
    {
        String resultSalt = getResultSalt(salt, magic);
        byte finalState[];
        long l;
        /**
         * Two MD5 hashes are used
         */
        MessageDigest ctx, ctx1;
        try
        {
            ctx = MessageDigest.getInstance("md5");
            ctx1 = MessageDigest.getInstance("md5");
        }
        catch (NoSuchAlgorithmException ex)
        {
            _log.error(ex.getMessage());
            return null;
        }
        /**
         * Transformation set #1: The password first, since that is what is most unknown
         * Magic string Raw salt
         */
        ctx.update(password.getBytes(Charset.defaultCharset()));
        ctx.update(magic.getBytes(Charset.defaultCharset()));
        ctx.update(resultSalt.getBytes(Charset.defaultCharset()));
        /* Then just as many characters of the MD5(pw,resultSalt,pw) */
        ctx1.update(password.getBytes(Charset.defaultCharset()));
        ctx1.update(resultSalt.getBytes(Charset.defaultCharset()));
        ctx1.update(password.getBytes(Charset.defaultCharset()));
        finalState = ctx1.digest(); // ctx1.Final();
        for (int pl = password.length(); pl > 0; pl -= 16)
        {
            ctx.update(finalState, 0, pl > 16 ? 16 : pl);
        }
        /**
         * the original code claimed that finalState was being cleared to keep dangerous
         * bits out of memory, but doing this is also required in order to get the right
         * output.
         */
        clearbits(finalState);
        /* Then something really weird... */
        for (int i = password.length(); i != 0; i >>>= 1)
        {
            if ((i & 1) != 0)
            {
                ctx.update(finalState, 0, 1);
            }
            else
            {
                ctx.update(password.getBytes(Charset.defaultCharset()), 0, 1);
            }
        }
        finalState = ctx.digest();
        /**
         * and now, just to make sure things don't run too fast On a 60 Mhz Pentium this
         * takes 34 msec, so you would need 30 seconds to build a 1000 entry dictionary...
         * (The above timings from the C version)
         */
        for (int i = 0; i < 1000; i++)
        {
            try
            {
                ctx1 = MessageDigest.getInstance("md5");
            }
            catch (NoSuchAlgorithmException e0)
            {
                return null;
            }
            if ((i & 1) != 0)
            {
                ctx1.update(password.getBytes(Charset.defaultCharset()));
            }
            else
            {
                ctx1.update(finalState, 0, 16);
            }
            if ((i % 3) != 0)
            {
                ctx1.update(resultSalt.getBytes(Charset.defaultCharset()));
            }
            if ((i % 7) != 0)
            {
                ctx1.update(password.getBytes(Charset.defaultCharset()));
            }
            if ((i & 1) != 0)
            {
                ctx1.update(finalState, 0, 16);
            }
            else
            {
                ctx1.update(password.getBytes(Charset.defaultCharset()));
            }
            finalState = ctx1.digest(); // Final();
        }
        /* Now make the output string */
        StringBuffer result = new StringBuffer();
        result.append(magic);
        result.append(resultSalt);
        result.append("$");
        /**
         * Build a 22 byte output string from the set: A-Za-z0-9./
         */
        l = (bytes2u(finalState[0]) << 16) | (bytes2u(finalState[6]) << 8) | bytes2u(finalState[12]);
        result.append(to64(l, 4));
        l = (bytes2u(finalState[1]) << 16) | (bytes2u(finalState[7]) << 8) | bytes2u(finalState[13]);
        result.append(to64(l, 4));
        l = (bytes2u(finalState[2]) << 16) | (bytes2u(finalState[8]) << 8) | bytes2u(finalState[14]);
        result.append(to64(l, 4));
        l = (bytes2u(finalState[3]) << 16) | (bytes2u(finalState[9]) << 8) | bytes2u(finalState[15]);
        result.append(to64(l, 4));
        l = (bytes2u(finalState[4]) << 16) | (bytes2u(finalState[10]) << 8) | bytes2u(finalState[5]);
        result.append(to64(l, 4));
        l = bytes2u(finalState[11]);
        result.append(to64(l, 2));
        /* Don't leave anything around in vm they could use. */
        clearbits(finalState);
        return "C" + result.toString();
    }


    /**
     * Returns the result salt.
     *
     * @param resultSaltRef the result salt ref
     * @param magic the magic
     * @return the result salt
     */
    private String getResultSalt(String resultSaltRef, String magic)
    {
        String resultSalt = resultSaltRef;
        if (resultSalt.startsWith("C"))
        {
            resultSalt = resultSalt.substring(1, resultSalt.length());
        }
        /* Refine the Salt first */
        /* If it starts with the magic string, then skip that */
        if (resultSalt.startsWith(magic))
        {
            resultSalt = resultSalt.substring(magic.length());
        }
        /* It stops at the first '$', max 8 chars */
        if (resultSalt.indexOf('$') != -1)
        {
            resultSalt = resultSalt.substring(0, resultSalt.indexOf('$'));
        }
        if (resultSalt.length() > 8)
        {
            resultSalt = resultSalt.substring(0, 8);
        }
        return resultSalt;
    }
}
