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
package com.alepo.se.crm.billing.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.billing.service.http.UserAccumulateDaysServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class UserAccumulateDaysSoap implements Serializable
{

    public static UserAccumulateDaysSoap toSoapModel(UserAccumulateDays model)
    {
        UserAccumulateDaysSoap soapModel = new UserAccumulateDaysSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAccumulateDaysIndex(model.getAccumulateDaysIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setAdjustedOnDate(model.getAdjustedOnDate());
        soapModel.setDays(model.getDays());
        soapModel.setMonths(model.getMonths());
        soapModel.setMinutes(model.getMinutes());
        soapModel.setTransactionType(model.getTransactionType());
        soapModel.setComments(model.getComments());
        soapModel.setAdminUser(model.getAdminUser());
        soapModel.setOperationEventIndex(model.getOperationEventIndex());
        soapModel.setBankName(model.getBankName());
        soapModel.setBankCategory(model.getBankCategory());
        soapModel.setServiceIndices(model.getServiceIndices());
        soapModel.setServiceIdentifier(model.getServiceIdentifier());
        return soapModel;
    }


    public static UserAccumulateDaysSoap[] toSoapModels(UserAccumulateDays[] models)
    {
        UserAccumulateDaysSoap[] soapModels = new UserAccumulateDaysSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static UserAccumulateDaysSoap[][] toSoapModels(UserAccumulateDays[][] models)
    {
        UserAccumulateDaysSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new UserAccumulateDaysSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new UserAccumulateDaysSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static UserAccumulateDaysSoap[] toSoapModels(List<UserAccumulateDays> models)
    {
        List<UserAccumulateDaysSoap> soapModels = new ArrayList<UserAccumulateDaysSoap>(models.size());
        for (UserAccumulateDays model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new UserAccumulateDaysSoap[soapModels.size()]);
    }


    public UserAccumulateDaysSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _accumulateDaysIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAccumulateDaysIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAccumulateDaysIndex()
    {
        return _accumulateDaysIndex;
    }


    public void setAccumulateDaysIndex(long accumulateDaysIndex)
    {
        _accumulateDaysIndex = accumulateDaysIndex;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public Date getAdjustedOnDate()
    {
        return _adjustedOnDate;
    }


    public void setAdjustedOnDate(Date adjustedOnDate)
    {
        _adjustedOnDate = adjustedOnDate;
    }


    public int getDays()
    {
        return _days;
    }


    public void setDays(int days)
    {
        _days = days;
    }


    public int getMonths()
    {
        return _months;
    }


    public void setMonths(int months)
    {
        _months = months;
    }


    public int getMinutes()
    {
        return _minutes;
    }


    public void setMinutes(int minutes)
    {
        _minutes = minutes;
    }


    public int getTransactionType()
    {
        return _transactionType;
    }


    public void setTransactionType(int transactionType)
    {
        _transactionType = transactionType;
    }


    public String getComments()
    {
        return _comments;
    }


    public void setComments(String comments)
    {
        _comments = comments;
    }


    public String getAdminUser()
    {
        return _adminUser;
    }


    public void setAdminUser(String adminUser)
    {
        _adminUser = adminUser;
    }


    public long getOperationEventIndex()
    {
        return _operationEventIndex;
    }


    public void setOperationEventIndex(long operationEventIndex)
    {
        _operationEventIndex = operationEventIndex;
    }


    public String getBankName()
    {
        return _bankName;
    }


    public void setBankName(String bankName)
    {
        _bankName = bankName;
    }


    public int getBankCategory()
    {
        return _bankCategory;
    }


    public void setBankCategory(int bankCategory)
    {
        _bankCategory = bankCategory;
    }


    public String getServiceIndices()
    {
        return _serviceIndices;
    }


    public void setServiceIndices(String serviceIndices)
    {
        _serviceIndices = serviceIndices;
    }


    public String getServiceIdentifier()
    {
        return _serviceIdentifier;
    }


    public void setServiceIdentifier(String serviceIdentifier)
    {
        _serviceIdentifier = serviceIdentifier;
    }

    private long _companyId;
    private long _accumulateDaysIndex;
    private long _userIndex;
    private Date _adjustedOnDate;
    private int _days;
    private int _months;
    private int _minutes;
    private int _transactionType;
    private String _comments;
    private String _adminUser;
    private long _operationEventIndex;
    private String _bankName;
    private int _bankCategory;
    private String _serviceIndices;
    private String _serviceIdentifier;
}