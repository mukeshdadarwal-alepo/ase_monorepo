package com.alepo.crm.provisioning.rest.client;

import com.alepo.crm.provisioning.client.AbstractClientFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class AlepoRestClientFactory extends AbstractClientFactory
{

    static Log logger = LogFactoryUtil.getLog(AlepoRestClientFactory.class);
    private static AlepoRestClientFactory factory_ = null;


    protected AlepoRestClientFactory()
    {
    }


    public static synchronized AlepoRestClientFactory getInstance()
    {
        try
        {
            if (factory_ == null)
            {
                factory_ = new AlepoRestClientFactory();
            }
        }
        catch (Exception e)
        {
            logger.error("Error in getInstance : " + e);
        }
        return factory_;
    }


    public AlepoRESTClient getClient(String userId, String password, String clientName)
    {
        return this.getClient(userId, password, clientName, "auth2");
    }


    public AlepoRESTClient getClient(String userId, String password, String clientName, String authType)
    {
        AlepoRESTClient client = null;
        try
        {
            if ("Basic".equalsIgnoreCase(authType))
            {
                client = new AlepoRESTClient(userId, password, clientName, authType);
            }
            else
            {
                client = new AlepoRESTClient(userId, password, clientName);
            }
        }
        catch (Exception e)
        {
            logger.error("Error in getClient : " + e);
        }
        return client;
    }
}