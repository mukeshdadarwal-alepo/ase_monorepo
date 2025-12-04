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
 * This class is a wrapper for {@link CreditTransferHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferHistory
 * @generated
 */
public class CreditTransferHistoryWrapper extends BaseModelWrapper<CreditTransferHistory>
        implements
            CreditTransferHistory,
            ModelWrapper<CreditTransferHistory>
{

    public CreditTransferHistoryWrapper(CreditTransferHistory creditTransferHistory)
    {
        super(creditTransferHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("historyIndex", getHistoryIndex());
        attributes.put("sourceSubscriberIndex", getSourceSubscriberIndex());
        attributes.put("destSubscriberIndex", getDestSubscriberIndex());
        attributes.put("transferFee", getTransferFee());
        attributes.put("dataAllowance", getDataAllowance());
        attributes.put("bankTypeIndex", getBankTypeIndex());
        attributes.put("balanceTransferred", getBalanceTransferred());
        attributes.put("transactionDate", getTransactionDate());
        attributes.put("remark", getRemark());
        attributes.put("comments", getComments());
        attributes.put("gifterSubscriptionIdentifier", getGifterSubscriptionIdentifier());
        attributes.put("gifteeSubscriptionIdentifier", getGifteeSubscriptionIdentifier());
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
        Long sourceSubscriberIndex = (Long) attributes.get("sourceSubscriberIndex");
        if (sourceSubscriberIndex != null)
        {
            setSourceSubscriberIndex(sourceSubscriberIndex);
        }
        Long destSubscriberIndex = (Long) attributes.get("destSubscriberIndex");
        if (destSubscriberIndex != null)
        {
            setDestSubscriberIndex(destSubscriberIndex);
        }
        Double transferFee = (Double) attributes.get("transferFee");
        if (transferFee != null)
        {
            setTransferFee(transferFee);
        }
        Double dataAllowance = (Double) attributes.get("dataAllowance");
        if (dataAllowance != null)
        {
            setDataAllowance(dataAllowance);
        }
        Long bankTypeIndex = (Long) attributes.get("bankTypeIndex");
        if (bankTypeIndex != null)
        {
            setBankTypeIndex(bankTypeIndex);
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
        String gifterSubscriptionIdentifier = (String) attributes.get("gifterSubscriptionIdentifier");
        if (gifterSubscriptionIdentifier != null)
        {
            setGifterSubscriptionIdentifier(gifterSubscriptionIdentifier);
        }
        String gifteeSubscriptionIdentifier = (String) attributes.get("gifteeSubscriptionIdentifier");
        if (gifteeSubscriptionIdentifier != null)
        {
            setGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier);
        }
    }


    /**
     * Returns the balance transferred of this credit transfer history.
     *
     * @return the balance transferred of this credit transfer history
     */
    @Override
    public Double getBalanceTransferred()
    {
        return model.getBalanceTransferred();
    }


    /**
     * Returns the bank type index of this credit transfer history.
     *
     * @return the bank type index of this credit transfer history
     */
    @Override
    public Long getBankTypeIndex()
    {
        return model.getBankTypeIndex();
    }


    /**
     * Returns the comments of this credit transfer history.
     *
     * @return the comments of this credit transfer history
     */
    @Override
    public String getComments()
    {
        return model.getComments();
    }


    /**
     * Returns the company ID of this credit transfer history.
     *
     * @return the company ID of this credit transfer history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the data allowance of this credit transfer history.
     *
     * @return the data allowance of this credit transfer history
     */
    @Override
    public Double getDataAllowance()
    {
        return model.getDataAllowance();
    }


    /**
     * Returns the dest subscriber index of this credit transfer history.
     *
     * @return the dest subscriber index of this credit transfer history
     */
    @Override
    public Long getDestSubscriberIndex()
    {
        return model.getDestSubscriberIndex();
    }


    /**
     * Returns the giftee subscription identifier of this credit transfer history.
     *
     * @return the giftee subscription identifier of this credit transfer history
     */
    @Override
    public String getGifteeSubscriptionIdentifier()
    {
        return model.getGifteeSubscriptionIdentifier();
    }


    /**
     * Returns the gifter subscription identifier of this credit transfer history.
     *
     * @return the gifter subscription identifier of this credit transfer history
     */
    @Override
    public String getGifterSubscriptionIdentifier()
    {
        return model.getGifterSubscriptionIdentifier();
    }


    /**
     * Returns the history index of this credit transfer history.
     *
     * @return the history index of this credit transfer history
     */
    @Override
    public long getHistoryIndex()
    {
        return model.getHistoryIndex();
    }


    /**
     * Returns the primary key of this credit transfer history.
     *
     * @return the primary key of this credit transfer history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the remark of this credit transfer history.
     *
     * @return the remark of this credit transfer history
     */
    @Override
    public String getRemark()
    {
        return model.getRemark();
    }


    /**
     * Returns the source subscriber index of this credit transfer history.
     *
     * @return the source subscriber index of this credit transfer history
     */
    @Override
    public Long getSourceSubscriberIndex()
    {
        return model.getSourceSubscriberIndex();
    }


    /**
     * Returns the transaction date of this credit transfer history.
     *
     * @return the transaction date of this credit transfer history
     */
    @Override
    public Date getTransactionDate()
    {
        return model.getTransactionDate();
    }


    /**
     * Returns the transfer fee of this credit transfer history.
     *
     * @return the transfer fee of this credit transfer history
     */
    @Override
    public Double getTransferFee()
    {
        return model.getTransferFee();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the balance transferred of this credit transfer history.
     *
     * @param balanceTransferred the balance transferred of this credit transfer history
     */
    @Override
    public void setBalanceTransferred(Double balanceTransferred)
    {
        model.setBalanceTransferred(balanceTransferred);
    }


    /**
     * Sets the bank type index of this credit transfer history.
     *
     * @param bankTypeIndex the bank type index of this credit transfer history
     */
    @Override
    public void setBankTypeIndex(Long bankTypeIndex)
    {
        model.setBankTypeIndex(bankTypeIndex);
    }


    /**
     * Sets the comments of this credit transfer history.
     *
     * @param comments the comments of this credit transfer history
     */
    @Override
    public void setComments(String comments)
    {
        model.setComments(comments);
    }


    /**
     * Sets the company ID of this credit transfer history.
     *
     * @param companyId the company ID of this credit transfer history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the data allowance of this credit transfer history.
     *
     * @param dataAllowance the data allowance of this credit transfer history
     */
    @Override
    public void setDataAllowance(Double dataAllowance)
    {
        model.setDataAllowance(dataAllowance);
    }


    /**
     * Sets the dest subscriber index of this credit transfer history.
     *
     * @param destSubscriberIndex the dest subscriber index of this credit transfer
     *            history
     */
    @Override
    public void setDestSubscriberIndex(Long destSubscriberIndex)
    {
        model.setDestSubscriberIndex(destSubscriberIndex);
    }


    /**
     * Sets the giftee subscription identifier of this credit transfer history.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier of this
     *            credit transfer history
     */
    @Override
    public void setGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier)
    {
        model.setGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier);
    }


    /**
     * Sets the gifter subscription identifier of this credit transfer history.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier of this
     *            credit transfer history
     */
    @Override
    public void setGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier)
    {
        model.setGifterSubscriptionIdentifier(gifterSubscriptionIdentifier);
    }


    /**
     * Sets the history index of this credit transfer history.
     *
     * @param historyIndex the history index of this credit transfer history
     */
    @Override
    public void setHistoryIndex(long historyIndex)
    {
        model.setHistoryIndex(historyIndex);
    }


    /**
     * Sets the primary key of this credit transfer history.
     *
     * @param primaryKey the primary key of this credit transfer history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the remark of this credit transfer history.
     *
     * @param remark the remark of this credit transfer history
     */
    @Override
    public void setRemark(String remark)
    {
        model.setRemark(remark);
    }


    /**
     * Sets the source subscriber index of this credit transfer history.
     *
     * @param sourceSubscriberIndex the source subscriber index of this credit transfer
     *            history
     */
    @Override
    public void setSourceSubscriberIndex(Long sourceSubscriberIndex)
    {
        model.setSourceSubscriberIndex(sourceSubscriberIndex);
    }


    /**
     * Sets the transaction date of this credit transfer history.
     *
     * @param transactionDate the transaction date of this credit transfer history
     */
    @Override
    public void setTransactionDate(Date transactionDate)
    {
        model.setTransactionDate(transactionDate);
    }


    /**
     * Sets the transfer fee of this credit transfer history.
     *
     * @param transferFee the transfer fee of this credit transfer history
     */
    @Override
    public void setTransferFee(Double transferFee)
    {
        model.setTransferFee(transferFee);
    }


    @Override
    protected CreditTransferHistoryWrapper wrap(CreditTransferHistory creditTransferHistory)
    {
        return new CreditTransferHistoryWrapper(creditTransferHistory);
    }
}