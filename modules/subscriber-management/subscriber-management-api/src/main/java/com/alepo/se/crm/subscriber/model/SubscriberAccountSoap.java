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
 * {@link com.alepo.se.crm.subscriber.service.http.SubscriberAccountServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubscriberAccountSoap implements Serializable
{

    public static SubscriberAccountSoap toSoapModel(SubscriberAccount model)
    {
        SubscriberAccountSoap soapModel = new SubscriberAccountSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAccountIndex(model.getAccountIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setStatus(model.getStatus());
        soapModel.setEncryptionMethod(model.getEncryptionMethod());
        soapModel.setDirectDebitDays(model.getDirectDebitDays());
        soapModel.setCNF5(model.getCNF5());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setModifiedDate(model.getModifiedDate());
        soapModel.setDF3(model.getDF3());
        soapModel.setDF4(model.getDF4());
        soapModel.setDF5(model.getDF5());
        soapModel.setEncryptedAccountHoldersName(model.getEncryptedAccountHoldersName());
        soapModel.setEncryptedAccountNumber(model.getEncryptedAccountNumber());
        soapModel.setEncryptedBankName(model.getEncryptedBankName());
        soapModel.setEncryptedBranchCode(model.getEncryptedBranchCode());
        soapModel.setEncryptedBranchAddress(model.getEncryptedBranchAddress());
        soapModel.setEncryptedAccountType(model.getEncryptedAccountType());
        soapModel.setEncryptedCustomField7(model.getEncryptedCustomField7());
        soapModel.setEncryptedCustomField8(model.getEncryptedCustomField8());
        soapModel.setEncryptedCustomField9(model.getEncryptedCustomField9());
        soapModel.setEncryptedCustomField10(model.getEncryptedCustomField10());
        soapModel.setEncryptedCustomField11(model.getEncryptedCustomField11());
        soapModel.setEncryptedCustomField12(model.getEncryptedCustomField12());
        soapModel.setEncryptedCustomField13(model.getEncryptedCustomField13());
        soapModel.setEncryptedCustomField14(model.getEncryptedCustomField14());
        soapModel.setEncryptedCustomField15(model.getEncryptedCustomField15());
        return soapModel;
    }


    public static SubscriberAccountSoap[] toSoapModels(SubscriberAccount[] models)
    {
        SubscriberAccountSoap[] soapModels = new SubscriberAccountSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SubscriberAccountSoap[][] toSoapModels(SubscriberAccount[][] models)
    {
        SubscriberAccountSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SubscriberAccountSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SubscriberAccountSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SubscriberAccountSoap[] toSoapModels(List<SubscriberAccount> models)
    {
        List<SubscriberAccountSoap> soapModels = new ArrayList<SubscriberAccountSoap>(models.size());
        for (SubscriberAccount model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SubscriberAccountSoap[soapModels.size()]);
    }


    public SubscriberAccountSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _accountIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAccountIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAccountIndex()
    {
        return _accountIndex;
    }


    public void setAccountIndex(long accountIndex)
    {
        _accountIndex = accountIndex;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public long getEncryptionMethod()
    {
        return _encryptionMethod;
    }


    public void setEncryptionMethod(long encryptionMethod)
    {
        _encryptionMethod = encryptionMethod;
    }


    public int getDirectDebitDays()
    {
        return _directDebitDays;
    }


    public void setDirectDebitDays(int directDebitDays)
    {
        _directDebitDays = directDebitDays;
    }


    public long getCNF5()
    {
        return _CNF5;
    }


    public void setCNF5(long CNF5)
    {
        _CNF5 = CNF5;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public Date getModifiedDate()
    {
        return _modifiedDate;
    }


    public void setModifiedDate(Date modifiedDate)
    {
        _modifiedDate = modifiedDate;
    }


    public Date getDF3()
    {
        return _DF3;
    }


    public void setDF3(Date DF3)
    {
        _DF3 = DF3;
    }


    public Date getDF4()
    {
        return _DF4;
    }


    public void setDF4(Date DF4)
    {
        _DF4 = DF4;
    }


    public Date getDF5()
    {
        return _DF5;
    }


    public void setDF5(Date DF5)
    {
        _DF5 = DF5;
    }


    public String getEncryptedAccountHoldersName()
    {
        return _encryptedAccountHoldersName;
    }


    public void setEncryptedAccountHoldersName(String encryptedAccountHoldersName)
    {
        _encryptedAccountHoldersName = encryptedAccountHoldersName;
    }


    public String getEncryptedAccountNumber()
    {
        return _encryptedAccountNumber;
    }


    public void setEncryptedAccountNumber(String encryptedAccountNumber)
    {
        _encryptedAccountNumber = encryptedAccountNumber;
    }


    public String getEncryptedBankName()
    {
        return _encryptedBankName;
    }


    public void setEncryptedBankName(String encryptedBankName)
    {
        _encryptedBankName = encryptedBankName;
    }


    public String getEncryptedBranchCode()
    {
        return _encryptedBranchCode;
    }


    public void setEncryptedBranchCode(String encryptedBranchCode)
    {
        _encryptedBranchCode = encryptedBranchCode;
    }


    public String getEncryptedBranchAddress()
    {
        return _encryptedBranchAddress;
    }


    public void setEncryptedBranchAddress(String encryptedBranchAddress)
    {
        _encryptedBranchAddress = encryptedBranchAddress;
    }


    public String getEncryptedAccountType()
    {
        return _encryptedAccountType;
    }


    public void setEncryptedAccountType(String encryptedAccountType)
    {
        _encryptedAccountType = encryptedAccountType;
    }


    public String getEncryptedCustomField7()
    {
        return _encryptedCustomField7;
    }


    public void setEncryptedCustomField7(String encryptedCustomField7)
    {
        _encryptedCustomField7 = encryptedCustomField7;
    }


    public String getEncryptedCustomField8()
    {
        return _encryptedCustomField8;
    }


    public void setEncryptedCustomField8(String encryptedCustomField8)
    {
        _encryptedCustomField8 = encryptedCustomField8;
    }


    public String getEncryptedCustomField9()
    {
        return _encryptedCustomField9;
    }


    public void setEncryptedCustomField9(String encryptedCustomField9)
    {
        _encryptedCustomField9 = encryptedCustomField9;
    }


    public String getEncryptedCustomField10()
    {
        return _encryptedCustomField10;
    }


    public void setEncryptedCustomField10(String encryptedCustomField10)
    {
        _encryptedCustomField10 = encryptedCustomField10;
    }


    public String getEncryptedCustomField11()
    {
        return _encryptedCustomField11;
    }


    public void setEncryptedCustomField11(String encryptedCustomField11)
    {
        _encryptedCustomField11 = encryptedCustomField11;
    }


    public String getEncryptedCustomField12()
    {
        return _encryptedCustomField12;
    }


    public void setEncryptedCustomField12(String encryptedCustomField12)
    {
        _encryptedCustomField12 = encryptedCustomField12;
    }


    public String getEncryptedCustomField13()
    {
        return _encryptedCustomField13;
    }


    public void setEncryptedCustomField13(String encryptedCustomField13)
    {
        _encryptedCustomField13 = encryptedCustomField13;
    }


    public String getEncryptedCustomField14()
    {
        return _encryptedCustomField14;
    }


    public void setEncryptedCustomField14(String encryptedCustomField14)
    {
        _encryptedCustomField14 = encryptedCustomField14;
    }


    public String getEncryptedCustomField15()
    {
        return _encryptedCustomField15;
    }


    public void setEncryptedCustomField15(String encryptedCustomField15)
    {
        _encryptedCustomField15 = encryptedCustomField15;
    }

    private long _companyId;
    private long _accountIndex;
    private long _subscriberIndex;
    private int _status;
    private long _encryptionMethod;
    private int _directDebitDays;
    private long _CNF5;
    private Date _createDate;
    private Date _modifiedDate;
    private Date _DF3;
    private Date _DF4;
    private Date _DF5;
    private String _encryptedAccountHoldersName;
    private String _encryptedAccountNumber;
    private String _encryptedBankName;
    private String _encryptedBranchCode;
    private String _encryptedBranchAddress;
    private String _encryptedAccountType;
    private String _encryptedCustomField7;
    private String _encryptedCustomField8;
    private String _encryptedCustomField9;
    private String _encryptedCustomField10;
    private String _encryptedCustomField11;
    private String _encryptedCustomField12;
    private String _encryptedCustomField13;
    private String _encryptedCustomField14;
    private String _encryptedCustomField15;
}