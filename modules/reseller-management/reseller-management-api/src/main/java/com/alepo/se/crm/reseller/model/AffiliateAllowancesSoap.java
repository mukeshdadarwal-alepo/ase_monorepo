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
package com.alepo.se.crm.reseller.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.reseller.service.http.AffiliateAllowancesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AffiliateAllowancesSoap implements Serializable
{

    public static AffiliateAllowancesSoap toSoapModel(AffiliateAllowances model)
    {
        AffiliateAllowancesSoap soapModel = new AffiliateAllowancesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setBankInstanceIndex(model.getBankInstanceIndex());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setBankTypeIndex(model.getBankTypeIndex());
        soapModel.setBalance(model.getBalance());
        soapModel.setStartDate(model.getStartDate());
        soapModel.setValidityDate(model.getValidityDate());
        soapModel.setCreditLimit(model.getCreditLimit());
        soapModel.setIsUnlimitedBank(model.isIsUnlimitedBank());
        soapModel.setCustomInfo1(model.getCustomInfo1());
        soapModel.setCustomInfo2(model.getCustomInfo2());
        soapModel.setCustomInfo3(model.getCustomInfo3());
        soapModel.setCustomInfo4(model.getCustomInfo4());
        soapModel.setCustomNumField1(model.getCustomNumField1());
        soapModel.setCustomNumField2(model.getCustomNumField2());
        return soapModel;
    }


    public static AffiliateAllowancesSoap[] toSoapModels(AffiliateAllowances[] models)
    {
        AffiliateAllowancesSoap[] soapModels = new AffiliateAllowancesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AffiliateAllowancesSoap[][] toSoapModels(AffiliateAllowances[][] models)
    {
        AffiliateAllowancesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AffiliateAllowancesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AffiliateAllowancesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AffiliateAllowancesSoap[] toSoapModels(List<AffiliateAllowances> models)
    {
        List<AffiliateAllowancesSoap> soapModels = new ArrayList<AffiliateAllowancesSoap>(models.size());
        for (AffiliateAllowances model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AffiliateAllowancesSoap[soapModels.size()]);
    }


    public AffiliateAllowancesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _bankInstanceIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setBankInstanceIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getBankInstanceIndex()
    {
        return _bankInstanceIndex;
    }


    public void setBankInstanceIndex(long bankInstanceIndex)
    {
        _bankInstanceIndex = bankInstanceIndex;
    }


    public Long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(Long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public Long getBankTypeIndex()
    {
        return _bankTypeIndex;
    }


    public void setBankTypeIndex(Long bankTypeIndex)
    {
        _bankTypeIndex = bankTypeIndex;
    }


    public double getBalance()
    {
        return _balance;
    }


    public void setBalance(double balance)
    {
        _balance = balance;
    }


    public Date getStartDate()
    {
        return _startDate;
    }


    public void setStartDate(Date startDate)
    {
        _startDate = startDate;
    }


    public Date getValidityDate()
    {
        return _validityDate;
    }


    public void setValidityDate(Date validityDate)
    {
        _validityDate = validityDate;
    }


    public double getCreditLimit()
    {
        return _creditLimit;
    }


    public void setCreditLimit(double creditLimit)
    {
        _creditLimit = creditLimit;
    }


    public boolean getIsUnlimitedBank()
    {
        return _isUnlimitedBank;
    }


    public boolean isIsUnlimitedBank()
    {
        return _isUnlimitedBank;
    }


    public void setIsUnlimitedBank(boolean isUnlimitedBank)
    {
        _isUnlimitedBank = isUnlimitedBank;
    }


    public String getCustomInfo1()
    {
        return _customInfo1;
    }


    public void setCustomInfo1(String customInfo1)
    {
        _customInfo1 = customInfo1;
    }


    public String getCustomInfo2()
    {
        return _customInfo2;
    }


    public void setCustomInfo2(String customInfo2)
    {
        _customInfo2 = customInfo2;
    }


    public String getCustomInfo3()
    {
        return _customInfo3;
    }


    public void setCustomInfo3(String customInfo3)
    {
        _customInfo3 = customInfo3;
    }


    public String getCustomInfo4()
    {
        return _customInfo4;
    }


    public void setCustomInfo4(String customInfo4)
    {
        _customInfo4 = customInfo4;
    }


    public Long getCustomNumField1()
    {
        return _customNumField1;
    }


    public void setCustomNumField1(Long customNumField1)
    {
        _customNumField1 = customNumField1;
    }


    public Long getCustomNumField2()
    {
        return _customNumField2;
    }


    public void setCustomNumField2(Long customNumField2)
    {
        _customNumField2 = customNumField2;
    }

    private long _companyId;
    private long _bankInstanceIndex;
    private Long _affiliateIndex;
    private Long _bankTypeIndex;
    private double _balance;
    private Date _startDate;
    private Date _validityDate;
    private double _creditLimit;
    private boolean _isUnlimitedBank;
    private String _customInfo1;
    private String _customInfo2;
    private String _customInfo3;
    private String _customInfo4;
    private Long _customNumField1;
    private Long _customNumField2;
}