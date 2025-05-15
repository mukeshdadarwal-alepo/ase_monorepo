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
 * This class is a wrapper for {@link PaymentGatewayParameters}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentGatewayParameters
 * @generated
 */
public class PaymentGatewayParametersWrapper extends BaseModelWrapper<PaymentGatewayParameters>
        implements
            ModelWrapper<PaymentGatewayParameters>,
            PaymentGatewayParameters
{

    public PaymentGatewayParametersWrapper(PaymentGatewayParameters paymentGatewayParameters)
    {
        super(paymentGatewayParameters);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("parameterIndex", getParameterIndex());
        attributes.put("gatewayIndex", getGatewayIndex());
        attributes.put("parameterName", getParameterName());
        attributes.put("parameterValue", getParameterValue());
        attributes.put("requestParam", isRequestParam());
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
        Long parameterIndex = (Long) attributes.get("parameterIndex");
        if (parameterIndex != null)
        {
            setParameterIndex(parameterIndex);
        }
        Long gatewayIndex = (Long) attributes.get("gatewayIndex");
        if (gatewayIndex != null)
        {
            setGatewayIndex(gatewayIndex);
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
        Boolean requestParam = (Boolean) attributes.get("requestParam");
        if (requestParam != null)
        {
            setRequestParam(requestParam);
        }
    }


    /**
     * Returns the company ID of this payment gateway parameters.
     *
     * @return the company ID of this payment gateway parameters
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the gateway index of this payment gateway parameters.
     *
     * @return the gateway index of this payment gateway parameters
     */
    @Override
    public long getGatewayIndex()
    {
        return model.getGatewayIndex();
    }


    /**
     * Returns the parameter index of this payment gateway parameters.
     *
     * @return the parameter index of this payment gateway parameters
     */
    @Override
    public long getParameterIndex()
    {
        return model.getParameterIndex();
    }


    /**
     * Returns the parameter name of this payment gateway parameters.
     *
     * @return the parameter name of this payment gateway parameters
     */
    @Override
    public String getParameterName()
    {
        return model.getParameterName();
    }


    /**
     * Returns the parameter value of this payment gateway parameters.
     *
     * @return the parameter value of this payment gateway parameters
     */
    @Override
    public String getParameterValue()
    {
        return model.getParameterValue();
    }


    /**
     * Returns the primary key of this payment gateway parameters.
     *
     * @return the primary key of this payment gateway parameters
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the request param of this payment gateway parameters.
     *
     * @return the request param of this payment gateway parameters
     */
    @Override
    public boolean getRequestParam()
    {
        return model.getRequestParam();
    }


    /**
     * Returns <code>true</code> if this payment gateway parameters is request param.
     *
     * @return <code>true</code> if this payment gateway parameters is request param;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isRequestParam()
    {
        return model.isRequestParam();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this payment gateway parameters.
     *
     * @param companyId the company ID of this payment gateway parameters
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the gateway index of this payment gateway parameters.
     *
     * @param gatewayIndex the gateway index of this payment gateway parameters
     */
    @Override
    public void setGatewayIndex(long gatewayIndex)
    {
        model.setGatewayIndex(gatewayIndex);
    }


    /**
     * Sets the parameter index of this payment gateway parameters.
     *
     * @param parameterIndex the parameter index of this payment gateway parameters
     */
    @Override
    public void setParameterIndex(long parameterIndex)
    {
        model.setParameterIndex(parameterIndex);
    }


    /**
     * Sets the parameter name of this payment gateway parameters.
     *
     * @param parameterName the parameter name of this payment gateway parameters
     */
    @Override
    public void setParameterName(String parameterName)
    {
        model.setParameterName(parameterName);
    }


    /**
     * Sets the parameter value of this payment gateway parameters.
     *
     * @param parameterValue the parameter value of this payment gateway parameters
     */
    @Override
    public void setParameterValue(String parameterValue)
    {
        model.setParameterValue(parameterValue);
    }


    /**
     * Sets the primary key of this payment gateway parameters.
     *
     * @param primaryKey the primary key of this payment gateway parameters
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets whether this payment gateway parameters is request param.
     *
     * @param requestParam the request param of this payment gateway parameters
     */
    @Override
    public void setRequestParam(boolean requestParam)
    {
        model.setRequestParam(requestParam);
    }


    @Override
    protected PaymentGatewayParametersWrapper wrap(PaymentGatewayParameters paymentGatewayParameters)
    {
        return new PaymentGatewayParametersWrapper(paymentGatewayParameters);
    }
}