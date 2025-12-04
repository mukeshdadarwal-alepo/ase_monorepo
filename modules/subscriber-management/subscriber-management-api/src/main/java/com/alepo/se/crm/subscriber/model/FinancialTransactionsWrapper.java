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
package com.alepo.se.crm.subscriber.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link FinancialTransactions}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FinancialTransactions
 * @generated
 */
public class FinancialTransactionsWrapper extends BaseModelWrapper<FinancialTransactions>
        implements
            FinancialTransactions,
            ModelWrapper<FinancialTransactions>
{

    public FinancialTransactionsWrapper(FinancialTransactions financialTransactions)
    {
        super(financialTransactions);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("financialTransactionIndex", getFinancialTransactionIndex());
        attributes.put("createDate", getCreateDate());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("operationEventIndex", getOperationEventIndex());
        attributes.put("balance", getBalance());
        attributes.put("totalInPreferredCurrency", getTotalInPreferredCurrency());
        attributes.put("transType", getTransType());
        attributes.put("reference", getReference());
        attributes.put("total", getTotal());
        attributes.put("remark", getRemark());
        attributes.put("performedBy", getPerformedBy());
        attributes.put("customInfo1", getCustomInfo1());
        attributes.put("customInfo2", getCustomInfo2());
        attributes.put("customInfo3", getCustomInfo3());
        attributes.put("customInfo4", getCustomInfo4());
        attributes.put("customInfo5", getCustomInfo5());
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
        attributes.put("status", getStatus());
        attributes.put("lastUpdateDate", getLastUpdateDate());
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
        Long financialTransactionIndex = (Long) attributes.get("financialTransactionIndex");
        if (financialTransactionIndex != null)
        {
            setFinancialTransactionIndex(financialTransactionIndex);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        Long operationEventIndex = (Long) attributes.get("operationEventIndex");
        if (operationEventIndex != null)
        {
            setOperationEventIndex(operationEventIndex);
        }
        Double balance = (Double) attributes.get("balance");
        if (balance != null)
        {
            setBalance(balance);
        }
        Double totalInPreferredCurrency = (Double) attributes.get("totalInPreferredCurrency");
        if (totalInPreferredCurrency != null)
        {
            setTotalInPreferredCurrency(totalInPreferredCurrency);
        }
        Long transType = (Long) attributes.get("transType");
        if (transType != null)
        {
            setTransType(transType);
        }
        Long reference = (Long) attributes.get("reference");
        if (reference != null)
        {
            setReference(reference);
        }
        Double total = (Double) attributes.get("total");
        if (total != null)
        {
            setTotal(total);
        }
        String remark = (String) attributes.get("remark");
        if (remark != null)
        {
            setRemark(remark);
        }
        String performedBy = (String) attributes.get("performedBy");
        if (performedBy != null)
        {
            setPerformedBy(performedBy);
        }
        String customInfo1 = (String) attributes.get("customInfo1");
        if (customInfo1 != null)
        {
            setCustomInfo1(customInfo1);
        }
        String customInfo2 = (String) attributes.get("customInfo2");
        if (customInfo2 != null)
        {
            setCustomInfo2(customInfo2);
        }
        String customInfo3 = (String) attributes.get("customInfo3");
        if (customInfo3 != null)
        {
            setCustomInfo3(customInfo3);
        }
        String customInfo4 = (String) attributes.get("customInfo4");
        if (customInfo4 != null)
        {
            setCustomInfo4(customInfo4);
        }
        String customInfo5 = (String) attributes.get("customInfo5");
        if (customInfo5 != null)
        {
            setCustomInfo5(customInfo5);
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
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        Date lastUpdateDate = (Date) attributes.get("lastUpdateDate");
        if (lastUpdateDate != null)
        {
            setLastUpdateDate(lastUpdateDate);
        }
    }


    /**
     * Returns the balance of this financial transactions.
     *
     * @return the balance of this financial transactions
     */
    @Override
    public Double getBalance()
    {
        return model.getBalance();
    }


    /**
     * Returns the company ID of this financial transactions.
     *
     * @return the company ID of this financial transactions
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this financial transactions.
     *
     * @return the create date of this financial transactions
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the custom date1 of this financial transactions.
     *
     * @return the custom date1 of this financial transactions
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this financial transactions.
     *
     * @return the custom date2 of this financial transactions
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this financial transactions.
     *
     * @return the custom date3 of this financial transactions
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this financial transactions.
     *
     * @return the custom date4 of this financial transactions
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this financial transactions.
     *
     * @return the custom date5 of this financial transactions
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the custom info1 of this financial transactions.
     *
     * @return the custom info1 of this financial transactions
     */
    @Override
    public String getCustomInfo1()
    {
        return model.getCustomInfo1();
    }


    /**
     * Returns the custom info2 of this financial transactions.
     *
     * @return the custom info2 of this financial transactions
     */
    @Override
    public String getCustomInfo2()
    {
        return model.getCustomInfo2();
    }


    /**
     * Returns the custom info3 of this financial transactions.
     *
     * @return the custom info3 of this financial transactions
     */
    @Override
    public String getCustomInfo3()
    {
        return model.getCustomInfo3();
    }


    /**
     * Returns the custom info4 of this financial transactions.
     *
     * @return the custom info4 of this financial transactions
     */
    @Override
    public String getCustomInfo4()
    {
        return model.getCustomInfo4();
    }


    /**
     * Returns the custom info5 of this financial transactions.
     *
     * @return the custom info5 of this financial transactions
     */
    @Override
    public String getCustomInfo5()
    {
        return model.getCustomInfo5();
    }


    /**
     * Returns the custom num field1 of this financial transactions.
     *
     * @return the custom num field1 of this financial transactions
     */
    @Override
    public long getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this financial transactions.
     *
     * @return the custom num field2 of this financial transactions
     */
    @Override
    public long getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this financial transactions.
     *
     * @return the custom num field3 of this financial transactions
     */
    @Override
    public long getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this financial transactions.
     *
     * @return the custom num field4 of this financial transactions
     */
    @Override
    public long getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this financial transactions.
     *
     * @return the custom num field5 of this financial transactions
     */
    @Override
    public long getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the financial transaction index of this financial transactions.
     *
     * @return the financial transaction index of this financial transactions
     */
    @Override
    public long getFinancialTransactionIndex()
    {
        return model.getFinancialTransactionIndex();
    }


    /**
     * Returns the last update date of this financial transactions.
     *
     * @return the last update date of this financial transactions
     */
    @Override
    public Date getLastUpdateDate()
    {
        return model.getLastUpdateDate();
    }


    /**
     * Returns the operation event index of this financial transactions.
     *
     * @return the operation event index of this financial transactions
     */
    @Override
    public long getOperationEventIndex()
    {
        return model.getOperationEventIndex();
    }


    /**
     * Returns the performed by of this financial transactions.
     *
     * @return the performed by of this financial transactions
     */
    @Override
    public String getPerformedBy()
    {
        return model.getPerformedBy();
    }


    /**
     * Returns the primary key of this financial transactions.
     *
     * @return the primary key of this financial transactions
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reference of this financial transactions.
     *
     * @return the reference of this financial transactions
     */
    @Override
    public long getReference()
    {
        return model.getReference();
    }


    /**
     * Returns the remark of this financial transactions.
     *
     * @return the remark of this financial transactions
     */
    @Override
    public String getRemark()
    {
        return model.getRemark();
    }


    /**
     * Returns the status of this financial transactions.
     *
     * @return the status of this financial transactions
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the subscriber index of this financial transactions.
     *
     * @return the subscriber index of this financial transactions
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the total of this financial transactions.
     *
     * @return the total of this financial transactions
     */
    @Override
    public Double getTotal()
    {
        return model.getTotal();
    }


    /**
     * Returns the total in preferred currency of this financial transactions.
     *
     * @return the total in preferred currency of this financial transactions
     */
    @Override
    public Double getTotalInPreferredCurrency()
    {
        return model.getTotalInPreferredCurrency();
    }


    /**
     * Returns the trans type of this financial transactions.
     *
     * @return the trans type of this financial transactions
     */
    @Override
    public long getTransType()
    {
        return model.getTransType();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the balance of this financial transactions.
     *
     * @param balance the balance of this financial transactions
     */
    @Override
    public void setBalance(Double balance)
    {
        model.setBalance(balance);
    }


    /**
     * Sets the company ID of this financial transactions.
     *
     * @param companyId the company ID of this financial transactions
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this financial transactions.
     *
     * @param createDate the create date of this financial transactions
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the custom date1 of this financial transactions.
     *
     * @param customDate1 the custom date1 of this financial transactions
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this financial transactions.
     *
     * @param customDate2 the custom date2 of this financial transactions
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this financial transactions.
     *
     * @param customDate3 the custom date3 of this financial transactions
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this financial transactions.
     *
     * @param customDate4 the custom date4 of this financial transactions
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this financial transactions.
     *
     * @param customDate5 the custom date5 of this financial transactions
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the custom info1 of this financial transactions.
     *
     * @param customInfo1 the custom info1 of this financial transactions
     */
    @Override
    public void setCustomInfo1(String customInfo1)
    {
        model.setCustomInfo1(customInfo1);
    }


    /**
     * Sets the custom info2 of this financial transactions.
     *
     * @param customInfo2 the custom info2 of this financial transactions
     */
    @Override
    public void setCustomInfo2(String customInfo2)
    {
        model.setCustomInfo2(customInfo2);
    }


    /**
     * Sets the custom info3 of this financial transactions.
     *
     * @param customInfo3 the custom info3 of this financial transactions
     */
    @Override
    public void setCustomInfo3(String customInfo3)
    {
        model.setCustomInfo3(customInfo3);
    }


    /**
     * Sets the custom info4 of this financial transactions.
     *
     * @param customInfo4 the custom info4 of this financial transactions
     */
    @Override
    public void setCustomInfo4(String customInfo4)
    {
        model.setCustomInfo4(customInfo4);
    }


    /**
     * Sets the custom info5 of this financial transactions.
     *
     * @param customInfo5 the custom info5 of this financial transactions
     */
    @Override
    public void setCustomInfo5(String customInfo5)
    {
        model.setCustomInfo5(customInfo5);
    }


    /**
     * Sets the custom num field1 of this financial transactions.
     *
     * @param customNumField1 the custom num field1 of this financial transactions
     */
    @Override
    public void setCustomNumField1(long customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this financial transactions.
     *
     * @param customNumField2 the custom num field2 of this financial transactions
     */
    @Override
    public void setCustomNumField2(long customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this financial transactions.
     *
     * @param customNumField3 the custom num field3 of this financial transactions
     */
    @Override
    public void setCustomNumField3(long customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this financial transactions.
     *
     * @param customNumField4 the custom num field4 of this financial transactions
     */
    @Override
    public void setCustomNumField4(long customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this financial transactions.
     *
     * @param customNumField5 the custom num field5 of this financial transactions
     */
    @Override
    public void setCustomNumField5(long customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the financial transaction index of this financial transactions.
     *
     * @param financialTransactionIndex the financial transaction index of this financial
     *            transactions
     */
    @Override
    public void setFinancialTransactionIndex(long financialTransactionIndex)
    {
        model.setFinancialTransactionIndex(financialTransactionIndex);
    }


    /**
     * Sets the last update date of this financial transactions.
     *
     * @param lastUpdateDate the last update date of this financial transactions
     */
    @Override
    public void setLastUpdateDate(Date lastUpdateDate)
    {
        model.setLastUpdateDate(lastUpdateDate);
    }


    /**
     * Sets the operation event index of this financial transactions.
     *
     * @param operationEventIndex the operation event index of this financial transactions
     */
    @Override
    public void setOperationEventIndex(long operationEventIndex)
    {
        model.setOperationEventIndex(operationEventIndex);
    }


    /**
     * Sets the performed by of this financial transactions.
     *
     * @param performedBy the performed by of this financial transactions
     */
    @Override
    public void setPerformedBy(String performedBy)
    {
        model.setPerformedBy(performedBy);
    }


    /**
     * Sets the primary key of this financial transactions.
     *
     * @param primaryKey the primary key of this financial transactions
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the reference of this financial transactions.
     *
     * @param reference the reference of this financial transactions
     */
    @Override
    public void setReference(long reference)
    {
        model.setReference(reference);
    }


    /**
     * Sets the remark of this financial transactions.
     *
     * @param remark the remark of this financial transactions
     */
    @Override
    public void setRemark(String remark)
    {
        model.setRemark(remark);
    }


    /**
     * Sets the status of this financial transactions.
     *
     * @param status the status of this financial transactions
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the subscriber index of this financial transactions.
     *
     * @param subscriberIndex the subscriber index of this financial transactions
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the total of this financial transactions.
     *
     * @param total the total of this financial transactions
     */
    @Override
    public void setTotal(Double total)
    {
        model.setTotal(total);
    }


    /**
     * Sets the total in preferred currency of this financial transactions.
     *
     * @param totalInPreferredCurrency the total in preferred currency of this financial
     *            transactions
     */
    @Override
    public void setTotalInPreferredCurrency(Double totalInPreferredCurrency)
    {
        model.setTotalInPreferredCurrency(totalInPreferredCurrency);
    }


    /**
     * Sets the trans type of this financial transactions.
     *
     * @param transType the trans type of this financial transactions
     */
    @Override
    public void setTransType(long transType)
    {
        model.setTransType(transType);
    }


    @Override
    protected FinancialTransactionsWrapper wrap(FinancialTransactions financialTransactions)
    {
        return new FinancialTransactionsWrapper(financialTransactions);
    }
}