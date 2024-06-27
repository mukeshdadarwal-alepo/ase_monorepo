package com.alepo.se.crm.subscriber.activity.billing.client;

import com.alepo.billing.client.AlepoBillingWebServiceLocator;
import com.alepo.billing.client.BillingWebService;
import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

import javax.xml.rpc.ServiceException;

import org.apache.axis.client.Stub;
import org.apache.commons.lang.StringUtils;


/**
 * Provides static methods to interact with the Alepo billing web service.
 *
 * This final class includes methods to get service instances and service URLs, and is not
 * intended to be instantiated or subclassed.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class BillingServiceClient
{

    /**
     * Static instance of AlepoBillingWebServiceLocator to locate the billing web service.
     *
     * This locator is used throughout the BillingServiceClient class to access the
     * billing web service.
     *
     * @AIGeneratedComment.
     */
    private static BillingWebService serviceInstance = null;
    private static AlepoBillingWebServiceLocator locator = new AlepoBillingWebServiceLocator();
    private static Log logger = LogFactoryUtil.getLog(BillingServiceClient.class);


    /**
     * Private constructor to prevent instantiation of this utility class.
     *
     * The BillingServiceClient class is designed to provide static utility methods and
     * should not be instantiated.
     *
     * @AIGeneratedComment.
     */
    private BillingServiceClient()
    {
    }


    /**
     * Provides a singleton instance of the BillingWebService.
     *
     * This method ensures that only one instance of the BillingWebService is created,
     * following the singleton design pattern.
     *
     * @return An instance of BillingWebService.
     *
     * @AIGeneratedComment.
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
     * Retrieves the URL configured for the SOAP billing service.
     *
     * @return The URL string for the SOAP billing service endpoint.
     *
     * @AIGeneratedComment.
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
