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
 * This class is a wrapper for {@link AirtimeReversals}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeReversals
 * @generated
 */
public class AirtimeReversalsWrapper extends BaseModelWrapper<AirtimeReversals> implements AirtimeReversals, ModelWrapper<AirtimeReversals>
{

    public AirtimeReversalsWrapper(AirtimeReversals airtimeReversals)
    {
        super(airtimeReversals);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("airtimeReversalIndex", getAirtimeReversalIndex());
        attributes.put("salesOrderIndex", getSalesOrderIndex());
        attributes.put("dispatchOrderDetailIndex", getDispatchOrderDetailIndex());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("systemUserIndex", getSystemUserIndex());
        attributes.put("serialNumber", getSerialNumber());
        attributes.put("transactionDate", getTransactionDate());
        attributes.put("comments", getComments());
        attributes.put("debitedFrom", getDebitedFrom());
        attributes.put("creditedTo", getCreditedTo());
        attributes.put("glCode", getGlCode());
        attributes.put("remark", getRemark());
        attributes.put("rewardPoints", getRewardPoints());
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
        Long airtimeReversalIndex = (Long) attributes.get("airtimeReversalIndex");
        if (airtimeReversalIndex != null)
        {
            setAirtimeReversalIndex(airtimeReversalIndex);
        }
        Long salesOrderIndex = (Long) attributes.get("salesOrderIndex");
        if (salesOrderIndex != null)
        {
            setSalesOrderIndex(salesOrderIndex);
        }
        Long dispatchOrderDetailIndex = (Long) attributes.get("dispatchOrderDetailIndex");
        if (dispatchOrderDetailIndex != null)
        {
            setDispatchOrderDetailIndex(dispatchOrderDetailIndex);
        }
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Long systemUserIndex = (Long) attributes.get("systemUserIndex");
        if (systemUserIndex != null)
        {
            setSystemUserIndex(systemUserIndex);
        }
        String serialNumber = (String) attributes.get("serialNumber");
        if (serialNumber != null)
        {
            setSerialNumber(serialNumber);
        }
        Date transactionDate = (Date) attributes.get("transactionDate");
        if (transactionDate != null)
        {
            setTransactionDate(transactionDate);
        }
        String comments = (String) attributes.get("comments");
        if (comments != null)
        {
            setComments(comments);
        }
        Long debitedFrom = (Long) attributes.get("debitedFrom");
        if (debitedFrom != null)
        {
            setDebitedFrom(debitedFrom);
        }
        Long creditedTo = (Long) attributes.get("creditedTo");
        if (creditedTo != null)
        {
            setCreditedTo(creditedTo);
        }
        Integer glCode = (Integer) attributes.get("glCode");
        if (glCode != null)
        {
            setGlCode(glCode);
        }
        String remark = (String) attributes.get("remark");
        if (remark != null)
        {
            setRemark(remark);
        }
        String rewardPoints = (String) attributes.get("rewardPoints");
        if (rewardPoints != null)
        {
            setRewardPoints(rewardPoints);
        }
    }


    /**
     * Returns the affiliate index of this airtime reversals.
     *
     * @return the affiliate index of this airtime reversals
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the airtime reversal index of this airtime reversals.
     *
     * @return the airtime reversal index of this airtime reversals
     */
    @Override
    public long getAirtimeReversalIndex()
    {
        return model.getAirtimeReversalIndex();
    }


    /**
     * Returns the comments of this airtime reversals.
     *
     * @return the comments of this airtime reversals
     */
    @Override
    public String getComments()
    {
        return model.getComments();
    }


    /**
     * Returns the company ID of this airtime reversals.
     *
     * @return the company ID of this airtime reversals
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the credited to of this airtime reversals.
     *
     * @return the credited to of this airtime reversals
     */
    @Override
    public long getCreditedTo()
    {
        return model.getCreditedTo();
    }


    /**
     * Returns the debited from of this airtime reversals.
     *
     * @return the debited from of this airtime reversals
     */
    @Override
    public long getDebitedFrom()
    {
        return model.getDebitedFrom();
    }


    /**
     * Returns the dispatch order detail index of this airtime reversals.
     *
     * @return the dispatch order detail index of this airtime reversals
     */
    @Override
    public long getDispatchOrderDetailIndex()
    {
        return model.getDispatchOrderDetailIndex();
    }


    /**
     * Returns the gl code of this airtime reversals.
     *
     * @return the gl code of this airtime reversals
     */
    @Override
    public int getGlCode()
    {
        return model.getGlCode();
    }


    /**
     * Returns the primary key of this airtime reversals.
     *
     * @return the primary key of this airtime reversals
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the remark of this airtime reversals.
     *
     * @return the remark of this airtime reversals
     */
    @Override
    public String getRemark()
    {
        return model.getRemark();
    }


    /**
     * Returns the reward points of this airtime reversals.
     *
     * @return the reward points of this airtime reversals
     */
    @Override
    public String getRewardPoints()
    {
        return model.getRewardPoints();
    }


    /**
     * Returns the sales order index of this airtime reversals.
     *
     * @return the sales order index of this airtime reversals
     */
    @Override
    public long getSalesOrderIndex()
    {
        return model.getSalesOrderIndex();
    }


    /**
     * Returns the serial number of this airtime reversals.
     *
     * @return the serial number of this airtime reversals
     */
    @Override
    public String getSerialNumber()
    {
        return model.getSerialNumber();
    }


    /**
     * Returns the system user index of this airtime reversals.
     *
     * @return the system user index of this airtime reversals
     */
    @Override
    public long getSystemUserIndex()
    {
        return model.getSystemUserIndex();
    }


    /**
     * Returns the transaction date of this airtime reversals.
     *
     * @return the transaction date of this airtime reversals
     */
    @Override
    public Date getTransactionDate()
    {
        return model.getTransactionDate();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this airtime reversals.
     *
     * @param affiliateIndex the affiliate index of this airtime reversals
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the airtime reversal index of this airtime reversals.
     *
     * @param airtimeReversalIndex the airtime reversal index of this airtime reversals
     */
    @Override
    public void setAirtimeReversalIndex(long airtimeReversalIndex)
    {
        model.setAirtimeReversalIndex(airtimeReversalIndex);
    }


    /**
     * Sets the comments of this airtime reversals.
     *
     * @param comments the comments of this airtime reversals
     */
    @Override
    public void setComments(String comments)
    {
        model.setComments(comments);
    }


    /**
     * Sets the company ID of this airtime reversals.
     *
     * @param companyId the company ID of this airtime reversals
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the credited to of this airtime reversals.
     *
     * @param creditedTo the credited to of this airtime reversals
     */
    @Override
    public void setCreditedTo(long creditedTo)
    {
        model.setCreditedTo(creditedTo);
    }


    /**
     * Sets the debited from of this airtime reversals.
     *
     * @param debitedFrom the debited from of this airtime reversals
     */
    @Override
    public void setDebitedFrom(long debitedFrom)
    {
        model.setDebitedFrom(debitedFrom);
    }


    /**
     * Sets the dispatch order detail index of this airtime reversals.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index of this airtime
     *            reversals
     */
    @Override
    public void setDispatchOrderDetailIndex(long dispatchOrderDetailIndex)
    {
        model.setDispatchOrderDetailIndex(dispatchOrderDetailIndex);
    }


    /**
     * Sets the gl code of this airtime reversals.
     *
     * @param glCode the gl code of this airtime reversals
     */
    @Override
    public void setGlCode(int glCode)
    {
        model.setGlCode(glCode);
    }


    /**
     * Sets the primary key of this airtime reversals.
     *
     * @param primaryKey the primary key of this airtime reversals
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the remark of this airtime reversals.
     *
     * @param remark the remark of this airtime reversals
     */
    @Override
    public void setRemark(String remark)
    {
        model.setRemark(remark);
    }


    /**
     * Sets the reward points of this airtime reversals.
     *
     * @param rewardPoints the reward points of this airtime reversals
     */
    @Override
    public void setRewardPoints(String rewardPoints)
    {
        model.setRewardPoints(rewardPoints);
    }


    /**
     * Sets the sales order index of this airtime reversals.
     *
     * @param salesOrderIndex the sales order index of this airtime reversals
     */
    @Override
    public void setSalesOrderIndex(long salesOrderIndex)
    {
        model.setSalesOrderIndex(salesOrderIndex);
    }


    /**
     * Sets the serial number of this airtime reversals.
     *
     * @param serialNumber the serial number of this airtime reversals
     */
    @Override
    public void setSerialNumber(String serialNumber)
    {
        model.setSerialNumber(serialNumber);
    }


    /**
     * Sets the system user index of this airtime reversals.
     *
     * @param systemUserIndex the system user index of this airtime reversals
     */
    @Override
    public void setSystemUserIndex(long systemUserIndex)
    {
        model.setSystemUserIndex(systemUserIndex);
    }


    /**
     * Sets the transaction date of this airtime reversals.
     *
     * @param transactionDate the transaction date of this airtime reversals
     */
    @Override
    public void setTransactionDate(Date transactionDate)
    {
        model.setTransactionDate(transactionDate);
    }


    @Override
    protected AirtimeReversalsWrapper wrap(AirtimeReversals airtimeReversals)
    {
        return new AirtimeReversalsWrapper(airtimeReversals);
    }
}