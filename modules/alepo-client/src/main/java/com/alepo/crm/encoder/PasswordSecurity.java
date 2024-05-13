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


public class PasswordSecurity
{

    private static Log logger = LogFactoryUtil.getLog(PasswordSecurity.class);
    /**
     * @param args
     */
    private String encodeType;
    private static final String UNICODE_FORMAT = "UTF-8";
    private byte[] keyPart1 = {0x61, 0x6c, 0x65, 0x70, 0x6f, 0x31, 0x32, 0x33};
    private SecretKey secretKey;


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
