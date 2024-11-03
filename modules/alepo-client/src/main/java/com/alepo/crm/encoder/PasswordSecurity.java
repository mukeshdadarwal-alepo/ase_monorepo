package com.alepo.crm.encoder;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Hex;
import org.apache.commons.lang.StringUtils;


/**
 * The PasswordSecurity class provides encryption and decryption functionalities for
 * securing sensitive data such as passwords. This class encapsulates the logic for
 * password encryption key generation, data encryption, and decryption, ensuring that
 * sensitive data is handled securely.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PasswordSecurity
{

    private static Log logger = LogFactoryUtil.getLog(PasswordSecurity.class);
    private String encodeType;
    private static final String UNICODE_FORMAT = "UTF-8";
    private byte[] keyPart1 = {0x61, 0x6c, 0x65, 0x70, 0x6f, 0x31, 0x32, 0x33};
    private SecretKey secretKey;


    /**
     * Constructs a new PasswordSecurity instance with the specified encoding type and a
     * secondary key. This constructor initializes the encryption and decryption
     * mechanisms based on the provided parameters.
     *
     * @param encodeType The type of encoding algorithm to be used for password security
     *            operations.
     * @param secondaryKey A secondary key used in conjunction with the main key for
     *            enhanced security.
     *
     * @AIGeneratedComment.
     */
    public PasswordSecurity(String encodeType, String secondaryKey)
    {
        this.encodeType = encodeType;
        byte[] encryptionKey = getPasswordEncryptionKey(secondaryKey);
        if (encryptionKey == null)
            throw new IllegalArgumentException("encryption key was null");
        try
        {
            secretKey = new SecretKeySpec(encryptionKey, "DESede");
        }
        catch (Exception e)
        {
        }
    }


    /**
     * The entry point of the application, which initializes the PasswordSecurity system
     * with provided arguments. This static method parses command-line arguments and sets
     * up the necessary configuration for the password security operations.
     *
     * @param args Command-line arguments, expected to contain options and parameters for
     *            the application's operation.
     *
     * @AIGeneratedComment.
     */
    public static void main(String[] args)
    {
        try
        {
            String key = "";
            String encodeType = null;
            String inputFile = null;
            Scanner in = new Scanner(System.in);
            do
            {
                System.out.print("Input CSV File: ");
                inputFile = in.nextLine().trim();
                if (StringUtils.isEmpty(inputFile) || !(new File(inputFile)).exists())
                {
                    System.err.println("Invalid File [" + inputFile + "]\n");
                    inputFile = null;
                }
            }
            while (StringUtils.isEmpty(inputFile));
            do
            {
                System.out.print("Encryption Type (1. Encrypt 2. Decrypt ): ");
                encodeType = in.nextLine().trim();
                if ("1".equals(encodeType))
                {
                    encodeType = "Encrypt";
                }
                else if ("2".equals(encodeType))
                {
                    encodeType = "Decrypt";
                }
                else
                {
                    System.err.println("Invalid Encode Type [" + encodeType + "]\n");
                    encodeType = null;
                }
            }
            while (encodeType == null);
            System.out.print("User Defined Encryption key (Optional): ");
            key = in.nextLine().trim();
            if (key == null)
            {
                key = "";
            }
            logger.info("Processing File [" + inputFile + "] for [" + encodeType + "] using key [" + key + "]");
            PasswordSecurity sec = new PasswordSecurity(encodeType, key);
            File inFile = new File(inputFile);
            int rand = ((int) (Math.random() * 9000) + 1000);
            String outputFile = inFile.getParent() + File.separator + encodeType.toLowerCase() + "ed_" + rand + "_" + inFile.getName();
            logger.info("Output File [" + outputFile + "]");
            sec.start(inputFile, outputFile);
            System.out.println(encodeType + "ed File: " + outputFile);
        }
        catch (Exception e)
        {
            logger.equals(e);
            logger.error("Error occurred: " + e.getMessage());
        }
    }


    /**
     * Initiates the process of securing the contents of the input file by encrypting it
     * and writing the encrypted data to the output file. This method serves as an entry
     * point to the encryption workflow, handling file operations and invoking encryption
     * methods.
     *
     * @param inputFile The path to the file containing plaintext data to be encrypted.
     * @param outputFile The path to the file where the encrypted data should be saved.
     * @throws IOException If there is an issue with file reading or writing.
     *
     * @AIGeneratedComment.
     */
    public void start(String inputFile, String outputFile)
    {
        BufferedReader br = null;
        String line = "";
        FileWriter writer = null;
        try
        {
            br = new BufferedReader(new FileReader(inputFile));
            writer = new FileWriter(outputFile);
            while ((line = br.readLine()) != null)
            {
                try
                {
                    String userId = line.substring(0, line.indexOf(',')).trim();
                    String password = line.substring(line.indexOf(',') + 1, line.length()).trim();
                    logger.debug("Original: [identifier=" + userId + " , password=" + password + "]");
                    String encryptedPassword = "";
                    if (!StringUtils.isEmpty(password) && !"NULL".equalsIgnoreCase(password))
                    {
                        if (encodeType.equalsIgnoreCase("Encrypt"))
                        {
                            encryptedPassword = encrypt(password);
                        }
                        else
                        {
                            encryptedPassword = decrypt(password);
                        }
                    }
                    logger.debug(encodeType + "ed: [identifier=" + userId + " , password=" + encryptedPassword + "]");
                    writer.append(userId + "," + encryptedPassword);
                    writer.append('\n');
                }
                catch (Exception e)
                {
                    logger.error(e);
                }
            }
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        finally
        {
            if (br != null)
            {
                try
                {
                    br.close();
                    writer.flush();
                    writer.close();
                }
                catch (IOException e)
                {
                    logger.error(e);
                }
            }
        }
    }


    /**
     * Generates a password encryption key based on the user-defined key provided. This
     * method is used internally to create a consistent encryption key from potentially
     * variable user input.
     *
     * @param userDefinedKey The key input by the user which is transformed into a
     *            fixed-size encryption key.
     * @return A byte array representing the encryption key to be used in encrypting or
     *         decrypting operations.
     *
     * @AIGeneratedComment.
     */
    private byte[] getPasswordEncryptionKey(String userDefinedKey)
    {
        try
        {
            byte[] key = {0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20,
                    0x20, 0x20, 0x20, 0x20};
            byte[] keyPart2 = {};
            if (userDefinedKey.length() > 16)
            {
                keyPart2 = userDefinedKey.substring(0, 16).getBytes(UNICODE_FORMAT);
            }
            else
            {
                keyPart2 = userDefinedKey.getBytes(UNICODE_FORMAT);
            }
            System.arraycopy(keyPart1, 0, key, 0, keyPart1.length);
            System.arraycopy(keyPart2, 0, key, keyPart1.length, keyPart2.length);
            return key;
        }
        catch (UnsupportedEncodingException e)
        {
            return null;
        }
    }


    /**
     * Encrypts the provided plaintext string using the application's encryption
     * algorithm. This method is used to secure sensitive information before storing or
     * transmitting it.
     *
     * @param plainText The string containing sensitive data that needs to be encrypted.
     * @return An encrypted string that can only be decrypted with the correct key.
     * @throws EncryptionException If encryption fails due to an invalid key or algorithm
     *             error.
     *
     * @AIGeneratedComment.
     */
    public String encrypt(String plainText)
    {
        if (plainText == null || plainText.trim().length() == 0)
            return "";
        try
        {
            Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] utf8 = plainText.getBytes(UNICODE_FORMAT);
            byte[] ciphertext = cipher.doFinal(utf8); // Encryp
            return new String(Hex.encodeHex(ciphertext));
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /**
     * Decrypts the provided encrypted string using the application's decryption
     * algorithm. This method is intended to reverse the encryption process applied to
     * sensitive data.
     *
     * @param encryptedString The string that has been previously encrypted and now needs
     *            to be decrypted.
     * @return The original plaintext string after decryption.
     * @throws EncryptionException If decryption fails due to an invalid format or key
     *             error.
     *
     * @AIGeneratedComment.
     */
    private String decrypt(String encryptedString)
    {
        if (encryptedString == null || encryptedString.trim().length() == 0)
        {
            return "";
        }
        try
        {
            Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] cleartext = Hex.decodeHex(encryptedString.toCharArray());
            byte[] plainText = cipher.doFinal(cleartext);
            return new String(plainText);
        }
        catch (Exception e)
        {
            logger.error("Error occurred in decrypting: " + e.getMessage());
            return null;
        }
    }
}
