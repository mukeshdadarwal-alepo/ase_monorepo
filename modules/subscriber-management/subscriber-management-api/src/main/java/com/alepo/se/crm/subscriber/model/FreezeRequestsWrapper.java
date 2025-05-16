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
 * This class is a wrapper for {@link FreezeRequests}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FreezeRequests
 * @generated
 */
public class FreezeRequestsWrapper extends BaseModelWrapper<FreezeRequests> implements FreezeRequests, ModelWrapper<FreezeRequests>
{

    public FreezeRequestsWrapper(FreezeRequests freezeRequests)
    {
        super(freezeRequests);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("freezeRequestIndex", getFreezeRequestIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("freezeRequestDate", getFreezeRequestDate());
        attributes.put("startFreezeDate", getStartFreezeDate());
        attributes.put("endFreezeDate", getEndFreezeDate());
        attributes.put("unFreezeRequestDate", getUnFreezeRequestDate());
        attributes.put("status", getStatus());
        attributes.put("processingFee", getProcessingFee());
        attributes.put("operationComments", getOperationComments());
        attributes.put("unFreezeComments", getUnFreezeComments());
        attributes.put("responseCode", getResponseCode());
        attributes.put("responseMessage", getResponseMessage());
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
        Long freezeRequestIndex = (Long) attributes.get("freezeRequestIndex");
        if (freezeRequestIndex != null)
        {
            setFreezeRequestIndex(freezeRequestIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        Date freezeRequestDate = (Date) attributes.get("freezeRequestDate");
        if (freezeRequestDate != null)
        {
            setFreezeRequestDate(freezeRequestDate);
        }
        Date startFreezeDate = (Date) attributes.get("startFreezeDate");
        if (startFreezeDate != null)
        {
            setStartFreezeDate(startFreezeDate);
        }
        Date endFreezeDate = (Date) attributes.get("endFreezeDate");
        if (endFreezeDate != null)
        {
            setEndFreezeDate(endFreezeDate);
        }
        Date unFreezeRequestDate = (Date) attributes.get("unFreezeRequestDate");
        if (unFreezeRequestDate != null)
        {
            setUnFreezeRequestDate(unFreezeRequestDate);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        Double processingFee = (Double) attributes.get("processingFee");
        if (processingFee != null)
        {
            setProcessingFee(processingFee);
        }
        String operationComments = (String) attributes.get("operationComments");
        if (operationComments != null)
        {
            setOperationComments(operationComments);
        }
        String unFreezeComments = (String) attributes.get("unFreezeComments");
        if (unFreezeComments != null)
        {
            setUnFreezeComments(unFreezeComments);
        }
        String responseCode = (String) attributes.get("responseCode");
        if (responseCode != null)
        {
            setResponseCode(responseCode);
        }
        String responseMessage = (String) attributes.get("responseMessage");
        if (responseMessage != null)
        {
            setResponseMessage(responseMessage);
        }
    }


    /**
     * Returns the company ID of this freeze requests.
     *
     * @return the company ID of this freeze requests
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the end freeze date of this freeze requests.
     *
     * @return the end freeze date of this freeze requests
     */
    @Override
    public Date getEndFreezeDate()
    {
        return model.getEndFreezeDate();
    }


    /**
     * Returns the freeze request date of this freeze requests.
     *
     * @return the freeze request date of this freeze requests
     */
    @Override
    public Date getFreezeRequestDate()
    {
        return model.getFreezeRequestDate();
    }


    /**
     * Returns the freeze request index of this freeze requests.
     *
     * @return the freeze request index of this freeze requests
     */
    @Override
    public long getFreezeRequestIndex()
    {
        return model.getFreezeRequestIndex();
    }


    /**
     * Returns the operation comments of this freeze requests.
     *
     * @return the operation comments of this freeze requests
     */
    @Override
    public String getOperationComments()
    {
        return model.getOperationComments();
    }


    /**
     * Returns the primary key of this freeze requests.
     *
     * @return the primary key of this freeze requests
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the processing fee of this freeze requests.
     *
     * @return the processing fee of this freeze requests
     */
    @Override
    public double getProcessingFee()
    {
        return model.getProcessingFee();
    }


    /**
     * Returns the response code of this freeze requests.
     *
     * @return the response code of this freeze requests
     */
    @Override
    public String getResponseCode()
    {
        return model.getResponseCode();
    }


    /**
     * Returns the response message of this freeze requests.
     *
     * @return the response message of this freeze requests
     */
    @Override
    public String getResponseMessage()
    {
        return model.getResponseMessage();
    }


    /**
     * Returns the start freeze date of this freeze requests.
     *
     * @return the start freeze date of this freeze requests
     */
    @Override
    public Date getStartFreezeDate()
    {
        return model.getStartFreezeDate();
    }


    /**
     * Returns the status of this freeze requests.
     *
     * @return the status of this freeze requests
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the subscriber index of this freeze requests.
     *
     * @return the subscriber index of this freeze requests
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the un freeze comments of this freeze requests.
     *
     * @return the un freeze comments of this freeze requests
     */
    @Override
    public String getUnFreezeComments()
    {
        return model.getUnFreezeComments();
    }


    /**
     * Returns the un freeze request date of this freeze requests.
     *
     * @return the un freeze request date of this freeze requests
     */
    @Override
    public Date getUnFreezeRequestDate()
    {
        return model.getUnFreezeRequestDate();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this freeze requests.
     *
     * @param companyId the company ID of this freeze requests
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the end freeze date of this freeze requests.
     *
     * @param endFreezeDate the end freeze date of this freeze requests
     */
    @Override
    public void setEndFreezeDate(Date endFreezeDate)
    {
        model.setEndFreezeDate(endFreezeDate);
    }


    /**
     * Sets the freeze request date of this freeze requests.
     *
     * @param freezeRequestDate the freeze request date of this freeze requests
     */
    @Override
    public void setFreezeRequestDate(Date freezeRequestDate)
    {
        model.setFreezeRequestDate(freezeRequestDate);
    }


    /**
     * Sets the freeze request index of this freeze requests.
     *
     * @param freezeRequestIndex the freeze request index of this freeze requests
     */
    @Override
    public void setFreezeRequestIndex(long freezeRequestIndex)
    {
        model.setFreezeRequestIndex(freezeRequestIndex);
    }


    /**
     * Sets the operation comments of this freeze requests.
     *
     * @param operationComments the operation comments of this freeze requests
     */
    @Override
    public void setOperationComments(String operationComments)
    {
        model.setOperationComments(operationComments);
    }


    /**
     * Sets the primary key of this freeze requests.
     *
     * @param primaryKey the primary key of this freeze requests
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the processing fee of this freeze requests.
     *
     * @param processingFee the processing fee of this freeze requests
     */
    @Override
    public void setProcessingFee(double processingFee)
    {
        model.setProcessingFee(processingFee);
    }


    /**
     * Sets the response code of this freeze requests.
     *
     * @param responseCode the response code of this freeze requests
     */
    @Override
    public void setResponseCode(String responseCode)
    {
        model.setResponseCode(responseCode);
    }


    /**
     * Sets the response message of this freeze requests.
     *
     * @param responseMessage the response message of this freeze requests
     */
    @Override
    public void setResponseMessage(String responseMessage)
    {
        model.setResponseMessage(responseMessage);
    }


    /**
     * Sets the start freeze date of this freeze requests.
     *
     * @param startFreezeDate the start freeze date of this freeze requests
     */
    @Override
    public void setStartFreezeDate(Date startFreezeDate)
    {
        model.setStartFreezeDate(startFreezeDate);
    }


    /**
     * Sets the status of this freeze requests.
     *
     * @param status the status of this freeze requests
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the subscriber index of this freeze requests.
     *
     * @param subscriberIndex the subscriber index of this freeze requests
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the un freeze comments of this freeze requests.
     *
     * @param unFreezeComments the un freeze comments of this freeze requests
     */
    @Override
    public void setUnFreezeComments(String unFreezeComments)
    {
        model.setUnFreezeComments(unFreezeComments);
    }


    /**
     * Sets the un freeze request date of this freeze requests.
     *
     * @param unFreezeRequestDate the un freeze request date of this freeze requests
     */
    @Override
    public void setUnFreezeRequestDate(Date unFreezeRequestDate)
    {
        model.setUnFreezeRequestDate(unFreezeRequestDate);
    }


    @Override
    protected FreezeRequestsWrapper wrap(FreezeRequests freezeRequests)
    {
        return new FreezeRequestsWrapper(freezeRequests);
    }
}