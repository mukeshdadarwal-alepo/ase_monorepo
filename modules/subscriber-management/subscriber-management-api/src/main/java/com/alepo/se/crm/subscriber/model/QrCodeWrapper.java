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
 * This class is a wrapper for {@link QrCode}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see QrCode
 * @generated
 */
public class QrCodeWrapper extends BaseModelWrapper<QrCode> implements ModelWrapper<QrCode>, QrCode
{

    public QrCodeWrapper(QrCode qrCode)
    {
        super(qrCode);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("qrCodeIndex", getQrCodeIndex());
        attributes.put("generateDate", getGenerateDate());
        attributes.put("expiryDate", getExpiryDate());
        attributes.put("sentTime", getSentTime());
        attributes.put("status", getStatus());
        attributes.put("qrcodeString", getQrcodeString());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("entity", getEntity());
        attributes.put("entityIndex", getEntityIndex());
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
        Long qrCodeIndex = (Long) attributes.get("qrCodeIndex");
        if (qrCodeIndex != null)
        {
            setQrCodeIndex(qrCodeIndex);
        }
        Date generateDate = (Date) attributes.get("generateDate");
        if (generateDate != null)
        {
            setGenerateDate(generateDate);
        }
        Date expiryDate = (Date) attributes.get("expiryDate");
        if (expiryDate != null)
        {
            setExpiryDate(expiryDate);
        }
        Date sentTime = (Date) attributes.get("sentTime");
        if (sentTime != null)
        {
            setSentTime(sentTime);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        String qrcodeString = (String) attributes.get("qrcodeString");
        if (qrcodeString != null)
        {
            setQrcodeString(qrcodeString);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        String entity = (String) attributes.get("entity");
        if (entity != null)
        {
            setEntity(entity);
        }
        Long entityIndex = (Long) attributes.get("entityIndex");
        if (entityIndex != null)
        {
            setEntityIndex(entityIndex);
        }
    }


    /**
     * Returns the company ID of this qr code.
     *
     * @return the company ID of this qr code
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the entity of this qr code.
     *
     * @return the entity of this qr code
     */
    @Override
    public String getEntity()
    {
        return model.getEntity();
    }


    /**
     * Returns the entity index of this qr code.
     *
     * @return the entity index of this qr code
     */
    @Override
    public Long getEntityIndex()
    {
        return model.getEntityIndex();
    }


    /**
     * Returns the expiry date of this qr code.
     *
     * @return the expiry date of this qr code
     */
    @Override
    public Date getExpiryDate()
    {
        return model.getExpiryDate();
    }


    /**
     * Returns the generate date of this qr code.
     *
     * @return the generate date of this qr code
     */
    @Override
    public Date getGenerateDate()
    {
        return model.getGenerateDate();
    }


    /**
     * Returns the primary key of this qr code.
     *
     * @return the primary key of this qr code
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the qr code index of this qr code.
     *
     * @return the qr code index of this qr code
     */
    @Override
    public long getQrCodeIndex()
    {
        return model.getQrCodeIndex();
    }


    /**
     * Returns the qrcode string of this qr code.
     *
     * @return the qrcode string of this qr code
     */
    @Override
    public String getQrcodeString()
    {
        return model.getQrcodeString();
    }


    /**
     * Returns the sent time of this qr code.
     *
     * @return the sent time of this qr code
     */
    @Override
    public Date getSentTime()
    {
        return model.getSentTime();
    }


    /**
     * Returns the status of this qr code.
     *
     * @return the status of this qr code
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the subscriber index of this qr code.
     *
     * @return the subscriber index of this qr code
     */
    @Override
    public Long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this qr code.
     *
     * @param companyId the company ID of this qr code
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the entity of this qr code.
     *
     * @param entity the entity of this qr code
     */
    @Override
    public void setEntity(String entity)
    {
        model.setEntity(entity);
    }


    /**
     * Sets the entity index of this qr code.
     *
     * @param entityIndex the entity index of this qr code
     */
    @Override
    public void setEntityIndex(Long entityIndex)
    {
        model.setEntityIndex(entityIndex);
    }


    /**
     * Sets the expiry date of this qr code.
     *
     * @param expiryDate the expiry date of this qr code
     */
    @Override
    public void setExpiryDate(Date expiryDate)
    {
        model.setExpiryDate(expiryDate);
    }


    /**
     * Sets the generate date of this qr code.
     *
     * @param generateDate the generate date of this qr code
     */
    @Override
    public void setGenerateDate(Date generateDate)
    {
        model.setGenerateDate(generateDate);
    }


    /**
     * Sets the primary key of this qr code.
     *
     * @param primaryKey the primary key of this qr code
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the qr code index of this qr code.
     *
     * @param qrCodeIndex the qr code index of this qr code
     */
    @Override
    public void setQrCodeIndex(long qrCodeIndex)
    {
        model.setQrCodeIndex(qrCodeIndex);
    }


    /**
     * Sets the qrcode string of this qr code.
     *
     * @param qrcodeString the qrcode string of this qr code
     */
    @Override
    public void setQrcodeString(String qrcodeString)
    {
        model.setQrcodeString(qrcodeString);
    }


    /**
     * Sets the sent time of this qr code.
     *
     * @param sentTime the sent time of this qr code
     */
    @Override
    public void setSentTime(Date sentTime)
    {
        model.setSentTime(sentTime);
    }


    /**
     * Sets the status of this qr code.
     *
     * @param status the status of this qr code
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the subscriber index of this qr code.
     *
     * @param subscriberIndex the subscriber index of this qr code
     */
    @Override
    public void setSubscriberIndex(Long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    @Override
    protected QrCodeWrapper wrap(QrCode qrCode)
    {
        return new QrCodeWrapper(qrCode);
    }
}