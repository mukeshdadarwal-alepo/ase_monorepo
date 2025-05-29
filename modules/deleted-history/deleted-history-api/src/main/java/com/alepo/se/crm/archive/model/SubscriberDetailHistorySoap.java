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
package com.alepo.se.crm.archive.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.archive.service.http.SubscriberDetailHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubscriberDetailHistorySoap implements Serializable
{

    public static SubscriberDetailHistorySoap toSoapModel(SubscriberDetailHistory model)
    {
        SubscriberDetailHistorySoap soapModel = new SubscriberDetailHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setHistoryDate(model.getHistoryDate());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setFirstName(model.getFirstName());
        soapModel.setMiddleName(model.getMiddleName());
        soapModel.setLastName(model.getLastName());
        soapModel.setCompany(model.getCompany());
        soapModel.setAddress1(model.getAddress1());
        soapModel.setAddress2(model.getAddress2());
        soapModel.setCity(model.getCity());
        soapModel.setState(model.getState());
        soapModel.setCountry(model.getCountry());
        soapModel.setZip(model.getZip());
        soapModel.setPhoneHome(model.getPhoneHome());
        soapModel.setPhoneWork(model.getPhoneWork());
        soapModel.setPhoneFax(model.getPhoneFax());
        soapModel.setEmail(model.getEmail());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setLastModify(model.getLastModify());
        soapModel.setNewUser(model.getNewUser());
        soapModel.setTaxType(model.getTaxType());
        soapModel.setCreditCardType(model.getCreditCardType());
        soapModel.setCreditCardNumber(model.getCreditCardNumber());
        soapModel.setCcEncryptionMethod(model.getCcEncryptionMethod());
        soapModel.setCreditExpiration(model.getCreditExpiration());
        soapModel.setCreditHolderName(model.getCreditHolderName());
        soapModel.setCreditHolderAddress(model.getCreditHolderAddress());
        soapModel.setCreditHolderCity(model.getCreditHolderCity());
        soapModel.setCreditHolderState(model.getCreditHolderState());
        soapModel.setCreditHolderCountry(model.getCreditHolderCountry());
        soapModel.setCreditHolderCityZip(model.getCreditHolderCityZip());
        soapModel.setCustomInfo1(model.getCustomInfo1());
        soapModel.setCustomInfo2(model.getCustomInfo2());
        soapModel.setCustomInfo3(model.getCustomInfo3());
        soapModel.setCustomInfo4(model.getCustomInfo4());
        soapModel.setCustomInfo5(model.getCustomInfo5());
        soapModel.setCustomInfo6(model.getCustomInfo6());
        soapModel.setCustomInfo7(model.getCustomInfo7());
        soapModel.setCustomInfo8(model.getCustomInfo8());
        soapModel.setCustomInfo9(model.getCustomInfo9());
        soapModel.setCustomInfo10(model.getCustomInfo10());
        soapModel.setCustomInfo11(model.getCustomInfo11());
        soapModel.setCustomInfo12(model.getCustomInfo12());
        soapModel.setCustomInfo13(model.getCustomInfo13());
        soapModel.setCustomInfo14(model.getCustomInfo14());
        soapModel.setCustomInfo15(model.getCustomInfo15());
        soapModel.setCustomInfo16(model.getCustomInfo16());
        soapModel.setCustomInfo17(model.getCustomInfo17());
        soapModel.setCustomInfo18(model.getCustomInfo18());
        soapModel.setCustomInfo19(model.getCustomInfo19());
        soapModel.setCustomInfo20(model.getCustomInfo20());
        soapModel.setCustomInfo21(model.getCustomInfo21());
        soapModel.setCustomInfo22(model.getCustomInfo22());
        soapModel.setCustomInfo23(model.getCustomInfo23());
        soapModel.setCustomInfo24(model.getCustomInfo24());
        soapModel.setCustomInfo25(model.getCustomInfo25());
        soapModel.setCustomInfo26(model.getCustomInfo26());
        soapModel.setCustomInfo27(model.getCustomInfo27());
        soapModel.setCustomInfo28(model.getCustomInfo28());
        soapModel.setCustomInfo29(model.getCustomInfo29());
        soapModel.setCustomInfo30(model.getCustomInfo30());
        soapModel.setComments(model.getComments());
        soapModel.setOnExpireAction(model.getOnExpireAction());
        soapModel.setNewUserBill(model.getNewUserBill());
        soapModel.setMbrUserIndex(model.getMbrUserIndex());
        soapModel.setIsMbr(model.isIsMbr());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setPaymentMethod(model.getPaymentMethod());
        soapModel.setToken(model.getToken());
        soapModel.setBankName(model.getBankName());
        soapModel.setBankAddress(model.getBankAddress());
        soapModel.setBankAccountName(model.getBankAccountName());
        soapModel.setBankAccountNumber(model.getBankAccountNumber());
        soapModel.setTransferCurrencyType(model.getTransferCurrencyType());
        soapModel.setNewPlanIndex(model.getNewPlanIndex());
        soapModel.setLanguage(model.getLanguage());
        soapModel.setPreferredCurrency(model.getPreferredCurrency());
        soapModel.setUserCategory(model.getUserCategory());
        soapModel.setUserSubCategory(model.getUserSubCategory());
        soapModel.setUserIdentificationNo(model.getUserIdentificationNo());
        soapModel.setMobile(model.getMobile());
        soapModel.setSecurityQuestion(model.getSecurityQuestion());
        soapModel.setSecurityAnswer(model.getSecurityAnswer());
        soapModel.setFaxHome(model.getFaxHome());
        soapModel.setSalutation(model.getSalutation());
        soapModel.setDateOfBirth(model.getDateOfBirth());
        soapModel.setGender(model.getGender());
        soapModel.setUserFieldsUpdateFor(model.getUserFieldsUpdateFor());
        soapModel.setLastselfcarelogin(model.getLastselfcarelogin());
        soapModel.setPaymentResponsible(model.getPaymentResponsible());
        soapModel.setLastRenewalDate(model.getLastRenewalDate());
        soapModel.setCustomDate1(model.getCustomDate1());
        soapModel.setCustomDate2(model.getCustomDate2());
        soapModel.setCustomDate3(model.getCustomDate3());
        soapModel.setCustomDate4(model.getCustomDate4());
        soapModel.setCustomDate5(model.getCustomDate5());
        soapModel.setInvoicePreference(model.getInvoicePreference());
        soapModel.setShippingaddress1(model.getShippingaddress1());
        soapModel.setShippingaddress2(model.getShippingaddress2());
        soapModel.setShippingcity(model.getShippingcity());
        soapModel.setShippingstate(model.getShippingstate());
        soapModel.setShippingcountry(model.getShippingcountry());
        soapModel.setShippingzip(model.getShippingzip());
        soapModel.setTags(model.getTags());
        soapModel.setTaxExemptionCode(model.getTaxExemptionCode());
        soapModel.setPaymentGatewayIndex(model.getPaymentGatewayIndex());
        soapModel.setIsAutoDebitEnabled(model.isIsAutoDebitEnabled());
        soapModel.setPaymentGatewayCustomerId(model.getPaymentGatewayCustomerId());
        soapModel.setPaymentGatewayTokenId(model.getPaymentGatewayTokenId());
        soapModel.setPaymentTransactionIdentifier(model.getPaymentTransactionIdentifier());
        return soapModel;
    }


    public static SubscriberDetailHistorySoap[] toSoapModels(SubscriberDetailHistory[] models)
    {
        SubscriberDetailHistorySoap[] soapModels = new SubscriberDetailHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SubscriberDetailHistorySoap[][] toSoapModels(SubscriberDetailHistory[][] models)
    {
        SubscriberDetailHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SubscriberDetailHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SubscriberDetailHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SubscriberDetailHistorySoap[] toSoapModels(List<SubscriberDetailHistory> models)
    {
        List<SubscriberDetailHistorySoap> soapModels = new ArrayList<SubscriberDetailHistorySoap>(models.size());
        for (SubscriberDetailHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SubscriberDetailHistorySoap[soapModels.size()]);
    }


    public SubscriberDetailHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _userIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setUserIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public Date getHistoryDate()
    {
        return _historyDate;
    }


    public void setHistoryDate(Date historyDate)
    {
        _historyDate = historyDate;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public String getFirstName()
    {
        return _firstName;
    }


    public void setFirstName(String firstName)
    {
        _firstName = firstName;
    }


    public String getMiddleName()
    {
        return _middleName;
    }


    public void setMiddleName(String middleName)
    {
        _middleName = middleName;
    }


    public String getLastName()
    {
        return _lastName;
    }


    public void setLastName(String lastName)
    {
        _lastName = lastName;
    }


    public String getCompany()
    {
        return _company;
    }


    public void setCompany(String company)
    {
        _company = company;
    }


    public String getAddress1()
    {
        return _address1;
    }


    public void setAddress1(String address1)
    {
        _address1 = address1;
    }


    public String getAddress2()
    {
        return _address2;
    }


    public void setAddress2(String address2)
    {
        _address2 = address2;
    }


    public String getCity()
    {
        return _city;
    }


    public void setCity(String city)
    {
        _city = city;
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


    public String getZip()
    {
        return _zip;
    }


    public void setZip(String zip)
    {
        _zip = zip;
    }


    public String getPhoneHome()
    {
        return _phoneHome;
    }


    public void setPhoneHome(String phoneHome)
    {
        _phoneHome = phoneHome;
    }


    public String getPhoneWork()
    {
        return _phoneWork;
    }


    public void setPhoneWork(String phoneWork)
    {
        _phoneWork = phoneWork;
    }


    public String getPhoneFax()
    {
        return _phoneFax;
    }


    public void setPhoneFax(String phoneFax)
    {
        _phoneFax = phoneFax;
    }


    public String getEmail()
    {
        return _email;
    }


    public void setEmail(String email)
    {
        _email = email;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public Date getLastModify()
    {
        return _lastModify;
    }


    public void setLastModify(Date lastModify)
    {
        _lastModify = lastModify;
    }


    public int getNewUser()
    {
        return _newUser;
    }


    public void setNewUser(int newUser)
    {
        _newUser = newUser;
    }


    public int getTaxType()
    {
        return _taxType;
    }


    public void setTaxType(int taxType)
    {
        _taxType = taxType;
    }


    public int getCreditCardType()
    {
        return _creditCardType;
    }


    public void setCreditCardType(int creditCardType)
    {
        _creditCardType = creditCardType;
    }


    public String getCreditCardNumber()
    {
        return _creditCardNumber;
    }


    public void setCreditCardNumber(String creditCardNumber)
    {
        _creditCardNumber = creditCardNumber;
    }


    public String getCcEncryptionMethod()
    {
        return _ccEncryptionMethod;
    }


    public void setCcEncryptionMethod(String ccEncryptionMethod)
    {
        _ccEncryptionMethod = ccEncryptionMethod;
    }


    public int getCreditExpiration()
    {
        return _creditExpiration;
    }


    public void setCreditExpiration(int creditExpiration)
    {
        _creditExpiration = creditExpiration;
    }


    public String getCreditHolderName()
    {
        return _creditHolderName;
    }


    public void setCreditHolderName(String creditHolderName)
    {
        _creditHolderName = creditHolderName;
    }


    public String getCreditHolderAddress()
    {
        return _creditHolderAddress;
    }


    public void setCreditHolderAddress(String creditHolderAddress)
    {
        _creditHolderAddress = creditHolderAddress;
    }


    public String getCreditHolderCity()
    {
        return _creditHolderCity;
    }


    public void setCreditHolderCity(String creditHolderCity)
    {
        _creditHolderCity = creditHolderCity;
    }


    public String getCreditHolderState()
    {
        return _creditHolderState;
    }


    public void setCreditHolderState(String creditHolderState)
    {
        _creditHolderState = creditHolderState;
    }


    public String getCreditHolderCountry()
    {
        return _creditHolderCountry;
    }


    public void setCreditHolderCountry(String creditHolderCountry)
    {
        _creditHolderCountry = creditHolderCountry;
    }


    public String getCreditHolderCityZip()
    {
        return _creditHolderCityZip;
    }


    public void setCreditHolderCityZip(String creditHolderCityZip)
    {
        _creditHolderCityZip = creditHolderCityZip;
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


    public String getCustomInfo5()
    {
        return _customInfo5;
    }


    public void setCustomInfo5(String customInfo5)
    {
        _customInfo5 = customInfo5;
    }


    public String getCustomInfo6()
    {
        return _customInfo6;
    }


    public void setCustomInfo6(String customInfo6)
    {
        _customInfo6 = customInfo6;
    }


    public String getCustomInfo7()
    {
        return _customInfo7;
    }


    public void setCustomInfo7(String customInfo7)
    {
        _customInfo7 = customInfo7;
    }


    public String getCustomInfo8()
    {
        return _customInfo8;
    }


    public void setCustomInfo8(String customInfo8)
    {
        _customInfo8 = customInfo8;
    }


    public String getCustomInfo9()
    {
        return _customInfo9;
    }


    public void setCustomInfo9(String customInfo9)
    {
        _customInfo9 = customInfo9;
    }


    public String getCustomInfo10()
    {
        return _customInfo10;
    }


    public void setCustomInfo10(String customInfo10)
    {
        _customInfo10 = customInfo10;
    }


    public String getCustomInfo11()
    {
        return _customInfo11;
    }


    public void setCustomInfo11(String customInfo11)
    {
        _customInfo11 = customInfo11;
    }


    public String getCustomInfo12()
    {
        return _customInfo12;
    }


    public void setCustomInfo12(String customInfo12)
    {
        _customInfo12 = customInfo12;
    }


    public String getCustomInfo13()
    {
        return _customInfo13;
    }


    public void setCustomInfo13(String customInfo13)
    {
        _customInfo13 = customInfo13;
    }


    public String getCustomInfo14()
    {
        return _customInfo14;
    }


    public void setCustomInfo14(String customInfo14)
    {
        _customInfo14 = customInfo14;
    }


    public String getCustomInfo15()
    {
        return _customInfo15;
    }


    public void setCustomInfo15(String customInfo15)
    {
        _customInfo15 = customInfo15;
    }


    public String getCustomInfo16()
    {
        return _customInfo16;
    }


    public void setCustomInfo16(String customInfo16)
    {
        _customInfo16 = customInfo16;
    }


    public String getCustomInfo17()
    {
        return _customInfo17;
    }


    public void setCustomInfo17(String customInfo17)
    {
        _customInfo17 = customInfo17;
    }


    public String getCustomInfo18()
    {
        return _customInfo18;
    }


    public void setCustomInfo18(String customInfo18)
    {
        _customInfo18 = customInfo18;
    }


    public String getCustomInfo19()
    {
        return _customInfo19;
    }


    public void setCustomInfo19(String customInfo19)
    {
        _customInfo19 = customInfo19;
    }


    public String getCustomInfo20()
    {
        return _customInfo20;
    }


    public void setCustomInfo20(String customInfo20)
    {
        _customInfo20 = customInfo20;
    }


    public String getCustomInfo21()
    {
        return _customInfo21;
    }


    public void setCustomInfo21(String customInfo21)
    {
        _customInfo21 = customInfo21;
    }


    public String getCustomInfo22()
    {
        return _customInfo22;
    }


    public void setCustomInfo22(String customInfo22)
    {
        _customInfo22 = customInfo22;
    }


    public String getCustomInfo23()
    {
        return _customInfo23;
    }


    public void setCustomInfo23(String customInfo23)
    {
        _customInfo23 = customInfo23;
    }


    public String getCustomInfo24()
    {
        return _customInfo24;
    }


    public void setCustomInfo24(String customInfo24)
    {
        _customInfo24 = customInfo24;
    }


    public String getCustomInfo25()
    {
        return _customInfo25;
    }


    public void setCustomInfo25(String customInfo25)
    {
        _customInfo25 = customInfo25;
    }


    public String getCustomInfo26()
    {
        return _customInfo26;
    }


    public void setCustomInfo26(String customInfo26)
    {
        _customInfo26 = customInfo26;
    }


    public String getCustomInfo27()
    {
        return _customInfo27;
    }


    public void setCustomInfo27(String customInfo27)
    {
        _customInfo27 = customInfo27;
    }


    public String getCustomInfo28()
    {
        return _customInfo28;
    }


    public void setCustomInfo28(String customInfo28)
    {
        _customInfo28 = customInfo28;
    }


    public String getCustomInfo29()
    {
        return _customInfo29;
    }


    public void setCustomInfo29(String customInfo29)
    {
        _customInfo29 = customInfo29;
    }


    public String getCustomInfo30()
    {
        return _customInfo30;
    }


    public void setCustomInfo30(String customInfo30)
    {
        _customInfo30 = customInfo30;
    }


    public String getComments()
    {
        return _comments;
    }


    public void setComments(String comments)
    {
        _comments = comments;
    }


    public int getOnExpireAction()
    {
        return _onExpireAction;
    }


    public void setOnExpireAction(int onExpireAction)
    {
        _onExpireAction = onExpireAction;
    }


    public int getNewUserBill()
    {
        return _newUserBill;
    }


    public void setNewUserBill(int newUserBill)
    {
        _newUserBill = newUserBill;
    }


    public Integer getMbrUserIndex()
    {
        return _mbrUserIndex;
    }


    public void setMbrUserIndex(Integer mbrUserIndex)
    {
        _mbrUserIndex = mbrUserIndex;
    }


    public boolean getIsMbr()
    {
        return _isMbr;
    }


    public boolean isIsMbr()
    {
        return _isMbr;
    }


    public void setIsMbr(boolean isMbr)
    {
        _isMbr = isMbr;
    }


    public int getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(int affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public int getPaymentMethod()
    {
        return _paymentMethod;
    }


    public void setPaymentMethod(int paymentMethod)
    {
        _paymentMethod = paymentMethod;
    }


    public String getToken()
    {
        return _token;
    }


    public void setToken(String token)
    {
        _token = token;
    }


    public String getBankName()
    {
        return _bankName;
    }


    public void setBankName(String bankName)
    {
        _bankName = bankName;
    }


    public String getBankAddress()
    {
        return _bankAddress;
    }


    public void setBankAddress(String bankAddress)
    {
        _bankAddress = bankAddress;
    }


    public String getBankAccountName()
    {
        return _bankAccountName;
    }


    public void setBankAccountName(String bankAccountName)
    {
        _bankAccountName = bankAccountName;
    }


    public String getBankAccountNumber()
    {
        return _bankAccountNumber;
    }


    public void setBankAccountNumber(String bankAccountNumber)
    {
        _bankAccountNumber = bankAccountNumber;
    }


    public String getTransferCurrencyType()
    {
        return _transferCurrencyType;
    }


    public void setTransferCurrencyType(String transferCurrencyType)
    {
        _transferCurrencyType = transferCurrencyType;
    }


    public int getNewPlanIndex()
    {
        return _newPlanIndex;
    }


    public void setNewPlanIndex(int newPlanIndex)
    {
        _newPlanIndex = newPlanIndex;
    }


    public String getLanguage()
    {
        return _language;
    }


    public void setLanguage(String language)
    {
        _language = language;
    }


    public String getPreferredCurrency()
    {
        return _preferredCurrency;
    }


    public void setPreferredCurrency(String preferredCurrency)
    {
        _preferredCurrency = preferredCurrency;
    }


    public String getUserCategory()
    {
        return _userCategory;
    }


    public void setUserCategory(String userCategory)
    {
        _userCategory = userCategory;
    }


    public String getUserSubCategory()
    {
        return _userSubCategory;
    }


    public void setUserSubCategory(String userSubCategory)
    {
        _userSubCategory = userSubCategory;
    }


    public String getUserIdentificationNo()
    {
        return _userIdentificationNo;
    }


    public void setUserIdentificationNo(String userIdentificationNo)
    {
        _userIdentificationNo = userIdentificationNo;
    }


    public String getMobile()
    {
        return _mobile;
    }


    public void setMobile(String mobile)
    {
        _mobile = mobile;
    }


    public String getSecurityQuestion()
    {
        return _securityQuestion;
    }


    public void setSecurityQuestion(String securityQuestion)
    {
        _securityQuestion = securityQuestion;
    }


    public String getSecurityAnswer()
    {
        return _securityAnswer;
    }


    public void setSecurityAnswer(String securityAnswer)
    {
        _securityAnswer = securityAnswer;
    }


    public String getFaxHome()
    {
        return _faxHome;
    }


    public void setFaxHome(String faxHome)
    {
        _faxHome = faxHome;
    }


    public String getSalutation()
    {
        return _salutation;
    }


    public void setSalutation(String salutation)
    {
        _salutation = salutation;
    }


    public Date getDateOfBirth()
    {
        return _dateOfBirth;
    }


    public void setDateOfBirth(Date dateOfBirth)
    {
        _dateOfBirth = dateOfBirth;
    }


    public int getGender()
    {
        return _gender;
    }


    public void setGender(int gender)
    {
        _gender = gender;
    }


    public String getUserFieldsUpdateFor()
    {
        return _userFieldsUpdateFor;
    }


    public void setUserFieldsUpdateFor(String userFieldsUpdateFor)
    {
        _userFieldsUpdateFor = userFieldsUpdateFor;
    }


    public Date getLastselfcarelogin()
    {
        return _lastselfcarelogin;
    }


    public void setLastselfcarelogin(Date lastselfcarelogin)
    {
        _lastselfcarelogin = lastselfcarelogin;
    }


    public int getPaymentResponsible()
    {
        return _paymentResponsible;
    }


    public void setPaymentResponsible(int paymentResponsible)
    {
        _paymentResponsible = paymentResponsible;
    }


    public Date getLastRenewalDate()
    {
        return _lastRenewalDate;
    }


    public void setLastRenewalDate(Date lastRenewalDate)
    {
        _lastRenewalDate = lastRenewalDate;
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


    public int getInvoicePreference()
    {
        return _invoicePreference;
    }


    public void setInvoicePreference(int invoicePreference)
    {
        _invoicePreference = invoicePreference;
    }


    public String getShippingaddress1()
    {
        return _shippingaddress1;
    }


    public void setShippingaddress1(String shippingaddress1)
    {
        _shippingaddress1 = shippingaddress1;
    }


    public String getShippingaddress2()
    {
        return _shippingaddress2;
    }


    public void setShippingaddress2(String shippingaddress2)
    {
        _shippingaddress2 = shippingaddress2;
    }


    public String getShippingcity()
    {
        return _shippingcity;
    }


    public void setShippingcity(String shippingcity)
    {
        _shippingcity = shippingcity;
    }


    public String getShippingstate()
    {
        return _shippingstate;
    }


    public void setShippingstate(String shippingstate)
    {
        _shippingstate = shippingstate;
    }


    public String getShippingcountry()
    {
        return _shippingcountry;
    }


    public void setShippingcountry(String shippingcountry)
    {
        _shippingcountry = shippingcountry;
    }


    public String getShippingzip()
    {
        return _shippingzip;
    }


    public void setShippingzip(String shippingzip)
    {
        _shippingzip = shippingzip;
    }


    public String getTags()
    {
        return _tags;
    }


    public void setTags(String tags)
    {
        _tags = tags;
    }


    public String getTaxExemptionCode()
    {
        return _taxExemptionCode;
    }


    public void setTaxExemptionCode(String taxExemptionCode)
    {
        _taxExemptionCode = taxExemptionCode;
    }


    public String getPaymentGatewayIndex()
    {
        return _paymentGatewayIndex;
    }


    public void setPaymentGatewayIndex(String paymentGatewayIndex)
    {
        _paymentGatewayIndex = paymentGatewayIndex;
    }


    public boolean getIsAutoDebitEnabled()
    {
        return _isAutoDebitEnabled;
    }


    public boolean isIsAutoDebitEnabled()
    {
        return _isAutoDebitEnabled;
    }


    public void setIsAutoDebitEnabled(boolean isAutoDebitEnabled)
    {
        _isAutoDebitEnabled = isAutoDebitEnabled;
    }


    public String getPaymentGatewayCustomerId()
    {
        return _paymentGatewayCustomerId;
    }


    public void setPaymentGatewayCustomerId(String paymentGatewayCustomerId)
    {
        _paymentGatewayCustomerId = paymentGatewayCustomerId;
    }


    public String getPaymentGatewayTokenId()
    {
        return _paymentGatewayTokenId;
    }


    public void setPaymentGatewayTokenId(String paymentGatewayTokenId)
    {
        _paymentGatewayTokenId = paymentGatewayTokenId;
    }


    public String getPaymentTransactionIdentifier()
    {
        return _paymentTransactionIdentifier;
    }


    public void setPaymentTransactionIdentifier(String paymentTransactionIdentifier)
    {
        _paymentTransactionIdentifier = paymentTransactionIdentifier;
    }

    private long _companyId;
    private Date _historyDate;
    private long _userIndex;
    private String _firstName;
    private String _middleName;
    private String _lastName;
    private String _company;
    private String _address1;
    private String _address2;
    private String _city;
    private String _state;
    private long _country;
    private String _zip;
    private String _phoneHome;
    private String _phoneWork;
    private String _phoneFax;
    private String _email;
    private Date _createDate;
    private Date _lastModify;
    private int _newUser;
    private int _taxType;
    private int _creditCardType;
    private String _creditCardNumber;
    private String _ccEncryptionMethod;
    private int _creditExpiration;
    private String _creditHolderName;
    private String _creditHolderAddress;
    private String _creditHolderCity;
    private String _creditHolderState;
    private String _creditHolderCountry;
    private String _creditHolderCityZip;
    private String _customInfo1;
    private String _customInfo2;
    private String _customInfo3;
    private String _customInfo4;
    private String _customInfo5;
    private String _customInfo6;
    private String _customInfo7;
    private String _customInfo8;
    private String _customInfo9;
    private String _customInfo10;
    private String _customInfo11;
    private String _customInfo12;
    private String _customInfo13;
    private String _customInfo14;
    private String _customInfo15;
    private String _customInfo16;
    private String _customInfo17;
    private String _customInfo18;
    private String _customInfo19;
    private String _customInfo20;
    private String _customInfo21;
    private String _customInfo22;
    private String _customInfo23;
    private String _customInfo24;
    private String _customInfo25;
    private String _customInfo26;
    private String _customInfo27;
    private String _customInfo28;
    private String _customInfo29;
    private String _customInfo30;
    private String _comments;
    private int _onExpireAction;
    private int _newUserBill;
    private Integer _mbrUserIndex;
    private boolean _isMbr;
    private int _affiliateIndex;
    private int _paymentMethod;
    private String _token;
    private String _bankName;
    private String _bankAddress;
    private String _bankAccountName;
    private String _bankAccountNumber;
    private String _transferCurrencyType;
    private int _newPlanIndex;
    private String _language;
    private String _preferredCurrency;
    private String _userCategory;
    private String _userSubCategory;
    private String _userIdentificationNo;
    private String _mobile;
    private String _securityQuestion;
    private String _securityAnswer;
    private String _faxHome;
    private String _salutation;
    private Date _dateOfBirth;
    private int _gender;
    private String _userFieldsUpdateFor;
    private Date _lastselfcarelogin;
    private int _paymentResponsible;
    private Date _lastRenewalDate;
    private Date _customDate1;
    private Date _customDate2;
    private Date _customDate3;
    private Date _customDate4;
    private Date _customDate5;
    private int _invoicePreference;
    private String _shippingaddress1;
    private String _shippingaddress2;
    private String _shippingcity;
    private String _shippingstate;
    private String _shippingcountry;
    private String _shippingzip;
    private String _tags;
    private String _taxExemptionCode;
    private String _paymentGatewayIndex;
    private boolean _isAutoDebitEnabled;
    private String _paymentGatewayCustomerId;
    private String _paymentGatewayTokenId;
    private String _paymentTransactionIdentifier;
}