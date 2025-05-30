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
 * This class is a wrapper for {@link AirtimeTransferHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeTransferHistory
 * @generated
 */
public class AirtimeTransferHistoryWrapper extends BaseModelWrapper<AirtimeTransferHistory>
        implements
            AirtimeTransferHistory,
            ModelWrapper<AirtimeTransferHistory>
{

    public AirtimeTransferHistoryWrapper(AirtimeTransferHistory airtimeTransferHistory)
    {
        super(airtimeTransferHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("historyIndex", getHistoryIndex());
        attributes.put("transferFrom", getTransferFrom());
        attributes.put("transferTo", getTransferTo());
        attributes.put("banktypeIndex", getBanktypeIndex());
        attributes.put("balanceTransferred", getBalanceTransferred());
        attributes.put("transactionDate", getTransactionDate());
        attributes.put("remark", getRemark());
        attributes.put("comments", getComments());
        attributes.put("performedBy", getPerformedBy());
        attributes.put("transferfee", getTransferfee());
        attributes.put("transfertype", getTransfertype());
        attributes.put("senderOldBalance", getSenderOldBalance());
        attributes.put("senderNewBalance", getSenderNewBalance());
        attributes.put("receiverOldBalance", getReceiverOldBalance());
        attributes.put("receiverNewBalance", getReceiverNewBalance());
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
        Long historyIndex = (Long) attributes.get("historyIndex");
        if (historyIndex != null)
        {
            setHistoryIndex(historyIndex);
        }
        String transferFrom = (String) attributes.get("transferFrom");
        if (transferFrom != null)
        {
            setTransferFrom(transferFrom);
        }
        String transferTo = (String) attributes.get("transferTo");
        if (transferTo != null)
        {
            setTransferTo(transferTo);
        }
        Long banktypeIndex = (Long) attributes.get("banktypeIndex");
        if (banktypeIndex != null)
        {
            setBanktypeIndex(banktypeIndex);
        }
        Double balanceTransferred = (Double) attributes.get("balanceTransferred");
        if (balanceTransferred != null)
        {
            setBalanceTransferred(balanceTransferred);
        }
        Date transactionDate = (Date) attributes.get("transactionDate");
        if (transactionDate != null)
        {
            setTransactionDate(transactionDate);
        }
        String remark = (String) attributes.get("remark");
        if (remark != null)
        {
            setRemark(remark);
        }
        String comments = (String) attributes.get("comments");
        if (comments != null)
        {
            setComments(comments);
        }
        String performedBy = (String) attributes.get("performedBy");
        if (performedBy != null)
        {
            setPerformedBy(performedBy);
        }
        Double transferfee = (Double) attributes.get("transferfee");
        if (transferfee != null)
        {
            setTransferfee(transferfee);
        }
        Integer transfertype = (Integer) attributes.get("transfertype");
        if (transfertype != null)
        {
            setTransfertype(transfertype);
        }
        String senderOldBalance = (String) attributes.get("senderOldBalance");
        if (senderOldBalance != null)
        {
            setSenderOldBalance(senderOldBalance);
        }
        String senderNewBalance = (String) attributes.get("senderNewBalance");
        if (senderNewBalance != null)
        {
            setSenderNewBalance(senderNewBalance);
        }
        String receiverOldBalance = (String) attributes.get("receiverOldBalance");
        if (receiverOldBalance != null)
        {
            setReceiverOldBalance(receiverOldBalance);
        }
        String receiverNewBalance = (String) attributes.get("receiverNewBalance");
        if (receiverNewBalance != null)
        {
            setReceiverNewBalance(receiverNewBalance);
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
    }


    /**
     * Returns the balance transferred of this airtime transfer history.
     *
     * @return the balance transferred of this airtime transfer history
     */
    @Override
    public double getBalanceTransferred()
    {
        return model.getBalanceTransferred();
    }


    /**
     * Returns the banktype index of this airtime transfer history.
     *
     * @return the banktype index of this airtime transfer history
     */
    @Override
    public long getBanktypeIndex()
    {
        return model.getBanktypeIndex();
    }


    /**
     * Returns the comments of this airtime transfer history.
     *
     * @return the comments of this airtime transfer history
     */
    @Override
    public String getComments()
    {
        return model.getComments();
    }


    /**
     * Returns the company ID of this airtime transfer history.
     *
     * @return the company ID of this airtime transfer history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom date field1 of this airtime transfer history.
     *
     * @return the custom date field1 of this airtime transfer history
     */
    @Override
    public Date getCustomDateField1()
    {
        return model.getCustomDateField1();
    }


    /**
     * Returns the custom date field2 of this airtime transfer history.
     *
     * @return the custom date field2 of this airtime transfer history
     */
    @Override
    public Date getCustomDateField2()
    {
        return model.getCustomDateField2();
    }


    /**
     * Returns the custom date field3 of this airtime transfer history.
     *
     * @return the custom date field3 of this airtime transfer history
     */
    @Override
    public Date getCustomDateField3()
    {
        return model.getCustomDateField3();
    }


    /**
     * Returns the custom date field4 of this airtime transfer history.
     *
     * @return the custom date field4 of this airtime transfer history
     */
    @Override
    public Date getCustomDateField4()
    {
        return model.getCustomDateField4();
    }


    /**
     * Returns the custom date field5 of this airtime transfer history.
     *
     * @return the custom date field5 of this airtime transfer history
     */
    @Override
    public Date getCustomDateField5()
    {
        return model.getCustomDateField5();
    }


    /**
     * Returns the custom field1 of this airtime transfer history.
     *
     * @return the custom field1 of this airtime transfer history
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this airtime transfer history.
     *
     * @return the custom field2 of this airtime transfer history
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this airtime transfer history.
     *
     * @return the custom field3 of this airtime transfer history
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this airtime transfer history.
     *
     * @return the custom field4 of this airtime transfer history
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this airtime transfer history.
     *
     * @return the custom field5 of this airtime transfer history
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this airtime transfer history.
     *
     * @return the custom num field1 of this airtime transfer history
     */
    @Override
    public long getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this airtime transfer history.
     *
     * @return the custom num field2 of this airtime transfer history
     */
    @Override
    public long getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this airtime transfer history.
     *
     * @return the custom num field3 of this airtime transfer history
     */
    @Override
    public long getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this airtime transfer history.
     *
     * @return the custom num field4 of this airtime transfer history
     */
    @Override
    public long getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this airtime transfer history.
     *
     * @return the custom num field5 of this airtime transfer history
     */
    @Override
    public long getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the history index of this airtime transfer history.
     *
     * @return the history index of this airtime transfer history
     */
    @Override
    public long getHistoryIndex()
    {
        return model.getHistoryIndex();
    }


    /**
     * Returns the performed by of this airtime transfer history.
     *
     * @return the performed by of this airtime transfer history
     */
    @Override
    public String getPerformedBy()
    {
        return model.getPerformedBy();
    }


    /**
     * Returns the primary key of this airtime transfer history.
     *
     * @return the primary key of this airtime transfer history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the receiver new balance of this airtime transfer history.
     *
     * @return the receiver new balance of this airtime transfer history
     */
    @Override
    public String getReceiverNewBalance()
    {
        return model.getReceiverNewBalance();
    }


    /**
     * Returns the receiver old balance of this airtime transfer history.
     *
     * @return the receiver old balance of this airtime transfer history
     */
    @Override
    public String getReceiverOldBalance()
    {
        return model.getReceiverOldBalance();
    }


    /**
     * Returns the remark of this airtime transfer history.
     *
     * @return the remark of this airtime transfer history
     */
    @Override
    public String getRemark()
    {
        return model.getRemark();
    }


    /**
     * Returns the sender new balance of this airtime transfer history.
     *
     * @return the sender new balance of this airtime transfer history
     */
    @Override
    public String getSenderNewBalance()
    {
        return model.getSenderNewBalance();
    }


    /**
     * Returns the sender old balance of this airtime transfer history.
     *
     * @return the sender old balance of this airtime transfer history
     */
    @Override
    public String getSenderOldBalance()
    {
        return model.getSenderOldBalance();
    }


    /**
     * Returns the transaction date of this airtime transfer history.
     *
     * @return the transaction date of this airtime transfer history
     */
    @Override
    public Date getTransactionDate()
    {
        return model.getTransactionDate();
    }


    /**
     * Returns the transferfee of this airtime transfer history.
     *
     * @return the transferfee of this airtime transfer history
     */
    @Override
    public double getTransferfee()
    {
        return model.getTransferfee();
    }


    /**
     * Returns the transfer from of this airtime transfer history.
     *
     * @return the transfer from of this airtime transfer history
     */
    @Override
    public String getTransferFrom()
    {
        return model.getTransferFrom();
    }


    /**
     * Returns the transfer to of this airtime transfer history.
     *
     * @return the transfer to of this airtime transfer history
     */
    @Override
    public String getTransferTo()
    {
        return model.getTransferTo();
    }


    /**
     * Returns the transfertype of this airtime transfer history.
     *
     * @return the transfertype of this airtime transfer history
     */
    @Override
    public int getTransfertype()
    {
        return model.getTransfertype();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the balance transferred of this airtime transfer history.
     *
     * @param balanceTransferred the balance transferred of this airtime transfer history
     */
    @Override
    public void setBalanceTransferred(double balanceTransferred)
    {
        model.setBalanceTransferred(balanceTransferred);
    }


    /**
     * Sets the banktype index of this airtime transfer history.
     *
     * @param banktypeIndex the banktype index of this airtime transfer history
     */
    @Override
    public void setBanktypeIndex(long banktypeIndex)
    {
        model.setBanktypeIndex(banktypeIndex);
    }


    /**
     * Sets the comments of this airtime transfer history.
     *
     * @param comments the comments of this airtime transfer history
     */
    @Override
    public void setComments(String comments)
    {
        model.setComments(comments);
    }


    /**
     * Sets the company ID of this airtime transfer history.
     *
     * @param companyId the company ID of this airtime transfer history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom date field1 of this airtime transfer history.
     *
     * @param customDateField1 the custom date field1 of this airtime transfer history
     */
    @Override
    public void setCustomDateField1(Date customDateField1)
    {
        model.setCustomDateField1(customDateField1);
    }


    /**
     * Sets the custom date field2 of this airtime transfer history.
     *
     * @param customDateField2 the custom date field2 of this airtime transfer history
     */
    @Override
    public void setCustomDateField2(Date customDateField2)
    {
        model.setCustomDateField2(customDateField2);
    }


    /**
     * Sets the custom date field3 of this airtime transfer history.
     *
     * @param customDateField3 the custom date field3 of this airtime transfer history
     */
    @Override
    public void setCustomDateField3(Date customDateField3)
    {
        model.setCustomDateField3(customDateField3);
    }


    /**
     * Sets the custom date field4 of this airtime transfer history.
     *
     * @param customDateField4 the custom date field4 of this airtime transfer history
     */
    @Override
    public void setCustomDateField4(Date customDateField4)
    {
        model.setCustomDateField4(customDateField4);
    }


    /**
     * Sets the custom date field5 of this airtime transfer history.
     *
     * @param customDateField5 the custom date field5 of this airtime transfer history
     */
    @Override
    public void setCustomDateField5(Date customDateField5)
    {
        model.setCustomDateField5(customDateField5);
    }


    /**
     * Sets the custom field1 of this airtime transfer history.
     *
     * @param customField1 the custom field1 of this airtime transfer history
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this airtime transfer history.
     *
     * @param customField2 the custom field2 of this airtime transfer history
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this airtime transfer history.
     *
     * @param customField3 the custom field3 of this airtime transfer history
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this airtime transfer history.
     *
     * @param customField4 the custom field4 of this airtime transfer history
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this airtime transfer history.
     *
     * @param customField5 the custom field5 of this airtime transfer history
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this airtime transfer history.
     *
     * @param customNumField1 the custom num field1 of this airtime transfer history
     */
    @Override
    public void setCustomNumField1(long customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this airtime transfer history.
     *
     * @param customNumField2 the custom num field2 of this airtime transfer history
     */
    @Override
    public void setCustomNumField2(long customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this airtime transfer history.
     *
     * @param customNumField3 the custom num field3 of this airtime transfer history
     */
    @Override
    public void setCustomNumField3(long customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this airtime transfer history.
     *
     * @param customNumField4 the custom num field4 of this airtime transfer history
     */
    @Override
    public void setCustomNumField4(long customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this airtime transfer history.
     *
     * @param customNumField5 the custom num field5 of this airtime transfer history
     */
    @Override
    public void setCustomNumField5(long customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the history index of this airtime transfer history.
     *
     * @param historyIndex the history index of this airtime transfer history
     */
    @Override
    public void setHistoryIndex(long historyIndex)
    {
        model.setHistoryIndex(historyIndex);
    }


    /**
     * Sets the performed by of this airtime transfer history.
     *
     * @param performedBy the performed by of this airtime transfer history
     */
    @Override
    public void setPerformedBy(String performedBy)
    {
        model.setPerformedBy(performedBy);
    }


    /**
     * Sets the primary key of this airtime transfer history.
     *
     * @param primaryKey the primary key of this airtime transfer history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the receiver new balance of this airtime transfer history.
     *
     * @param receiverNewBalance the receiver new balance of this airtime transfer history
     */
    @Override
    public void setReceiverNewBalance(String receiverNewBalance)
    {
        model.setReceiverNewBalance(receiverNewBalance);
    }


    /**
     * Sets the receiver old balance of this airtime transfer history.
     *
     * @param receiverOldBalance the receiver old balance of this airtime transfer history
     */
    @Override
    public void setReceiverOldBalance(String receiverOldBalance)
    {
        model.setReceiverOldBalance(receiverOldBalance);
    }


    /**
     * Sets the remark of this airtime transfer history.
     *
     * @param remark the remark of this airtime transfer history
     */
    @Override
    public void setRemark(String remark)
    {
        model.setRemark(remark);
    }


    /**
     * Sets the sender new balance of this airtime transfer history.
     *
     * @param senderNewBalance the sender new balance of this airtime transfer history
     */
    @Override
    public void setSenderNewBalance(String senderNewBalance)
    {
        model.setSenderNewBalance(senderNewBalance);
    }


    /**
     * Sets the sender old balance of this airtime transfer history.
     *
     * @param senderOldBalance the sender old balance of this airtime transfer history
     */
    @Override
    public void setSenderOldBalance(String senderOldBalance)
    {
        model.setSenderOldBalance(senderOldBalance);
    }


    /**
     * Sets the transaction date of this airtime transfer history.
     *
     * @param transactionDate the transaction date of this airtime transfer history
     */
    @Override
    public void setTransactionDate(Date transactionDate)
    {
        model.setTransactionDate(transactionDate);
    }


    /**
     * Sets the transferfee of this airtime transfer history.
     *
     * @param transferfee the transferfee of this airtime transfer history
     */
    @Override
    public void setTransferfee(double transferfee)
    {
        model.setTransferfee(transferfee);
    }


    /**
     * Sets the transfer from of this airtime transfer history.
     *
     * @param transferFrom the transfer from of this airtime transfer history
     */
    @Override
    public void setTransferFrom(String transferFrom)
    {
        model.setTransferFrom(transferFrom);
    }


    /**
     * Sets the transfer to of this airtime transfer history.
     *
     * @param transferTo the transfer to of this airtime transfer history
     */
    @Override
    public void setTransferTo(String transferTo)
    {
        model.setTransferTo(transferTo);
    }


    /**
     * Sets the transfertype of this airtime transfer history.
     *
     * @param transfertype the transfertype of this airtime transfer history
     */
    @Override
    public void setTransfertype(int transfertype)
    {
        model.setTransfertype(transfertype);
    }


    @Override
    protected AirtimeTransferHistoryWrapper wrap(AirtimeTransferHistory airtimeTransferHistory)
    {
        return new AirtimeTransferHistoryWrapper(airtimeTransferHistory);
    }
}