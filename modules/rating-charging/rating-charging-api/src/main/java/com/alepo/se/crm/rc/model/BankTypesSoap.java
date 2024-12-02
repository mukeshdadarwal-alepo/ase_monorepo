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
package com.alepo.se.crm.rc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.BankTypesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BankTypesSoap implements Serializable
{

    public static BankTypesSoap toSoapModel(BankTypes model)
    {
        BankTypesSoap soapModel = new BankTypesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setBankTypeIndex(model.getBankTypeIndex());
        soapModel.setBankName(model.getBankName());
        soapModel.setBankDescription(model.getBankDescription());
        soapModel.setBankCategory(model.getBankCategory());
        soapModel.setServiceUnitType(model.getServiceUnitType());
        soapModel.setIsActive(model.getIsActive());
        soapModel.setIsSharedBank(model.isIsSharedBank());
        soapModel.setCreditLimitTokenLabel(model.getCreditLimitTokenLabel());
        soapModel.setUsageMonitorKey(model.getUsageMonitorKey());
        soapModel.setGlCodeForOverageUsage(model.getGlCodeForOverageUsage());
        soapModel.setIsExternalBank(model.getIsExternalBank());
        return soapModel;
    }


    public static BankTypesSoap[] toSoapModels(BankTypes[] models)
    {
        BankTypesSoap[] soapModels = new BankTypesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BankTypesSoap[][] toSoapModels(BankTypes[][] models)
    {
        BankTypesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BankTypesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BankTypesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BankTypesSoap[] toSoapModels(List<BankTypes> models)
    {
        List<BankTypesSoap> soapModels = new ArrayList<BankTypesSoap>(models.size());
        for (BankTypes model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BankTypesSoap[soapModels.size()]);
    }


    public BankTypesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _bankTypeIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setBankTypeIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getBankTypeIndex()
    {
        return _bankTypeIndex;
    }


    public void setBankTypeIndex(long bankTypeIndex)
    {
        _bankTypeIndex = bankTypeIndex;
    }


    public String getBankName()
    {
        return _bankName;
    }


    public void setBankName(String bankName)
    {
        _bankName = bankName;
    }


    public String getBankDescription()
    {
        return _bankDescription;
    }


    public void setBankDescription(String bankDescription)
    {
        _bankDescription = bankDescription;
    }


    public int getBankCategory()
    {
        return _bankCategory;
    }


    public void setBankCategory(int bankCategory)
    {
        _bankCategory = bankCategory;
    }


    public String getServiceUnitType()
    {
        return _serviceUnitType;
    }


    public void setServiceUnitType(String serviceUnitType)
    {
        _serviceUnitType = serviceUnitType;
    }


    public int getIsActive()
    {
        return _isActive;
    }


    public void setIsActive(int isActive)
    {
        _isActive = isActive;
    }


    public boolean getIsSharedBank()
    {
        return _isSharedBank;
    }


    public boolean isIsSharedBank()
    {
        return _isSharedBank;
    }


    public void setIsSharedBank(boolean isSharedBank)
    {
        _isSharedBank = isSharedBank;
    }


    public String getCreditLimitTokenLabel()
    {
        return _creditLimitTokenLabel;
    }


    public void setCreditLimitTokenLabel(String creditLimitTokenLabel)
    {
        _creditLimitTokenLabel = creditLimitTokenLabel;
    }


    public String getUsageMonitorKey()
    {
        return _usageMonitorKey;
    }


    public void setUsageMonitorKey(String usageMonitorKey)
    {
        _usageMonitorKey = usageMonitorKey;
    }


    public int getGlCodeForOverageUsage()
    {
        return _glCodeForOverageUsage;
    }


    public void setGlCodeForOverageUsage(int glCodeForOverageUsage)
    {
        _glCodeForOverageUsage = glCodeForOverageUsage;
    }


    public int getIsExternalBank()
    {
        return _isExternalBank;
    }


    public void setIsExternalBank(int isExternalBank)
    {
        _isExternalBank = isExternalBank;
    }

    private long _companyId;
    private long _bankTypeIndex;
    private String _bankName;
    private String _bankDescription;
    private int _bankCategory;
    private String _serviceUnitType;
    private int _isActive;
    private boolean _isSharedBank;
    private String _creditLimitTokenLabel;
    private String _usageMonitorKey;
    private int _glCodeForOverageUsage;
    private int _isExternalBank;
}