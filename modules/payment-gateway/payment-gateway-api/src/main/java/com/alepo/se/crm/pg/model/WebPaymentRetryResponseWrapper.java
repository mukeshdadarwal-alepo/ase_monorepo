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
package com.alepo.se.crm.pg.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link WebPaymentRetryResponse}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentRetryResponse
 * @generated
 */
public class WebPaymentRetryResponseWrapper extends BaseModelWrapper<WebPaymentRetryResponse>
        implements
            ModelWrapper<WebPaymentRetryResponse>,
            WebPaymentRetryResponse
{

    public WebPaymentRetryResponseWrapper(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        super(webPaymentRetryResponse);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("responseLogIndex", getResponseLogIndex());
        attributes.put("paymentLogIndex", getPaymentLogIndex());
        attributes.put("responseString", getResponseString());
        attributes.put("processingDate", getProcessingDate());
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
        Long responseLogIndex = (Long) attributes.get("responseLogIndex");
        if (responseLogIndex != null)
        {
            setResponseLogIndex(responseLogIndex);
        }
        Long paymentLogIndex = (Long) attributes.get("paymentLogIndex");
        if (paymentLogIndex != null)
        {
            setPaymentLogIndex(paymentLogIndex);
        }
        String responseString = (String) attributes.get("responseString");
        if (responseString != null)
        {
            setResponseString(responseString);
        }
        Date processingDate = (Date) attributes.get("processingDate");
        if (processingDate != null)
        {
            setProcessingDate(processingDate);
        }
    }


    /**
     * Returns the company ID of this web payment retry response.
     *
     * @return the company ID of this web payment retry response
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the payment log index of this web payment retry response.
     *
     * @return the payment log index of this web payment retry response
     */
    @Override
    public long getPaymentLogIndex()
    {
        return model.getPaymentLogIndex();
    }


    /**
     * Returns the primary key of this web payment retry response.
     *
     * @return the primary key of this web payment retry response
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the processing date of this web payment retry response.
     *
     * @return the processing date of this web payment retry response
     */
    @Override
    public Date getProcessingDate()
    {
        return model.getProcessingDate();
    }


    /**
     * Returns the response log index of this web payment retry response.
     *
     * @return the response log index of this web payment retry response
     */
    @Override
    public long getResponseLogIndex()
    {
        return model.getResponseLogIndex();
    }


    /**
     * Returns the response string of this web payment retry response.
     *
     * @return the response string of this web payment retry response
     */
    @Override
    public String getResponseString()
    {
        return model.getResponseString();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this web payment retry response.
     *
     * @param companyId the company ID of this web payment retry response
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the payment log index of this web payment retry response.
     *
     * @param paymentLogIndex the payment log index of this web payment retry response
     */
    @Override
    public void setPaymentLogIndex(long paymentLogIndex)
    {
        model.setPaymentLogIndex(paymentLogIndex);
    }


    /**
     * Sets the primary key of this web payment retry response.
     *
     * @param primaryKey the primary key of this web payment retry response
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the processing date of this web payment retry response.
     *
     * @param processingDate the processing date of this web payment retry response
     */
    @Override
    public void setProcessingDate(Date processingDate)
    {
        model.setProcessingDate(processingDate);
    }


    /**
     * Sets the response log index of this web payment retry response.
     *
     * @param responseLogIndex the response log index of this web payment retry response
     */
    @Override
    public void setResponseLogIndex(long responseLogIndex)
    {
        model.setResponseLogIndex(responseLogIndex);
    }


    /**
     * Sets the response string of this web payment retry response.
     *
     * @param responseString the response string of this web payment retry response
     */
    @Override
    public void setResponseString(String responseString)
    {
        model.setResponseString(responseString);
    }


    @Override
    protected WebPaymentRetryResponseWrapper wrap(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        return new WebPaymentRetryResponseWrapper(webPaymentRetryResponse);
    }
}