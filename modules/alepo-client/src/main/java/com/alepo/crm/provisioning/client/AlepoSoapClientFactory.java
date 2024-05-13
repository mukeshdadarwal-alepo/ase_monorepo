package com.alepo.crm.provisioning.client;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class AlepoSoapClientFactory extends AbstractClientFactory
{

    Log logger = LogFactoryUtil.getLog(AlepoSoapClientFactory.class);
    private static AlepoSoapClientFactory factory_ = null;


    protected AlepoSoapClientFactory()
    {
    }


    public static synchronized AlepoSoapClientFactory getInstance()
    {
        if (factory_ == null)
        {
            factory_ = new AlepoSoapClientFactory();
        }
        return factory_;
    }


    public AlepoSoapClient getClient(String userId, String password)
    {
        AlepoSoapClient client = new AlepoSoapClient(userId, password);
        return client;
    }
}