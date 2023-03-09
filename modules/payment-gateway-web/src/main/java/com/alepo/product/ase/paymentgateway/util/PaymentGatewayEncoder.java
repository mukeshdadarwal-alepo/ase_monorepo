/*
 * Alepo Copyright
 */
package com.alepo.product.ase.paymentgateway.util;

public interface PaymentGatewayEncoder
{

    String encrypt(String plainText);


    String decrypt(String encryptedText);
}
