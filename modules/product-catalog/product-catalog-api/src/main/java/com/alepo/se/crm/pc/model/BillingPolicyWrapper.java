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
package com.alepo.se.crm.pc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link BillingPolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillingPolicy
 * @generated
 */
public class BillingPolicyWrapper extends BaseModelWrapper<BillingPolicy> implements BillingPolicy, ModelWrapper<BillingPolicy>
{

    public BillingPolicyWrapper(BillingPolicy billingPolicy)
    {
        super(billingPolicy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("billingPolicyIndex", getBillingPolicyIndex());
        attributes.put("billingPolicyName", getBillingPolicyName());
        attributes.put("description", getDescription());
        attributes.put("isWithdrawn", isIsWithdrawn());
        attributes.put("billingThreshold", getBillingThreshold());
        attributes.put("cycleDuration", getCycleDuration());
        attributes.put("cyclesBeforeInvoicing", getCyclesBeforeInvoicing());
        attributes.put("billingAction", getBillingAction());
        attributes.put("maxPaymentDebt", getMaxPaymentDebt());
        attributes.put("isActive", isIsActive());
        attributes.put("cycleDate", getCycleDate());
        attributes.put("isBillInAdvance", isIsBillInAdvance());
        attributes.put("prorateFirstPeriod", isProrateFirstPeriod());
        attributes.put("billOnAnniversary", isBillOnAnniversary());
        attributes.put("isPrepaid", isIsPrepaid());
        attributes.put("taxPolicyIndex", getTaxPolicyIndex());
        attributes.put("startOnFirstConnect", isStartOnFirstConnect());
        attributes.put("gracePeriodDays", getGracePeriodDays());
        attributes.put("discountPolicyIndexes", getDiscountPolicyIndexes());
        attributes.put("maxBalanceThenBill", getMaxBalanceThenBill());
        attributes.put("autoDeleteDays", getAutoDeleteDays());
        attributes.put("newAccountIndex", getNewAccountIndex());
        attributes.put("invoiceTemplate", getInvoiceTemplate());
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
        attributes.put("customNumField6", getCustomNumField6());
        attributes.put("customNumField7", getCustomNumField7());
        attributes.put("customNumField8", getCustomNumField8());
        attributes.put("customNumField9", getCustomNumField9());
        attributes.put("customNumField10", getCustomNumField10());
        attributes.put("customDate1", getCustomDate1());
        attributes.put("customDate2", getCustomDate2());
        attributes.put("customDate3", getCustomDate3());
        attributes.put("customDate4", getCustomDate4());
        attributes.put("customDate5", getCustomDate5());
        attributes.put("freezeAccountPolicyIndex", getFreezeAccountPolicyIndex());
        attributes.put("refundRecurringFee", getRefundRecurringFee());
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
        Long billingPolicyIndex = (Long) attributes.get("billingPolicyIndex");
        if (billingPolicyIndex != null)
        {
            setBillingPolicyIndex(billingPolicyIndex);
        }
        String billingPolicyName = (String) attributes.get("billingPolicyName");
        if (billingPolicyName != null)
        {
            setBillingPolicyName(billingPolicyName);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Boolean isWithdrawn = (Boolean) attributes.get("isWithdrawn");
        if (isWithdrawn != null)
        {
            setIsWithdrawn(isWithdrawn);
        }
        Integer billingThreshold = (Integer) attributes.get("billingThreshold");
        if (billingThreshold != null)
        {
            setBillingThreshold(billingThreshold);
        }
        Integer cycleDuration = (Integer) attributes.get("cycleDuration");
        if (cycleDuration != null)
        {
            setCycleDuration(cycleDuration);
        }
        Integer cyclesBeforeInvoicing = (Integer) attributes.get("cyclesBeforeInvoicing");
        if (cyclesBeforeInvoicing != null)
        {
            setCyclesBeforeInvoicing(cyclesBeforeInvoicing);
        }
        Integer billingAction = (Integer) attributes.get("billingAction");
        if (billingAction != null)
        {
            setBillingAction(billingAction);
        }
        Long maxPaymentDebt = (Long) attributes.get("maxPaymentDebt");
        if (maxPaymentDebt != null)
        {
            setMaxPaymentDebt(maxPaymentDebt);
        }
        Boolean isActive = (Boolean) attributes.get("isActive");
        if (isActive != null)
        {
            setIsActive(isActive);
        }
        Integer cycleDate = (Integer) attributes.get("cycleDate");
        if (cycleDate != null)
        {
            setCycleDate(cycleDate);
        }
        Boolean isBillInAdvance = (Boolean) attributes.get("isBillInAdvance");
        if (isBillInAdvance != null)
        {
            setIsBillInAdvance(isBillInAdvance);
        }
        Boolean prorateFirstPeriod = (Boolean) attributes.get("prorateFirstPeriod");
        if (prorateFirstPeriod != null)
        {
            setProrateFirstPeriod(prorateFirstPeriod);
        }
        Boolean billOnAnniversary = (Boolean) attributes.get("billOnAnniversary");
        if (billOnAnniversary != null)
        {
            setBillOnAnniversary(billOnAnniversary);
        }
        Boolean isPrepaid = (Boolean) attributes.get("isPrepaid");
        if (isPrepaid != null)
        {
            setIsPrepaid(isPrepaid);
        }
        Integer taxPolicyIndex = (Integer) attributes.get("taxPolicyIndex");
        if (taxPolicyIndex != null)
        {
            setTaxPolicyIndex(taxPolicyIndex);
        }
        Boolean startOnFirstConnect = (Boolean) attributes.get("startOnFirstConnect");
        if (startOnFirstConnect != null)
        {
            setStartOnFirstConnect(startOnFirstConnect);
        }
        Integer gracePeriodDays = (Integer) attributes.get("gracePeriodDays");
        if (gracePeriodDays != null)
        {
            setGracePeriodDays(gracePeriodDays);
        }
        String discountPolicyIndexes = (String) attributes.get("discountPolicyIndexes");
        if (discountPolicyIndexes != null)
        {
            setDiscountPolicyIndexes(discountPolicyIndexes);
        }
        Integer maxBalanceThenBill = (Integer) attributes.get("maxBalanceThenBill");
        if (maxBalanceThenBill != null)
        {
            setMaxBalanceThenBill(maxBalanceThenBill);
        }
        Integer autoDeleteDays = (Integer) attributes.get("autoDeleteDays");
        if (autoDeleteDays != null)
        {
            setAutoDeleteDays(autoDeleteDays);
        }
        Integer newAccountIndex = (Integer) attributes.get("newAccountIndex");
        if (newAccountIndex != null)
        {
            setNewAccountIndex(newAccountIndex);
        }
        String invoiceTemplate = (String) attributes.get("invoiceTemplate");
        if (invoiceTemplate != null)
        {
            setInvoiceTemplate(invoiceTemplate);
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
        Long customNumField6 = (Long) attributes.get("customNumField6");
        if (customNumField6 != null)
        {
            setCustomNumField6(customNumField6);
        }
        Long customNumField7 = (Long) attributes.get("customNumField7");
        if (customNumField7 != null)
        {
            setCustomNumField7(customNumField7);
        }
        Long customNumField8 = (Long) attributes.get("customNumField8");
        if (customNumField8 != null)
        {
            setCustomNumField8(customNumField8);
        }
        Long customNumField9 = (Long) attributes.get("customNumField9");
        if (customNumField9 != null)
        {
            setCustomNumField9(customNumField9);
        }
        Long customNumField10 = (Long) attributes.get("customNumField10");
        if (customNumField10 != null)
        {
            setCustomNumField10(customNumField10);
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
        Long freezeAccountPolicyIndex = (Long) attributes.get("freezeAccountPolicyIndex");
        if (freezeAccountPolicyIndex != null)
        {
            setFreezeAccountPolicyIndex(freezeAccountPolicyIndex);
        }
        Integer refundRecurringFee = (Integer) attributes.get("refundRecurringFee");
        if (refundRecurringFee != null)
        {
            setRefundRecurringFee(refundRecurringFee);
        }
    }


    /**
     * Returns the auto delete days of this billing policy.
     *
     * @return the auto delete days of this billing policy
     */
    @Override
    public Integer getAutoDeleteDays()
    {
        return model.getAutoDeleteDays();
    }


    /**
     * Returns the billing action of this billing policy.
     *
     * @return the billing action of this billing policy
     */
    @Override
    public int getBillingAction()
    {
        return model.getBillingAction();
    }


    /**
     * Retrieves the duration of the billing policy.
     *
     * @return The duration, in days, of the billing policy as an
     *         integer. @AIGeneratedComment.
     */
    @Override
    public int getBillingPolicyDuration()
    {
        return model.getBillingPolicyDuration();
    }


    /**
     * Returns the billing policy index of this billing policy.
     *
     * @return the billing policy index of this billing policy
     */
    @Override
    public long getBillingPolicyIndex()
    {
        return model.getBillingPolicyIndex();
    }


    /**
     * Returns the billing policy name of this billing policy.
     *
     * @return the billing policy name of this billing policy
     */
    @Override
    public String getBillingPolicyName()
    {
        return model.getBillingPolicyName();
    }


    /**
     * Returns the billing threshold of this billing policy.
     *
     * @return the billing threshold of this billing policy
     */
    @Override
    public int getBillingThreshold()
    {
        return model.getBillingThreshold();
    }


    /**
     * Returns the bill on anniversary of this billing policy.
     *
     * @return the bill on anniversary of this billing policy
     */
    @Override
    public boolean getBillOnAnniversary()
    {
        return model.getBillOnAnniversary();
    }


    /**
     * Returns the company ID of this billing policy.
     *
     * @return the company ID of this billing policy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom date1 of this billing policy.
     *
     * @return the custom date1 of this billing policy
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this billing policy.
     *
     * @return the custom date2 of this billing policy
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this billing policy.
     *
     * @return the custom date3 of this billing policy
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this billing policy.
     *
     * @return the custom date4 of this billing policy
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this billing policy.
     *
     * @return the custom date5 of this billing policy
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the custom field1 of this billing policy.
     *
     * @return the custom field1 of this billing policy
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this billing policy.
     *
     * @return the custom field2 of this billing policy
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this billing policy.
     *
     * @return the custom field3 of this billing policy
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this billing policy.
     *
     * @return the custom field4 of this billing policy
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this billing policy.
     *
     * @return the custom field5 of this billing policy
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this billing policy.
     *
     * @return the custom num field1 of this billing policy
     */
    @Override
    public double getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field10 of this billing policy.
     *
     * @return the custom num field10 of this billing policy
     */
    @Override
    public long getCustomNumField10()
    {
        return model.getCustomNumField10();
    }


    /**
     * Returns the custom num field2 of this billing policy.
     *
     * @return the custom num field2 of this billing policy
     */
    @Override
    public double getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this billing policy.
     *
     * @return the custom num field3 of this billing policy
     */
    @Override
    public double getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this billing policy.
     *
     * @return the custom num field4 of this billing policy
     */
    @Override
    public double getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this billing policy.
     *
     * @return the custom num field5 of this billing policy
     */
    @Override
    public double getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the custom num field6 of this billing policy.
     *
     * @return the custom num field6 of this billing policy
     */
    @Override
    public long getCustomNumField6()
    {
        return model.getCustomNumField6();
    }


    /**
     * Returns the custom num field7 of this billing policy.
     *
     * @return the custom num field7 of this billing policy
     */
    @Override
    public long getCustomNumField7()
    {
        return model.getCustomNumField7();
    }


    /**
     * Returns the custom num field8 of this billing policy.
     *
     * @return the custom num field8 of this billing policy
     */
    @Override
    public long getCustomNumField8()
    {
        return model.getCustomNumField8();
    }


    /**
     * Returns the custom num field9 of this billing policy.
     *
     * @return the custom num field9 of this billing policy
     */
    @Override
    public long getCustomNumField9()
    {
        return model.getCustomNumField9();
    }


    /**
     * Returns the cycle date of this billing policy.
     *
     * @return the cycle date of this billing policy
     */
    @Override
    public int getCycleDate()
    {
        return model.getCycleDate();
    }


    /**
     * Returns the cycle duration of this billing policy.
     *
     * @return the cycle duration of this billing policy
     */
    @Override
    public int getCycleDuration()
    {
        return model.getCycleDuration();
    }


    /**
     * Returns the cycles before invoicing of this billing policy.
     *
     * @return the cycles before invoicing of this billing policy
     */
    @Override
    public int getCyclesBeforeInvoicing()
    {
        return model.getCyclesBeforeInvoicing();
    }


    /**
     * Returns the description of this billing policy.
     *
     * @return the description of this billing policy
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the discount policy indexes of this billing policy.
     *
     * @return the discount policy indexes of this billing policy
     */
    @Override
    public String getDiscountPolicyIndexes()
    {
        return model.getDiscountPolicyIndexes();
    }


    /**
     * Returns the freeze account policy index of this billing policy.
     *
     * @return the freeze account policy index of this billing policy
     */
    @Override
    public long getFreezeAccountPolicyIndex()
    {
        return model.getFreezeAccountPolicyIndex();
    }


    /**
     * Returns the grace period days of this billing policy.
     *
     * @return the grace period days of this billing policy
     */
    @Override
    public int getGracePeriodDays()
    {
        return model.getGracePeriodDays();
    }


    /**
     * Returns the invoice template of this billing policy.
     *
     * @return the invoice template of this billing policy
     */
    @Override
    public String getInvoiceTemplate()
    {
        return model.getInvoiceTemplate();
    }


    /**
     * Returns the is active of this billing policy.
     *
     * @return the is active of this billing policy
     */
    @Override
    public boolean getIsActive()
    {
        return model.getIsActive();
    }


    /**
     * Returns the is bill in advance of this billing policy.
     *
     * @return the is bill in advance of this billing policy
     */
    @Override
    public boolean getIsBillInAdvance()
    {
        return model.getIsBillInAdvance();
    }


    /**
     * Returns the is prepaid of this billing policy.
     *
     * @return the is prepaid of this billing policy
     */
    @Override
    public boolean getIsPrepaid()
    {
        return model.getIsPrepaid();
    }


    /**
     * Returns the is withdrawn of this billing policy.
     *
     * @return the is withdrawn of this billing policy
     */
    @Override
    public boolean getIsWithdrawn()
    {
        return model.getIsWithdrawn();
    }


    /**
     * Returns the max balance then bill of this billing policy.
     *
     * @return the max balance then bill of this billing policy
     */
    @Override
    public int getMaxBalanceThenBill()
    {
        return model.getMaxBalanceThenBill();
    }


    /**
     * Returns the max payment debt of this billing policy.
     *
     * @return the max payment debt of this billing policy
     */
    @Override
    public long getMaxPaymentDebt()
    {
        return model.getMaxPaymentDebt();
    }


    /**
     * Returns the new account index of this billing policy.
     *
     * @return the new account index of this billing policy
     */
    @Override
    public Integer getNewAccountIndex()
    {
        return model.getNewAccountIndex();
    }


    /**
     * Returns the primary key of this billing policy.
     *
     * @return the primary key of this billing policy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the prorate first period of this billing policy.
     *
     * @return the prorate first period of this billing policy
     */
    @Override
    public boolean getProrateFirstPeriod()
    {
        return model.getProrateFirstPeriod();
    }


    /**
     * Returns the refund recurring fee of this billing policy.
     *
     * @return the refund recurring fee of this billing policy
     */
    @Override
    public int getRefundRecurringFee()
    {
        return model.getRefundRecurringFee();
    }


    /**
     * Returns the start on first connect of this billing policy.
     *
     * @return the start on first connect of this billing policy
     */
    @Override
    public boolean getStartOnFirstConnect()
    {
        return model.getStartOnFirstConnect();
    }


    /**
     * Returns the tax policy index of this billing policy.
     *
     * @return the tax policy index of this billing policy
     */
    @Override
    public int getTaxPolicyIndex()
    {
        return model.getTaxPolicyIndex();
    }


    /**
     * Returns <code>true</code> if this billing policy is bill on anniversary.
     *
     * @return <code>true</code> if this billing policy is bill on anniversary;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isBillOnAnniversary()
    {
        return model.isBillOnAnniversary();
    }


    /**
     * Returns <code>true</code> if this billing policy is is active.
     *
     * @return <code>true</code> if this billing policy is is active; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isIsActive()
    {
        return model.isIsActive();
    }


    /**
     * Returns <code>true</code> if this billing policy is is bill in advance.
     *
     * @return <code>true</code> if this billing policy is is bill in advance;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsBillInAdvance()
    {
        return model.isIsBillInAdvance();
    }


    /**
     * Returns <code>true</code> if this billing policy is is prepaid.
     *
     * @return <code>true</code> if this billing policy is is prepaid; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isIsPrepaid()
    {
        return model.isIsPrepaid();
    }


    /**
     * Returns <code>true</code> if this billing policy is is withdrawn.
     *
     * @return <code>true</code> if this billing policy is is withdrawn;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsWithdrawn()
    {
        return model.isIsWithdrawn();
    }


    /**
     * Returns <code>true</code> if this billing policy is prorate first period.
     *
     * @return <code>true</code> if this billing policy is prorate first period;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isProrateFirstPeriod()
    {
        return model.isProrateFirstPeriod();
    }


    /**
     * Returns <code>true</code> if this billing policy is start on first connect.
     *
     * @return <code>true</code> if this billing policy is start on first connect;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isStartOnFirstConnect()
    {
        return model.isStartOnFirstConnect();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the auto delete days of this billing policy.
     *
     * @param autoDeleteDays the auto delete days of this billing policy
     */
    @Override
    public void setAutoDeleteDays(Integer autoDeleteDays)
    {
        model.setAutoDeleteDays(autoDeleteDays);
    }


    /**
     * Sets the billing action of this billing policy.
     *
     * @param billingAction the billing action of this billing policy
     */
    @Override
    public void setBillingAction(int billingAction)
    {
        model.setBillingAction(billingAction);
    }


    /**
     * Sets the billing policy index of this billing policy.
     *
     * @param billingPolicyIndex the billing policy index of this billing policy
     */
    @Override
    public void setBillingPolicyIndex(long billingPolicyIndex)
    {
        model.setBillingPolicyIndex(billingPolicyIndex);
    }


    /**
     * Sets the billing policy name of this billing policy.
     *
     * @param billingPolicyName the billing policy name of this billing policy
     */
    @Override
    public void setBillingPolicyName(String billingPolicyName)
    {
        model.setBillingPolicyName(billingPolicyName);
    }


    /**
     * Sets the billing threshold of this billing policy.
     *
     * @param billingThreshold the billing threshold of this billing policy
     */
    @Override
    public void setBillingThreshold(int billingThreshold)
    {
        model.setBillingThreshold(billingThreshold);
    }


    /**
     * Sets whether this billing policy is bill on anniversary.
     *
     * @param billOnAnniversary the bill on anniversary of this billing policy
     */
    @Override
    public void setBillOnAnniversary(boolean billOnAnniversary)
    {
        model.setBillOnAnniversary(billOnAnniversary);
    }


    /**
     * Sets the company ID of this billing policy.
     *
     * @param companyId the company ID of this billing policy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom date1 of this billing policy.
     *
     * @param customDate1 the custom date1 of this billing policy
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this billing policy.
     *
     * @param customDate2 the custom date2 of this billing policy
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this billing policy.
     *
     * @param customDate3 the custom date3 of this billing policy
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this billing policy.
     *
     * @param customDate4 the custom date4 of this billing policy
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this billing policy.
     *
     * @param customDate5 the custom date5 of this billing policy
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the custom field1 of this billing policy.
     *
     * @param customField1 the custom field1 of this billing policy
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this billing policy.
     *
     * @param customField2 the custom field2 of this billing policy
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this billing policy.
     *
     * @param customField3 the custom field3 of this billing policy
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this billing policy.
     *
     * @param customField4 the custom field4 of this billing policy
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this billing policy.
     *
     * @param customField5 the custom field5 of this billing policy
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this billing policy.
     *
     * @param customNumField1 the custom num field1 of this billing policy
     */
    @Override
    public void setCustomNumField1(double customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field10 of this billing policy.
     *
     * @param customNumField10 the custom num field10 of this billing policy
     */
    @Override
    public void setCustomNumField10(long customNumField10)
    {
        model.setCustomNumField10(customNumField10);
    }


    /**
     * Sets the custom num field2 of this billing policy.
     *
     * @param customNumField2 the custom num field2 of this billing policy
     */
    @Override
    public void setCustomNumField2(double customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this billing policy.
     *
     * @param customNumField3 the custom num field3 of this billing policy
     */
    @Override
    public void setCustomNumField3(double customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this billing policy.
     *
     * @param customNumField4 the custom num field4 of this billing policy
     */
    @Override
    public void setCustomNumField4(double customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this billing policy.
     *
     * @param customNumField5 the custom num field5 of this billing policy
     */
    @Override
    public void setCustomNumField5(double customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the custom num field6 of this billing policy.
     *
     * @param customNumField6 the custom num field6 of this billing policy
     */
    @Override
    public void setCustomNumField6(long customNumField6)
    {
        model.setCustomNumField6(customNumField6);
    }


    /**
     * Sets the custom num field7 of this billing policy.
     *
     * @param customNumField7 the custom num field7 of this billing policy
     */
    @Override
    public void setCustomNumField7(long customNumField7)
    {
        model.setCustomNumField7(customNumField7);
    }


    /**
     * Sets the custom num field8 of this billing policy.
     *
     * @param customNumField8 the custom num field8 of this billing policy
     */
    @Override
    public void setCustomNumField8(long customNumField8)
    {
        model.setCustomNumField8(customNumField8);
    }


    /**
     * Sets the custom num field9 of this billing policy.
     *
     * @param customNumField9 the custom num field9 of this billing policy
     */
    @Override
    public void setCustomNumField9(long customNumField9)
    {
        model.setCustomNumField9(customNumField9);
    }


    /**
     * Sets the cycle date of this billing policy.
     *
     * @param cycleDate the cycle date of this billing policy
     */
    @Override
    public void setCycleDate(int cycleDate)
    {
        model.setCycleDate(cycleDate);
    }


    /**
     * Sets the cycle duration of this billing policy.
     *
     * @param cycleDuration the cycle duration of this billing policy
     */
    @Override
    public void setCycleDuration(int cycleDuration)
    {
        model.setCycleDuration(cycleDuration);
    }


    /**
     * Sets the cycles before invoicing of this billing policy.
     *
     * @param cyclesBeforeInvoicing the cycles before invoicing of this billing policy
     */
    @Override
    public void setCyclesBeforeInvoicing(int cyclesBeforeInvoicing)
    {
        model.setCyclesBeforeInvoicing(cyclesBeforeInvoicing);
    }


    /**
     * Sets the description of this billing policy.
     *
     * @param description the description of this billing policy
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the discount policy indexes of this billing policy.
     *
     * @param discountPolicyIndexes the discount policy indexes of this billing policy
     */
    @Override
    public void setDiscountPolicyIndexes(String discountPolicyIndexes)
    {
        model.setDiscountPolicyIndexes(discountPolicyIndexes);
    }


    /**
     * Sets the freeze account policy index of this billing policy.
     *
     * @param freezeAccountPolicyIndex the freeze account policy index of this billing
     *            policy
     */
    @Override
    public void setFreezeAccountPolicyIndex(long freezeAccountPolicyIndex)
    {
        model.setFreezeAccountPolicyIndex(freezeAccountPolicyIndex);
    }


    /**
     * Sets the grace period days of this billing policy.
     *
     * @param gracePeriodDays the grace period days of this billing policy
     */
    @Override
    public void setGracePeriodDays(int gracePeriodDays)
    {
        model.setGracePeriodDays(gracePeriodDays);
    }


    /**
     * Sets the invoice template of this billing policy.
     *
     * @param invoiceTemplate the invoice template of this billing policy
     */
    @Override
    public void setInvoiceTemplate(String invoiceTemplate)
    {
        model.setInvoiceTemplate(invoiceTemplate);
    }


    /**
     * Sets whether this billing policy is is active.
     *
     * @param isActive the is active of this billing policy
     */
    @Override
    public void setIsActive(boolean isActive)
    {
        model.setIsActive(isActive);
    }


    /**
     * Sets whether this billing policy is is bill in advance.
     *
     * @param isBillInAdvance the is bill in advance of this billing policy
     */
    @Override
    public void setIsBillInAdvance(boolean isBillInAdvance)
    {
        model.setIsBillInAdvance(isBillInAdvance);
    }


    /**
     * Sets whether this billing policy is is prepaid.
     *
     * @param isPrepaid the is prepaid of this billing policy
     */
    @Override
    public void setIsPrepaid(boolean isPrepaid)
    {
        model.setIsPrepaid(isPrepaid);
    }


    /**
     * Sets whether this billing policy is is withdrawn.
     *
     * @param isWithdrawn the is withdrawn of this billing policy
     */
    @Override
    public void setIsWithdrawn(boolean isWithdrawn)
    {
        model.setIsWithdrawn(isWithdrawn);
    }


    /**
     * Sets the max balance then bill of this billing policy.
     *
     * @param maxBalanceThenBill the max balance then bill of this billing policy
     */
    @Override
    public void setMaxBalanceThenBill(int maxBalanceThenBill)
    {
        model.setMaxBalanceThenBill(maxBalanceThenBill);
    }


    /**
     * Sets the max payment debt of this billing policy.
     *
     * @param maxPaymentDebt the max payment debt of this billing policy
     */
    @Override
    public void setMaxPaymentDebt(long maxPaymentDebt)
    {
        model.setMaxPaymentDebt(maxPaymentDebt);
    }


    /**
     * Sets the new account index of this billing policy.
     *
     * @param newAccountIndex the new account index of this billing policy
     */
    @Override
    public void setNewAccountIndex(Integer newAccountIndex)
    {
        model.setNewAccountIndex(newAccountIndex);
    }


    /**
     * Sets the primary key of this billing policy.
     *
     * @param primaryKey the primary key of this billing policy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets whether this billing policy is prorate first period.
     *
     * @param prorateFirstPeriod the prorate first period of this billing policy
     */
    @Override
    public void setProrateFirstPeriod(boolean prorateFirstPeriod)
    {
        model.setProrateFirstPeriod(prorateFirstPeriod);
    }


    /**
     * Sets the refund recurring fee of this billing policy.
     *
     * @param refundRecurringFee the refund recurring fee of this billing policy
     */
    @Override
    public void setRefundRecurringFee(int refundRecurringFee)
    {
        model.setRefundRecurringFee(refundRecurringFee);
    }


    /**
     * Sets whether this billing policy is start on first connect.
     *
     * @param startOnFirstConnect the start on first connect of this billing policy
     */
    @Override
    public void setStartOnFirstConnect(boolean startOnFirstConnect)
    {
        model.setStartOnFirstConnect(startOnFirstConnect);
    }


    /**
     * Sets the tax policy index of this billing policy.
     *
     * @param taxPolicyIndex the tax policy index of this billing policy
     */
    @Override
    public void setTaxPolicyIndex(int taxPolicyIndex)
    {
        model.setTaxPolicyIndex(taxPolicyIndex);
    }


    @Override
    protected BillingPolicyWrapper wrap(BillingPolicy billingPolicy)
    {
        return new BillingPolicyWrapper(billingPolicy);
    }
}