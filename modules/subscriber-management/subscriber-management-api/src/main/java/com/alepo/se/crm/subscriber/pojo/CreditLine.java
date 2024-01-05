package com.alepo.se.crm.subscriber.pojo;

import java.util.Date;


public class CreditLine
{

    private String bankName;
    private double fee;
    private long duration;
    private String durationUnit;
    private String serviceIdentifireName;
    private String serviceIdentifireValue;
    private Date expiryDate;
    private double creditLine;


    /**
     * Creates the service request.
     * 
     * @return the service request
     */
    public static CreditLine createCreditLine()
    {
        return new CreditLine();
    }


    public double getCreditLine()
    {
        return creditLine;
    }


    public void setCreditLine(double creditLine)
    {
        this.creditLine = creditLine;
    }


    public String getBankName()
    {
        return bankName;
    }


    public void setBankName(String bankName)
    {
        this.bankName = bankName;
    }


    public double getFee()
    {
        return fee;
    }


    public void setFee(double fee)
    {
        this.fee = fee;
    }


    public long getDuration()
    {
        return duration;
    }


    public void setDuration(long duration)
    {
        this.duration = duration;
    }


    public String getDurationUnit()
    {
        return durationUnit;
    }


    public void setDurationUnit(String durationUnit)
    {
        this.durationUnit = durationUnit;
    }


    public String getServiceIdentifireName()
    {
        return serviceIdentifireName;
    }


    public void setServiceIdentifireName(String serviceIdentifireName)
    {
        this.serviceIdentifireName = serviceIdentifireName;
    }


    public String getServiceIdentifireValue()
    {
        return serviceIdentifireValue;
    }


    public void setServiceIdentifireValue(String serviceIdentifireValue)
    {
        this.serviceIdentifireValue = serviceIdentifireValue;
    }


    public Date getExpiryDate()
    {
        return expiryDate;
    }


    public void setExpiryDate(Date expiryDate)
    {
        this.expiryDate = expiryDate;
    }


    @Override
    public String toString()
    {
        return "CreditLine [bankName=" + bankName + ", fee=" + fee + ", duration=" + duration + ", durationUnit=" + durationUnit
                + ", serviceIdentifireName=" + serviceIdentifireName + ", serviceIdentifireValue=" + serviceIdentifireValue + ", expiryDate="
                + expiryDate + ", creditLine=" + creditLine + "]";
    }
}
