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
 * This class is a wrapper for {@link Bills}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Bills
 * @generated
 */
public class BillsWrapper extends BaseModelWrapper<Bills> implements Bills, ModelWrapper<Bills>
{

    public BillsWrapper(Bills bills)
    {
        super(bills);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("billIndex", getBillIndex());
        attributes.put("billType", getBillType());
        attributes.put("userIndex", getUserIndex());
        attributes.put("paymentNumber", getPaymentNumber());
        attributes.put("billStartDate", getBillStartDate());
        attributes.put("billEndDate", getBillEndDate());
        attributes.put("createDate", getCreateDate());
        attributes.put("emailed", isEmailed());
        attributes.put("charged", isCharged());
        attributes.put("emailedSessions", isEmailedSessions());
        attributes.put("exported1", isExported1());
        attributes.put("exported2", isExported2());
        attributes.put("paymentBalance", getPaymentBalance());
        attributes.put("total", getTotal());
        attributes.put("subTotal", getSubTotal());
        attributes.put("exported3", getExported3());
        attributes.put("dueDate", getDueDate());
        attributes.put("invoicePath", getInvoicePath());
        attributes.put("preferredCurrency", getPreferredCurrency());
        attributes.put("totalForeignCurrencyCharge", getTotalForeignCurrencyCharge());
        attributes.put("toForeignCurrencyExchRate", getToForeignCurrencyExchRate());
        attributes.put("fromForeignCurrencyExchRate", getFromForeignCurrencyExchRate());
        attributes.put("foreignCurrencyTotal", getForeignCurrencyTotal());
        attributes.put("foreignCurrencySubTotal", getForeignCurrencySubTotal());
        attributes.put("unpaidAmount", getUnpaidAmount());
        attributes.put("payBydate", getPayBydate());
        attributes.put("sendForAllocation", isSendForAllocation());
        attributes.put("status", getStatus());
        attributes.put("referenceBillIndex", getReferenceBillIndex());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("lastUpdateDate", getLastUpdateDate());
        attributes.put("externalRefNo", getExternalRefNo());
        attributes.put("usagePeriodStartDate", getUsagePeriodStartDate());
        attributes.put("usagePeriodEndDate", getUsagePeriodEndDate());
        attributes.put("srcAcctIndex", getSrcAcctIndex());
        attributes.put("descAcctIndex", getDescAcctIndex());
        attributes.put("billingFunctionalCode", getBillingFunctionalCode());
        attributes.put("billTestTargetIndex", getBillTestTargetIndex());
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
        Long billIndex = (Long) attributes.get("billIndex");
        if (billIndex != null)
        {
            setBillIndex(billIndex);
        }
        Integer billType = (Integer) attributes.get("billType");
        if (billType != null)
        {
            setBillType(billType);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Integer paymentNumber = (Integer) attributes.get("paymentNumber");
        if (paymentNumber != null)
        {
            setPaymentNumber(paymentNumber);
        }
        Date billStartDate = (Date) attributes.get("billStartDate");
        if (billStartDate != null)
        {
            setBillStartDate(billStartDate);
        }
        Date billEndDate = (Date) attributes.get("billEndDate");
        if (billEndDate != null)
        {
            setBillEndDate(billEndDate);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Boolean emailed = (Boolean) attributes.get("emailed");
        if (emailed != null)
        {
            setEmailed(emailed);
        }
        Boolean charged = (Boolean) attributes.get("charged");
        if (charged != null)
        {
            setCharged(charged);
        }
        Boolean emailedSessions = (Boolean) attributes.get("emailedSessions");
        if (emailedSessions != null)
        {
            setEmailedSessions(emailedSessions);
        }
        Boolean exported1 = (Boolean) attributes.get("exported1");
        if (exported1 != null)
        {
            setExported1(exported1);
        }
        Boolean exported2 = (Boolean) attributes.get("exported2");
        if (exported2 != null)
        {
            setExported2(exported2);
        }
        Double paymentBalance = (Double) attributes.get("paymentBalance");
        if (paymentBalance != null)
        {
            setPaymentBalance(paymentBalance);
        }
        Double total = (Double) attributes.get("total");
        if (total != null)
        {
            setTotal(total);
        }
        Double subTotal = (Double) attributes.get("subTotal");
        if (subTotal != null)
        {
            setSubTotal(subTotal);
        }
        Integer exported3 = (Integer) attributes.get("exported3");
        if (exported3 != null)
        {
            setExported3(exported3);
        }
        Date dueDate = (Date) attributes.get("dueDate");
        if (dueDate != null)
        {
            setDueDate(dueDate);
        }
        String invoicePath = (String) attributes.get("invoicePath");
        if (invoicePath != null)
        {
            setInvoicePath(invoicePath);
        }
        String preferredCurrency = (String) attributes.get("preferredCurrency");
        if (preferredCurrency != null)
        {
            setPreferredCurrency(preferredCurrency);
        }
        Float totalForeignCurrencyCharge = (Float) attributes.get("totalForeignCurrencyCharge");
        if (totalForeignCurrencyCharge != null)
        {
            setTotalForeignCurrencyCharge(totalForeignCurrencyCharge);
        }
        Float toForeignCurrencyExchRate = (Float) attributes.get("toForeignCurrencyExchRate");
        if (toForeignCurrencyExchRate != null)
        {
            setToForeignCurrencyExchRate(toForeignCurrencyExchRate);
        }
        Float fromForeignCurrencyExchRate = (Float) attributes.get("fromForeignCurrencyExchRate");
        if (fromForeignCurrencyExchRate != null)
        {
            setFromForeignCurrencyExchRate(fromForeignCurrencyExchRate);
        }
        Double foreignCurrencyTotal = (Double) attributes.get("foreignCurrencyTotal");
        if (foreignCurrencyTotal != null)
        {
            setForeignCurrencyTotal(foreignCurrencyTotal);
        }
        Double foreignCurrencySubTotal = (Double) attributes.get("foreignCurrencySubTotal");
        if (foreignCurrencySubTotal != null)
        {
            setForeignCurrencySubTotal(foreignCurrencySubTotal);
        }
        Double unpaidAmount = (Double) attributes.get("unpaidAmount");
        if (unpaidAmount != null)
        {
            setUnpaidAmount(unpaidAmount);
        }
        Date payBydate = (Date) attributes.get("payBydate");
        if (payBydate != null)
        {
            setPayBydate(payBydate);
        }
        Boolean sendForAllocation = (Boolean) attributes.get("sendForAllocation");
        if (sendForAllocation != null)
        {
            setSendForAllocation(sendForAllocation);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        Integer referenceBillIndex = (Integer) attributes.get("referenceBillIndex");
        if (referenceBillIndex != null)
        {
            setReferenceBillIndex(referenceBillIndex);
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
        Date lastUpdateDate = (Date) attributes.get("lastUpdateDate");
        if (lastUpdateDate != null)
        {
            setLastUpdateDate(lastUpdateDate);
        }
        String externalRefNo = (String) attributes.get("externalRefNo");
        if (externalRefNo != null)
        {
            setExternalRefNo(externalRefNo);
        }
        Date usagePeriodStartDate = (Date) attributes.get("usagePeriodStartDate");
        if (usagePeriodStartDate != null)
        {
            setUsagePeriodStartDate(usagePeriodStartDate);
        }
        Date usagePeriodEndDate = (Date) attributes.get("usagePeriodEndDate");
        if (usagePeriodEndDate != null)
        {
            setUsagePeriodEndDate(usagePeriodEndDate);
        }
        Integer srcAcctIndex = (Integer) attributes.get("srcAcctIndex");
        if (srcAcctIndex != null)
        {
            setSrcAcctIndex(srcAcctIndex);
        }
        Integer descAcctIndex = (Integer) attributes.get("descAcctIndex");
        if (descAcctIndex != null)
        {
            setDescAcctIndex(descAcctIndex);
        }
        Integer billingFunctionalCode = (Integer) attributes.get("billingFunctionalCode");
        if (billingFunctionalCode != null)
        {
            setBillingFunctionalCode(billingFunctionalCode);
        }
        Integer billTestTargetIndex = (Integer) attributes.get("billTestTargetIndex");
        if (billTestTargetIndex != null)
        {
            setBillTestTargetIndex(billTestTargetIndex);
        }
    }


    /**
     * Returns the bill end date of this bills.
     *
     * @return the bill end date of this bills
     */
    @Override
    public Date getBillEndDate()
    {
        return model.getBillEndDate();
    }


    /**
     * Returns the bill index of this bills.
     *
     * @return the bill index of this bills
     */
    @Override
    public long getBillIndex()
    {
        return model.getBillIndex();
    }


    /**
     * Returns the billing functional code of this bills.
     *
     * @return the billing functional code of this bills
     */
    @Override
    public int getBillingFunctionalCode()
    {
        return model.getBillingFunctionalCode();
    }


    /**
     * Returns the bill start date of this bills.
     *
     * @return the bill start date of this bills
     */
    @Override
    public Date getBillStartDate()
    {
        return model.getBillStartDate();
    }


    /**
     * Returns the bill test target index of this bills.
     *
     * @return the bill test target index of this bills
     */
    @Override
    public int getBillTestTargetIndex()
    {
        return model.getBillTestTargetIndex();
    }


    /**
     * Returns the bill type of this bills.
     *
     * @return the bill type of this bills
     */
    @Override
    public int getBillType()
    {
        return model.getBillType();
    }


    /**
     * Returns the charged of this bills.
     *
     * @return the charged of this bills
     */
    @Override
    public boolean getCharged()
    {
        return model.getCharged();
    }


    /**
     * Returns the company ID of this bills.
     *
     * @return the company ID of this bills
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this bills.
     *
     * @return the create date of this bills
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Retrieves a string representation of the bill's creation date. The format for the
     * date string is determined by the system's locale-specific date format settings.
     *
     * @return A formatted string representing the creation date of the
     *         bill. @AIGeneratedComment.
     */
    @Override
    public String getCreateDateString()
    {
        return model.getCreateDateString();
    }


    /**
     * Returns the custom field1 of this bills.
     *
     * @return the custom field1 of this bills
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this bills.
     *
     * @return the custom field2 of this bills
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this bills.
     *
     * @return the custom field3 of this bills
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this bills.
     *
     * @return the custom field4 of this bills
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this bills.
     *
     * @return the custom field5 of this bills
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the desc acct index of this bills.
     *
     * @return the desc acct index of this bills
     */
    @Override
    public int getDescAcctIndex()
    {
        return model.getDescAcctIndex();
    }


    /**
     * Returns the due date of this bills.
     *
     * @return the due date of this bills
     */
    @Override
    public Date getDueDate()
    {
        return model.getDueDate();
    }


    /**
     * Returns the emailed of this bills.
     *
     * @return the emailed of this bills
     */
    @Override
    public boolean getEmailed()
    {
        return model.getEmailed();
    }


    /**
     * Returns the emailed sessions of this bills.
     *
     * @return the emailed sessions of this bills
     */
    @Override
    public boolean getEmailedSessions()
    {
        return model.getEmailedSessions();
    }


    /**
     * Returns the exported1 of this bills.
     *
     * @return the exported1 of this bills
     */
    @Override
    public boolean getExported1()
    {
        return model.getExported1();
    }


    /**
     * Returns the exported2 of this bills.
     *
     * @return the exported2 of this bills
     */
    @Override
    public boolean getExported2()
    {
        return model.getExported2();
    }


    /**
     * Returns the exported3 of this bills.
     *
     * @return the exported3 of this bills
     */
    @Override
    public int getExported3()
    {
        return model.getExported3();
    }


    /**
     * Returns the external ref no of this bills.
     *
     * @return the external ref no of this bills
     */
    @Override
    public String getExternalRefNo()
    {
        return model.getExternalRefNo();
    }


    /**
     * Returns the foreign currency sub total of this bills.
     *
     * @return the foreign currency sub total of this bills
     */
    @Override
    public double getForeignCurrencySubTotal()
    {
        return model.getForeignCurrencySubTotal();
    }


    /**
     * Returns the foreign currency total of this bills.
     *
     * @return the foreign currency total of this bills
     */
    @Override
    public double getForeignCurrencyTotal()
    {
        return model.getForeignCurrencyTotal();
    }


    /**
     * Returns the from foreign currency exch rate of this bills.
     *
     * @return the from foreign currency exch rate of this bills
     */
    @Override
    public float getFromForeignCurrencyExchRate()
    {
        return model.getFromForeignCurrencyExchRate();
    }


    /**
     * Returns the invoice path of this bills.
     *
     * @return the invoice path of this bills
     */
    @Override
    public String getInvoicePath()
    {
        return model.getInvoicePath();
    }


    /**
     * Returns the last update date of this bills.
     *
     * @return the last update date of this bills
     */
    @Override
    public Date getLastUpdateDate()
    {
        return model.getLastUpdateDate();
    }


    /**
     * Returns the pay bydate of this bills.
     *
     * @return the pay bydate of this bills
     */
    @Override
    public Date getPayBydate()
    {
        return model.getPayBydate();
    }


    /**
     * Returns the payment balance of this bills.
     *
     * @return the payment balance of this bills
     */
    @Override
    public double getPaymentBalance()
    {
        return model.getPaymentBalance();
    }


    /**
     * Returns the payment number of this bills.
     *
     * @return the payment number of this bills
     */
    @Override
    public int getPaymentNumber()
    {
        return model.getPaymentNumber();
    }


    /**
     * Returns the preferred currency of this bills.
     *
     * @return the preferred currency of this bills
     */
    @Override
    public String getPreferredCurrency()
    {
        return model.getPreferredCurrency();
    }


    /**
     * Returns the primary key of this bills.
     *
     * @return the primary key of this bills
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reference bill index of this bills.
     *
     * @return the reference bill index of this bills
     */
    @Override
    public int getReferenceBillIndex()
    {
        return model.getReferenceBillIndex();
    }


    /**
     * Returns the send for allocation of this bills.
     *
     * @return the send for allocation of this bills
     */
    @Override
    public boolean getSendForAllocation()
    {
        return model.getSendForAllocation();
    }


    /**
     * Returns the src acct index of this bills.
     *
     * @return the src acct index of this bills
     */
    @Override
    public int getSrcAcctIndex()
    {
        return model.getSrcAcctIndex();
    }


    /**
     * Returns the status of this bills.
     *
     * @return the status of this bills
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the sub total of this bills.
     *
     * @return the sub total of this bills
     */
    @Override
    public double getSubTotal()
    {
        return model.getSubTotal();
    }


    /**
     * Returns the to foreign currency exch rate of this bills.
     *
     * @return the to foreign currency exch rate of this bills
     */
    @Override
    public float getToForeignCurrencyExchRate()
    {
        return model.getToForeignCurrencyExchRate();
    }


    /**
     * Returns the total of this bills.
     *
     * @return the total of this bills
     */
    @Override
    public double getTotal()
    {
        return model.getTotal();
    }


    /**
     * Returns the total foreign currency charge of this bills.
     *
     * @return the total foreign currency charge of this bills
     */
    @Override
    public float getTotalForeignCurrencyCharge()
    {
        return model.getTotalForeignCurrencyCharge();
    }


    /**
     * Retrieves a string representation of the total bill amount. The total amount is
     * formatted according to the currency format specified in the system's constants map.
     *
     * @return A formatted string representing the total bill amount. @AIGeneratedComment.
     */
    @Override
    public String getTotalString()
    {
        return model.getTotalString();
    }


    /**
     * Returns the unpaid amount of this bills.
     *
     * @return the unpaid amount of this bills
     */
    @Override
    public double getUnpaidAmount()
    {
        return model.getUnpaidAmount();
    }


    /**
     * Returns the usage period end date of this bills.
     *
     * @return the usage period end date of this bills
     */
    @Override
    public Date getUsagePeriodEndDate()
    {
        return model.getUsagePeriodEndDate();
    }


    /**
     * Returns the usage period start date of this bills.
     *
     * @return the usage period start date of this bills
     */
    @Override
    public Date getUsagePeriodStartDate()
    {
        return model.getUsagePeriodStartDate();
    }


    /**
     * Returns the user index of this bills.
     *
     * @return the user index of this bills
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    /**
     * Returns <code>true</code> if this bills is charged.
     *
     * @return <code>true</code> if this bills is charged; <code>false</code> otherwise
     */
    @Override
    public boolean isCharged()
    {
        return model.isCharged();
    }


    /**
     * Returns <code>true</code> if this bills is emailed.
     *
     * @return <code>true</code> if this bills is emailed; <code>false</code> otherwise
     */
    @Override
    public boolean isEmailed()
    {
        return model.isEmailed();
    }


    /**
     * Returns <code>true</code> if this bills is emailed sessions.
     *
     * @return <code>true</code> if this bills is emailed sessions; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isEmailedSessions()
    {
        return model.isEmailedSessions();
    }


    /**
     * Returns <code>true</code> if this bills is exported1.
     *
     * @return <code>true</code> if this bills is exported1; <code>false</code> otherwise
     */
    @Override
    public boolean isExported1()
    {
        return model.isExported1();
    }


    /**
     * Returns <code>true</code> if this bills is exported2.
     *
     * @return <code>true</code> if this bills is exported2; <code>false</code> otherwise
     */
    @Override
    public boolean isExported2()
    {
        return model.isExported2();
    }


    /**
     * Returns <code>true</code> if this bills is send for allocation.
     *
     * @return <code>true</code> if this bills is send for allocation; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isSendForAllocation()
    {
        return model.isSendForAllocation();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bill end date of this bills.
     *
     * @param billEndDate the bill end date of this bills
     */
    @Override
    public void setBillEndDate(Date billEndDate)
    {
        model.setBillEndDate(billEndDate);
    }


    /**
     * Sets the bill index of this bills.
     *
     * @param billIndex the bill index of this bills
     */
    @Override
    public void setBillIndex(long billIndex)
    {
        model.setBillIndex(billIndex);
    }


    /**
     * Sets the billing functional code of this bills.
     *
     * @param billingFunctionalCode the billing functional code of this bills
     */
    @Override
    public void setBillingFunctionalCode(int billingFunctionalCode)
    {
        model.setBillingFunctionalCode(billingFunctionalCode);
    }


    /**
     * Sets the bill start date of this bills.
     *
     * @param billStartDate the bill start date of this bills
     */
    @Override
    public void setBillStartDate(Date billStartDate)
    {
        model.setBillStartDate(billStartDate);
    }


    /**
     * Sets the bill test target index of this bills.
     *
     * @param billTestTargetIndex the bill test target index of this bills
     */
    @Override
    public void setBillTestTargetIndex(int billTestTargetIndex)
    {
        model.setBillTestTargetIndex(billTestTargetIndex);
    }


    /**
     * Sets the bill type of this bills.
     *
     * @param billType the bill type of this bills
     */
    @Override
    public void setBillType(int billType)
    {
        model.setBillType(billType);
    }


    /**
     * Sets whether this bills is charged.
     *
     * @param charged the charged of this bills
     */
    @Override
    public void setCharged(boolean charged)
    {
        model.setCharged(charged);
    }


    /**
     * Sets the company ID of this bills.
     *
     * @param companyId the company ID of this bills
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this bills.
     *
     * @param createDate the create date of this bills
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the custom field1 of this bills.
     *
     * @param customField1 the custom field1 of this bills
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this bills.
     *
     * @param customField2 the custom field2 of this bills
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this bills.
     *
     * @param customField3 the custom field3 of this bills
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this bills.
     *
     * @param customField4 the custom field4 of this bills
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this bills.
     *
     * @param customField5 the custom field5 of this bills
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the desc acct index of this bills.
     *
     * @param descAcctIndex the desc acct index of this bills
     */
    @Override
    public void setDescAcctIndex(int descAcctIndex)
    {
        model.setDescAcctIndex(descAcctIndex);
    }


    /**
     * Sets the due date of this bills.
     *
     * @param dueDate the due date of this bills
     */
    @Override
    public void setDueDate(Date dueDate)
    {
        model.setDueDate(dueDate);
    }


    /**
     * Sets whether this bills is emailed.
     *
     * @param emailed the emailed of this bills
     */
    @Override
    public void setEmailed(boolean emailed)
    {
        model.setEmailed(emailed);
    }


    /**
     * Sets whether this bills is emailed sessions.
     *
     * @param emailedSessions the emailed sessions of this bills
     */
    @Override
    public void setEmailedSessions(boolean emailedSessions)
    {
        model.setEmailedSessions(emailedSessions);
    }


    /**
     * Sets whether this bills is exported1.
     *
     * @param exported1 the exported1 of this bills
     */
    @Override
    public void setExported1(boolean exported1)
    {
        model.setExported1(exported1);
    }


    /**
     * Sets whether this bills is exported2.
     *
     * @param exported2 the exported2 of this bills
     */
    @Override
    public void setExported2(boolean exported2)
    {
        model.setExported2(exported2);
    }


    /**
     * Sets the exported3 of this bills.
     *
     * @param exported3 the exported3 of this bills
     */
    @Override
    public void setExported3(int exported3)
    {
        model.setExported3(exported3);
    }


    /**
     * Sets the external ref no of this bills.
     *
     * @param externalRefNo the external ref no of this bills
     */
    @Override
    public void setExternalRefNo(String externalRefNo)
    {
        model.setExternalRefNo(externalRefNo);
    }


    /**
     * Sets the foreign currency sub total of this bills.
     *
     * @param foreignCurrencySubTotal the foreign currency sub total of this bills
     */
    @Override
    public void setForeignCurrencySubTotal(double foreignCurrencySubTotal)
    {
        model.setForeignCurrencySubTotal(foreignCurrencySubTotal);
    }


    /**
     * Sets the foreign currency total of this bills.
     *
     * @param foreignCurrencyTotal the foreign currency total of this bills
     */
    @Override
    public void setForeignCurrencyTotal(double foreignCurrencyTotal)
    {
        model.setForeignCurrencyTotal(foreignCurrencyTotal);
    }


    /**
     * Sets the from foreign currency exch rate of this bills.
     *
     * @param fromForeignCurrencyExchRate the from foreign currency exch rate of this
     *            bills
     */
    @Override
    public void setFromForeignCurrencyExchRate(float fromForeignCurrencyExchRate)
    {
        model.setFromForeignCurrencyExchRate(fromForeignCurrencyExchRate);
    }


    /**
     * Sets the invoice path of this bills.
     *
     * @param invoicePath the invoice path of this bills
     */
    @Override
    public void setInvoicePath(String invoicePath)
    {
        model.setInvoicePath(invoicePath);
    }


    /**
     * Sets the last update date of this bills.
     *
     * @param lastUpdateDate the last update date of this bills
     */
    @Override
    public void setLastUpdateDate(Date lastUpdateDate)
    {
        model.setLastUpdateDate(lastUpdateDate);
    }


    /**
     * Sets the pay bydate of this bills.
     *
     * @param payBydate the pay bydate of this bills
     */
    @Override
    public void setPayBydate(Date payBydate)
    {
        model.setPayBydate(payBydate);
    }


    /**
     * Sets the payment balance of this bills.
     *
     * @param paymentBalance the payment balance of this bills
     */
    @Override
    public void setPaymentBalance(double paymentBalance)
    {
        model.setPaymentBalance(paymentBalance);
    }


    /**
     * Sets the payment number of this bills.
     *
     * @param paymentNumber the payment number of this bills
     */
    @Override
    public void setPaymentNumber(int paymentNumber)
    {
        model.setPaymentNumber(paymentNumber);
    }


    /**
     * Sets the preferred currency of this bills.
     *
     * @param preferredCurrency the preferred currency of this bills
     */
    @Override
    public void setPreferredCurrency(String preferredCurrency)
    {
        model.setPreferredCurrency(preferredCurrency);
    }


    /**
     * Sets the primary key of this bills.
     *
     * @param primaryKey the primary key of this bills
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the reference bill index of this bills.
     *
     * @param referenceBillIndex the reference bill index of this bills
     */
    @Override
    public void setReferenceBillIndex(int referenceBillIndex)
    {
        model.setReferenceBillIndex(referenceBillIndex);
    }


    /**
     * Sets whether this bills is send for allocation.
     *
     * @param sendForAllocation the send for allocation of this bills
     */
    @Override
    public void setSendForAllocation(boolean sendForAllocation)
    {
        model.setSendForAllocation(sendForAllocation);
    }


    /**
     * Sets the src acct index of this bills.
     *
     * @param srcAcctIndex the src acct index of this bills
     */
    @Override
    public void setSrcAcctIndex(int srcAcctIndex)
    {
        model.setSrcAcctIndex(srcAcctIndex);
    }


    /**
     * Sets the status of this bills.
     *
     * @param status the status of this bills
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the sub total of this bills.
     *
     * @param subTotal the sub total of this bills
     */
    @Override
    public void setSubTotal(double subTotal)
    {
        model.setSubTotal(subTotal);
    }


    /**
     * Sets the to foreign currency exch rate of this bills.
     *
     * @param toForeignCurrencyExchRate the to foreign currency exch rate of this bills
     */
    @Override
    public void setToForeignCurrencyExchRate(float toForeignCurrencyExchRate)
    {
        model.setToForeignCurrencyExchRate(toForeignCurrencyExchRate);
    }


    /**
     * Sets the total of this bills.
     *
     * @param total the total of this bills
     */
    @Override
    public void setTotal(double total)
    {
        model.setTotal(total);
    }


    /**
     * Sets the total foreign currency charge of this bills.
     *
     * @param totalForeignCurrencyCharge the total foreign currency charge of this bills
     */
    @Override
    public void setTotalForeignCurrencyCharge(float totalForeignCurrencyCharge)
    {
        model.setTotalForeignCurrencyCharge(totalForeignCurrencyCharge);
    }


    /**
     * Sets the unpaid amount of this bills.
     *
     * @param unpaidAmount the unpaid amount of this bills
     */
    @Override
    public void setUnpaidAmount(double unpaidAmount)
    {
        model.setUnpaidAmount(unpaidAmount);
    }


    /**
     * Sets the usage period end date of this bills.
     *
     * @param usagePeriodEndDate the usage period end date of this bills
     */
    @Override
    public void setUsagePeriodEndDate(Date usagePeriodEndDate)
    {
        model.setUsagePeriodEndDate(usagePeriodEndDate);
    }


    /**
     * Sets the usage period start date of this bills.
     *
     * @param usagePeriodStartDate the usage period start date of this bills
     */
    @Override
    public void setUsagePeriodStartDate(Date usagePeriodStartDate)
    {
        model.setUsagePeriodStartDate(usagePeriodStartDate);
    }


    /**
     * Sets the user index of this bills.
     *
     * @param userIndex the user index of this bills
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected BillsWrapper wrap(Bills bills)
    {
        return new BillsWrapper(bills);
    }
}