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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.UserBankLogServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class UserBankLogSoap implements Serializable
{

    public static UserBankLogSoap toSoapModel(UserBankLog model)
    {
        UserBankLogSoap soapModel = new UserBankLogSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setUserBanklogIndex(model.getUserBanklogIndex());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setType(model.getType());
        soapModel.setCreator(model.getCreator());
        soapModel.setRemark(model.getRemark());
        soapModel.setBankTypeIndex(model.getBankTypeIndex());
        soapModel.setTransactionValue(model.getTransactionValue());
        soapModel.setOperationsEventIndex(model.getOperationsEventIndex());
        return soapModel;
    }


    public static UserBankLogSoap[] toSoapModels(UserBankLog[] models)
    {
        UserBankLogSoap[] soapModels = new UserBankLogSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static UserBankLogSoap[][] toSoapModels(UserBankLog[][] models)
    {
        UserBankLogSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new UserBankLogSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new UserBankLogSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static UserBankLogSoap[] toSoapModels(List<UserBankLog> models)
    {
        List<UserBankLogSoap> soapModels = new ArrayList<UserBankLogSoap>(models.size());
        for (UserBankLog model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new UserBankLogSoap[soapModels.size()]);
    }


    public UserBankLogSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _userBanklogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setUserBanklogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getUserBanklogIndex()
    {
        return _userBanklogIndex;
    }


    public void setUserBanklogIndex(long userBanklogIndex)
    {
        _userBanklogIndex = userBanklogIndex;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public int getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(int userIndex)
    {
        _userIndex = userIndex;
    }


    public int getType()
    {
        return _type;
    }


    public void setType(int type)
    {
        _type = type;
    }


    public int getCreator()
    {
        return _creator;
    }


    public void setCreator(int creator)
    {
        _creator = creator;
    }


    public String getRemark()
    {
        return _remark;
    }


    public void setRemark(String remark)
    {
        _remark = remark;
    }


    public int getBankTypeIndex()
    {
        return _bankTypeIndex;
    }


    public void setBankTypeIndex(int bankTypeIndex)
    {
        _bankTypeIndex = bankTypeIndex;
    }


    public double getTransactionValue()
    {
        return _transactionValue;
    }


    public void setTransactionValue(double transactionValue)
    {
        _transactionValue = transactionValue;
    }


    public double getOperationsEventIndex()
    {
        return _operationsEventIndex;
    }


    public void setOperationsEventIndex(double operationsEventIndex)
    {
        _operationsEventIndex = operationsEventIndex;
    }

    private long _companyId;
    private long _userBanklogIndex;
    private Date _createDate;
    private int _userIndex;
    private int _type;
    private int _creator;
    private String _remark;
    private int _bankTypeIndex;
    private double _transactionValue;
    private double _operationsEventIndex;
}