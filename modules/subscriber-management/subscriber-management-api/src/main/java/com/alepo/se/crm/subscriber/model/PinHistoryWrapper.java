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
 * This class is a wrapper for {@link PinHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PinHistory
 * @generated
 */
public class PinHistoryWrapper extends BaseModelWrapper<PinHistory> implements ModelWrapper<PinHistory>, PinHistory
{

    public PinHistoryWrapper(PinHistory pinHistory)
    {
        super(pinHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("pinHistoryIndex", getPinHistoryIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("pin", getPin());
        attributes.put("updatedTimeStamp", getUpdatedTimeStamp());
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
        Long pinHistoryIndex = (Long) attributes.get("pinHistoryIndex");
        if (pinHistoryIndex != null)
        {
            setPinHistoryIndex(pinHistoryIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        String pin = (String) attributes.get("pin");
        if (pin != null)
        {
            setPin(pin);
        }
        Date updatedTimeStamp = (Date) attributes.get("updatedTimeStamp");
        if (updatedTimeStamp != null)
        {
            setUpdatedTimeStamp(updatedTimeStamp);
        }
    }


    /**
     * Returns the company ID of this pin history.
     *
     * @return the company ID of this pin history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the pin of this pin history.
     *
     * @return the pin of this pin history
     */
    @Override
    public String getPin()
    {
        return model.getPin();
    }


    /**
     * Returns the pin history index of this pin history.
     *
     * @return the pin history index of this pin history
     */
    @Override
    public long getPinHistoryIndex()
    {
        return model.getPinHistoryIndex();
    }


    /**
     * Returns the primary key of this pin history.
     *
     * @return the primary key of this pin history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the subscriber index of this pin history.
     *
     * @return the subscriber index of this pin history
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the updated time stamp of this pin history.
     *
     * @return the updated time stamp of this pin history
     */
    @Override
    public Date getUpdatedTimeStamp()
    {
        return model.getUpdatedTimeStamp();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this pin history.
     *
     * @param companyId the company ID of this pin history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the pin of this pin history.
     *
     * @param pin the pin of this pin history
     */
    @Override
    public void setPin(String pin)
    {
        model.setPin(pin);
    }


    /**
     * Sets the pin history index of this pin history.
     *
     * @param pinHistoryIndex the pin history index of this pin history
     */
    @Override
    public void setPinHistoryIndex(long pinHistoryIndex)
    {
        model.setPinHistoryIndex(pinHistoryIndex);
    }


    /**
     * Sets the primary key of this pin history.
     *
     * @param primaryKey the primary key of this pin history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the subscriber index of this pin history.
     *
     * @param subscriberIndex the subscriber index of this pin history
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the updated time stamp of this pin history.
     *
     * @param updatedTimeStamp the updated time stamp of this pin history
     */
    @Override
    public void setUpdatedTimeStamp(Date updatedTimeStamp)
    {
        model.setUpdatedTimeStamp(updatedTimeStamp);
    }


    @Override
    protected PinHistoryWrapper wrap(PinHistory pinHistory)
    {
        return new PinHistoryWrapper(pinHistory);
    }
}