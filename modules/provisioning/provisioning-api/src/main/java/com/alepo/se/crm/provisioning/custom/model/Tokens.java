/*
 * Alepo Copyright
 */
package com.alepo.se.crm.provisioning.custom.model;

import com.liferay.petra.string.StringPool;


// TODO: Auto-generated Javadoc
/**
 * The class ProvisioningTokens provides information on provisioning tokens.
 */
public class Tokens
{

    /** The rating tokens. */
    private String ratingTokens = StringPool.BLANK;
    /** The subscription tokens. */
    private String subscriptionTokens = StringPool.BLANK;

    public String getPriorityTokens()
    {
        return priorityTokens;
    }


    public void setPriorityTokens(String priorityTokens)
    {
        this.priorityTokens = priorityTokens;
    }

    private String priorityTokens = StringPool.BLANK;

    /**
     * Instantiates a new provisioning token.
     * 
     * @param ratingTokens the rating tokens
     * @param subscriptionTokens the subscription tokens
     */
    public Tokens(String ratingTokens, String subscriptionTokens, String priorityTokens)
    {
        this.ratingTokens = ratingTokens;
        this.subscriptionTokens = subscriptionTokens;
        this.priorityTokens = priorityTokens;
    }


    public Tokens()
    {
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString()
    {
        return "{ ratingTokens=" + ratingTokens + ", subscriptionTokens=" + subscriptionTokens + ", priorityTokens=" + priorityTokens + " }";
    }


    /**
     * Returns the rating tokens.
     * 
     * @return the rating tokens
     */
    public String getRatingTokens()
    {
        return ratingTokens;
    }


    /**
     * Sets the rating tokens.
     * 
     * @param ratingTokens the new rating tokens
     */
    public void setRatingTokens(String ratingTokens)
    {
        this.ratingTokens = ratingTokens;
    }


    /**
     * Returns the subscription tokens.
     * 
     * @return the subscription tokens
     */
    public String getSubscriptionTokens()
    {
        return subscriptionTokens;
    }


    /**
     * Sets the subscription tokens.
     * 
     * @param subscriptionTokens the new subscription tokens
     */
    public void setSubscriptionTokens(String subscriptionTokens)
    {
        this.subscriptionTokens = subscriptionTokens;
    }
}
