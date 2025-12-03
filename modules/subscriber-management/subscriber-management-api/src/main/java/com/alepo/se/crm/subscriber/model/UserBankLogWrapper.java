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
 * This class is a wrapper for {@link UserBankLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserBankLog
 * @generated
 */
public class UserBankLogWrapper extends BaseModelWrapper<UserBankLog> implements ModelWrapper<UserBankLog>, UserBankLog
{

    public UserBankLogWrapper(UserBankLog userBankLog)
    {
        super(userBankLog);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("userBanklogIndex", getUserBanklogIndex());
        attributes.put("createDate", getCreateDate());
        attributes.put("userIndex", getUserIndex());
        attributes.put("type", getType());
        attributes.put("creator", getCreator());
        attributes.put("remark", getRemark());
        attributes.put("bankTypeIndex", getBankTypeIndex());
        attributes.put("transactionValue", getTransactionValue());
        attributes.put("operationsEventIndex", getOperationsEventIndex());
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
        Long userBanklogIndex = (Long) attributes.get("userBanklogIndex");
        if (userBanklogIndex != null)
        {
            setUserBanklogIndex(userBanklogIndex);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Integer userIndex = (Integer) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Integer type = (Integer) attributes.get("type");
        if (type != null)
        {
            setType(type);
        }
        Integer creator = (Integer) attributes.get("creator");
        if (creator != null)
        {
            setCreator(creator);
        }
        String remark = (String) attributes.get("remark");
        if (remark != null)
        {
            setRemark(remark);
        }
        Integer bankTypeIndex = (Integer) attributes.get("bankTypeIndex");
        if (bankTypeIndex != null)
        {
            setBankTypeIndex(bankTypeIndex);
        }
        Double transactionValue = (Double) attributes.get("transactionValue");
        if (transactionValue != null)
        {
            setTransactionValue(transactionValue);
        }
        Double operationsEventIndex = (Double) attributes.get("operationsEventIndex");
        if (operationsEventIndex != null)
        {
            setOperationsEventIndex(operationsEventIndex);
        }
    }


    /**
     * Returns the bank type index of this user bank log.
     *
     * @return the bank type index of this user bank log
     */
    @Override
    public int getBankTypeIndex()
    {
        return model.getBankTypeIndex();
    }


    /**
     * Returns the company ID of this user bank log.
     *
     * @return the company ID of this user bank log
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this user bank log.
     *
     * @return the create date of this user bank log
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the creator of this user bank log.
     *
     * @return the creator of this user bank log
     */
    @Override
    public int getCreator()
    {
        return model.getCreator();
    }


    /**
     * Returns the operations event index of this user bank log.
     *
     * @return the operations event index of this user bank log
     */
    @Override
    public double getOperationsEventIndex()
    {
        return model.getOperationsEventIndex();
    }


    /**
     * Returns the primary key of this user bank log.
     *
     * @return the primary key of this user bank log
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the remark of this user bank log.
     *
     * @return the remark of this user bank log
     */
    @Override
    public String getRemark()
    {
        return model.getRemark();
    }


    /**
     * Returns the transaction value of this user bank log.
     *
     * @return the transaction value of this user bank log
     */
    @Override
    public double getTransactionValue()
    {
        return model.getTransactionValue();
    }


    /**
     * Returns the type of this user bank log.
     *
     * @return the type of this user bank log
     */
    @Override
    public int getType()
    {
        return model.getType();
    }


    /**
     * Returns the user banklog index of this user bank log.
     *
     * @return the user banklog index of this user bank log
     */
    @Override
    public long getUserBanklogIndex()
    {
        return model.getUserBanklogIndex();
    }


    /**
     * Returns the user index of this user bank log.
     *
     * @return the user index of this user bank log
     */
    @Override
    public int getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bank type index of this user bank log.
     *
     * @param bankTypeIndex the bank type index of this user bank log
     */
    @Override
    public void setBankTypeIndex(int bankTypeIndex)
    {
        model.setBankTypeIndex(bankTypeIndex);
    }


    /**
     * Sets the company ID of this user bank log.
     *
     * @param companyId the company ID of this user bank log
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this user bank log.
     *
     * @param createDate the create date of this user bank log
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the creator of this user bank log.
     *
     * @param creator the creator of this user bank log
     */
    @Override
    public void setCreator(int creator)
    {
        model.setCreator(creator);
    }


    /**
     * Sets the operations event index of this user bank log.
     *
     * @param operationsEventIndex the operations event index of this user bank log
     */
    @Override
    public void setOperationsEventIndex(double operationsEventIndex)
    {
        model.setOperationsEventIndex(operationsEventIndex);
    }


    /**
     * Sets the primary key of this user bank log.
     *
     * @param primaryKey the primary key of this user bank log
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the remark of this user bank log.
     *
     * @param remark the remark of this user bank log
     */
    @Override
    public void setRemark(String remark)
    {
        model.setRemark(remark);
    }


    /**
     * Sets the transaction value of this user bank log.
     *
     * @param transactionValue the transaction value of this user bank log
     */
    @Override
    public void setTransactionValue(double transactionValue)
    {
        model.setTransactionValue(transactionValue);
    }


    /**
     * Sets the type of this user bank log.
     *
     * @param type the type of this user bank log
     */
    @Override
    public void setType(int type)
    {
        model.setType(type);
    }


    /**
     * Sets the user banklog index of this user bank log.
     *
     * @param userBanklogIndex the user banklog index of this user bank log
     */
    @Override
    public void setUserBanklogIndex(long userBanklogIndex)
    {
        model.setUserBanklogIndex(userBanklogIndex);
    }


    /**
     * Sets the user index of this user bank log.
     *
     * @param userIndex the user index of this user bank log
     */
    @Override
    public void setUserIndex(int userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected UserBankLogWrapper wrap(UserBankLog userBankLog)
    {
        return new UserBankLogWrapper(userBankLog);
    }
}