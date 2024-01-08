/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.billing.client;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

import javax.xml.rpc.ServiceException;

import org.apache.axis.client.Stub;
import org.apache.commons.lang.StringUtils;

import com.alepo.billing.client.AlepoBillingWebServiceLocator;
import com.alepo.billing.client.BillingWebService;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


// TODO: Auto-generated Javadoc
/**
 * The class BillingServiceClient is used to communicate with web services and process the requests related to billing.
 */
public final class BillingServiceClient
{

    /** The service instance. */
    private static BillingWebService serviceInstance = null;
    private static AlepoBillingWebServiceLocator locator = new AlepoBillingWebServiceLocator();
    
    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(BillingServiceClient.class);


    /**
     * Instantiates a new billing service client.
     */
    private BillingServiceClient()
    {
    }


    /**
     * Returns the service instance.
     *
     * @return the service instance
     */
    public static BillingWebService getServiceInstance()
    {        
        String soapBillingUrl = getURLForSoapBilling();
        try
        {
            serviceInstance = locator.getAlepo(new URL(soapBillingUrl));
            ((Stub) serviceInstance).setTimeout(GetterUtil.getInteger(ConfUtil.get("SOAPClientTimeout"), 5000));
        }
        catch (MalformedURLException e)
        {
            logger.debug(e);
            logger.error(e.getMessage());
        }
        catch (ServiceException e)
        {
            logger.debug(e);
            logger.error(e.getMessage());
        }
        return serviceInstance;
    }


    /**
     * Returns the billing url invoked by Soap call.
     *
     * @return the URL for soap billing
     */
    public static String getURLForSoapBilling()
    {
        String soapBillingUrl = "";
        Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[Billing]", "rbs.conf");
        if (configMap != null && StringUtils.isNotEmpty(configMap.get("BillingSoapUrl")))
        {
            soapBillingUrl = configMap.get("BillingSoapUrl");
        }
        logger.debug("Bill SOAP Server URL :" + soapBillingUrl);
        return soapBillingUrl;
    }
}
