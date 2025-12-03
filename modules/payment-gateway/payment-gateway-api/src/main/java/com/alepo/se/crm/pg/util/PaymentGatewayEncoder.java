/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.util;

public interface PaymentGatewayEncoder
{

    String encrypt(String plainText);


    String decrypt(String encryptedText);
}