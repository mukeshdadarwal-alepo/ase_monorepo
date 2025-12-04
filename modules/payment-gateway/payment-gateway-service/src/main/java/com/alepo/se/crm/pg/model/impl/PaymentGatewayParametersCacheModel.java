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
package com.alepo.se.crm.pg.model.impl;

import com.alepo.se.crm.pg.model.PaymentGatewayParameters;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PaymentGatewayParameters in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PaymentGatewayParametersCacheModel implements CacheModel<PaymentGatewayParameters>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PaymentGatewayParametersCacheModel))
        {
            return false;
        }
        PaymentGatewayParametersCacheModel paymentGatewayParametersCacheModel = (PaymentGatewayParametersCacheModel) object;
        if (parameterIndex == paymentGatewayParametersCacheModel.parameterIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, parameterIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", parameterIndex=");
        sb.append(parameterIndex);
        sb.append(", gatewayIndex=");
        sb.append(gatewayIndex);
        sb.append(", parameterName=");
        sb.append(parameterName);
        sb.append(", parameterValue=");
        sb.append(parameterValue);
        sb.append(", requestParam=");
        sb.append(requestParam);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PaymentGatewayParameters toEntityModel()
    {
        PaymentGatewayParametersImpl paymentGatewayParametersImpl = new PaymentGatewayParametersImpl();
        paymentGatewayParametersImpl.setCompanyId(companyId);
        paymentGatewayParametersImpl.setParameterIndex(parameterIndex);
        paymentGatewayParametersImpl.setGatewayIndex(gatewayIndex);
        if (parameterName == null)
        {
            paymentGatewayParametersImpl.setParameterName("");
        }
        else
        {
            paymentGatewayParametersImpl.setParameterName(parameterName);
        }
        if (parameterValue == null)
        {
            paymentGatewayParametersImpl.setParameterValue("");
        }
        else
        {
            paymentGatewayParametersImpl.setParameterValue(parameterValue);
        }
        paymentGatewayParametersImpl.setRequestParam(requestParam);
        paymentGatewayParametersImpl.resetOriginalValues();
        return paymentGatewayParametersImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        parameterIndex = objectInput.readLong();
        gatewayIndex = objectInput.readLong();
        parameterName = objectInput.readUTF();
        parameterValue = objectInput.readUTF();
        requestParam = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(parameterIndex);
        objectOutput.writeLong(gatewayIndex);
        if (parameterName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(parameterName);
        }
        if (parameterValue == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(parameterValue);
        }
        objectOutput.writeBoolean(requestParam);
    }

    public long companyId;
    public long parameterIndex;
    public long gatewayIndex;
    public String parameterName;
    public String parameterValue;
    public boolean requestParam;
}