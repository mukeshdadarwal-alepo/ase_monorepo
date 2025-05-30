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
 * This class is a wrapper for {@link RecurringGiftTransfer}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RecurringGiftTransfer
 * @generated
 */
public class RecurringGiftTransferWrapper extends BaseModelWrapper<RecurringGiftTransfer>
        implements
            ModelWrapper<RecurringGiftTransfer>,
            RecurringGiftTransfer
{

    public RecurringGiftTransferWrapper(RecurringGiftTransfer recurringGiftTransfer)
    {
        super(recurringGiftTransfer);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("recurringGiftTransferIndex", getRecurringGiftTransferIndex());
        attributes.put("gifterSubscriptionIdentifier", getGifterSubscriptionIdentifier());
        attributes.put("gifterSubscriberIndex", getGifterSubscriberIndex());
        attributes.put("gifteeSubscriptionIdentifier", getGifteeSubscriptionIdentifier());
        attributes.put("gifteeSubscriberIndex", getGifteeSubscriberIndex());
        attributes.put("bankTypeIndex", getBankTypeIndex());
        attributes.put("amountToTransfer", getAmountToTransfer());
        attributes.put("unit", getUnit());
        attributes.put("transactionDate", getTransactionDate());
        attributes.put("Custominfo1", getCustominfo1());
        attributes.put("Custominfo2", getCustominfo2());
        attributes.put("accType", getAccType());
        attributes.put("comments", getComments());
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
        Long recurringGiftTransferIndex = (Long) attributes.get("recurringGiftTransferIndex");
        if (recurringGiftTransferIndex != null)
        {
            setRecurringGiftTransferIndex(recurringGiftTransferIndex);
        }
        String gifterSubscriptionIdentifier = (String) attributes.get("gifterSubscriptionIdentifier");
        if (gifterSubscriptionIdentifier != null)
        {
            setGifterSubscriptionIdentifier(gifterSubscriptionIdentifier);
        }
        Long gifterSubscriberIndex = (Long) attributes.get("gifterSubscriberIndex");
        if (gifterSubscriberIndex != null)
        {
            setGifterSubscriberIndex(gifterSubscriberIndex);
        }
        String gifteeSubscriptionIdentifier = (String) attributes.get("gifteeSubscriptionIdentifier");
        if (gifteeSubscriptionIdentifier != null)
        {
            setGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier);
        }
        Long gifteeSubscriberIndex = (Long) attributes.get("gifteeSubscriberIndex");
        if (gifteeSubscriberIndex != null)
        {
            setGifteeSubscriberIndex(gifteeSubscriberIndex);
        }
        Long bankTypeIndex = (Long) attributes.get("bankTypeIndex");
        if (bankTypeIndex != null)
        {
            setBankTypeIndex(bankTypeIndex);
        }
        Long amountToTransfer = (Long) attributes.get("amountToTransfer");
        if (amountToTransfer != null)
        {
            setAmountToTransfer(amountToTransfer);
        }
        String unit = (String) attributes.get("unit");
        if (unit != null)
        {
            setUnit(unit);
        }
        Date transactionDate = (Date) attributes.get("transactionDate");
        if (transactionDate != null)
        {
            setTransactionDate(transactionDate);
        }
        String Custominfo1 = (String) attributes.get("Custominfo1");
        if (Custominfo1 != null)
        {
            setCustominfo1(Custominfo1);
        }
        String Custominfo2 = (String) attributes.get("Custominfo2");
        if (Custominfo2 != null)
        {
            setCustominfo2(Custominfo2);
        }
        String accType = (String) attributes.get("accType");
        if (accType != null)
        {
            setAccType(accType);
        }
        String comments = (String) attributes.get("comments");
        if (comments != null)
        {
            setComments(comments);
        }
    }


    /**
     * Returns the acc type of this recurring gift transfer.
     *
     * @return the acc type of this recurring gift transfer
     */
    @Override
    public String getAccType()
    {
        return model.getAccType();
    }


    /**
     * Returns the amount to transfer of this recurring gift transfer.
     *
     * @return the amount to transfer of this recurring gift transfer
     */
    @Override
    public long getAmountToTransfer()
    {
        return model.getAmountToTransfer();
    }


    /**
     * Returns the bank type index of this recurring gift transfer.
     *
     * @return the bank type index of this recurring gift transfer
     */
    @Override
    public long getBankTypeIndex()
    {
        return model.getBankTypeIndex();
    }


    /**
     * Returns the comments of this recurring gift transfer.
     *
     * @return the comments of this recurring gift transfer
     */
    @Override
    public String getComments()
    {
        return model.getComments();
    }


    /**
     * Returns the company ID of this recurring gift transfer.
     *
     * @return the company ID of this recurring gift transfer
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custominfo1 of this recurring gift transfer.
     *
     * @return the custominfo1 of this recurring gift transfer
     */
    @Override
    public String getCustominfo1()
    {
        return model.getCustominfo1();
    }


    /**
     * Returns the custominfo2 of this recurring gift transfer.
     *
     * @return the custominfo2 of this recurring gift transfer
     */
    @Override
    public String getCustominfo2()
    {
        return model.getCustominfo2();
    }


    /**
     * Returns the giftee subscriber index of this recurring gift transfer.
     *
     * @return the giftee subscriber index of this recurring gift transfer
     */
    @Override
    public long getGifteeSubscriberIndex()
    {
        return model.getGifteeSubscriberIndex();
    }


    /**
     * Returns the giftee subscription identifier of this recurring gift transfer.
     *
     * @return the giftee subscription identifier of this recurring gift transfer
     */
    @Override
    public String getGifteeSubscriptionIdentifier()
    {
        return model.getGifteeSubscriptionIdentifier();
    }


    /**
     * Returns the gifter subscriber index of this recurring gift transfer.
     *
     * @return the gifter subscriber index of this recurring gift transfer
     */
    @Override
    public long getGifterSubscriberIndex()
    {
        return model.getGifterSubscriberIndex();
    }


    /**
     * Returns the gifter subscription identifier of this recurring gift transfer.
     *
     * @return the gifter subscription identifier of this recurring gift transfer
     */
    @Override
    public String getGifterSubscriptionIdentifier()
    {
        return model.getGifterSubscriptionIdentifier();
    }


    /**
     * Returns the primary key of this recurring gift transfer.
     *
     * @return the primary key of this recurring gift transfer
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the recurring gift transfer index of this recurring gift transfer.
     *
     * @return the recurring gift transfer index of this recurring gift transfer
     */
    @Override
    public long getRecurringGiftTransferIndex()
    {
        return model.getRecurringGiftTransferIndex();
    }


    /**
     * Returns the transaction date of this recurring gift transfer.
     *
     * @return the transaction date of this recurring gift transfer
     */
    @Override
    public Date getTransactionDate()
    {
        return model.getTransactionDate();
    }


    /**
     * Returns the unit of this recurring gift transfer.
     *
     * @return the unit of this recurring gift transfer
     */
    @Override
    public String getUnit()
    {
        return model.getUnit();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the acc type of this recurring gift transfer.
     *
     * @param accType the acc type of this recurring gift transfer
     */
    @Override
    public void setAccType(String accType)
    {
        model.setAccType(accType);
    }


    /**
     * Sets the amount to transfer of this recurring gift transfer.
     *
     * @param amountToTransfer the amount to transfer of this recurring gift transfer
     */
    @Override
    public void setAmountToTransfer(long amountToTransfer)
    {
        model.setAmountToTransfer(amountToTransfer);
    }


    /**
     * Sets the bank type index of this recurring gift transfer.
     *
     * @param bankTypeIndex the bank type index of this recurring gift transfer
     */
    @Override
    public void setBankTypeIndex(long bankTypeIndex)
    {
        model.setBankTypeIndex(bankTypeIndex);
    }


    /**
     * Sets the comments of this recurring gift transfer.
     *
     * @param comments the comments of this recurring gift transfer
     */
    @Override
    public void setComments(String comments)
    {
        model.setComments(comments);
    }


    /**
     * Sets the company ID of this recurring gift transfer.
     *
     * @param companyId the company ID of this recurring gift transfer
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custominfo1 of this recurring gift transfer.
     *
     * @param Custominfo1 the custominfo1 of this recurring gift transfer
     */
    @Override
    public void setCustominfo1(String Custominfo1)
    {
        model.setCustominfo1(Custominfo1);
    }


    /**
     * Sets the custominfo2 of this recurring gift transfer.
     *
     * @param Custominfo2 the custominfo2 of this recurring gift transfer
     */
    @Override
    public void setCustominfo2(String Custominfo2)
    {
        model.setCustominfo2(Custominfo2);
    }


    /**
     * Sets the giftee subscriber index of this recurring gift transfer.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index of this recurring gift
     *            transfer
     */
    @Override
    public void setGifteeSubscriberIndex(long gifteeSubscriberIndex)
    {
        model.setGifteeSubscriberIndex(gifteeSubscriberIndex);
    }


    /**
     * Sets the giftee subscription identifier of this recurring gift transfer.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier of this
     *            recurring gift transfer
     */
    @Override
    public void setGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier)
    {
        model.setGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier);
    }


    /**
     * Sets the gifter subscriber index of this recurring gift transfer.
     *
     * @param gifterSubscriberIndex the gifter subscriber index of this recurring gift
     *            transfer
     */
    @Override
    public void setGifterSubscriberIndex(long gifterSubscriberIndex)
    {
        model.setGifterSubscriberIndex(gifterSubscriberIndex);
    }


    /**
     * Sets the gifter subscription identifier of this recurring gift transfer.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier of this
     *            recurring gift transfer
     */
    @Override
    public void setGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier)
    {
        model.setGifterSubscriptionIdentifier(gifterSubscriptionIdentifier);
    }


    /**
     * Sets the primary key of this recurring gift transfer.
     *
     * @param primaryKey the primary key of this recurring gift transfer
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the recurring gift transfer index of this recurring gift transfer.
     *
     * @param recurringGiftTransferIndex the recurring gift transfer index of this
     *            recurring gift transfer
     */
    @Override
    public void setRecurringGiftTransferIndex(long recurringGiftTransferIndex)
    {
        model.setRecurringGiftTransferIndex(recurringGiftTransferIndex);
    }


    /**
     * Sets the transaction date of this recurring gift transfer.
     *
     * @param transactionDate the transaction date of this recurring gift transfer
     */
    @Override
    public void setTransactionDate(Date transactionDate)
    {
        model.setTransactionDate(transactionDate);
    }


    /**
     * Sets the unit of this recurring gift transfer.
     *
     * @param unit the unit of this recurring gift transfer
     */
    @Override
    public void setUnit(String unit)
    {
        model.setUnit(unit);
    }


    @Override
    protected RecurringGiftTransferWrapper wrap(RecurringGiftTransfer recurringGiftTransfer)
    {
        return new RecurringGiftTransferWrapper(recurringGiftTransfer);
    }
}