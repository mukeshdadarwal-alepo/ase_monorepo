/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.billing.impl;

import com.alepo.billing.client.BillingWebService;
import com.alepo.billing.client.BillingWebServiceResponse;
import com.alepo.billing.client.DataItem;
import com.alepo.se.crm.subscriber.activity.billing.AbstractBillingExecutor;
import com.alepo.se.crm.subscriber.activity.billing.BillingResponse;
import com.alepo.se.crm.subscriber.activity.billing.client.BillingServiceClient;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The class BillingSoapExecutorImpl contains the utility methods which communicates with
 * web services and extends billing executor to perform billing operations.
 */
public class BillingSoapExecutorImpl extends AbstractBillingExecutor
{

    /**
     * Instantiates a new billing soap executor impl.
     */
    public BillingSoapExecutorImpl()
    {
        super("");
    }


    /**
     * Invokes the billing via Soap call.
     *
     * @param runParams the run params
     * @return the billing response
     */
    private BillingResponse soapCallForBilling(String[] runParams)
    {
        Map<String, String> responseVar = Collections.emptyMap();
        try
        {
            String commandName = "";
            DataItem[] data = new DataItem[0];
            if (runParams != null && runParams.length > 2)
            {
                commandName = runParams[1];
                data = getDataItemsForSoapCall(runParams);
            }
            logger.debug("Billing Command to invoke :" + commandName);
            BillingWebService service = BillingServiceClient.getServiceInstance();
            BillingWebServiceResponse billingResponse = service.billingWebServiceCommand(commandName, data);
            logger.info(
                    "Billing return code : " + billingResponse.getReturncode() + "\n Billing return message : " + billingResponse.getReturnmessage());
            int response = GetterUtil.getInteger(billingResponse.getReturncode(), -1);
            if (response == 0)
            {
                responseVar = parseResponse(billingResponse);
            }
            return new BillingResponse(Integer.parseInt(billingResponse.getReturncode()), billingResponse.getReturnmessage(), responseVar);
        }
        catch (Exception e)
        {
            logger.error(e);
            return new BillingResponse(-1, e.getMessage(), responseVar);
        }
    }


    /**
     * Parses the response.
     *
     * @param billing_response the billing_response
     * @return the map
     */
    private Map<String, String> parseResponse(BillingWebServiceResponse billing_response)
    {
        return super.parseResponseFromStatusString(billing_response.getReturnmessage());
    }


    /**
     * Returns the data items which is used in Soap call for billing.
     *
     * @param runParams the run params
     * @return the data items for soap call
     */
    private DataItem[] getDataItemsForSoapCall(String[] runParams)
    {
        int dataItemLength = runParams.length - 2;
        DataItem[] data = new DataItem[dataItemLength];
        // In case of generation or regeneration of invoices, we pass the key-value pair
        // in a single JSON, which is why the data length check is there
        boolean isNewGenerateOrRegenerate = (runParams[1].equalsIgnoreCase("generateinvoice") || runParams[1].equalsIgnoreCase("regenerateinvoice"))
                && data.length == 1;
        for (int i = 2, itemIndex = 0; i < runParams.length; itemIndex++, i++)
        {
            String[] dataValue = runParams[i].split("=");
            if (dataValue.length >= 1)
            {
                String[] keyArray = dataValue[0].split("/");
                String key = keyArray[1];
                String value = "";
                if (dataValue.length > 1)
                {
                    value = isNewGenerateOrRegenerate ? dataValue[1] : dataValue[1].replace("\"", "").trim();
                }
                data[itemIndex] = new DataItem();
                data[itemIndex].setKey(key);
                data[itemIndex].setValue(value);
            }
        }
        logger.info("Key/values passed to billing server :" + Arrays.toString(data));
        return data;
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.billing.AbstractBillingExecutor#executeBillingWithoutRefresh(java.lang.
     * String, java.lang.String[])
     */
    @Override
    protected BillingResponse executeBillingWithoutRefresh(String subscriberId, String[] runParams)
    {
        return soapCallForBilling(runParams);
    }
}
