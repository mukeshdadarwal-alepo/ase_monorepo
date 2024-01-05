package com.alepo.se.crm.subscriber.web;

import java.io.Serializable;


public class ServiceOptionConf implements Serializable
{

    /**
     * 
     */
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
    private float serviceOptionDeposit;
    private String autorenew;
    private String validity;
    private String enableWebCancel;
    private float setupFees;
    private float periodFees;
    private boolean titleChanged = false;
    private String serviceOptionDisplayName;
    private String serviceDisplayName;


    public String getServiceName()
    {
        return serviceName;
    }


    public void setServiceName(String serviceName)
    {
        this.serviceName = serviceName;
    }

    public String getServiceDisplayName(){
        return serviceDisplayName;
    }

    public void setServiceDisplayName(String serviceDisplayName){
        this.serviceDisplayName = serviceDisplayName;
    }


    public String getServiceOptionName()
    {
        return serviceOptionName;
    }


    public void setServiceOptionName(String serviceOptionName)
    {
        this.serviceOptionName = serviceOptionName;
    }

    public String getServiceOptionDisplayName(){
        return serviceOptionDisplayName;
    }

    public void setServiceOptionDisplayName(String serviceOptionDisplayName){
        this.serviceOptionDisplayName = serviceOptionDisplayName;
    }


    public String getDescription()
    {
        return description;
    }


    public void setDescription(String description)
    {
        this.description = description;
    }


    public String getSetupFeeInstalmentPeriod()
    {
        return setupFeeInstalmentPeriod;
    }


    public void setSetupFeeInstalmentPeriod(String setupFeeInstalmentPeriod)
    {
        this.setupFeeInstalmentPeriod = setupFeeInstalmentPeriod;
    }


    @Override
    public String toString()
    {
        // TODO Auto-generated method stub
        return super.toString();
    }


    public String getSubscriptionType()
    {
        return subscriptionType;
    }


    public void setSubscriptionType(String subscriptionType)
    {
        this.subscriptionType = subscriptionType;
    }


    public boolean isTitleChanged()
    {
        return titleChanged;
    }


    public void setTitleChanged(boolean titleChanged)
    {
        this.titleChanged = titleChanged;
    }


    public String getServiceOptionCurrency()
    {
        return serviceOptionCurrency;
    }


    public void setServiceOptionCurrency(String serviceOptionCurrency)
    {
        this.serviceOptionCurrency = serviceOptionCurrency;
    }


    public String getAutorenew()
    {
        return autorenew;
    }


    public void setAutorenew(String autorenew)
    {
        this.autorenew = autorenew;
    }


    public String getValidity()
    {
        return validity;
    }


    public void setValidity(String validity)
    {
        this.validity = validity;
    }


    public String getEnableWebCancel()
    {
        return enableWebCancel;
    }


    public void setEnableWebCancel(String enableWebCancel)
    {
        this.enableWebCancel = enableWebCancel;
    }


    public long getServiceIndex()
    {
        return serviceIndex;
    }


    
    public float getSetupFeeInEachInstallment()
    {
        return setupFeeInEachInstallment;
    }


    
    public void setSetupFeeInEachInstallment(float setupFeeInEachInstallment)
    {
        this.setupFeeInEachInstallment = setupFeeInEachInstallment;
    }


    
    public float getServiceOptionDeposit()
    {
        return serviceOptionDeposit;
    }


    
    public void setServiceOptionDeposit(float serviceOptionDeposit)
    {
        this.serviceOptionDeposit = serviceOptionDeposit;
    }


    
    public float getSetupFees()
    {
        return setupFees;
    }


    
    public void setSetupFees(float setupFees)
    {
        this.setupFees = setupFees;
    }


    
    public float getPeriodFees()
    {
        return periodFees;
    }


    
    public void setPeriodFees(float periodFees)
    {
        this.periodFees = periodFees;
    }


    public void setServiceIndex(long serviceIndex)
    {
        this.serviceIndex = serviceIndex;
    }


    public int getPurchaseOption()
    {
        return purchaseOption;
    }


    public void setPurchaseOption(int purchaseOption)
    {
        this.purchaseOption = purchaseOption;
    }


    public int getPurchaseCount()
    {
        return purchaseCount;
    }


    public void setPurchaseCount(int purchaseCount)
    {
        this.purchaseCount = purchaseCount;
    }


    public long getServiceOptionIndex()
    {
        return serviceOptionIndex;
    }


    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        this.serviceOptionIndex = serviceOptionIndex;
    }


    public int getAvailableCount()
    {
        return availableCount;
    }


    public void setAvailableCount(int availableCount)
    {
        this.availableCount = availableCount;
    }
}