/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.billing.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link Payments}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Payments
 * @generated
 */
public class PaymentsWrapper extends BaseModelWrapper<Payments> implements ModelWrapper<Payments>, Payments
{

    public PaymentsWrapper(Payments payments)
    {
        super(payments);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("paymentNumber", getPaymentNumber());
        attributes.put("paymentMethod", getPaymentMethod());
        attributes.put("createDate", getCreateDate());
        attributes.put("userIndex", getUserIndex());
        attributes.put("amount", getAmount());
        attributes.put("remark", getRemark());
        attributes.put("exported1", getExported1());
        attributes.put("prepayCardId", getPrepayCardId());
        attributes.put("paymentId", getPaymentId());
        attributes.put("paymentReceiver", getPaymentReceiver());
        attributes.put("paymentCurrency", getPaymentCurrency());
        attributes.put("paymentAmount", getPaymentAmount());
        attributes.put("paymentCurrencyRate", getPaymentCurrencyRate());
        attributes.put("paymentInfo1", getPaymentInfo1());
        attributes.put("paymentInfo2", getPaymentInfo2());
        attributes.put("paymentInfo3", getPaymentInfo3());
        attributes.put("paymentInfo4", getPaymentInfo4());
        attributes.put("paymentInfo5", getPaymentInfo5());
        attributes.put("paymentInfo6", getPaymentInfo6());
        attributes.put("paymentInfo7", getPaymentInfo7());
        attributes.put("paymentInfo8", getPaymentInfo8());
        attributes.put("paymentInfo9", getPaymentInfo9());
        attributes.put("paymentInfo10", getPaymentInfo10());
        attributes.put("customDate1", getCustomDate1());
        attributes.put("customDate2", getCustomDate2());
        attributes.put("transactionFee", getTransactionFee());
        attributes.put("unAllocatedAmount", getUnAllocatedAmount());
        attributes.put("reversalPaymentNumber", getReversalPaymentNumber());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long paymentNumber = (Long) attributes.get("paymentNumber");
        if (paymentNumber != null)
        {
            setPaymentNumber(paymentNumber);
        }
        Integer paymentMethod = (Integer) attributes.get("paymentMethod");
        if (paymentMethod != null)
        {
            setPaymentMethod(paymentMethod);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Double amount = (Double) attributes.get("amount");
        if (amount != null)
        {
            setAmount(amount);
        }
        String remark = (String) attributes.get("remark");
        if (remark != null)
        {
            setRemark(remark);
        }
        Integer exported1 = (Integer) attributes.get("exported1");
        if (exported1 != null)
        {
            setExported1(exported1);
        }
        String prepayCardId = (String) attributes.get("prepayCardId");
        if (prepayCardId != null)
        {
            setPrepayCardId(prepayCardId);
        }
        String paymentId = (String) attributes.get("paymentId");
        if (paymentId != null)
        {
            setPaymentId(paymentId);
        }
        String paymentReceiver = (String) attributes.get("paymentReceiver");
        if (paymentReceiver != null)
        {
            setPaymentReceiver(paymentReceiver);
        }
        String paymentCurrency = (String) attributes.get("paymentCurrency");
        if (paymentCurrency != null)
        {
            setPaymentCurrency(paymentCurrency);
        }
        Float paymentAmount = (Float) attributes.get("paymentAmount");
        if (paymentAmount != null)
        {
            setPaymentAmount(paymentAmount);
        }
        Float paymentCurrencyRate = (Float) attributes.get("paymentCurrencyRate");
        if (paymentCurrencyRate != null)
        {
            setPaymentCurrencyRate(paymentCurrencyRate);
        }
        String paymentInfo1 = (String) attributes.get("paymentInfo1");
        if (paymentInfo1 != null)
        {
            setPaymentInfo1(paymentInfo1);
        }
        String paymentInfo2 = (String) attributes.get("paymentInfo2");
        if (paymentInfo2 != null)
        {
            setPaymentInfo2(paymentInfo2);
        }
        String paymentInfo3 = (String) attributes.get("paymentInfo3");
        if (paymentInfo3 != null)
        {
            setPaymentInfo3(paymentInfo3);
        }
        String paymentInfo4 = (String) attributes.get("paymentInfo4");
        if (paymentInfo4 != null)
        {
            setPaymentInfo4(paymentInfo4);
        }
        String paymentInfo5 = (String) attributes.get("paymentInfo5");
        if (paymentInfo5 != null)
        {
            setPaymentInfo5(paymentInfo5);
        }
        String paymentInfo6 = (String) attributes.get("paymentInfo6");
        if (paymentInfo6 != null)
        {
            setPaymentInfo6(paymentInfo6);
        }
        String paymentInfo7 = (String) attributes.get("paymentInfo7");
        if (paymentInfo7 != null)
        {
            setPaymentInfo7(paymentInfo7);
        }
        String paymentInfo8 = (String) attributes.get("paymentInfo8");
        if (paymentInfo8 != null)
        {
            setPaymentInfo8(paymentInfo8);
        }
        String paymentInfo9 = (String) attributes.get("paymentInfo9");
        if (paymentInfo9 != null)
        {
            setPaymentInfo9(paymentInfo9);
        }
        String paymentInfo10 = (String) attributes.get("paymentInfo10");
        if (paymentInfo10 != null)
        {
            setPaymentInfo10(paymentInfo10);
        }
        Date customDate1 = (Date) attributes.get("customDate1");
        if (customDate1 != null)
        {
            setCustomDate1(customDate1);
        }
        Date customDate2 = (Date) attributes.get("customDate2");
        if (customDate2 != null)
        {
            setCustomDate2(customDate2);
        }
        Double transactionFee = (Double) attributes.get("transactionFee");
        if (transactionFee != null)
        {
            setTransactionFee(transactionFee);
        }
        Double unAllocatedAmount = (Double) attributes.get("unAllocatedAmount");
        if (unAllocatedAmount != null)
        {
            setUnAllocatedAmount(unAllocatedAmount);
        }
        Long reversalPaymentNumber = (Long) attributes.get("reversalPaymentNumber");
        if (reversalPaymentNumber != null)
        {
            setReversalPaymentNumber(reversalPaymentNumber);
        }
    }


    /**
     * Returns the amount of this payments.
     *
     * @return the amount of this payments
     */
    @Override
    public double getAmount()
    {
        return model.getAmount();
    }


    /**
     * Retrieves a string representation of the payment amount formatted according to the
     * currency format. The actual number formatting is performed by the DecimalFormat
     * instance 'df' which is initialized with a currency format pattern.
     *
     * @return The formatted amount string. @AIGeneratedComment.
     */
    @Override
    public String getAmountString()
    {
        return model.getAmountString();
    }


    /**
     * Returns the company ID of this payments.
     *
     * @return the company ID of this payments
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this payments.
     *
     * @return the create date of this payments
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Retrieves the creation date of the payment as a formatted string. The formatting
     * details are encapsulated within the method and depend on the implementation.
     *
     * @return The creation date of the payment in a String format. @AIGeneratedComment.
     */
    @Override
    public String getCreateDateString()
    {
        return model.getCreateDateString();
    }


    /**
     * Returns the custom date1 of this payments.
     *
     * @return the custom date1 of this payments
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this payments.
     *
     * @return the custom date2 of this payments
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the exported1 of this payments.
     *
     * @return the exported1 of this payments
     */
    @Override
    public int getExported1()
    {
        return model.getExported1();
    }


    /**
     * Returns the payment amount of this payments.
     *
     * @return the payment amount of this payments
     */
    @Override
    public float getPaymentAmount()
    {
        return model.getPaymentAmount();
    }


    /**
     * Returns the payment currency of this payments.
     *
     * @return the payment currency of this payments
     */
    @Override
    public String getPaymentCurrency()
    {
        return model.getPaymentCurrency();
    }


    /**
     * Returns the payment currency rate of this payments.
     *
     * @return the payment currency rate of this payments
     */
    @Override
    public float getPaymentCurrencyRate()
    {
        return model.getPaymentCurrencyRate();
    }


    /**
     * Returns the payment ID of this payments.
     *
     * @return the payment ID of this payments
     */
    @Override
    public String getPaymentId()
    {
        return model.getPaymentId();
    }


    /**
     * Returns the payment info1 of this payments.
     *
     * @return the payment info1 of this payments
     */
    @Override
    public String getPaymentInfo1()
    {
        return model.getPaymentInfo1();
    }


    /**
     * Returns the payment info10 of this payments.
     *
     * @return the payment info10 of this payments
     */
    @Override
    public String getPaymentInfo10()
    {
        return model.getPaymentInfo10();
    }


    /**
     * Returns the payment info2 of this payments.
     *
     * @return the payment info2 of this payments
     */
    @Override
    public String getPaymentInfo2()
    {
        return model.getPaymentInfo2();
    }


    /**
     * Returns the payment info3 of this payments.
     *
     * @return the payment info3 of this payments
     */
    @Override
    public String getPaymentInfo3()
    {
        return model.getPaymentInfo3();
    }


    /**
     * Returns the payment info4 of this payments.
     *
     * @return the payment info4 of this payments
     */
    @Override
    public String getPaymentInfo4()
    {
        return model.getPaymentInfo4();
    }


    /**
     * Returns the payment info5 of this payments.
     *
     * @return the payment info5 of this payments
     */
    @Override
    public String getPaymentInfo5()
    {
        return model.getPaymentInfo5();
    }


    /**
     * Returns the payment info6 of this payments.
     *
     * @return the payment info6 of this payments
     */
    @Override
    public String getPaymentInfo6()
    {
        return model.getPaymentInfo6();
    }


    /**
     * Returns the payment info7 of this payments.
     *
     * @return the payment info7 of this payments
     */
    @Override
    public String getPaymentInfo7()
    {
        return model.getPaymentInfo7();
    }


    /**
     * Returns the payment info8 of this payments.
     *
     * @return the payment info8 of this payments
     */
    @Override
    public String getPaymentInfo8()
    {
        return model.getPaymentInfo8();
    }


    /**
     * Returns the payment info9 of this payments.
     *
     * @return the payment info9 of this payments
     */
    @Override
    public String getPaymentInfo9()
    {
        return model.getPaymentInfo9();
    }


    /**
     * Returns the payment method of this payments.
     *
     * @return the payment method of this payments
     */
    @Override
    public int getPaymentMethod()
    {
        return model.getPaymentMethod();
    }


    /**
     * Returns the payment number of this payments.
     *
     * @return the payment number of this payments
     */
    @Override
    public long getPaymentNumber()
    {
        return model.getPaymentNumber();
    }


    /**
     * Returns the payment receiver of this payments.
     *
     * @return the payment receiver of this payments
     */
    @Override
    public String getPaymentReceiver()
    {
        return model.getPaymentReceiver();
    }


    /**
     * Returns the prepay card ID of this payments.
     *
     * @return the prepay card ID of this payments
     */
    @Override
    public String getPrepayCardId()
    {
        return model.getPrepayCardId();
    }


    /**
     * Returns the primary key of this payments.
     *
     * @return the primary key of this payments
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the remark of this payments.
     *
     * @return the remark of this payments
     */
    @Override
    public String getRemark()
    {
        return model.getRemark();
    }


    /**
     * Returns the reversal payment number of this payments.
     *
     * @return the reversal payment number of this payments
     */
    @Override
    public long getReversalPaymentNumber()
    {
        return model.getReversalPaymentNumber();
    }


    /**
     * Returns the transaction fee of this payments.
     *
     * @return the transaction fee of this payments
     */
    @Override
    public double getTransactionFee()
    {
        return model.getTransactionFee();
    }


    /**
     * Returns the un allocated amount of this payments.
     *
     * @return the un allocated amount of this payments
     */
    @Override
    public double getUnAllocatedAmount()
    {
        return model.getUnAllocatedAmount();
    }


    /**
     * Returns the user index of this payments.
     *
     * @return the user index of this payments
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the amount of this payments.
     *
     * @param amount the amount of this payments
     */
    @Override
    public void setAmount(double amount)
    {
        model.setAmount(amount);
    }


    /**
     * Sets the company ID of this payments.
     *
     * @param companyId the company ID of this payments
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this payments.
     *
     * @param createDate the create date of this payments
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the custom date1 of this payments.
     *
     * @param customDate1 the custom date1 of this payments
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this payments.
     *
     * @param customDate2 the custom date2 of this payments
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the exported1 of this payments.
     *
     * @param exported1 the exported1 of this payments
     */
    @Override
    public void setExported1(int exported1)
    {
        model.setExported1(exported1);
    }


    /**
     * Sets the payment amount of this payments.
     *
     * @param paymentAmount the payment amount of this payments
     */
    @Override
    public void setPaymentAmount(float paymentAmount)
    {
        model.setPaymentAmount(paymentAmount);
    }


    /**
     * Sets the payment currency of this payments.
     *
     * @param paymentCurrency the payment currency of this payments
     */
    @Override
    public void setPaymentCurrency(String paymentCurrency)
    {
        model.setPaymentCurrency(paymentCurrency);
    }


    /**
     * Sets the payment currency rate of this payments.
     *
     * @param paymentCurrencyRate the payment currency rate of this payments
     */
    @Override
    public void setPaymentCurrencyRate(float paymentCurrencyRate)
    {
        model.setPaymentCurrencyRate(paymentCurrencyRate);
    }


    /**
     * Sets the payment ID of this payments.
     *
     * @param paymentId the payment ID of this payments
     */
    @Override
    public void setPaymentId(String paymentId)
    {
        model.setPaymentId(paymentId);
    }


    /**
     * Sets the payment info1 of this payments.
     *
     * @param paymentInfo1 the payment info1 of this payments
     */
    @Override
    public void setPaymentInfo1(String paymentInfo1)
    {
        model.setPaymentInfo1(paymentInfo1);
    }


    /**
     * Sets the payment info10 of this payments.
     *
     * @param paymentInfo10 the payment info10 of this payments
     */
    @Override
    public void setPaymentInfo10(String paymentInfo10)
    {
        model.setPaymentInfo10(paymentInfo10);
    }


    /**
     * Sets the payment info2 of this payments.
     *
     * @param paymentInfo2 the payment info2 of this payments
     */
    @Override
    public void setPaymentInfo2(String paymentInfo2)
    {
        model.setPaymentInfo2(paymentInfo2);
    }


    /**
     * Sets the payment info3 of this payments.
     *
     * @param paymentInfo3 the payment info3 of this payments
     */
    @Override
    public void setPaymentInfo3(String paymentInfo3)
    {
        model.setPaymentInfo3(paymentInfo3);
    }


    /**
     * Sets the payment info4 of this payments.
     *
     * @param paymentInfo4 the payment info4 of this payments
     */
    @Override
    public void setPaymentInfo4(String paymentInfo4)
    {
        model.setPaymentInfo4(paymentInfo4);
    }


    /**
     * Sets the payment info5 of this payments.
     *
     * @param paymentInfo5 the payment info5 of this payments
     */
    @Override
    public void setPaymentInfo5(String paymentInfo5)
    {
        model.setPaymentInfo5(paymentInfo5);
    }


    /**
     * Sets the payment info6 of this payments.
     *
     * @param paymentInfo6 the payment info6 of this payments
     */
    @Override
    public void setPaymentInfo6(String paymentInfo6)
    {
        model.setPaymentInfo6(paymentInfo6);
    }


    /**
     * Sets the payment info7 of this payments.
     *
     * @param paymentInfo7 the payment info7 of this payments
     */
    @Override
    public void setPaymentInfo7(String paymentInfo7)
    {
        model.setPaymentInfo7(paymentInfo7);
    }


    /**
     * Sets the payment info8 of this payments.
     *
     * @param paymentInfo8 the payment info8 of this payments
     */
    @Override
    public void setPaymentInfo8(String paymentInfo8)
    {
        model.setPaymentInfo8(paymentInfo8);
    }


    /**
     * Sets the payment info9 of this payments.
     *
     * @param paymentInfo9 the payment info9 of this payments
     */
    @Override
    public void setPaymentInfo9(String paymentInfo9)
    {
        model.setPaymentInfo9(paymentInfo9);
    }


    /**
     * Sets the payment method of this payments.
     *
     * @param paymentMethod the payment method of this payments
     */
    @Override
    public void setPaymentMethod(int paymentMethod)
    {
        model.setPaymentMethod(paymentMethod);
    }


    /**
     * Sets the payment number of this payments.
     *
     * @param paymentNumber the payment number of this payments
     */
    @Override
    public void setPaymentNumber(long paymentNumber)
    {
        model.setPaymentNumber(paymentNumber);
    }


    /**
     * Sets the payment receiver of this payments.
     *
     * @param paymentReceiver the payment receiver of this payments
     */
    @Override
    public void setPaymentReceiver(String paymentReceiver)
    {
        model.setPaymentReceiver(paymentReceiver);
    }


    /**
     * Sets the prepay card ID of this payments.
     *
     * @param prepayCardId the prepay card ID of this payments
     */
    @Override
    public void setPrepayCardId(String prepayCardId)
    {
        model.setPrepayCardId(prepayCardId);
    }


    /**
     * Sets the primary key of this payments.
     *
     * @param primaryKey the primary key of this payments
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the remark of this payments.
     *
     * @param remark the remark of this payments
     */
    @Override
    public void setRemark(String remark)
    {
        model.setRemark(remark);
    }


    /**
     * Sets the reversal payment number of this payments.
     *
     * @param reversalPaymentNumber the reversal payment number of this payments
     */
    @Override
    public void setReversalPaymentNumber(long reversalPaymentNumber)
    {
        model.setReversalPaymentNumber(reversalPaymentNumber);
    }


    /**
     * Sets the transaction fee of this payments.
     *
     * @param transactionFee the transaction fee of this payments
     */
    @Override
    public void setTransactionFee(double transactionFee)
    {
        model.setTransactionFee(transactionFee);
    }


    /**
     * Sets the un allocated amount of this payments.
     *
     * @param unAllocatedAmount the un allocated amount of this payments
     */
    @Override
    public void setUnAllocatedAmount(double unAllocatedAmount)
    {
        model.setUnAllocatedAmount(unAllocatedAmount);
    }


    /**
     * Sets the user index of this payments.
     *
     * @param userIndex the user index of this payments
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected PaymentsWrapper wrap(Payments payments)
    {
        return new PaymentsWrapper(payments);
    }
}