package com.alepo.crm.provisioning.rest.client;

import com.alepo.crm.provisioning.client.AbstractClientFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The AlepoRestClientFactory class is responsible for creating instances of
 * AlepoRESTClient.
 *
 * This factory extends the AbstractClientFactory and provides methods to get instances of
 * AlepoRESTClient with various configurations. It follows the singleton pattern to ensure
 * that only one instance of the factory is used throughout the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AlepoRestClientFactory extends AbstractClientFactory
{

    static Log logger = LogFactoryUtil.getLog(AlepoRestClientFactory.class);
    private static AlepoRestClientFactory factory_ = null;


    /**
     * Protected constructor for AlepoRestClientFactory. It is protected to prevent
     * external instantiation and to support the singleton pattern. Only the factory
     * itself can instantiate this class.
     *
     * @AIGeneratedComment.
     */
    protected AlepoRestClientFactory()
    {
    }


    /**
     * Provides a global access point to the singleton instance of the
     * AlepoRestClientFactory. This method ensures that only one instance of the factory
     * is created and provides a synchronized mechanism to avoid concurrent instantiation
     * in a multi-threaded environment.
     *
     * @return The singleton instance of the AlepoRestClientFactory.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves an instance of AlepoRESTClient configured with the provided user
     * credentials. This method is an overloaded version that uses a default
     * authentication type.
     *
     * @param userId The user identifier used for authentication.
     * @param password The password associated with the user identifier for
     *            authentication.
     * @param clientName The name of the client for which the REST client is being
     *            created.
     * @return An instance of AlepoRESTClient configured with the provided user
     *         credentials.
     *
     * @AIGeneratedComment.
     */
    public AlepoRESTClient getClient(String userId, String password, String clientName)
    {
        return this.getClient(userId, password, clientName, "auth2");
    }


    /**
     * Retrieves an instance of AlepoRESTClient configured with the provided user
     * credentials and authentication type. This method is used to establish a connection
     * to the Alepo REST API with specific authentication details.
     *
     * @param userId The user identifier used for authentication.
     * @param password The password associated with the user identifier for
     *            authentication.
     * @param clientName The name of the client for which the REST client is being
     *            created.
     * @param authType The type of authentication to use (e.g., 'Basic', 'OAuth').
     * @return An instance of AlepoRESTClient configured with the provided authentication
     *         details.
     *
     * @AIGeneratedComment.
     */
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