package com.alepo.se.crm.subscriber.web;

import java.io.Serializable;


/**
 * Represents the configuration options for a service.
 *
 * This class holds the configuration details such as service name and display name, which
 * can be serialized for storage or transmission.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ServiceOptionConf implements Serializable
{

    private static final long serialVersionUID = 1L;
    private String serviceName;
    private String serviceOptionName;
    private String description;
    private long serviceIndex;
    private int purchaseOption;
    private int purchaseCount;
    private int availableCount;
    private long serviceOptionIndex;
    private String setupFeeInstalmentPeriod;
    private float setupFeeInEachInstallment;
    private String subscriptionType;
    private String serviceOptionCurrency;
    private String serviceOptionDeposit;
    private String autorenew;
    private String validity;
    private String enableWebCancel;
    private String setupFees;
    private String periodFees;
    private boolean titleChanged = false;
    private String serviceOptionDisplayName;
    private String serviceDisplayName;


    /**
     * Retrieves the name of the service.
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
     * Sets the name of the service.
     *
     * @param serviceName The name to be set for the service.
     *
     * @AIGeneratedComment.
     */
    public void setServiceName(String serviceName)
    {
        this.serviceName = serviceName;
    }


    /**
     * Retrieves the display name of the service.
     *
     * @return The display name of the service as a String.
     *
     * @AIGeneratedComment.
     */
    public String getServiceDisplayName()
    {
        return serviceDisplayName;
    }


    /**
     * Sets the display name for the service.
     *
     * @param serviceDisplayName The display name to be set for the service.
     *
     * @AIGeneratedComment.
     */
    public void setServiceDisplayName(String serviceDisplayName)
    {
        this.serviceDisplayName = serviceDisplayName;
    }


    /**
     * Retrieves the name of the service option.
     *
     * @return The service option name as a string.
     *
     * @AIGeneratedComment.
     */
    public String getServiceOptionName()
    {
        return serviceOptionName;
    }


    /**
     * Sets the name for the service option.
     *
     * @param serviceOptionName The name to be set for the service option.
     *
     * @AIGeneratedComment.
     */
    public void setServiceOptionName(String serviceOptionName)
    {
        this.serviceOptionName = serviceOptionName;
    }


    /**
     * Retrieves the display name of the service option.
     *
     * @return The service option display name as a string.
     *
     * @AIGeneratedComment.
     */
    public String getServiceOptionDisplayName()
    {
        return serviceOptionDisplayName;
    }


    /**
     * Sets the display name for the service option.
     *
     * @param serviceOptionDisplayName The display name to be set for the service option.
     *
     * @AIGeneratedComment.
     */
    public void setServiceOptionDisplayName(String serviceOptionDisplayName)
    {
        this.serviceOptionDisplayName = serviceOptionDisplayName;
    }


    /**
     * Retrieves the description of the current instance.
     *
     * @return The description as a string.
     *
     * @AIGeneratedComment.
     */
    public String getDescription()
    {
        return description;
    }


    /**
     * Sets the description for the current instance.
     *
     * @param description The text description to set.
     *
     * @AIGeneratedComment.
     */
    public void setDescription(String description)
    {
        this.description = description;
    }


    /**
     * Retrieves the period over which the setup fee is paid in instalments.
     *
     * @return The setup fee instalment period as a string.
     *
     * @AIGeneratedComment.
     */
    public String getSetupFeeInstalmentPeriod()
    {
        return setupFeeInstalmentPeriod;
    }


    /**
     * Sets the period over which the setup fee is to be paid in instalments.
     *
     * @param setupFeeInstalmentPeriod The period for setup fee instalments.
     *
     * @AIGeneratedComment.
     */
    public void setSetupFeeInstalmentPeriod(String setupFeeInstalmentPeriod)
    {
        this.setupFeeInstalmentPeriod = setupFeeInstalmentPeriod;
    }


    /**
     * Retrieves the subscription type for the current instance.
     *
     * @return The subscription type as a string.
     *
     * @AIGeneratedComment.
     */
    public String getSubscriptionType()
    {
        return subscriptionType;
    }


    /**
     * Sets the type of subscription.
     *
     * @param subscriptionType The type of subscription to be set.
     *
     * @AIGeneratedComment.
     */
    public void setSubscriptionType(String subscriptionType)
    {
        this.subscriptionType = subscriptionType;
    }


    /**
     * Checks if the title has been changed.
     *
     * @return True if the title has been changed, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isTitleChanged()
    {
        return titleChanged;
    }


    /**
     * Updates the title changed status.
     *
     * @param titleChanged The new status to indicate if the title has changed.
     *
     * @AIGeneratedComment.
     */
    public void setTitleChanged(boolean titleChanged)
    {
        this.titleChanged = titleChanged;
    }


    /**
     * Retrieves the currency code associated with a service option.
     *
     * @return The currency code as a string.
     *
     * @AIGeneratedComment.
     */
    public String getServiceOptionCurrency()
    {
        return serviceOptionCurrency;
    }


    /**
     * Sets the currency code for a service option.
     *
     * @param serviceOptionCurrency The currency code to be set for the service option.
     *
     * @AIGeneratedComment.
     */
    public void setServiceOptionCurrency(String serviceOptionCurrency)
    {
        this.serviceOptionCurrency = serviceOptionCurrency;
    }


    /**
     * Retrieves the auto-renewal status of a subscription service.
     *
     * @return The auto-renewal status as a string.
     *
     * @AIGeneratedComment.
     */
    public String getAutorenew()
    {
        return autorenew;
    }


    /**
     * Sets the auto-renewal status for a subscription service.
     *
     * @param autorenew The auto-renewal status as a string ('true' or 'false').
     *
     * @AIGeneratedComment.
     */
    public void setAutorenew(String autorenew)
    {
        this.autorenew = autorenew;
    }


    /**
     * Retrieves the validity period of an entity.
     *
     * @return The validity period as a string.
     *
     * @AIGeneratedComment.
     */
    public String getValidity()
    {
        return validity;
    }


    /**
     * Sets the validity period for an entity.
     *
     * @param validity The string representation of the validity period to be set.
     *
     * @AIGeneratedComment.
     */
    public void setValidity(String validity)
    {
        this.validity = validity;
    }


    /**
     * Retrieves the current web cancellation enablement status.
     *
     * @return A string representing the enablement status of web cancellation.
     *
     * @AIGeneratedComment.
     */
    public String getEnableWebCancel()
    {
        return enableWebCancel;
    }


    /**
     * Sets the option to allow web cancellation of a service.
     *
     * @param enableWebCancel The option to enable or disable web cancellation ('yes' to
     *            enable, 'no' to disable).
     *
     * @AIGeneratedComment.
     */
    public void setEnableWebCancel(String enableWebCancel)
    {
        this.enableWebCancel = enableWebCancel;
    }


    /**
     * Retrieves the index that uniquely identifies a service within the system.
     *
     * @return The unique index of the service.
     *
     * @AIGeneratedComment.
     */
    public long getServiceIndex()
    {
        return serviceIndex;
    }


    /**
     * Retrieves the amount of setup fee included in each installment for a service
     * option.
     *
     * @return The amount of setup fee included in each installment of the service option.
     *
     * @AIGeneratedComment.
     */
    public float getSetupFeeInEachInstallment()
    {
        return setupFeeInEachInstallment;
    }


    /**
     * Sets the amount of setup fee to be included in each installment for a service
     * option.
     *
     * @param setupFeeInEachInstallment The setup fee amount to include in each
     *            installment.
     *
     * @AIGeneratedComment.
     */
    public void setSetupFeeInEachInstallment(float setupFeeInEachInstallment)
    {
        this.setupFeeInEachInstallment = setupFeeInEachInstallment;
    }


    /**
     * Retrieves the deposit amount for a service option.
     *
     * @return The deposit amount of the service option.
     *
     * @AIGeneratedComment.
     */
    public String getServiceOptionDeposit()
    {
        return serviceOptionDeposit;
    }


    /**
     * Sets the deposit amount required for a service option.
     *
     * @param serviceOptionDeposit The deposit amount to set for the service option.
     *
     * @AIGeneratedComment.
     */
    public void setServiceOptionDeposit(String serviceOptionDeposit)
    {
        this.serviceOptionDeposit = serviceOptionDeposit;
    }


    /**
     * Retrieves the setup fees for a service option.
     *
     * @return The setup fees of the service option.
     *
     * @AIGeneratedComment.
     */
    public String getSetupFees()
    {
        return setupFees;
    }


    /**
     * Sets the setup fees for a service option.
     *
     * @param setupFees The setup fees to set for the service option.
     *
     * @AIGeneratedComment.
     */
    public void setSetupFees(String setupFees)
    {
        this.setupFees = setupFees;
    }


    /**
     * Retrieves the period fees for a service option.
     *
     * @return The period fees of the service option.
     *
     * @AIGeneratedComment.
     */
    public String getPeriodFees()
    {
        return periodFees;
    }


    /**
     * Sets the period fees for a service option.
     *
     * @param periodFees The period fees to set for the service option.
     *
     * @AIGeneratedComment.
     */
    public void setPeriodFees(String periodFees)
    {
        this.periodFees = periodFees;
    }


    /**
     * Assigns the index for the service.
     *
     * @param serviceIndex The index identifying the service.
     *
     * @AIGeneratedComment.
     */
    public void setServiceIndex(long serviceIndex)
    {
        this.serviceIndex = serviceIndex;
    }


    /**
     * Retrieves the current purchase option.
     *
     * @return The purchase option.
     *
     * @AIGeneratedComment.
     */
    public int getPurchaseOption()
    {
        return purchaseOption;
    }


    /**
     * Sets the purchase option.
     *
     * @param purchaseOption The purchase option to be set.
     *
     * @AIGeneratedComment.
     */
    public void setPurchaseOption(int purchaseOption)
    {
        this.purchaseOption = purchaseOption;
    }


    /**
     * Retrieves the count of purchases made.
     *
     * @return The number of purchases.
     *
     * @AIGeneratedComment.
     */
    public int getPurchaseCount()
    {
        return purchaseCount;
    }


    /**
     * Sets the count of purchases made.
     *
     * @param purchaseCount The number of purchases.
     *
     * @AIGeneratedComment.
     */
    public void setPurchaseCount(int purchaseCount)
    {
        this.purchaseCount = purchaseCount;
    }


    /**
     * Gets the index of the service option.
     *
     * @return The index identifying the service option.
     *
     * @AIGeneratedComment.
     */
    public long getServiceOptionIndex()
    {
        return serviceOptionIndex;
    }


    /**
     * Assigns the index of the service option.
     *
     * @param serviceOptionIndex The index identifying the service option.
     *
     * @AIGeneratedComment.
     */
    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        this.serviceOptionIndex = serviceOptionIndex;
    }


    /**
     * Retrieves the number of available items.
     *
     * @return The number of items currently available.
     *
     * @AIGeneratedComment.
     */
    public int getAvailableCount()
    {
        return availableCount;
    }


    /**
     * Sets the number of available items.
     *
     * @param availableCount The number of items that are currently available.
     *
     * @AIGeneratedComment.
     */
    public void setAvailableCount(int availableCount)
    {
        this.availableCount = availableCount;
    }


    /**
     * Returns a string representation of the object. This typically includes the object's
     * class name, along with its field values. This method is often used for logging and
     * debugging purposes.
     *
     * @return A string description of the object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return super.toString();
    }
}