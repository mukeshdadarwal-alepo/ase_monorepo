package com.alepo.se.crm.subscriber.pojo;

import com.liferay.portal.kernel.log.Log;

import java.util.Map;


/**
 * Represents a request for a particular service within the system.
 *
 * The ServiceRequest class encapsulates all the information necessary to process a
 * service request, including identification, parameters, and any additional metadata. It
 * serves as a data transfer object between different layers of the application, such as
 * the presentation layer and the service layer.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ServiceRequest
{

    private String serviceOptionName;
    private String serviceTransactionIndex;
    private Map<String, String> inputDataParameters;
    private String serviceName;
    private int eventType;
    // this two field is used in sorting list
    private int purchaseOption;
    private String provideTokens;
    private String requiredTokens;
    private String disallowedTokens;
    private long serviceIndex;
    private long serviceOptionIndex;


    /**
     * Retrieves the name of the service associated with this request. This method returns
     * the service name that uniquely identifies the service within the system, which can
     * be used for logging, monitoring, or routing purposes.
     *
     * @return The name of the service as a String.
     *
     * @AIGeneratedComment.
     */
    public String getServiceName()
    {
        return serviceName;
    }


    /**
     * Retrieves the purchase option for the service request.
     *
     * This method returns the purchase option that has been set for the service request.
     * It indicates the nature of the purchase being requested (e.g., one-time,
     * subscription).
     *
     * @return The purchase option of the service request.
     *
     * @AIGeneratedComment.
     */
    public int getPurchaseOption()
    {
        return purchaseOption;
    }


    /**
     * Sets the purchase option for the service request.
     *
     * This method defines the purchase option associated with the service request. The
     * purchase option indicates the type of purchase (e.g., one-time, subscription) that
     * is being made.
     *
     * @param purchaseOption The purchase option to set for this service request.
     *
     * @AIGeneratedComment.
     */
    public void setPurchaseOption(int purchaseOption)
    {
        this.purchaseOption = purchaseOption;
    }


    /**
     * Factory method for creating a new ServiceRequest instance.
     *
     * This static method initializes and returns a new instance of ServiceRequest. It is
     * used when a new service request needs to be created from scratch.
     *
     * @return A new instance of ServiceRequest.
     *
     * @AIGeneratedComment.
     */
    public static ServiceRequest createServiceRequest()
    {
        return new ServiceRequest();
    }


    /**
     * Specifies the name of the service to be requested.
     *
     * This method sets the name of the service that the request is targeting. The service
     * name is used to identify which service should be executed in response to the
     * request.
     *
     * @param serviceName The name of the service to set for this request.
     *
     * @AIGeneratedComment.
     */
    public void setServiceName(String serviceName)
    {
        this.serviceName = serviceName;
    }


    /**
     * Gets the name of the service option for the request.
     *
     * This method retrieves the name of the service option that has been set for the
     * service request. The option name is used to determine the specific variant of
     * service to be provided.
     *
     * @return The service option name.
     *
     * @AIGeneratedComment.
     */
    public String getServiceOptionName()
    {
        return serviceOptionName;
    }


    /**
     * Sets the name of the service option for the request.
     *
     * This method updates the service option name, which represents a specific
     * configuration or variant of the service that is requested. It is used to tailor the
     * service processing to the selected option.
     *
     * @param serviceOptionName The name of the service option to set.
     *
     * @AIGeneratedComment.
     */
    public void setServiceOptionName(String serviceOptionName)
    {
        this.serviceOptionName = serviceOptionName;
    }


    /**
     * Retrieves the service transaction index.
     *
     * This method returns the unique transaction index associated with the service
     * request. The index is used to identify and track the transaction in logs and
     * monitoring systems.
     *
     * @return The service transaction index.
     *
     * @AIGeneratedComment.
     */
    public String getServiceTransactionIndex()
    {
        return serviceTransactionIndex;
    }


    /**
     * Assigns a transaction index to the service request.
     *
     * This method sets the unique identifier used to track the transaction associated
     * with the service request. It is typically used for logging and monitoring purposes.
     *
     * @param serviceTransactionIndex The unique transaction index to set for this service
     *            request.
     *
     * @AIGeneratedComment.
     */
    public void setServiceTransactionIndex(String serviceTransactionIndex)
    {
        this.serviceTransactionIndex = serviceTransactionIndex;
    }


    /**
     * Retrieves the map of input data parameters.
     *
     * This method returns the current set of input data parameters associated with the
     * service request. These parameters are key-value pairs that provide necessary data
     * for service processing.
     *
     * @return The map of input data parameters.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getInputDataParameters()
    {
        return inputDataParameters;
    }


    /**
     * Sets the input data parameters map with the provided values.
     *
     * This method allows for updating the input parameters that might be used during the
     * service request processing. The parameters are key-value pairs representing
     * specific data needed for the service execution.
     *
     * @param inputDataParameters The map of input data parameters to set.
     *
     * @AIGeneratedComment.
     */
    public void setInputDataParameters(Map<String, String> inputDataParameters)
    {
        this.inputDataParameters = inputDataParameters;
    }


    /**
     * Retrieves the event type identifier for this entity. This identifier can be used to
     * determine the category of events associated with the entity, aiding in event
     * handling and processing.
     *
     * @return An integer representing the event type of this entity.
     *
     * @AIGeneratedComment.
     */
    public int getEventType()
    {
        return eventType;
    }


    /**
     * Sets the event type identifier for this entity. The event type can be used to
     * categorize the kind of events this entity is related to, which can be useful in
     * event handling and dispatching.
     *
     * @param eventType An integer representing the event type.
     *
     * @AIGeneratedComment.
     */
    public void setEventType(int eventType)
    {
        this.eventType = eventType;
    }


    /**
     * Retrieves the tokens that are required by this entity. These tokens represent the
     * essential conditions or capabilities needed for the entity's operation and can be
     * used to verify that all prerequisites are met.
     *
     * @return A string containing the required tokens for this entity.
     *
     * @AIGeneratedComment.
     */
    public String getRequiredTokens()
    {
        return requiredTokens;
    }


    /**
     * Assigns the tokens that are required for this entity to operate. These tokens
     * typically represent necessary conditions or capabilities that must be present for
     * the entity to function properly.
     *
     * @param requiredTokens A string of the tokens deemed necessary for the entity.
     *
     * @AIGeneratedComment.
     */
    public void setRequiredTokens(String requiredTokens)
    {
        this.requiredTokens = requiredTokens;
    }


    /**
     * Retrieves the set of tokens that are disallowed for this entity. These tokens are
     * used to enforce constraints on the actions or events the entity is forbidden from
     * engaging in or responding to.
     *
     * @return A string containing the disallowed tokens for this entity.
     *
     * @AIGeneratedComment.
     */
    public String getDisallowedTokens()
    {
        return disallowedTokens;
    }


    /**
     * Specifies tokens that are not permitted for this entity. These tokens may represent
     * actions or events that this entity should not engage in or respond to. Setting
     * these helps enforce certain rules or constraints.
     *
     * @param disallowedTokens A string containing the tokens that are to be disallowed.
     *
     * @AIGeneratedComment.
     */
    public void setDisallowedTokens(String disallowedTokens)
    {
        this.disallowedTokens = disallowedTokens;
    }


    /**
     * Logs the current state or event associated with this entity using the provided
     * logging framework. This method is typically used to record significant events or
     * changes in state for audit or debugging purposes.
     *
     * @param logger The logging framework where the log will be recorded.
     *
     * @AIGeneratedComment.
     */
    public void log(Log logger)
    {
        StringBuffer buff = new StringBuffer("\n----- Service details --------");
        buff.append("\nService Name=" + this.serviceName);
        buff.append("\nServiceOption Name=" + this.serviceOptionName);
        if (this.eventType != 1)
        {
            buff.append("\n ServiceTransactionIndex=" + this.serviceTransactionIndex);
        }
        buff.append("\nService parameters :: ");
        for (Map.Entry<String, String> mapEntry : getInputDataParameters().entrySet())
        {
            if (!String.valueOf(mapEntry.getValue()).equals(" ") && !String.valueOf(mapEntry.getValue()).equals("null"))
            {
                buff.append("\n" + mapEntry.getKey() + "=" + mapEntry.getValue());
            }
        }
        buff.append("\n--------------------------------");
        logger.info(buff.toString());
    }


    /**
     * Provides a string representation of the current state of the object, including all
     * relevant fields. This can be used for logging or debugging purposes to get a quick
     * textual snapshot of the object's state.
     *
     * @return A string representation of the object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "ServiceRequest [serviceOptionName=" + serviceOptionName + ", serviceTransactionIndex=" + serviceTransactionIndex
                + ", inputDataParameters=" + inputDataParameters + ", serviceName=" + serviceName + ", eventType=" + eventType + ", purchaseOption="
                + purchaseOption + "]";
    }


    /**
     * Retrieves the tokens that this entity provides. These tokens can be used to query
     * the type of events or actions the entity is associated with.
     *
     * @return A string containing the tokens this entity provides.
     *
     * @AIGeneratedComment.
     */
    public String getProvideTokens()
    {
        return provideTokens;
    }


    /**
     * Sets the tokens that this entity will provide. These tokens are used to identify
     * specific types of events or actions that this entity is capable of generating or
     * responding to.
     *
     * @param provideTokens A string representation of the tokens to be provided.
     *
     * @AIGeneratedComment.
     */
    public void setProvideTokens(String provideTokens)
    {
        this.provideTokens = provideTokens;
    }


    /**
     * Sets the service index value.
     *
     * @param serviceIndex the service index to set
     */
    public void setServiceIndex(long serviceIndex)
    {
        this.serviceIndex = serviceIndex;
    }


    /**
     * Gets the service index value.
     *
     * @return the current service index
     */
    public long getServiceIndex()
    {
        return serviceIndex;
    }


    /**
     * Sets the service option index value.
     *
     * @param serviceOptionIndex the service option index to set
     */
    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        this.serviceOptionIndex = serviceOptionIndex;
    }


    /**
     * Gets the service option index value.
     *
     * @return the current service option index
     */
    public long getServiceOptionIndex()
    {
        return serviceOptionIndex;
    }
}