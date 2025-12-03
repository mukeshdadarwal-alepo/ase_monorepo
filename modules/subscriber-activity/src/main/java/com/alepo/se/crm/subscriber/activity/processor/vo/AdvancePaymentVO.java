package com.alepo.se.crm.subscriber.activity.processor.vo;

/**
 * Represents an advanced payment value object that holds detailed information about a
 * payment. It includes properties such as record number, billing cycle, prorate
 * coefficient, period fee, discount, tax, and other relevant payment details.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AdvancePaymentVO
{

    private int recordNo;
    private int cycle;
    private double prorateCoeff;
    private double periodFee;
    private double discount;
    private double tax;
    private long discountPolicyIndex;
    private String paymentCurrency;


    /**
     * Constructs an AdvancePaymentVO object with detailed payment information.
     *
     * @param recordNo The record number of the payment.
     * @param cycle The billing cycle number.
     * @param prorateCoeff The prorate coefficient for partial payments.
     * @param periodFee The fee for the specified period.
     * @param discount The discount amount applied.
     * @param tax The tax amount associated.
     * @param discountPolicyIndex The index of the discount policy used.
     * @param paymentCurrency The currency of the payment.
     *
     * @AIGeneratedComment.
     */
    public AdvancePaymentVO(int recordNo, int cycle, double prorateCoeff, double periodFee, double discount, double tax, long discountPolicyIndex,
            String paymentCurrency)
    {
        super();
        this.recordNo = recordNo;
        this.cycle = cycle;
        this.prorateCoeff = prorateCoeff;
        this.periodFee = periodFee;
        this.discount = discount;
        this.tax = tax;
        this.discountPolicyIndex = discountPolicyIndex;
        this.paymentCurrency = paymentCurrency;
    }


    /**
     * Retrieves the record number of the payment.
     *
     * @return The record number as an integer.
     *
     * @AIGeneratedComment.
     */
    public int getRecordNo()
    {
        return recordNo;
    }


    /**
     * Sets the record number for the payment.
     *
     * @param recordNo The record number to be set.
     *
     * @AIGeneratedComment.
     */
    public void setRecordNo(int recordNo)
    {
        this.recordNo = recordNo;
    }


    /**
     * Retrieves the billing cycle number associated with the payment.
     *
     * @return The billing cycle number as an integer.
     *
     * @AIGeneratedComment.
     */
    public int getCycle()
    {
        return cycle;
    }


    /**
     * Retrieves the prorate coefficient used to calculate partial payment amounts.
     *
     * @return The prorate coefficient as a double value.
     *
     * @AIGeneratedComment.
     */
    public double getProrateCoeff()
    {
        return prorateCoeff;
    }


    /**
     * Retrieves the fee for the specified period associated with the payment.
     *
     * @return The period fee as a double value.
     *
     * @AIGeneratedComment.
     */
    public double getPeriodFee()
    {
        return periodFee;
    }


    /**
     * Retrieves the discount amount applied to the payment.
     *
     * @return The discount amount as a double value.
     *
     * @AIGeneratedComment.
     */
    public double getDiscount()
    {
        return discount;
    }


    /**
     * Retrieves the tax amount associated with the payment.
     *
     * @return The tax amount as a double value.
     *
     * @AIGeneratedComment.
     */
    public double getTax()
    {
        return tax;
    }


    /**
     * Sets the billing cycle for the entity. This is used to determine the billing period
     * and frequency.
     *
     * @param cycle The billing cycle number.
     *
     * @AIGeneratedComment.
     */
    public void setCycle(int cycle)
    {
        this.cycle = cycle;
    }


    /**
     * Sets the coefficient used for prorating charges for the entity. This coefficient
     * determines how charges are adjusted based on the billing period.
     *
     * @param prorateCoeff The prorate coefficient as a double value.
     *
     * @AIGeneratedComment.
     */
    public void setProrateCoeff(double prorateCoeff)
    {
        this.prorateCoeff = prorateCoeff;
    }


    /**
     * Sets the fee for a specific period for the entity.
     *
     * @param periodFee The period fee as a double value.
     *
     * @AIGeneratedComment.
     */
    public void setPeriodFee(double periodFee)
    {
        this.periodFee = periodFee;
    }


    /**
     * Sets the discount amount to be applied to the entity.
     *
     * @param discount The discount amount as a double value.
     *
     * @AIGeneratedComment.
     */
    public void setDiscount(double discount)
    {
        this.discount = discount;
    }


    /**
     * Sets the tax rate to be applied to the entity.
     *
     * @param tax The tax rate as a double value.
     *
     * @AIGeneratedComment.
     */
    public void setTax(double tax)
    {
        this.tax = tax;
    }


    /**
     * Retrieves the index of the discount policy currently applied to the entity.
     *
     * @return The index of the current discount policy.
     *
     * @AIGeneratedComment.
     */
    public long getDiscountPolicyIndex()
    {
        return discountPolicyIndex;
    }


    /**
     * Sets the index of the discount policy applicable to the entity.
     *
     * @param discountPolicyIndex The discount policy index to be applied.
     *
     * @AIGeneratedComment.
     */
    public void setDiscountPolicyIndex(long discountPolicyIndex)
    {
        this.discountPolicyIndex = discountPolicyIndex;
    }


    /**
     * Retrieves the currency code used for payment transactions.
     *
     * @return The currency code representing the payment currency.
     *
     * @AIGeneratedComment.
     */
    public String getPaymentCurrency()
    {
        return paymentCurrency;
    }


    /**
     * Sets the currency used for payment transactions.
     *
     * @param paymentCurrency The currency code to be set for payment transactions.
     *
     * @AIGeneratedComment.
     */
    public void setPaymentCurrency(String paymentCurrency)
    {
        this.paymentCurrency = paymentCurrency;
    }


    /**
     * Generates a string representation of the object. This typically includes the
     * object's state and attributes, formatted for easy reading and debugging.
     *
     * @return A string representation of the object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "AdvancePaymentVO [recordNo=" + recordNo + ", cycle=" + cycle + ", prorateCoeff=" + prorateCoeff + ", periodFee=" + periodFee
                + ", discount=" + discount + ", tax=" + tax + ", discountPolicyIndex=" + discountPolicyIndex + ", paymentCurrency=" + paymentCurrency
                + "]";
    }
}
