/*
 * Alepo Copyright
 */
package com.alepo.product.ase.paymentgateway.util;

import java.io.Serializable;

import org.apache.commons.lang.builder.ToStringBuilder;


public class GatewayParameterVO implements Serializable
{

    public GatewayParameterVO(String parameterName, String parameterValue, boolean isRequstParameter)
    {
        this.isRequstParameter = isRequstParameter;
        this.parameterName = parameterName;
        this.parameterValue = parameterValue;
    }

    private String parameterName;


    public String getParameterName()
    {
        return parameterName;
    }


    public void setParameterName(String parameterName)
    {
        this.parameterName = parameterName;
    }


    public String getParameterValue()
    {
        return parameterValue;
    }


    public void setParameterValue(String parameterValue)
    {
        this.parameterValue = parameterValue;
    }


    public boolean isRequstParameter()
    {
        return isRequstParameter;
    }


    public void setRequstParameter(boolean isRequstParameter)
    {
        this.isRequstParameter = isRequstParameter;
    }

    private String parameterValue;
    private boolean isRequstParameter;


    @Override
    public String toString()
    {
        return ToStringBuilder.reflectionToString(this);
    }
}
