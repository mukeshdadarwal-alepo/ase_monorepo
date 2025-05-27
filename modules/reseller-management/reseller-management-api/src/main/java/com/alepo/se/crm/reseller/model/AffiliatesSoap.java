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
 * {@link com.alepo.se.crm.reseller.service.http.AffiliatesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AffiliatesSoap implements Serializable
{

    public static AffiliatesSoap toSoapModel(Affiliates model)
    {
        AffiliatesSoap soapModel = new AffiliatesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setAffiliateName(model.getAffiliateName());
        soapModel.setAddress(model.getAddress());
        soapModel.setCity(model.getCity());
        soapModel.setPhone(model.getPhone());
        soapModel.setAffiliateCommission(model.getAffiliateCommission());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setPartnerType(model.getPartnerType());
        soapModel.setPartnerSubType(model.getPartnerSubType());
        soapModel.setZip(model.getZip());
        soapModel.setState(model.getState());
        soapModel.setCountry(model.getCountry());
        soapModel.setEmail(model.getEmail());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setCustomNumField1(model.getCustomNumField1());
        soapModel.setCustomNumField2(model.getCustomNumField2());
        soapModel.setCustomNumField3(model.getCustomNumField3());
        soapModel.setCustomNumField4(model.getCustomNumField4());
        soapModel.setCustomNumField5(model.getCustomNumField5());
        soapModel.setCustomDate1(model.getCustomDate1());
        soapModel.setCustomDate2(model.getCustomDate2());
        soapModel.setCustomDate3(model.getCustomDate3());
        soapModel.setCustomDate4(model.getCustomDate4());
        soapModel.setCustomDate5(model.getCustomDate5());
        soapModel.setPolicyIndex(model.getPolicyIndex());
        soapModel.setAccountStatus(model.getAccountStatus());
        soapModel.setServiceIdentifier(model.getServiceIdentifier());
        soapModel.setAirtimeReversalPolicyIndex(model.getAirtimeReversalPolicyIndex());
        soapModel.setUserPaymentBalance(model.getUserPaymentBalance());
        soapModel.setCreditLimit(model.getCreditLimit());
        soapModel.setCreationDate(model.getCreationDate());
        soapModel.setLastUpdateDate(model.getLastUpdateDate());
        soapModel.setAssignTicketOnEscalationTo(model.getAssignTicketOnEscalationTo());
        return soapModel;
    }


    public static AffiliatesSoap[] toSoapModels(Affiliates[] models)
    {
        AffiliatesSoap[] soapModels = new AffiliatesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AffiliatesSoap[][] toSoapModels(Affiliates[][] models)
    {
        AffiliatesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AffiliatesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AffiliatesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AffiliatesSoap[] toSoapModels(List<Affiliates> models)
    {
        List<AffiliatesSoap> soapModels = new ArrayList<AffiliatesSoap>(models.size());
        for (Affiliates model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AffiliatesSoap[soapModels.size()]);
    }


    public AffiliatesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _affiliateIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAffiliateIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public String getAffiliateName()
    {
        return _affiliateName;
    }


    public void setAffiliateName(String affiliateName)
    {
        _affiliateName = affiliateName;
    }


    public String getAddress()
    {
        return _address;
    }


    public void setAddress(String address)
    {
        _address = address;
    }


    public String getCity()
    {
        return _city;
    }


    public void setCity(String city)
    {
        _city = city;
    }


    public String getPhone()
    {
        return _phone;
    }


    public void setPhone(String phone)
    {
        _phone = phone;
    }


    public float getAffiliateCommission()
    {
        return _affiliateCommission;
    }


    public void setAffiliateCommission(float affiliateCommission)
    {
        _affiliateCommission = affiliateCommission;
    }


    public Long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(Long userIndex)
    {
        _userIndex = userIndex;
    }


    public int getPartnerType()
    {
        return _partnerType;
    }


    public void setPartnerType(int partnerType)
    {
        _partnerType = partnerType;
    }


    public String getPartnerSubType()
    {
        return _partnerSubType;
    }


    public void setPartnerSubType(String partnerSubType)
    {
        _partnerSubType = partnerSubType;
    }


    public String getZip()
    {
        return _zip;
    }


    public void setZip(String zip)
    {
        _zip = zip;
    }


    public String getState()
    {
        return _state;
    }


    public void setState(String state)
    {
        _state = state;
    }


    public long getCountry()
    {
        return _country;
    }


    public void setCountry(long country)
    {
        _country = country;
    }


    public String getEmail()
    {
        return _email;
    }


    public void setEmail(String email)
    {
        _email = email;
    }


    public String getCustomField1()
    {
        return _customField1;
    }


    public void setCustomField1(String customField1)
    {
        _customField1 = customField1;
    }


    public String getCustomField2()
    {
        return _customField2;
    }


    public void setCustomField2(String customField2)
    {
        _customField2 = customField2;
    }


    public String getCustomField3()
    {
        return _customField3;
    }


    public void setCustomField3(String customField3)
    {
        _customField3 = customField3;
    }


    public String getCustomField4()
    {
        return _customField4;
    }


    public void setCustomField4(String customField4)
    {
        _customField4 = customField4;
    }


    public String getCustomField5()
    {
        return _customField5;
    }


    public void setCustomField5(String customField5)
    {
        _customField5 = customField5;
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


    public Long getCustomNumField3()
    {
        return _customNumField3;
    }


    public void setCustomNumField3(Long customNumField3)
    {
        _customNumField3 = customNumField3;
    }


    public Long getCustomNumField4()
    {
        return _customNumField4;
    }


    public void setCustomNumField4(Long customNumField4)
    {
        _customNumField4 = customNumField4;
    }


    public Long getCustomNumField5()
    {
        return _customNumField5;
    }


    public void setCustomNumField5(Long customNumField5)
    {
        _customNumField5 = customNumField5;
    }


    public Date getCustomDate1()
    {
        return _customDate1;
    }


    public void setCustomDate1(Date customDate1)
    {
        _customDate1 = customDate1;
    }


    public Date getCustomDate2()
    {
        return _customDate2;
    }


    public void setCustomDate2(Date customDate2)
    {
        _customDate2 = customDate2;
    }


    public Date getCustomDate3()
    {
        return _customDate3;
    }


    public void setCustomDate3(Date customDate3)
    {
        _customDate3 = customDate3;
    }


    public Date getCustomDate4()
    {
        return _customDate4;
    }


    public void setCustomDate4(Date customDate4)
    {
        _customDate4 = customDate4;
    }


    public Date getCustomDate5()
    {
        return _customDate5;
    }


    public void setCustomDate5(Date customDate5)
    {
        _customDate5 = customDate5;
    }


    public Long getPolicyIndex()
    {
        return _policyIndex;
    }


    public void setPolicyIndex(Long policyIndex)
    {
        _policyIndex = policyIndex;
    }


    public int getAccountStatus()
    {
        return _accountStatus;
    }


    public void setAccountStatus(int accountStatus)
    {
        _accountStatus = accountStatus;
    }


    public String getServiceIdentifier()
    {
        return _serviceIdentifier;
    }


    public void setServiceIdentifier(String serviceIdentifier)
    {
        _serviceIdentifier = serviceIdentifier;
    }


    public Long getAirtimeReversalPolicyIndex()
    {
        return _airtimeReversalPolicyIndex;
    }


    public void setAirtimeReversalPolicyIndex(Long airtimeReversalPolicyIndex)
    {
        _airtimeReversalPolicyIndex = airtimeReversalPolicyIndex;
    }


    public double getUserPaymentBalance()
    {
        return _userPaymentBalance;
    }


    public void setUserPaymentBalance(double userPaymentBalance)
    {
        _userPaymentBalance = userPaymentBalance;
    }


    public double getCreditLimit()
    {
        return _creditLimit;
    }


    public void setCreditLimit(double creditLimit)
    {
        _creditLimit = creditLimit;
    }


    public Date getCreationDate()
    {
        return _creationDate;
    }


    public void setCreationDate(Date creationDate)
    {
        _creationDate = creationDate;
    }


    public Date getLastUpdateDate()
    {
        return _lastUpdateDate;
    }


    public void setLastUpdateDate(Date lastUpdateDate)
    {
        _lastUpdateDate = lastUpdateDate;
    }


    public long getAssignTicketOnEscalationTo()
    {
        return _assignTicketOnEscalationTo;
    }


    public void setAssignTicketOnEscalationTo(long assignTicketOnEscalationTo)
    {
        _assignTicketOnEscalationTo = assignTicketOnEscalationTo;
    }

    private long _companyId;
    private long _affiliateIndex;
    private String _affiliateName;
    private String _address;
    private String _city;
    private String _phone;
    private float _affiliateCommission;
    private Long _userIndex;
    private int _partnerType;
    private String _partnerSubType;
    private String _zip;
    private String _state;
    private long _country;
    private String _email;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private Long _customNumField1;
    private Long _customNumField2;
    private Long _customNumField3;
    private Long _customNumField4;
    private Long _customNumField5;
    private Date _customDate1;
    private Date _customDate2;
    private Date _customDate3;
    private Date _customDate4;
    private Date _customDate5;
    private Long _policyIndex;
    private int _accountStatus;
    private String _serviceIdentifier;
    private Long _airtimeReversalPolicyIndex;
    private double _userPaymentBalance;
    private double _creditLimit;
    private Date _creationDate;
    private Date _lastUpdateDate;
    private long _assignTicketOnEscalationTo;
}