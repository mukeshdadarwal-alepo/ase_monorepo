package com.alepo.se.crm.subscriber.pojo;

import java.util.Date;


/**
 * Represents a financial agreement in the form of a credit line between a bank and a
 * customer. This class holds information regarding the credit amount, bank details, fees,
 * and duration of the credit line.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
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
     * Factory method to create a new instance of the CreditLine class. This method
     * encapsulates the creation logic and provides a standard way to create credit line
     * objects.
     *
     * @return A new instance of the CreditLine class.
     *
     * @AIGeneratedComment.
     */
    public static CreditLine createCreditLine()
    {
        return new CreditLine();
    }


    /**
     * Retrieves the credit limit for the credit line. This limit represents the maximum
     * amount of money that the customer is allowed to borrow.
     *
     * @return The credit limit of the credit line.
     *
     * @AIGeneratedComment.
     */
    public double getCreditLine()
    {
        return creditLine;
    }


    /**
     * Sets the amount of the credit line. This represents the maximum amount of credit
     * that the customer can use.
     *
     * @param creditLine The credit limit to be set for the credit line.
     *
     * @AIGeneratedComment.
     */
    public void setCreditLine(double creditLine)
    {
        this.creditLine = creditLine;
    }


    /**
     * Retrieves the name of the bank providing the credit line. This is used to identify
     * the financial institution associated with the credit line.
     *
     * @return The name of the bank that offers this credit line.
     *
     * @AIGeneratedComment.
     */
    public String getBankName()
    {
        return bankName;
    }


    /**
     * Sets the name of the bank offering the credit line. This information is crucial for
     * identifying the financial institution responsible for the credit line.
     *
     * @param bankName The name of the bank to be associated with the credit line.
     *
     * @AIGeneratedComment.
     */
    public void setBankName(String bankName)
    {
        this.bankName = bankName;
    }


    /**
     * Retrieves the fee charged for the credit line. The returned value represents either
     * a fixed fee or a percentage of the credit amount.
     *
     * @return The fee amount for the credit line.
     *
     * @AIGeneratedComment.
     */
    public double getFee()
    {
        return fee;
    }


    /**
     * Sets the fee associated with the credit line. The fee might be a fixed amount or a
     * percentage of the credit line.
     *
     * @param fee The fee to be set for the credit line.
     *
     * @AIGeneratedComment.
     */
    public void setFee(double fee)
    {
        this.fee = fee;
    }


    /**
     * Retrieves the duration for which the credit line is valid. This duration is
     * typically expressed in terms of months or years.
     *
     * @return The duration of the credit line in long representing the time unit.
     *
     * @AIGeneratedComment.
     */
    public long getDuration()
    {
        return duration;
    }


    /**
     * Sets the duration of the object. This method updates the duration field with the
     * provided value.
     *
     * @param duration The new duration to set for the object.
     *
     * @AIGeneratedComment.
     */
    public void setDuration(long duration)
    {
        this.duration = duration;
    }


    /**
     * Retrieves the duration unit of the object. This method returns the unit of time
     * that the duration is measured in.
     *
     * @return The unit of time for the duration.
     *
     * @AIGeneratedComment.
     */
    public String getDurationUnit()
    {
        return durationUnit;
    }


    /**
     * Sets the duration unit of the object. This method allows for the specification of
     * the unit of time (e.g., days, hours) that the duration is measured in.
     *
     * @param durationUnit The unit of time to set for the duration.
     *
     * @AIGeneratedComment.
     */
    public void setDurationUnit(String durationUnit)
    {
        this.durationUnit = durationUnit;
    }


    /**
     * Retrieves the service identifier name of the object. This method returns the name
     * associated with the service identifier.
     *
     * @return The name of the service identifier.
     *
     * @AIGeneratedComment.
     */
    public String getServiceIdentifireName()
    {
        return serviceIdentifireName;
    }


    /**
     * Sets the service identifier name of the object. This method updates the name
     * associated with the service identifier.
     *
     * @param serviceIdentifireName The new name to set for the service identifier.
     *
     * @AIGeneratedComment.
     */
    public void setServiceIdentifireName(String serviceIdentifireName)
    {
        this.serviceIdentifireName = serviceIdentifireName;
    }


    /**
     * Gets the service identifier value of the object. This method returns the value
     * associated with the service identifier.
     *
     * @return The current value of the service identifier.
     *
     * @AIGeneratedComment.
     */
    public String getServiceIdentifireValue()
    {
        return serviceIdentifireValue;
    }


    /**
     * Sets the service identifier value of the object. This method allows updating the
     * value associated with the service identifier.
     *
     * @param serviceIdentifireValue The new value to set for the service identifier.
     *
     * @AIGeneratedComment.
     */
    public void setServiceIdentifireValue(String serviceIdentifireValue)
    {
        this.serviceIdentifireValue = serviceIdentifireValue;
    }


    /**
     * Retrieves the expiry date of the object. This method returns the currently set
     * expiry date.
     *
     * @return The expiry date of the object.
     *
     * @AIGeneratedComment.
     */
    public Date getExpiryDate()
    {
        return expiryDate;
    }


    /**
     * Sets the expiry date of the object. This method updates the expiry date field with
     * the provided date value.
     *
     * @param expiryDate The new expiry date to set for the object.
     *
     * @AIGeneratedComment.
     */
    public void setExpiryDate(Date expiryDate)
    {
        this.expiryDate = expiryDate;
    }


    /**
     * Converts the object's data to a string format. This method provides a string
     * representation of the object, including relevant fields and their values, typically
     * used for logging and debugging purposes.
     *
     * @return A string representation of the object's data.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "CreditLine [bankName=" + bankName + ", fee=" + fee + ", duration=" + duration + ", durationUnit=" + durationUnit
                + ", serviceIdentifireName=" + serviceIdentifireName + ", serviceIdentifireValue=" + serviceIdentifireValue + ", expiryDate="
                + expiryDate + ", creditLine=" + creditLine + "]";
    }
}
