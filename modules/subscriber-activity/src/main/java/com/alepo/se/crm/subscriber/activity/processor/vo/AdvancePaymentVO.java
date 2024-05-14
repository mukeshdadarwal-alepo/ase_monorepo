/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.vo;

/**
 * @author alepo
 *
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
     * @return the recordNo
     */
    public int getRecordNo()
    {
        return recordNo;
    }


    /**
     * @param recordNo the recordNo to set
     */
    public void setRecordNo(int recordNo)
    {
        this.recordNo = recordNo;
    }


    /**
     * @return the cycle
     */
    public int getCycle()
    {
        return cycle;
    }


    /**
     * @return the prorateCoeff
     */
    public double getProrateCoeff()
    {
        return prorateCoeff;
    }


    /**
     * @return the periodFee
     */
    public double getPeriodFee()
    {
        return periodFee;
    }


    /**
     * @return the discount
     */
    public double getDiscount()
    {
        return discount;
    }


    /**
     * @return the tax
     */
    public double getTax()
    {
        return tax;
    }


    /**
     * @param cycle the cycle to set
     */
    public void setCycle(int cycle)
    {
        this.cycle = cycle;
    }


    /**
     * @param prorateCoeff the prorateCoeff to set
     */
    public void setProrateCoeff(double prorateCoeff)
    {
        this.prorateCoeff = prorateCoeff;
    }


    /**
     * @param periodFee the periodFee to set
     */
    public void setPeriodFee(double periodFee)
    {
        this.periodFee = periodFee;
    }


    /**
     * @param discount the discount to set
     */
    public void setDiscount(double discount)
    {
        this.discount = discount;
    }


    /**
     * @param tax the tax to set
     */
    public void setTax(double tax)
    {
        this.tax = tax;
    }


    /**
     * @return the discountPolicyIndex
     */
    public long getDiscountPolicyIndex()
    {
        return discountPolicyIndex;
    }


    /**
     * @param discountPolicyIndex the discountPolicyIndex to set
     */
    public void setDiscountPolicyIndex(long discountPolicyIndex)
    {
        this.discountPolicyIndex = discountPolicyIndex;
    }


    /**
     * @return the paymentCurrency
     */
    public String getPaymentCurrency()
    {
        return paymentCurrency;
    }


    /**
     * @param paymentCurrency the paymentCurrency to set
     */
    public void setPaymentCurrency(String paymentCurrency)
    {
        this.paymentCurrency = paymentCurrency;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString()
    {
        return "AdvancePaymentVO [recordNo=" + recordNo + ", cycle=" + cycle + ", prorateCoeff=" + prorateCoeff + ", periodFee=" + periodFee
                + ", discount=" + discount + ", tax=" + tax + ", discountPolicyIndex=" + discountPolicyIndex + ", paymentCurrency=" + paymentCurrency
                + "]";
    }
}
