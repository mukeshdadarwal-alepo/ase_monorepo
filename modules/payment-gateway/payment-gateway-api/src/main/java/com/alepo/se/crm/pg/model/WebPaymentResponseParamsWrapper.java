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

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link WebPaymentResponseParams}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentResponseParams
 * @generated
 */
public class WebPaymentResponseParamsWrapper extends BaseModelWrapper<WebPaymentResponseParams>
        implements
            ModelWrapper<WebPaymentResponseParams>,
            WebPaymentResponseParams
{

    public WebPaymentResponseParamsWrapper(WebPaymentResponseParams webPaymentResponseParams)
    {
        super(webPaymentResponseParams);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("paymentLogIndex", getPaymentLogIndex());
        attributes.put("parameterIndex", getParameterIndex());
        attributes.put("parameterName", getParameterName());
        attributes.put("parameterValue", getParameterValue());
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
        Long paymentLogIndex = (Long) attributes.get("paymentLogIndex");
        if (paymentLogIndex != null)
        {
            setPaymentLogIndex(paymentLogIndex);
        }
        Long parameterIndex = (Long) attributes.get("parameterIndex");
        if (parameterIndex != null)
        {
            setParameterIndex(parameterIndex);
        }
        String parameterName = (String) attributes.get("parameterName");
        if (parameterName != null)
        {
            setParameterName(parameterName);
        }
        String parameterValue = (String) attributes.get("parameterValue");
        if (parameterValue != null)
        {
            setParameterValue(parameterValue);
        }
    }


    /**
     * Returns the company ID of this web payment response params.
     *
     * @return the company ID of this web payment response params
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the parameter index of this web payment response params.
     *
     * @return the parameter index of this web payment response params
     */
    @Override
    public long getParameterIndex()
    {
        return model.getParameterIndex();
    }


    /**
     * Returns the parameter name of this web payment response params.
     *
     * @return the parameter name of this web payment response params
     */
    @Override
    public String getParameterName()
    {
        return model.getParameterName();
    }


    /**
     * Returns the parameter value of this web payment response params.
     *
     * @return the parameter value of this web payment response params
     */
    @Override
    public String getParameterValue()
    {
        return model.getParameterValue();
    }


    /**
     * Returns the payment log index of this web payment response params.
     *
     * @return the payment log index of this web payment response params
     */
    @Override
    public long getPaymentLogIndex()
    {
        return model.getPaymentLogIndex();
    }


    /**
     * Returns the primary key of this web payment response params.
     *
     * @return the primary key of this web payment response params
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this web payment response params.
     *
     * @param companyId the company ID of this web payment response params
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the parameter index of this web payment response params.
     *
     * @param parameterIndex the parameter index of this web payment response params
     */
    @Override
    public void setParameterIndex(long parameterIndex)
    {
        model.setParameterIndex(parameterIndex);
    }


    /**
     * Sets the parameter name of this web payment response params.
     *
     * @param parameterName the parameter name of this web payment response params
     */
    @Override
    public void setParameterName(String parameterName)
    {
        model.setParameterName(parameterName);
    }


    /**
     * Sets the parameter value of this web payment response params.
     *
     * @param parameterValue the parameter value of this web payment response params
     */
    @Override
    public void setParameterValue(String parameterValue)
    {
        model.setParameterValue(parameterValue);
    }


    /**
     * Sets the payment log index of this web payment response params.
     *
     * @param paymentLogIndex the payment log index of this web payment response params
     */
    @Override
    public void setPaymentLogIndex(long paymentLogIndex)
    {
        model.setPaymentLogIndex(paymentLogIndex);
    }


    /**
     * Sets the primary key of this web payment response params.
     *
     * @param primaryKey the primary key of this web payment response params
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected WebPaymentResponseParamsWrapper wrap(WebPaymentResponseParams webPaymentResponseParams)
    {
        return new WebPaymentResponseParamsWrapper(webPaymentResponseParams);
    }
}