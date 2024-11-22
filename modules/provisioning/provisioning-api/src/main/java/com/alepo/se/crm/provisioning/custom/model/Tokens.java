package com.alepo.se.crm.provisioning.custom.model;

import com.liferay.petra.string.StringPool;


/**
 * The Tokens class represents a container for various types of tokens used within a
 * system, such as rating tokens, subscription tokens, and priority tokens. This class
 * provides a structured way to store and manage these tokens, which can be used for
 * various purposes like authorization, pricing, and service prioritization.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class Tokens
{

    private String ratingTokens = StringPool.BLANK;
    private String subscriptionTokens = StringPool.BLANK;


    /**
     * Retrieves the priority tokens associated with this instance. Priority tokens are
     * typically used to determine the precedence of certain operations or services.
     *
     * @return The priority tokens as a String.
     *
     * @AIGeneratedComment.
     */
    public String getPriorityTokens()
    {
        return priorityTokens;
    }


    /**
     * Sets the priority tokens for this instance. This method is used to update the
     * priority tokens that may be used for prioritizing certain operations or services.
     *
     * @param priorityTokens The new priority tokens to be set.
     *
     * @AIGeneratedComment.
     */
    public void setPriorityTokens(String priorityTokens)
    {
        this.priorityTokens = priorityTokens;
    }

    private String priorityTokens = StringPool.BLANK;


    /**
     * Constructs a new Tokens instance with specified values for rating, subscription,
     * and priority tokens. This constructor is used when all token values are known at
     * the time of object creation.
     *
     * @param ratingTokens Initial value for rating tokens.
     * @param subscriptionTokens Initial value for subscription tokens.
     * @param priorityTokens Initial value for priority tokens.
     *
     * @AIGeneratedComment.
     */
    public Tokens(String ratingTokens, String subscriptionTokens, String priorityTokens)
    {
        this.ratingTokens = ratingTokens;
        this.subscriptionTokens = subscriptionTokens;
        this.priorityTokens = priorityTokens;
    }


    /**
     * Default constructor for the Tokens class. Initializes a new instance of the Tokens
     * class without setting any token values. All tokens are set to their default state.
     *
     * @AIGeneratedComment.
     */
    public Tokens()
    {
    }


    /**
     * Provides a string representation of the Tokens instance. This representation
     * includes all token information, such as rating, subscription, and priority tokens,
     * formatted as a String.
     *
     * @return A string representation of the Tokens instance.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "{ ratingTokens=" + ratingTokens + ", subscriptionTokens=" + subscriptionTokens + ", priorityTokens=" + priorityTokens + " }";
    }


    /**
     * Retrieves the rating tokens associated with this instance. Rating tokens are used
     * for service rating and may influence pricing models.
     *
     * @return The rating tokens as a String.
     *
     * @AIGeneratedComment.
     */
    public String getRatingTokens()
    {
        return ratingTokens;
    }


    /**
     * Sets the rating tokens for this instance. This method is used to update the rating
     * tokens that may be used for rating or pricing services.
     *
     * @param ratingTokens The new rating tokens to be set.
     *
     * @AIGeneratedComment.
     */
    public void setRatingTokens(String ratingTokens)
    {
        this.ratingTokens = ratingTokens;
    }


    /**
     * Retrieves the subscription tokens associated with this instance. The subscription
     * tokens are typically used in the context of subscription management and
     * authorization processes.
     *
     * @return The subscription tokens as a String.
     *
     * @AIGeneratedComment.
     */
    public String getSubscriptionTokens()
    {
        return subscriptionTokens;
    }


    /**
     * Sets the subscription tokens for this instance. This method is used to update the
     * subscription tokens that may be used for managing subscription-related operations.
     *
     * @param subscriptionTokens The new subscription tokens to be set.
     *
     * @AIGeneratedComment.
     */
    public void setSubscriptionTokens(String subscriptionTokens)
    {
        this.subscriptionTokens = subscriptionTokens;
    }
}
