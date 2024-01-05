package com.alepo.se.crm.subscriber.pojo;

import java.util.Date;


public class RefillBank
{

    private double balance = 0;
    private double creditLimit = 0;
    private int isUnlimited = 0;
    private String validityUnit = "seconds";
    private long validity = 0;
    private long subscriptionIndex;
    private String crmSystemId;
    private long servicesTransactionIndex;
    private String bankName;
    private Date contexDate;
    private boolean maxValidity = true;
    private String serviceIdentifierName;
    private String serviceIdentifierValue;
    private Date fixedStartDate;
    private Date fixedValidityDate;
    private String features;


    public String getServiceIdentifierName()
    {
        return serviceIdentifierName;
    }


    public void setServiceIdentifierName(String serviceIdentifierName)
    {
        this.serviceIdentifierName = serviceIdentifierName;
    }


    public String getServiceIdentifierValue()
    {
        return serviceIdentifierValue;
    }


    public void setServiceIdentifierValue(String serviceIdentifierValue)
    {
        this.serviceIdentifierValue = serviceIdentifierValue;
    }


    public boolean isMaxValidity()
    {
        return maxValidity;
    }


    public void setMaxValidity(boolean maxValidity)
    {
        this.maxValidity = maxValidity;
    }


    public String getBankName()
    {
        return bankName;
    }


    public Date getContexDate()
    {
        return contexDate;
    }


    public void setContexDate(Date contexDate)
    {
        this.contexDate = contexDate;
    }


    public void setBankName(String bankName)
    {
        this.bankName = bankName;
    }


    public double getBalance()
    {
        return balance;
    }


    public void setBalance(double balance)
    {
        this.balance = balance;
    }


    public double getCreditLimit()
    {
        return creditLimit;
    }


    public void setCreditLimit(double creditLimit)
    {
        this.creditLimit = creditLimit;
    }


    public int getIsUnlimited()
    {
        return isUnlimited;
    }


    public void setIsUnlimited(int isUnlimited)
    {
        this.isUnlimited = isUnlimited;
    }


    public String getValidityUnit()
    {
        return validityUnit;
    }


    public void setValidityUnit(String validityUnit)
    {
        this.validityUnit = validityUnit;
    }


    public long getValidity()
    {
        return validity;
    }


    public void setValidity(long validity)
    {
        this.validity = validity;
    }


    public long getSubscriptionIndex()
    {
        return subscriptionIndex;
    }


    public void setSubscriptionIndex(long subscriptionIndex)
    {
        this.subscriptionIndex = subscriptionIndex;
    }


    public String getCrmSystemId()
    {
        return crmSystemId;
    }


    public void setCrmSystemId(String crmSystemId)
    {
        this.crmSystemId = crmSystemId;
    }


    public long getServicesTransactionIndex()
    {
        return servicesTransactionIndex;
    }


    public void setServicesTransactionIndex(long servicesTransactionIndex)
    {
        this.servicesTransactionIndex = servicesTransactionIndex;
    }


    @Override
    public String toString()
    {
        return "RefillBank [balance=" + balance + ", creditLimit=" + creditLimit + ", isUnlimited=" + isUnlimited + ", validityUnit=" + validityUnit
                + ", validity=" + validity + ", subscriptionIndex=" + subscriptionIndex + ", crmSystemId=" + crmSystemId
                + ", servicesTransactionIndex=" + servicesTransactionIndex + ", bankName=" + bankName + ", contexDate=" + contexDate
                + ", maxValidity=" + maxValidity + ", serviceIdentifierName=" + serviceIdentifierName + ", serviceIdentifierValue="
                + serviceIdentifierValue + ", features=" + features +  "]";
    }


    public Date getFixedValidityDate()
    {
        return fixedValidityDate;
    }


    public void setFixedValidityDate(Date fixedValidityDate)
    {
        this.fixedValidityDate = fixedValidityDate;
    }


    public Date getFixedStartDate()
    {
        return fixedStartDate;
    }


    public void setFixedStartDate(Date fixedStartDate)
    {
        this.fixedStartDate = fixedStartDate;
    }


    public String getFeatures()
    {
        return features;
    }


    public void setFeatures(String features)
    {
        this.features = features;
    }
}
