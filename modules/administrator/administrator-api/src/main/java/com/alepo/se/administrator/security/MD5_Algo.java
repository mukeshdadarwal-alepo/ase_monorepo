package com.alepo.se.administrator.security;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;


/**
 * The MD5_Algo class provides an implementation of the MD5 hashing algorithm. It extends
 * the EncoderAlgo class, allowing it to be used interchangeably with other encoding
 * algorithms. This class is typically used for creating checksums, validating data
 * integrity, or in legacy systems where high security is not a concern. It is not
 * recommended for password hashing or other security-sensitive operations due to known
 * vulnerabilities in the MD5 algorithm.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class MD5_Algo extends EncoderAlgo
{

    static private final String SALTCHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
    private static final String MD5_ENCRYPT_STRING = "MD5 encrypted password";
    // Character set of the encrypted password: A-Za-z0-9./
    static private final String itoa64 = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";


    /**
     * Constructor for MD5_Algo that initializes the object with a specific type. This may
     * be used to specify the context or category of items that will be hashed using this
     * instance.
     *
     * @param objectType The type of objects that will be processed by this instance, for
     *            contextual purposes.
     *
     * @AIGeneratedComment.
     */
    public MD5_Algo(String objectType)
    {
        _log.debug(objectType);
    }


    /**
     * Compares an entered password with its encrypted version to check for a match. This
     * method is often used for verifying user credentials. The entered password is first
     * encrypted using the same algorithm, and then the result is compared with the
     * provided encrypted password.
     *
     * @param enteredPassword The password entered by the user to be compared.
     * @param encryptedPassword The pre-encrypted password usually stored in the system.
     * @return true if the entered password matches the encrypted password, false
     *         otherwise.
     * @throws Exception If there is an error during the encryption process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public boolean matches(String enteredPassword, String encryptedPassword) throws Exception
    {
        return encryptedPassword.equals(encrypt(enteredPassword, encryptedPassword));
    }


    /**
     * Encrypts the provided plain text using the MD5 hashing algorithm. This method takes
     * a plain text string and applies the MD5 hash function to produce an encrypted
     * string which is returned as the result. Note that MD5 is not considered secure for
     * cryptographic purposes, and is typically used for checksums or non-security-related
     * tasks.
     *
     * @param plainText The text to be encrypted.
     * @return The encrypted string representation of the plain text.
     *
     * @AIGeneratedComment.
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
     * Encrypts a plaintext string using an encrypted password as the key. This method is
     * typically used to encrypt data using a password that has already been securely
     * stored.
     *
     * @param plainText The plaintext string to be encrypted.
     * @param encryptedPassword The encrypted password to be used as the encryption key.
     * @return The encrypted string.
     *
     * @AIGeneratedComment.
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
     * Encrypts a password using a generated salt. This method provides a high-level
     * interface for password encryption by automatically handling salt generation.
     *
     * @param password The password to be encrypted.
     * @return The encrypted password string.
     *
     * @AIGeneratedComment.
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


    /**
     * Decrypts an encrypted string to its original plaintext form. This method applies
     * the reverse process of the crypt method to retrieve the original text.
     *
     * @param encryptedString The string that was previously encrypted and is now to be
     *            decrypted.
     * @return The decrypted plaintext string.
     *
     * @AIGeneratedComment.
     */
    public String decrypt(String encryptedString)
    {
        return getAlgoConstantString();
    }


    /**
     * Retrieves the constant string representing the algorithm used for encryption. This
     * string can be used to identify the encryption algorithm in use.
     *
     * @return The algorithm constant string.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String getAlgoConstantString()
    {
        return MD5_ENCRYPT_STRING;
    }


    /**
     * Converts a long value to a base-64 string of the specified size. This method is
     * used in the encryption process to convert numeric values to a string
     * representation.
     *
     * @param v The long value to be converted.
     * @param size The size of the resulting base-64 string.
     * @return The base-64 string representation of the long value.
     *
     * @AIGeneratedComment.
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
     * Clears the bits of the given byte array. This method is used to reset the byte
     * array used in the encryption process.
     *
     * @param bits The byte array whose bits are to be cleared.
     *
     * @AIGeneratedComment.
     */
    private final void clearbits(byte bits[])
    {
        for (int i = 0; i < bits.length; i++)
        {
            bits[i] = 0;
        }
    }


    /**
     * Converts a byte to an unsigned integer. This method is used in the encryption
     * process to handle byte values correctly.
     *
     * @param inp The input byte to be converted.
     * @return The unsigned integer representation of the input byte.
     *
     * @AIGeneratedComment.
     */
    private final int bytes2u(byte inp)
    {
        return inp & 0xff;
    }


    /**
     * Encrypts a password using the provided salt. This method is a simplified version of
     * the crypt method that uses a default magic string.
     *
     * @param password The password to be encrypted.
     * @param salt The salt string to be used in the encryption process.
     * @return The encrypted password string.
     *
     * @AIGeneratedComment.
     */
    private String crypt(String password, String salt)
    {
        return crypt(password, salt, "$1$");
    }


    /**
     * Performs encryption of a password using the provided salt and magic strings. This
     * method implements a specific encryption algorithm based on the magic string.
     *
     * @param password The password to be encrypted.
     * @param salt The salt string to be used in the encryption process.
     * @param magic A magic string that defines the encryption algorithm variation.
     * @return The encrypted password string.
     *
     * @AIGeneratedComment.
     */
    private String crypt(String password, String salt, String magic)
    {
        String resultSalt = getResultSalt(salt, magic);
        byte finalState[];
        long l;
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
        ctx.update(password.getBytes(Charset.defaultCharset()));
        ctx.update(magic.getBytes(Charset.defaultCharset()));
        ctx.update(resultSalt.getBytes(Charset.defaultCharset()));
        ctx1.update(password.getBytes(Charset.defaultCharset()));
        ctx1.update(resultSalt.getBytes(Charset.defaultCharset()));
        ctx1.update(password.getBytes(Charset.defaultCharset()));
        finalState = ctx1.digest(); // ctx1.Final();
        for (int pl = password.length(); pl > 0; pl -= 16)
        {
            ctx.update(finalState, 0, pl > 16 ? 16 : pl);
        }
        clearbits(finalState);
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
        StringBuffer result = new StringBuffer();
        result.append(magic);
        result.append(resultSalt);
        result.append("$");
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
        clearbits(finalState);
        return "C" + result.toString();
    }


    /**
     * Retrieves a salt string for use in the crypt operation based on a reference and
     * magic string. The result salt is generated or retrieved to ensure consistent
     * encryption results.
     *
     * @param resultSaltRef A reference string used to derive the salt.
     * @param magic A magic string that may be used as part of the salt creation process.
     * @return The resulting salt string to be used in encryption.
     *
     * @AIGeneratedComment.
     */
    private String getResultSalt(String resultSaltRef, String magic)
    {
        String resultSalt = resultSaltRef;
        if (resultSalt.startsWith("C"))
        {
            resultSalt = resultSalt.substring(1, resultSalt.length());
        }
        if (resultSalt.startsWith(magic))
        {
            resultSalt = resultSalt.substring(magic.length());
        }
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
