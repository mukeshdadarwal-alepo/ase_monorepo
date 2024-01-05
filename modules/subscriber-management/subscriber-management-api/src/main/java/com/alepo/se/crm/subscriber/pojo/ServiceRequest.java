/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.pojo;

import com.liferay.portal.kernel.log.Log;

import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The Class ServiceRequest.
 */
public class ServiceRequest
{

    /** The service option name. */
    private String serviceOptionName;
    /** The service transaction index. */
    private String serviceTransactionIndex;
    /** The input data parameters. */
    private Map<String, String> inputDataParameters;
    /** The service name. */
    private String serviceName;
    /** The event type. */
    private int eventType;
    /** The purchase option. */
    // this two field is used in sorting list
    private int purchaseOption;
    private String provideTokens;
    private String requiredTokens;
    private String disallowedTokens;


    /**
     * Gets the service name.
     *
     * @return the service name
     */
    public String getServiceName()
    {
        return serviceName;
    }


    /**
     * Gets the purchase option.
     *
     * @return the purchase option
     */
    public int getPurchaseOption()
    {
        return purchaseOption;
    }


    /**
     * Sets the purchase option.
     *
     * @param purchaseOption the new purchase option
     */
    public void setPurchaseOption(int purchaseOption)
    {
        this.purchaseOption = purchaseOption;
    }


    /**
     * Creates the service request from the incoming request.
     *
     * @return the service request
     */
    public static ServiceRequest createServiceRequest()
    {
        return new ServiceRequest();
    }


    /**
     * Sets the service name.
     *
     * @param serviceName the new service name
     */
    public void setServiceName(String serviceName)
    {
        this.serviceName = serviceName;
    }


    /**
     * Gets the service option name.
     *
     * @return the service option name
     */
    public String getServiceOptionName()
    {
        return serviceOptionName;
    }


    /**
     * Sets the service option name.
     *
     * @param serviceOptionName the new service option name
     */
    public void setServiceOptionName(String serviceOptionName)
    {
        this.serviceOptionName = serviceOptionName;
    }


    /**
     * Gets the service transaction index.
     *
     * @return the service transaction index
     */
    public String getServiceTransactionIndex()
    {
        return serviceTransactionIndex;
    }


    /**
     * Sets the service transaction index.
     *
     * @param serviceTransactionIndex the new service transaction index
     */
    public void setServiceTransactionIndex(String serviceTransactionIndex)
    {
        this.serviceTransactionIndex = serviceTransactionIndex;
    }


    /**
     * Gets the input data parameters.
     *
     * @return the input data parameters
     */
    public Map<String, String> getInputDataParameters()
    {
        return inputDataParameters;
    }


    /**
     * Sets the input data parameters.
     *
     * @param inputDataParameters the input data parameters
     */
    public void setInputDataParameters(Map<String, String> inputDataParameters)
    {
        this.inputDataParameters = inputDataParameters;
    }


    /**
     * Gets the event type.
     *
     * @return the event type
     */
    public int getEventType()
    {
        return eventType;
    }


    /**
     * Sets the event type.
     *
     * @param eventType the new event type
     */
    public void setEventType(int eventType)
    {
        this.eventType = eventType;
    }


    public String getRequiredTokens()
    {
        return requiredTokens;
    }


    public void setRequiredTokens(String requiredTokens)
    {
        this.requiredTokens = requiredTokens;
    }


    public String getDisallowedTokens()
    {
        return disallowedTokens;
    }


    public void setDisallowedTokens(String disallowedTokens)
    {
        this.disallowedTokens = disallowedTokens;
    }


    /**
     * Log.
     *
     * @param logger the logger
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


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString()
    {
        return "ServiceRequest [serviceOptionName=" + serviceOptionName + ", serviceTransactionIndex=" + serviceTransactionIndex
                + ", inputDataParameters=" + inputDataParameters + ", serviceName=" + serviceName + ", eventType=" + eventType + ", purchaseOption="
                + purchaseOption + "]";
    }


    public String getProvideTokens()
    {
        return provideTokens;
    }


    public void setProvideTokens(String provideTokens)
    {
        this.provideTokens = provideTokens;
    }
}