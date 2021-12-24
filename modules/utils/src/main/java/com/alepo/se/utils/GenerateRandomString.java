/*
 * Alepo Copyright
 */
package com.alepo.se.utils;

import java.security.SecureRandom;
import java.util.Random;


// TODO: Auto-generated Javadoc
/**
 * The class GenerateRandomString allows to generate random string consisting of numeric characters.
 */
public final class GenerateRandomString
{

    /** The Constant chars. */
    private static final String NUMBER_CHARS = "0123456789";
    /** The Constant PW_LENGTH. */
    private static final int PW_LENGTH = 6;


    /**
     * Instantiates a new random string generation.
     */
    private GenerateRandomString()
    {
    }


    /**
     * Generates the otp.
     *
     * @return the string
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
     * Prints the otp.
     *
     * @param args the arguments
     */
    public static void main(String[] args)
    {
        for (int index = 0; index < 10; index++)
        {
            //System.out.println(generateOTP());
        }
    }
}
