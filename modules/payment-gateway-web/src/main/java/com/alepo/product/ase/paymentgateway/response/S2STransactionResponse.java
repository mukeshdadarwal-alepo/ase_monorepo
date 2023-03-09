/*
 * Alepo Copyright
 */
package com.alepo.product.ase.paymentgateway.response;

import java.util.HashMap;
import java.util.Map;

import org.apache.axis.utils.StringUtils;


public class S2STransactionResponse
{

    public enum PAYMENT_STATUS {
        APPROVED(0), DECLINED(1), FAILED(2), NOTPROCESSED(-1), CANCELLED(3), PROCESSING(4), PENDING(5), POSTPROCESSFAILED(
                6), MANUALLYPROCESSED(7);

        private final int value;


        private PAYMENT_STATUS(int value)
        {
            this.value = value;
        }


        public int getValue()
        {
            return value;
        }
    }

    private PAYMENT_STATUS paymentStatus;
    private String gatewayStatusCode;
    private String gatewayStatusMessage;
    private Map<String, String> transactionResponseData = new HashMap<String, String>();


    public S2STransactionResponse(PAYMENT_STATUS paymentStatus, String gatewayStatusCode, String gatewayStatusMessage)
    {
        this.paymentStatus = paymentStatus;
        this.gatewayStatusCode = gatewayStatusCode;
        this.gatewayStatusMessage = gatewayStatusMessage;
    }


    public void setStatus(PAYMENT_STATUS paymentStatus, String gatewayStatusCode, String gatewayStatusMessage)
    {
        this.paymentStatus = paymentStatus;
        this.gatewayStatusCode = gatewayStatusCode;
        this.gatewayStatusMessage = gatewayStatusMessage;
    }


    public String getGatewayStatusCode()
    {
        return gatewayStatusCode;
    }


    public void setGatewayStatusCode(String gatewayStatusCode)
    {
        this.gatewayStatusCode = gatewayStatusCode;
    }


    public String getGatewayStatusMessage()
    {
        return gatewayStatusMessage;
    }


    public void setGatewayStatusMessage(String gatewayStatusMessage)
    {
        this.gatewayStatusMessage = gatewayStatusMessage;
    }


    public PAYMENT_STATUS getPaymentStatus()
    {
        return paymentStatus;
    }


    public void setPaymentStatus(PAYMENT_STATUS paymentStatus)
    {
        this.paymentStatus = paymentStatus;
    }


    public void setAdditionInfo(String key, String value)
    {
        if (!StringUtils.isEmpty(key))
        {
            transactionResponseData.put(key, value);
        }
    }


    public Map<String, String> getResponseData()
    {
        return transactionResponseData;
    }
}
