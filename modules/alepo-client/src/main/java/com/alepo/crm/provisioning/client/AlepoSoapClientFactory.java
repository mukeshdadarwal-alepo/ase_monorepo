package com.alepo.crm.provisioning.client;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The AlepoSoapClientFactory class is responsible for creating instances of
 * AlepoSoapClient. It extends AbstractClientFactory to provide SOAP client instances that
 * are configured to communicate with the Alepo system. The factory ensures that all
 * clients are created with consistent configurations and manages their lifecycle.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AlepoSoapClientFactory extends AbstractClientFactory
{

    Log logger = LogFactoryUtil.getLog(AlepoSoapClientFactory.class);
    private static AlepoSoapClientFactory factory_ = null;


    /**
     * Protected constructor for AlepoSoapClientFactory. This constructor is protected to
     * prevent direct instantiation from outside the class, supporting the Singleton
     * pattern. It initializes any necessary internal data structures or configurations
     * needed for the factory operation.
     *
     * @AIGeneratedComment.
     */
    protected AlepoSoapClientFactory()
    {
    }


    /**
     * Provides a singleton instance of the AlepoSoapClientFactory. This method ensures
     * that only one instance of the factory is created and used throughout the
     * application, following the Singleton design pattern. This is used to manage the
     * creation of AlepoSoapClient instances efficiently.
     *
     * @return The singleton instance of AlepoSoapClientFactory.
     *
     * @AIGeneratedComment.
     */
    public static synchronized AlepoSoapClientFactory getInstance()
    {
        if (factory_ == null)
        {
            factory_ = new AlepoSoapClientFactory();
        }
        return factory_;
    }


    /**
     * Retrieves an AlepoSoapClient instance configured with the provided user
     * credentials. This method is used to establish a connection to the Alepo system with
     * specific user access rights. The client is configured with the userId and password
     * and is ready to interact with the Alepo Web Services API.
     *
     * @param userId The user identifier to authenticate the SOAP client.
     * @param password The password associated with the userId for authentication.
     * @return An instance of AlepoSoapClient configured with the provided credentials.
     *
     * @AIGeneratedComment.
     */
    public AlepoSoapClient getClient(String userId, String password)
    {
        AlepoSoapClient client = new AlepoSoapClient(userId, password);
        return client;
    }
}