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
 * This class is a wrapper for {@link PaymentAllocation}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentAllocation
 * @generated
 */
public class PaymentAllocationWrapper extends BaseModelWrapper<PaymentAllocation> implements ModelWrapper<PaymentAllocation>, PaymentAllocation
{

    public PaymentAllocationWrapper(PaymentAllocation paymentAllocation)
    {
        super(paymentAllocation);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("paymentAllocationIndex", getPaymentAllocationIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("paymentIndex", getPaymentIndex());
        attributes.put("billIndex", getBillIndex());
        attributes.put("debitPaymentIndex", getDebitPaymentIndex());
        attributes.put("allocatedAmount", getAllocatedAmount());
        attributes.put("billDueDate", getBillDueDate());
        attributes.put("paymentDate", getPaymentDate());
        attributes.put("discrepancyAdjusted", getDiscrepancyAdjusted());
        attributes.put("adjustedGlCode", getAdjustedGlCode());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("customNumField1", getCustomNumField1());
        attributes.put("customNumField2", getCustomNumField2());
        attributes.put("customNumField3", getCustomNumField3());
        attributes.put("customNumField4", getCustomNumField4());
        attributes.put("customNumField5", getCustomNumField5());
        attributes.put("customDate1", getCustomDate1());
        attributes.put("customDate2", getCustomDate2());
        attributes.put("customDate3", getCustomDate3());
        attributes.put("customDate4", getCustomDate4());
        attributes.put("customDate5", getCustomDate5());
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
        Long paymentAllocationIndex = (Long) attributes.get("paymentAllocationIndex");
        if (paymentAllocationIndex != null)
        {
            setPaymentAllocationIndex(paymentAllocationIndex);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Long paymentIndex = (Long) attributes.get("paymentIndex");
        if (paymentIndex != null)
        {
            setPaymentIndex(paymentIndex);
        }
        Long billIndex = (Long) attributes.get("billIndex");
        if (billIndex != null)
        {
            setBillIndex(billIndex);
        }
        Long debitPaymentIndex = (Long) attributes.get("debitPaymentIndex");
        if (debitPaymentIndex != null)
        {
            setDebitPaymentIndex(debitPaymentIndex);
        }
        Double allocatedAmount = (Double) attributes.get("allocatedAmount");
        if (allocatedAmount != null)
        {
            setAllocatedAmount(allocatedAmount);
        }
        Date billDueDate = (Date) attributes.get("billDueDate");
        if (billDueDate != null)
        {
            setBillDueDate(billDueDate);
        }
        Date paymentDate = (Date) attributes.get("paymentDate");
        if (paymentDate != null)
        {
            setPaymentDate(paymentDate);
        }
        Integer discrepancyAdjusted = (Integer) attributes.get("discrepancyAdjusted");
        if (discrepancyAdjusted != null)
        {
            setDiscrepancyAdjusted(discrepancyAdjusted);
        }
        Integer adjustedGlCode = (Integer) attributes.get("adjustedGlCode");
        if (adjustedGlCode != null)
        {
            setAdjustedGlCode(adjustedGlCode);
        }
        String customField1 = (String) attributes.get("customField1");
        if (customField1 != null)
        {
            setCustomField1(customField1);
        }
        String customField2 = (String) attributes.get("customField2");
        if (customField2 != null)
        {
            setCustomField2(customField2);
        }
        String customField3 = (String) attributes.get("customField3");
        if (customField3 != null)
        {
            setCustomField3(customField3);
        }
        String customField4 = (String) attributes.get("customField4");
        if (customField4 != null)
        {
            setCustomField4(customField4);
        }
        String customField5 = (String) attributes.get("customField5");
        if (customField5 != null)
        {
            setCustomField5(customField5);
        }
        Double customNumField1 = (Double) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Double customNumField2 = (Double) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
        Double customNumField3 = (Double) attributes.get("customNumField3");
        if (customNumField3 != null)
        {
            setCustomNumField3(customNumField3);
        }
        Double customNumField4 = (Double) attributes.get("customNumField4");
        if (customNumField4 != null)
        {
            setCustomNumField4(customNumField4);
        }
        Double customNumField5 = (Double) attributes.get("customNumField5");
        if (customNumField5 != null)
        {
            setCustomNumField5(customNumField5);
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
        Date customDate3 = (Date) attributes.get("customDate3");
        if (customDate3 != null)
        {
            setCustomDate3(customDate3);
        }
        Date customDate4 = (Date) attributes.get("customDate4");
        if (customDate4 != null)
        {
            setCustomDate4(customDate4);
        }
        Date customDate5 = (Date) attributes.get("customDate5");
        if (customDate5 != null)
        {
            setCustomDate5(customDate5);
        }
    }


    /**
     * Returns the adjusted gl code of this payment allocation.
     *
     * @return the adjusted gl code of this payment allocation
     */
    @Override
    public int getAdjustedGlCode()
    {
        return model.getAdjustedGlCode();
    }


    /**
     * Returns the allocated amount of this payment allocation.
     *
     * @return the allocated amount of this payment allocation
     */
    @Override
    public double getAllocatedAmount()
    {
        return model.getAllocatedAmount();
    }


    /**
     * Returns the bill due date of this payment allocation.
     *
     * @return the bill due date of this payment allocation
     */
    @Override
    public Date getBillDueDate()
    {
        return model.getBillDueDate();
    }


    /**
     * Returns the bill index of this payment allocation.
     *
     * @return the bill index of this payment allocation
     */
    @Override
    public long getBillIndex()
    {
        return model.getBillIndex();
    }


    /**
     * Returns the company ID of this payment allocation.
     *
     * @return the company ID of this payment allocation
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom date1 of this payment allocation.
     *
     * @return the custom date1 of this payment allocation
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this payment allocation.
     *
     * @return the custom date2 of this payment allocation
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this payment allocation.
     *
     * @return the custom date3 of this payment allocation
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this payment allocation.
     *
     * @return the custom date4 of this payment allocation
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this payment allocation.
     *
     * @return the custom date5 of this payment allocation
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the custom field1 of this payment allocation.
     *
     * @return the custom field1 of this payment allocation
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this payment allocation.
     *
     * @return the custom field2 of this payment allocation
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this payment allocation.
     *
     * @return the custom field3 of this payment allocation
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this payment allocation.
     *
     * @return the custom field4 of this payment allocation
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this payment allocation.
     *
     * @return the custom field5 of this payment allocation
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this payment allocation.
     *
     * @return the custom num field1 of this payment allocation
     */
    @Override
    public double getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this payment allocation.
     *
     * @return the custom num field2 of this payment allocation
     */
    @Override
    public double getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this payment allocation.
     *
     * @return the custom num field3 of this payment allocation
     */
    @Override
    public double getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this payment allocation.
     *
     * @return the custom num field4 of this payment allocation
     */
    @Override
    public double getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this payment allocation.
     *
     * @return the custom num field5 of this payment allocation
     */
    @Override
    public double getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the debit payment index of this payment allocation.
     *
     * @return the debit payment index of this payment allocation
     */
    @Override
    public long getDebitPaymentIndex()
    {
        return model.getDebitPaymentIndex();
    }


    /**
     * Returns the discrepancy adjusted of this payment allocation.
     *
     * @return the discrepancy adjusted of this payment allocation
     */
    @Override
    public int getDiscrepancyAdjusted()
    {
        return model.getDiscrepancyAdjusted();
    }


    /**
     * Returns the payment allocation index of this payment allocation.
     *
     * @return the payment allocation index of this payment allocation
     */
    @Override
    public long getPaymentAllocationIndex()
    {
        return model.getPaymentAllocationIndex();
    }


    /**
     * Returns the payment date of this payment allocation.
     *
     * @return the payment date of this payment allocation
     */
    @Override
    public Date getPaymentDate()
    {
        return model.getPaymentDate();
    }


    /**
     * Returns the payment index of this payment allocation.
     *
     * @return the payment index of this payment allocation
     */
    @Override
    public long getPaymentIndex()
    {
        return model.getPaymentIndex();
    }


    /**
     * Returns the primary key of this payment allocation.
     *
     * @return the primary key of this payment allocation
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the user index of this payment allocation.
     *
     * @return the user index of this payment allocation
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
     * Sets the adjusted gl code of this payment allocation.
     *
     * @param adjustedGlCode the adjusted gl code of this payment allocation
     */
    @Override
    public void setAdjustedGlCode(int adjustedGlCode)
    {
        model.setAdjustedGlCode(adjustedGlCode);
    }


    /**
     * Sets the allocated amount of this payment allocation.
     *
     * @param allocatedAmount the allocated amount of this payment allocation
     */
    @Override
    public void setAllocatedAmount(double allocatedAmount)
    {
        model.setAllocatedAmount(allocatedAmount);
    }


    /**
     * Sets the bill due date of this payment allocation.
     *
     * @param billDueDate the bill due date of this payment allocation
     */
    @Override
    public void setBillDueDate(Date billDueDate)
    {
        model.setBillDueDate(billDueDate);
    }


    /**
     * Sets the bill index of this payment allocation.
     *
     * @param billIndex the bill index of this payment allocation
     */
    @Override
    public void setBillIndex(long billIndex)
    {
        model.setBillIndex(billIndex);
    }


    /**
     * Sets the company ID of this payment allocation.
     *
     * @param companyId the company ID of this payment allocation
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom date1 of this payment allocation.
     *
     * @param customDate1 the custom date1 of this payment allocation
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this payment allocation.
     *
     * @param customDate2 the custom date2 of this payment allocation
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this payment allocation.
     *
     * @param customDate3 the custom date3 of this payment allocation
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this payment allocation.
     *
     * @param customDate4 the custom date4 of this payment allocation
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this payment allocation.
     *
     * @param customDate5 the custom date5 of this payment allocation
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the custom field1 of this payment allocation.
     *
     * @param customField1 the custom field1 of this payment allocation
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this payment allocation.
     *
     * @param customField2 the custom field2 of this payment allocation
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this payment allocation.
     *
     * @param customField3 the custom field3 of this payment allocation
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this payment allocation.
     *
     * @param customField4 the custom field4 of this payment allocation
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this payment allocation.
     *
     * @param customField5 the custom field5 of this payment allocation
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this payment allocation.
     *
     * @param customNumField1 the custom num field1 of this payment allocation
     */
    @Override
    public void setCustomNumField1(double customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this payment allocation.
     *
     * @param customNumField2 the custom num field2 of this payment allocation
     */
    @Override
    public void setCustomNumField2(double customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this payment allocation.
     *
     * @param customNumField3 the custom num field3 of this payment allocation
     */
    @Override
    public void setCustomNumField3(double customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this payment allocation.
     *
     * @param customNumField4 the custom num field4 of this payment allocation
     */
    @Override
    public void setCustomNumField4(double customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this payment allocation.
     *
     * @param customNumField5 the custom num field5 of this payment allocation
     */
    @Override
    public void setCustomNumField5(double customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the debit payment index of this payment allocation.
     *
     * @param debitPaymentIndex the debit payment index of this payment allocation
     */
    @Override
    public void setDebitPaymentIndex(long debitPaymentIndex)
    {
        model.setDebitPaymentIndex(debitPaymentIndex);
    }


    /**
     * Sets the discrepancy adjusted of this payment allocation.
     *
     * @param discrepancyAdjusted the discrepancy adjusted of this payment allocation
     */
    @Override
    public void setDiscrepancyAdjusted(int discrepancyAdjusted)
    {
        model.setDiscrepancyAdjusted(discrepancyAdjusted);
    }


    /**
     * Sets the payment allocation index of this payment allocation.
     *
     * @param paymentAllocationIndex the payment allocation index of this payment
     *            allocation
     */
    @Override
    public void setPaymentAllocationIndex(long paymentAllocationIndex)
    {
        model.setPaymentAllocationIndex(paymentAllocationIndex);
    }


    /**
     * Sets the payment date of this payment allocation.
     *
     * @param paymentDate the payment date of this payment allocation
     */
    @Override
    public void setPaymentDate(Date paymentDate)
    {
        model.setPaymentDate(paymentDate);
    }


    /**
     * Sets the payment index of this payment allocation.
     *
     * @param paymentIndex the payment index of this payment allocation
     */
    @Override
    public void setPaymentIndex(long paymentIndex)
    {
        model.setPaymentIndex(paymentIndex);
    }


    /**
     * Sets the primary key of this payment allocation.
     *
     * @param primaryKey the primary key of this payment allocation
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the user index of this payment allocation.
     *
     * @param userIndex the user index of this payment allocation
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected PaymentAllocationWrapper wrap(PaymentAllocation paymentAllocation)
    {
        return new PaymentAllocationWrapper(paymentAllocation);
    }
}