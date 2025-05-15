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
package com.alepo.se.crm.inventory.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link AirtimeTransaction}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeTransaction
 * @generated
 */
public class AirtimeTransactionWrapper extends BaseModelWrapper<AirtimeTransaction> implements AirtimeTransaction, ModelWrapper<AirtimeTransaction>
{

    public AirtimeTransactionWrapper(AirtimeTransaction airtimeTransaction)
    {
        super(airtimeTransaction);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("airtimeTransactionIndex", getAirtimeTransactionIndex());
        attributes.put("historyIndex", getHistoryIndex());
        attributes.put("afiliateIndex", getAfiliateIndex());
        attributes.put("banktypeIndex", getBanktypeIndex());
        attributes.put("senderMobile", getSenderMobile());
        attributes.put("receiverMobile", getReceiverMobile());
        attributes.put("quantity", getQuantity());
        attributes.put("calculatedTax", getCalculatedTax());
        attributes.put("tax", getTax());
        attributes.put("discount", getDiscount());
        attributes.put("discounttype", getDiscounttype());
        attributes.put("calculatedDiscount", getCalculatedDiscount());
        attributes.put("cost", getCost());
        attributes.put("total", getTotal());
        attributes.put("taxExclusiveAmount", getTaxExclusiveAmount());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("customDateField1", getCustomDateField1());
        attributes.put("customDateField2", getCustomDateField2());
        attributes.put("customDateField3", getCustomDateField3());
        attributes.put("customDateField4", getCustomDateField4());
        attributes.put("customDateField5", getCustomDateField5());
        attributes.put("customNumField1", getCustomNumField1());
        attributes.put("customNumField2", getCustomNumField2());
        attributes.put("customNumField3", getCustomNumField3());
        attributes.put("customNumField4", getCustomNumField4());
        attributes.put("customNumField5", getCustomNumField5());
        attributes.put("taxTypeIndex", getTaxTypeIndex());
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
        Long airtimeTransactionIndex = (Long) attributes.get("airtimeTransactionIndex");
        if (airtimeTransactionIndex != null)
        {
            setAirtimeTransactionIndex(airtimeTransactionIndex);
        }
        Long historyIndex = (Long) attributes.get("historyIndex");
        if (historyIndex != null)
        {
            setHistoryIndex(historyIndex);
        }
        Long afiliateIndex = (Long) attributes.get("afiliateIndex");
        if (afiliateIndex != null)
        {
            setAfiliateIndex(afiliateIndex);
        }
        Integer banktypeIndex = (Integer) attributes.get("banktypeIndex");
        if (banktypeIndex != null)
        {
            setBanktypeIndex(banktypeIndex);
        }
        String senderMobile = (String) attributes.get("senderMobile");
        if (senderMobile != null)
        {
            setSenderMobile(senderMobile);
        }
        String receiverMobile = (String) attributes.get("receiverMobile");
        if (receiverMobile != null)
        {
            setReceiverMobile(receiverMobile);
        }
        Double quantity = (Double) attributes.get("quantity");
        if (quantity != null)
        {
            setQuantity(quantity);
        }
        Double calculatedTax = (Double) attributes.get("calculatedTax");
        if (calculatedTax != null)
        {
            setCalculatedTax(calculatedTax);
        }
        Double tax = (Double) attributes.get("tax");
        if (tax != null)
        {
            setTax(tax);
        }
        Double discount = (Double) attributes.get("discount");
        if (discount != null)
        {
            setDiscount(discount);
        }
        Integer discounttype = (Integer) attributes.get("discounttype");
        if (discounttype != null)
        {
            setDiscounttype(discounttype);
        }
        Double calculatedDiscount = (Double) attributes.get("calculatedDiscount");
        if (calculatedDiscount != null)
        {
            setCalculatedDiscount(calculatedDiscount);
        }
        Double cost = (Double) attributes.get("cost");
        if (cost != null)
        {
            setCost(cost);
        }
        Double total = (Double) attributes.get("total");
        if (total != null)
        {
            setTotal(total);
        }
        Double taxExclusiveAmount = (Double) attributes.get("taxExclusiveAmount");
        if (taxExclusiveAmount != null)
        {
            setTaxExclusiveAmount(taxExclusiveAmount);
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
        Date customDateField1 = (Date) attributes.get("customDateField1");
        if (customDateField1 != null)
        {
            setCustomDateField1(customDateField1);
        }
        Date customDateField2 = (Date) attributes.get("customDateField2");
        if (customDateField2 != null)
        {
            setCustomDateField2(customDateField2);
        }
        Date customDateField3 = (Date) attributes.get("customDateField3");
        if (customDateField3 != null)
        {
            setCustomDateField3(customDateField3);
        }
        Date customDateField4 = (Date) attributes.get("customDateField4");
        if (customDateField4 != null)
        {
            setCustomDateField4(customDateField4);
        }
        Date customDateField5 = (Date) attributes.get("customDateField5");
        if (customDateField5 != null)
        {
            setCustomDateField5(customDateField5);
        }
        Long customNumField1 = (Long) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Long customNumField2 = (Long) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
        Long customNumField3 = (Long) attributes.get("customNumField3");
        if (customNumField3 != null)
        {
            setCustomNumField3(customNumField3);
        }
        Long customNumField4 = (Long) attributes.get("customNumField4");
        if (customNumField4 != null)
        {
            setCustomNumField4(customNumField4);
        }
        Long customNumField5 = (Long) attributes.get("customNumField5");
        if (customNumField5 != null)
        {
            setCustomNumField5(customNumField5);
        }
        Long taxTypeIndex = (Long) attributes.get("taxTypeIndex");
        if (taxTypeIndex != null)
        {
            setTaxTypeIndex(taxTypeIndex);
        }
    }


    /**
     * Returns the afiliate index of this airtime transaction.
     *
     * @return the afiliate index of this airtime transaction
     */
    @Override
    public long getAfiliateIndex()
    {
        return model.getAfiliateIndex();
    }


    /**
     * Returns the airtime transaction index of this airtime transaction.
     *
     * @return the airtime transaction index of this airtime transaction
     */
    @Override
    public long getAirtimeTransactionIndex()
    {
        return model.getAirtimeTransactionIndex();
    }


    /**
     * Returns the banktype index of this airtime transaction.
     *
     * @return the banktype index of this airtime transaction
     */
    @Override
    public int getBanktypeIndex()
    {
        return model.getBanktypeIndex();
    }


    /**
     * Returns the calculated discount of this airtime transaction.
     *
     * @return the calculated discount of this airtime transaction
     */
    @Override
    public double getCalculatedDiscount()
    {
        return model.getCalculatedDiscount();
    }


    /**
     * Returns the calculated tax of this airtime transaction.
     *
     * @return the calculated tax of this airtime transaction
     */
    @Override
    public double getCalculatedTax()
    {
        return model.getCalculatedTax();
    }


    /**
     * Returns the company ID of this airtime transaction.
     *
     * @return the company ID of this airtime transaction
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the cost of this airtime transaction.
     *
     * @return the cost of this airtime transaction
     */
    @Override
    public double getCost()
    {
        return model.getCost();
    }


    /**
     * Returns the custom date field1 of this airtime transaction.
     *
     * @return the custom date field1 of this airtime transaction
     */
    @Override
    public Date getCustomDateField1()
    {
        return model.getCustomDateField1();
    }


    /**
     * Returns the custom date field2 of this airtime transaction.
     *
     * @return the custom date field2 of this airtime transaction
     */
    @Override
    public Date getCustomDateField2()
    {
        return model.getCustomDateField2();
    }


    /**
     * Returns the custom date field3 of this airtime transaction.
     *
     * @return the custom date field3 of this airtime transaction
     */
    @Override
    public Date getCustomDateField3()
    {
        return model.getCustomDateField3();
    }


    /**
     * Returns the custom date field4 of this airtime transaction.
     *
     * @return the custom date field4 of this airtime transaction
     */
    @Override
    public Date getCustomDateField4()
    {
        return model.getCustomDateField4();
    }


    /**
     * Returns the custom date field5 of this airtime transaction.
     *
     * @return the custom date field5 of this airtime transaction
     */
    @Override
    public Date getCustomDateField5()
    {
        return model.getCustomDateField5();
    }


    /**
     * Returns the custom field1 of this airtime transaction.
     *
     * @return the custom field1 of this airtime transaction
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this airtime transaction.
     *
     * @return the custom field2 of this airtime transaction
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this airtime transaction.
     *
     * @return the custom field3 of this airtime transaction
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this airtime transaction.
     *
     * @return the custom field4 of this airtime transaction
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this airtime transaction.
     *
     * @return the custom field5 of this airtime transaction
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this airtime transaction.
     *
     * @return the custom num field1 of this airtime transaction
     */
    @Override
    public long getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this airtime transaction.
     *
     * @return the custom num field2 of this airtime transaction
     */
    @Override
    public long getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this airtime transaction.
     *
     * @return the custom num field3 of this airtime transaction
     */
    @Override
    public long getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this airtime transaction.
     *
     * @return the custom num field4 of this airtime transaction
     */
    @Override
    public long getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this airtime transaction.
     *
     * @return the custom num field5 of this airtime transaction
     */
    @Override
    public long getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the discount of this airtime transaction.
     *
     * @return the discount of this airtime transaction
     */
    @Override
    public double getDiscount()
    {
        return model.getDiscount();
    }


    /**
     * Returns the discounttype of this airtime transaction.
     *
     * @return the discounttype of this airtime transaction
     */
    @Override
    public int getDiscounttype()
    {
        return model.getDiscounttype();
    }


    /**
     * Returns the history index of this airtime transaction.
     *
     * @return the history index of this airtime transaction
     */
    @Override
    public long getHistoryIndex()
    {
        return model.getHistoryIndex();
    }


    /**
     * Returns the primary key of this airtime transaction.
     *
     * @return the primary key of this airtime transaction
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the quantity of this airtime transaction.
     *
     * @return the quantity of this airtime transaction
     */
    @Override
    public double getQuantity()
    {
        return model.getQuantity();
    }


    /**
     * Returns the receiver mobile of this airtime transaction.
     *
     * @return the receiver mobile of this airtime transaction
     */
    @Override
    public String getReceiverMobile()
    {
        return model.getReceiverMobile();
    }


    /**
     * Returns the sender mobile of this airtime transaction.
     *
     * @return the sender mobile of this airtime transaction
     */
    @Override
    public String getSenderMobile()
    {
        return model.getSenderMobile();
    }


    /**
     * Returns the tax of this airtime transaction.
     *
     * @return the tax of this airtime transaction
     */
    @Override
    public double getTax()
    {
        return model.getTax();
    }


    /**
     * Returns the tax exclusive amount of this airtime transaction.
     *
     * @return the tax exclusive amount of this airtime transaction
     */
    @Override
    public double getTaxExclusiveAmount()
    {
        return model.getTaxExclusiveAmount();
    }


    /**
     * Returns the tax type index of this airtime transaction.
     *
     * @return the tax type index of this airtime transaction
     */
    @Override
    public long getTaxTypeIndex()
    {
        return model.getTaxTypeIndex();
    }


    /**
     * Returns the total of this airtime transaction.
     *
     * @return the total of this airtime transaction
     */
    @Override
    public double getTotal()
    {
        return model.getTotal();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the afiliate index of this airtime transaction.
     *
     * @param afiliateIndex the afiliate index of this airtime transaction
     */
    @Override
    public void setAfiliateIndex(long afiliateIndex)
    {
        model.setAfiliateIndex(afiliateIndex);
    }


    /**
     * Sets the airtime transaction index of this airtime transaction.
     *
     * @param airtimeTransactionIndex the airtime transaction index of this airtime
     *            transaction
     */
    @Override
    public void setAirtimeTransactionIndex(long airtimeTransactionIndex)
    {
        model.setAirtimeTransactionIndex(airtimeTransactionIndex);
    }


    /**
     * Sets the banktype index of this airtime transaction.
     *
     * @param banktypeIndex the banktype index of this airtime transaction
     */
    @Override
    public void setBanktypeIndex(int banktypeIndex)
    {
        model.setBanktypeIndex(banktypeIndex);
    }


    /**
     * Sets the calculated discount of this airtime transaction.
     *
     * @param calculatedDiscount the calculated discount of this airtime transaction
     */
    @Override
    public void setCalculatedDiscount(double calculatedDiscount)
    {
        model.setCalculatedDiscount(calculatedDiscount);
    }


    /**
     * Sets the calculated tax of this airtime transaction.
     *
     * @param calculatedTax the calculated tax of this airtime transaction
     */
    @Override
    public void setCalculatedTax(double calculatedTax)
    {
        model.setCalculatedTax(calculatedTax);
    }


    /**
     * Sets the company ID of this airtime transaction.
     *
     * @param companyId the company ID of this airtime transaction
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the cost of this airtime transaction.
     *
     * @param cost the cost of this airtime transaction
     */
    @Override
    public void setCost(double cost)
    {
        model.setCost(cost);
    }


    /**
     * Sets the custom date field1 of this airtime transaction.
     *
     * @param customDateField1 the custom date field1 of this airtime transaction
     */
    @Override
    public void setCustomDateField1(Date customDateField1)
    {
        model.setCustomDateField1(customDateField1);
    }


    /**
     * Sets the custom date field2 of this airtime transaction.
     *
     * @param customDateField2 the custom date field2 of this airtime transaction
     */
    @Override
    public void setCustomDateField2(Date customDateField2)
    {
        model.setCustomDateField2(customDateField2);
    }


    /**
     * Sets the custom date field3 of this airtime transaction.
     *
     * @param customDateField3 the custom date field3 of this airtime transaction
     */
    @Override
    public void setCustomDateField3(Date customDateField3)
    {
        model.setCustomDateField3(customDateField3);
    }


    /**
     * Sets the custom date field4 of this airtime transaction.
     *
     * @param customDateField4 the custom date field4 of this airtime transaction
     */
    @Override
    public void setCustomDateField4(Date customDateField4)
    {
        model.setCustomDateField4(customDateField4);
    }


    /**
     * Sets the custom date field5 of this airtime transaction.
     *
     * @param customDateField5 the custom date field5 of this airtime transaction
     */
    @Override
    public void setCustomDateField5(Date customDateField5)
    {
        model.setCustomDateField5(customDateField5);
    }


    /**
     * Sets the custom field1 of this airtime transaction.
     *
     * @param customField1 the custom field1 of this airtime transaction
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this airtime transaction.
     *
     * @param customField2 the custom field2 of this airtime transaction
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this airtime transaction.
     *
     * @param customField3 the custom field3 of this airtime transaction
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this airtime transaction.
     *
     * @param customField4 the custom field4 of this airtime transaction
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this airtime transaction.
     *
     * @param customField5 the custom field5 of this airtime transaction
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this airtime transaction.
     *
     * @param customNumField1 the custom num field1 of this airtime transaction
     */
    @Override
    public void setCustomNumField1(long customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this airtime transaction.
     *
     * @param customNumField2 the custom num field2 of this airtime transaction
     */
    @Override
    public void setCustomNumField2(long customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this airtime transaction.
     *
     * @param customNumField3 the custom num field3 of this airtime transaction
     */
    @Override
    public void setCustomNumField3(long customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this airtime transaction.
     *
     * @param customNumField4 the custom num field4 of this airtime transaction
     */
    @Override
    public void setCustomNumField4(long customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this airtime transaction.
     *
     * @param customNumField5 the custom num field5 of this airtime transaction
     */
    @Override
    public void setCustomNumField5(long customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the discount of this airtime transaction.
     *
     * @param discount the discount of this airtime transaction
     */
    @Override
    public void setDiscount(double discount)
    {
        model.setDiscount(discount);
    }


    /**
     * Sets the discounttype of this airtime transaction.
     *
     * @param discounttype the discounttype of this airtime transaction
     */
    @Override
    public void setDiscounttype(int discounttype)
    {
        model.setDiscounttype(discounttype);
    }


    /**
     * Sets the history index of this airtime transaction.
     *
     * @param historyIndex the history index of this airtime transaction
     */
    @Override
    public void setHistoryIndex(long historyIndex)
    {
        model.setHistoryIndex(historyIndex);
    }


    /**
     * Sets the primary key of this airtime transaction.
     *
     * @param primaryKey the primary key of this airtime transaction
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the quantity of this airtime transaction.
     *
     * @param quantity the quantity of this airtime transaction
     */
    @Override
    public void setQuantity(double quantity)
    {
        model.setQuantity(quantity);
    }


    /**
     * Sets the receiver mobile of this airtime transaction.
     *
     * @param receiverMobile the receiver mobile of this airtime transaction
     */
    @Override
    public void setReceiverMobile(String receiverMobile)
    {
        model.setReceiverMobile(receiverMobile);
    }


    /**
     * Sets the sender mobile of this airtime transaction.
     *
     * @param senderMobile the sender mobile of this airtime transaction
     */
    @Override
    public void setSenderMobile(String senderMobile)
    {
        model.setSenderMobile(senderMobile);
    }


    /**
     * Sets the tax of this airtime transaction.
     *
     * @param tax the tax of this airtime transaction
     */
    @Override
    public void setTax(double tax)
    {
        model.setTax(tax);
    }


    /**
     * Sets the tax exclusive amount of this airtime transaction.
     *
     * @param taxExclusiveAmount the tax exclusive amount of this airtime transaction
     */
    @Override
    public void setTaxExclusiveAmount(double taxExclusiveAmount)
    {
        model.setTaxExclusiveAmount(taxExclusiveAmount);
    }


    /**
     * Sets the tax type index of this airtime transaction.
     *
     * @param taxTypeIndex the tax type index of this airtime transaction
     */
    @Override
    public void setTaxTypeIndex(long taxTypeIndex)
    {
        model.setTaxTypeIndex(taxTypeIndex);
    }


    /**
     * Sets the total of this airtime transaction.
     *
     * @param total the total of this airtime transaction
     */
    @Override
    public void setTotal(double total)
    {
        model.setTotal(total);
    }


    @Override
    protected AirtimeTransactionWrapper wrap(AirtimeTransaction airtimeTransaction)
    {
        return new AirtimeTransactionWrapper(airtimeTransaction);
    }
}