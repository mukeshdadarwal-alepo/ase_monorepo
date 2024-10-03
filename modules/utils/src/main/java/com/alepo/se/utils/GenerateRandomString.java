package com.alepo.se.utils;

import java.security.SecureRandom;
import java.util.Random;


/**
 * The GenerateRandomString class provides static methods to generate random strings such
 * as one-time passwords (OTPs). This class is designed to be used as a utility class and
 * thus should not be instantiated.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class GenerateRandomString
{

    private static final String NUMBER_CHARS = "0123456789";
    private static final int PW_LENGTH = 6;


    /**
     * Private constructor to prevent instantiation of this utility class. Since
     * GenerateRandomString is a utility class containing static methods, it should not be
     * instantiated.
     *
     * @AIGeneratedComment.
     */
    private GenerateRandomString()
    {
    }


    /**
     * Generates a one-time password (OTP) of a predefined length consisting of a mix of
     * characters and digits. This method utilizes secure randomization techniques for OTP
     * generation.
     *
     * @return A securely generated OTP as a String.
     *
     * @AIGeneratedComment.
     */
    public static String generateOTP()
    {
        Random rnd = new SecureRandom();
        StringBuilder pass = new StringBuilder();
        for (int index = 0; index < PW_LENGTH; index++)
        {
            pass.append(NUMBER_CHARS.charAt(rnd.nextInt(NUMBER_CHARS.length())));
        }
        return pass.toString();
    }


    /**
     * The entry point of the application. This main method is the starting point for
     * running the GenerateRandomString program. It is responsible for initiating the OTP
     * generation process.
     *
     * @param args The command line arguments passed to the program, not used in this
     *            context.
     *
     * @AIGeneratedComment.
     */
    public static void main(String[] args)
    {
        for (int index = 0; index < 10; index++)
        {
            // System.out.println(generateOTP());
        }
    }
}
