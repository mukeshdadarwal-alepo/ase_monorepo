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
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CustomerPasswordPolicySoap implements Serializable
{

    public static CustomerPasswordPolicySoap toSoapModel(CustomerPasswordPolicy model)
    {
        CustomerPasswordPolicySoap soapModel = new CustomerPasswordPolicySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPolicyIndex(model.getPolicyIndex());
        soapModel.setPattern(model.getPattern());
        soapModel.setUniquePasswordCount(model.getUniquePasswordCount());
        soapModel.setValidity(model.getValidity());
        soapModel.setValidityUnit(model.getValidityUnit());
        soapModel.setLockout(model.isLockout());
        soapModel.setRetryAttempts(model.getRetryAttempts());
        soapModel.setLockoutDuration(model.getLockoutDuration());
        soapModel.setLockoutDurationUnit(model.getLockoutDurationUnit());
        soapModel.setNotificationEnabled(model.isNotificationEnabled());
        soapModel.setNotificationPeriod(model.getNotificationPeriod());
        soapModel.setNotificationPeriodUnit(model.getNotificationPeriodUnit());
        return soapModel;
    }


    public static CustomerPasswordPolicySoap[] toSoapModels(CustomerPasswordPolicy[] models)
    {
        CustomerPasswordPolicySoap[] soapModels = new CustomerPasswordPolicySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CustomerPasswordPolicySoap[][] toSoapModels(CustomerPasswordPolicy[][] models)
    {
        CustomerPasswordPolicySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CustomerPasswordPolicySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CustomerPasswordPolicySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CustomerPasswordPolicySoap[] toSoapModels(List<CustomerPasswordPolicy> models)
    {
        List<CustomerPasswordPolicySoap> soapModels = new ArrayList<CustomerPasswordPolicySoap>(models.size());
        for (CustomerPasswordPolicy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CustomerPasswordPolicySoap[soapModels.size()]);
    }


    public CustomerPasswordPolicySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _policyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPolicyIndex()
    {
        return _policyIndex;
    }


    public void setPolicyIndex(long policyIndex)
    {
        _policyIndex = policyIndex;
    }


    public String getPattern()
    {
        return _pattern;
    }


    public void setPattern(String pattern)
    {
        _pattern = pattern;
    }


    public int getUniquePasswordCount()
    {
        return _uniquePasswordCount;
    }


    public void setUniquePasswordCount(int uniquePasswordCount)
    {
        _uniquePasswordCount = uniquePasswordCount;
    }


    public int getValidity()
    {
        return _validity;
    }


    public void setValidity(int validity)
    {
        _validity = validity;
    }


    public int getValidityUnit()
    {
        return _validityUnit;
    }


    public void setValidityUnit(int validityUnit)
    {
        _validityUnit = validityUnit;
    }


    public boolean getLockout()
    {
        return _lockout;
    }


    public boolean isLockout()
    {
        return _lockout;
    }


    public void setLockout(boolean lockout)
    {
        _lockout = lockout;
    }


    public int getRetryAttempts()
    {
        return _retryAttempts;
    }


    public void setRetryAttempts(int retryAttempts)
    {
        _retryAttempts = retryAttempts;
    }


    public int getLockoutDuration()
    {
        return _lockoutDuration;
    }


    public void setLockoutDuration(int lockoutDuration)
    {
        _lockoutDuration = lockoutDuration;
    }


    public int getLockoutDurationUnit()
    {
        return _lockoutDurationUnit;
    }


    public void setLockoutDurationUnit(int lockoutDurationUnit)
    {
        _lockoutDurationUnit = lockoutDurationUnit;
    }


    public boolean getNotificationEnabled()
    {
        return _notificationEnabled;
    }


    public boolean isNotificationEnabled()
    {
        return _notificationEnabled;
    }


    public void setNotificationEnabled(boolean notificationEnabled)
    {
        _notificationEnabled = notificationEnabled;
    }


    public int getNotificationPeriod()
    {
        return _notificationPeriod;
    }


    public void setNotificationPeriod(int notificationPeriod)
    {
        _notificationPeriod = notificationPeriod;
    }


    public int getNotificationPeriodUnit()
    {
        return _notificationPeriodUnit;
    }


    public void setNotificationPeriodUnit(int notificationPeriodUnit)
    {
        _notificationPeriodUnit = notificationPeriodUnit;
    }

    private long _companyId;
    private long _policyIndex;
    private String _pattern;
    private int _uniquePasswordCount;
    private int _validity;
    private int _validityUnit;
    private boolean _lockout;
    private int _retryAttempts;
    private int _lockoutDuration;
    private int _lockoutDurationUnit;
    private boolean _notificationEnabled;
    private int _notificationPeriod;
    private int _notificationPeriodUnit;
}