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


/**
 * Implements the billing process via SOAP calls. This class extends
 * AbstractBillingExecutor and provides a concrete implementation for executing billing
 * operations using SOAP web services. It manages the construction and sending of SOAP
 * requests, as well as the handling of responses.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BillingSoapExecutorImpl extends AbstractBillingExecutor
{

    /**
     * Constructor for BillingSoapExecutorImpl. Initializes a new instance of the
     * BillingSoapExecutorImpl class, setting up any necessary resources or configurations
     * for SOAP execution.
     *
     * @AIGeneratedComment.
     */
    public BillingSoapExecutorImpl()
    {
        super("");
    }


    /**
     * Performs a SOAP call to initiate the billing process with the given parameters.
     * This method constructs the necessary SOAP request, sends it to the billing service,
     * and captures the response.
     *
     * @param runParams Parameters required to execute the SOAP call for billing.
     * @return A BillingResponse object encapsulating the result of the SOAP call.
     *
     * @AIGeneratedComment.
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
     * Parses the response received from the billing web service. This method extracts key
     * information from the BillingWebServiceResponse object and maps it into a more
     * accessible format.
     *
     * @param billing_response The response object received from the billing web service
     *            after a SOAP call.
     * @return A map containing the parsed data with keys and values extracted from the
     *         response.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> parseResponse(BillingWebServiceResponse billing_response)
    {
        return super.parseResponseFromStatusString(billing_response.getReturnmessage());
    }


    /**
     * Retrieves an array of DataItem objects for making a SOAP call based on the provided
     * parameters. This method formats the run parameters into a suitable structure for
     * the SOAP request.
     *
     * @param runParams Parameters to be used for constructing DataItems for the SOAP
     *            call.
     * @return An array of DataItem objects representing the data to be sent in the SOAP
     *         request.
     *
     * @AIGeneratedComment.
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


    /**
     * Executes the billing process for a subscriber without triggering a data refresh.
     * This method is useful when the subscriber's data is already up-to-date and only the
     * billing operation needs to be performed.
     *
     * @param subscriberId The unique identifier of the subscriber to be billed.
     * @param runParams Parameters required to execute the billing process.
     * @return A BillingResponse object containing the outcome of the billing operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected BillingResponse executeBillingWithoutRefresh(String subscriberId, String[] runParams)
    {
        return soapCallForBilling(runParams);
    }
}
