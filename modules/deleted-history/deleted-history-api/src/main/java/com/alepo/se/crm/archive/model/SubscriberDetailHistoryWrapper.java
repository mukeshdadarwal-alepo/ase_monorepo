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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SubscriberDetailHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailHistory
 * @generated
 */
public class SubscriberDetailHistoryWrapper extends BaseModelWrapper<SubscriberDetailHistory>
        implements
            ModelWrapper<SubscriberDetailHistory>,
            SubscriberDetailHistory
{

    public SubscriberDetailHistoryWrapper(SubscriberDetailHistory subscriberDetailHistory)
    {
        super(subscriberDetailHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("historyDate", getHistoryDate());
        attributes.put("userIndex", getUserIndex());
        attributes.put("firstName", getFirstName());
        attributes.put("middleName", getMiddleName());
        attributes.put("lastName", getLastName());
        attributes.put("company", getCompany());
        attributes.put("address1", getAddress1());
        attributes.put("address2", getAddress2());
        attributes.put("city", getCity());
        attributes.put("state", getState());
        attributes.put("country", getCountry());
        attributes.put("zip", getZip());
        attributes.put("phoneHome", getPhoneHome());
        attributes.put("phoneWork", getPhoneWork());
        attributes.put("phoneFax", getPhoneFax());
        attributes.put("email", getEmail());
        attributes.put("createDate", getCreateDate());
        attributes.put("lastModify", getLastModify());
        attributes.put("newUser", getNewUser());
        attributes.put("taxType", getTaxType());
        attributes.put("creditCardType", getCreditCardType());
        attributes.put("creditCardNumber", getCreditCardNumber());
        attributes.put("ccEncryptionMethod", getCcEncryptionMethod());
        attributes.put("creditExpiration", getCreditExpiration());
        attributes.put("creditHolderName", getCreditHolderName());
        attributes.put("creditHolderAddress", getCreditHolderAddress());
        attributes.put("creditHolderCity", getCreditHolderCity());
        attributes.put("creditHolderState", getCreditHolderState());
        attributes.put("creditHolderCountry", getCreditHolderCountry());
        attributes.put("creditHolderCityZip", getCreditHolderCityZip());
        attributes.put("customInfo1", getCustomInfo1());
        attributes.put("customInfo2", getCustomInfo2());
        attributes.put("customInfo3", getCustomInfo3());
        attributes.put("customInfo4", getCustomInfo4());
        attributes.put("customInfo5", getCustomInfo5());
        attributes.put("customInfo6", getCustomInfo6());
        attributes.put("customInfo7", getCustomInfo7());
        attributes.put("customInfo8", getCustomInfo8());
        attributes.put("customInfo9", getCustomInfo9());
        attributes.put("customInfo10", getCustomInfo10());
        attributes.put("customInfo11", getCustomInfo11());
        attributes.put("customInfo12", getCustomInfo12());
        attributes.put("customInfo13", getCustomInfo13());
        attributes.put("customInfo14", getCustomInfo14());
        attributes.put("customInfo15", getCustomInfo15());
        attributes.put("customInfo16", getCustomInfo16());
        attributes.put("customInfo17", getCustomInfo17());
        attributes.put("customInfo18", getCustomInfo18());
        attributes.put("customInfo19", getCustomInfo19());
        attributes.put("customInfo20", getCustomInfo20());
        attributes.put("customInfo21", getCustomInfo21());
        attributes.put("customInfo22", getCustomInfo22());
        attributes.put("customInfo23", getCustomInfo23());
        attributes.put("customInfo24", getCustomInfo24());
        attributes.put("customInfo25", getCustomInfo25());
        attributes.put("customInfo26", getCustomInfo26());
        attributes.put("customInfo27", getCustomInfo27());
        attributes.put("customInfo28", getCustomInfo28());
        attributes.put("customInfo29", getCustomInfo29());
        attributes.put("customInfo30", getCustomInfo30());
        attributes.put("comments", getComments());
        attributes.put("onExpireAction", getOnExpireAction());
        attributes.put("newUserBill", getNewUserBill());
        attributes.put("mbrUserIndex", getMbrUserIndex());
        attributes.put("isMbr", isIsMbr());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("paymentMethod", getPaymentMethod());
        attributes.put("token", getToken());
        attributes.put("bankName", getBankName());
        attributes.put("bankAddress", getBankAddress());
        attributes.put("bankAccountName", getBankAccountName());
        attributes.put("bankAccountNumber", getBankAccountNumber());
        attributes.put("transferCurrencyType", getTransferCurrencyType());
        attributes.put("newPlanIndex", getNewPlanIndex());
        attributes.put("language", getLanguage());
        attributes.put("preferredCurrency", getPreferredCurrency());
        attributes.put("userCategory", getUserCategory());
        attributes.put("userSubCategory", getUserSubCategory());
        attributes.put("userIdentificationNo", getUserIdentificationNo());
        attributes.put("mobile", getMobile());
        attributes.put("securityQuestion", getSecurityQuestion());
        attributes.put("securityAnswer", getSecurityAnswer());
        attributes.put("faxHome", getFaxHome());
        attributes.put("salutation", getSalutation());
        attributes.put("dateOfBirth", getDateOfBirth());
        attributes.put("gender", getGender());
        attributes.put("userFieldsUpdateFor", getUserFieldsUpdateFor());
        attributes.put("lastselfcarelogin", getLastselfcarelogin());
        attributes.put("paymentResponsible", getPaymentResponsible());
        attributes.put("lastRenewalDate", getLastRenewalDate());
        attributes.put("customDate1", getCustomDate1());
        attributes.put("customDate2", getCustomDate2());
        attributes.put("customDate3", getCustomDate3());
        attributes.put("customDate4", getCustomDate4());
        attributes.put("customDate5", getCustomDate5());
        attributes.put("invoicePreference", getInvoicePreference());
        attributes.put("shippingaddress1", getShippingaddress1());
        attributes.put("shippingaddress2", getShippingaddress2());
        attributes.put("shippingcity", getShippingcity());
        attributes.put("shippingstate", getShippingstate());
        attributes.put("shippingcountry", getShippingcountry());
        attributes.put("shippingzip", getShippingzip());
        attributes.put("tags", getTags());
        attributes.put("taxExemptionCode", getTaxExemptionCode());
        attributes.put("paymentGatewayIndex", getPaymentGatewayIndex());
        attributes.put("isAutoDebitEnabled", isIsAutoDebitEnabled());
        attributes.put("paymentGatewayCustomerId", getPaymentGatewayCustomerId());
        attributes.put("paymentGatewayTokenId", getPaymentGatewayTokenId());
        attributes.put("paymentTransactionIdentifier", getPaymentTransactionIdentifier());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Date historyDate = (Date) attributes.get("historyDate");
        if (historyDate != null)
        {
            setHistoryDate(historyDate);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        String firstName = (String) attributes.get("firstName");
        if (firstName != null)
        {
            setFirstName(firstName);
        }
        String middleName = (String) attributes.get("middleName");
        if (middleName != null)
        {
            setMiddleName(middleName);
        }
        String lastName = (String) attributes.get("lastName");
        if (lastName != null)
        {
            setLastName(lastName);
        }
        String company = (String) attributes.get("company");
        if (company != null)
        {
            setCompany(company);
        }
        String address1 = (String) attributes.get("address1");
        if (address1 != null)
        {
            setAddress1(address1);
        }
        String address2 = (String) attributes.get("address2");
        if (address2 != null)
        {
            setAddress2(address2);
        }
        String city = (String) attributes.get("city");
        if (city != null)
        {
            setCity(city);
        }
        String state = (String) attributes.get("state");
        if (state != null)
        {
            setState(state);
        }
        Long country = (Long) attributes.get("country");
        if (country != null)
        {
            setCountry(country);
        }
        String zip = (String) attributes.get("zip");
        if (zip != null)
        {
            setZip(zip);
        }
        String phoneHome = (String) attributes.get("phoneHome");
        if (phoneHome != null)
        {
            setPhoneHome(phoneHome);
        }
        String phoneWork = (String) attributes.get("phoneWork");
        if (phoneWork != null)
        {
            setPhoneWork(phoneWork);
        }
        String phoneFax = (String) attributes.get("phoneFax");
        if (phoneFax != null)
        {
            setPhoneFax(phoneFax);
        }
        String email = (String) attributes.get("email");
        if (email != null)
        {
            setEmail(email);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Date lastModify = (Date) attributes.get("lastModify");
        if (lastModify != null)
        {
            setLastModify(lastModify);
        }
        Integer newUser = (Integer) attributes.get("newUser");
        if (newUser != null)
        {
            setNewUser(newUser);
        }
        Integer taxType = (Integer) attributes.get("taxType");
        if (taxType != null)
        {
            setTaxType(taxType);
        }
        Integer creditCardType = (Integer) attributes.get("creditCardType");
        if (creditCardType != null)
        {
            setCreditCardType(creditCardType);
        }
        String creditCardNumber = (String) attributes.get("creditCardNumber");
        if (creditCardNumber != null)
        {
            setCreditCardNumber(creditCardNumber);
        }
        String ccEncryptionMethod = (String) attributes.get("ccEncryptionMethod");
        if (ccEncryptionMethod != null)
        {
            setCcEncryptionMethod(ccEncryptionMethod);
        }
        Integer creditExpiration = (Integer) attributes.get("creditExpiration");
        if (creditExpiration != null)
        {
            setCreditExpiration(creditExpiration);
        }
        String creditHolderName = (String) attributes.get("creditHolderName");
        if (creditHolderName != null)
        {
            setCreditHolderName(creditHolderName);
        }
        String creditHolderAddress = (String) attributes.get("creditHolderAddress");
        if (creditHolderAddress != null)
        {
            setCreditHolderAddress(creditHolderAddress);
        }
        String creditHolderCity = (String) attributes.get("creditHolderCity");
        if (creditHolderCity != null)
        {
            setCreditHolderCity(creditHolderCity);
        }
        String creditHolderState = (String) attributes.get("creditHolderState");
        if (creditHolderState != null)
        {
            setCreditHolderState(creditHolderState);
        }
        String creditHolderCountry = (String) attributes.get("creditHolderCountry");
        if (creditHolderCountry != null)
        {
            setCreditHolderCountry(creditHolderCountry);
        }
        String creditHolderCityZip = (String) attributes.get("creditHolderCityZip");
        if (creditHolderCityZip != null)
        {
            setCreditHolderCityZip(creditHolderCityZip);
        }
        String customInfo1 = (String) attributes.get("customInfo1");
        if (customInfo1 != null)
        {
            setCustomInfo1(customInfo1);
        }
        String customInfo2 = (String) attributes.get("customInfo2");
        if (customInfo2 != null)
        {
            setCustomInfo2(customInfo2);
        }
        String customInfo3 = (String) attributes.get("customInfo3");
        if (customInfo3 != null)
        {
            setCustomInfo3(customInfo3);
        }
        String customInfo4 = (String) attributes.get("customInfo4");
        if (customInfo4 != null)
        {
            setCustomInfo4(customInfo4);
        }
        String customInfo5 = (String) attributes.get("customInfo5");
        if (customInfo5 != null)
        {
            setCustomInfo5(customInfo5);
        }
        String customInfo6 = (String) attributes.get("customInfo6");
        if (customInfo6 != null)
        {
            setCustomInfo6(customInfo6);
        }
        String customInfo7 = (String) attributes.get("customInfo7");
        if (customInfo7 != null)
        {
            setCustomInfo7(customInfo7);
        }
        String customInfo8 = (String) attributes.get("customInfo8");
        if (customInfo8 != null)
        {
            setCustomInfo8(customInfo8);
        }
        String customInfo9 = (String) attributes.get("customInfo9");
        if (customInfo9 != null)
        {
            setCustomInfo9(customInfo9);
        }
        String customInfo10 = (String) attributes.get("customInfo10");
        if (customInfo10 != null)
        {
            setCustomInfo10(customInfo10);
        }
        String customInfo11 = (String) attributes.get("customInfo11");
        if (customInfo11 != null)
        {
            setCustomInfo11(customInfo11);
        }
        String customInfo12 = (String) attributes.get("customInfo12");
        if (customInfo12 != null)
        {
            setCustomInfo12(customInfo12);
        }
        String customInfo13 = (String) attributes.get("customInfo13");
        if (customInfo13 != null)
        {
            setCustomInfo13(customInfo13);
        }
        String customInfo14 = (String) attributes.get("customInfo14");
        if (customInfo14 != null)
        {
            setCustomInfo14(customInfo14);
        }
        String customInfo15 = (String) attributes.get("customInfo15");
        if (customInfo15 != null)
        {
            setCustomInfo15(customInfo15);
        }
        String customInfo16 = (String) attributes.get("customInfo16");
        if (customInfo16 != null)
        {
            setCustomInfo16(customInfo16);
        }
        String customInfo17 = (String) attributes.get("customInfo17");
        if (customInfo17 != null)
        {
            setCustomInfo17(customInfo17);
        }
        String customInfo18 = (String) attributes.get("customInfo18");
        if (customInfo18 != null)
        {
            setCustomInfo18(customInfo18);
        }
        String customInfo19 = (String) attributes.get("customInfo19");
        if (customInfo19 != null)
        {
            setCustomInfo19(customInfo19);
        }
        String customInfo20 = (String) attributes.get("customInfo20");
        if (customInfo20 != null)
        {
            setCustomInfo20(customInfo20);
        }
        String customInfo21 = (String) attributes.get("customInfo21");
        if (customInfo21 != null)
        {
            setCustomInfo21(customInfo21);
        }
        String customInfo22 = (String) attributes.get("customInfo22");
        if (customInfo22 != null)
        {
            setCustomInfo22(customInfo22);
        }
        String customInfo23 = (String) attributes.get("customInfo23");
        if (customInfo23 != null)
        {
            setCustomInfo23(customInfo23);
        }
        String customInfo24 = (String) attributes.get("customInfo24");
        if (customInfo24 != null)
        {
            setCustomInfo24(customInfo24);
        }
        String customInfo25 = (String) attributes.get("customInfo25");
        if (customInfo25 != null)
        {
            setCustomInfo25(customInfo25);
        }
        String customInfo26 = (String) attributes.get("customInfo26");
        if (customInfo26 != null)
        {
            setCustomInfo26(customInfo26);
        }
        String customInfo27 = (String) attributes.get("customInfo27");
        if (customInfo27 != null)
        {
            setCustomInfo27(customInfo27);
        }
        String customInfo28 = (String) attributes.get("customInfo28");
        if (customInfo28 != null)
        {
            setCustomInfo28(customInfo28);
        }
        String customInfo29 = (String) attributes.get("customInfo29");
        if (customInfo29 != null)
        {
            setCustomInfo29(customInfo29);
        }
        String customInfo30 = (String) attributes.get("customInfo30");
        if (customInfo30 != null)
        {
            setCustomInfo30(customInfo30);
        }
        String comments = (String) attributes.get("comments");
        if (comments != null)
        {
            setComments(comments);
        }
        Integer onExpireAction = (Integer) attributes.get("onExpireAction");
        if (onExpireAction != null)
        {
            setOnExpireAction(onExpireAction);
        }
        Integer newUserBill = (Integer) attributes.get("newUserBill");
        if (newUserBill != null)
        {
            setNewUserBill(newUserBill);
        }
        Integer mbrUserIndex = (Integer) attributes.get("mbrUserIndex");
        if (mbrUserIndex != null)
        {
            setMbrUserIndex(mbrUserIndex);
        }
        Boolean isMbr = (Boolean) attributes.get("isMbr");
        if (isMbr != null)
        {
            setIsMbr(isMbr);
        }
        Integer affiliateIndex = (Integer) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Integer paymentMethod = (Integer) attributes.get("paymentMethod");
        if (paymentMethod != null)
        {
            setPaymentMethod(paymentMethod);
        }
        String token = (String) attributes.get("token");
        if (token != null)
        {
            setToken(token);
        }
        String bankName = (String) attributes.get("bankName");
        if (bankName != null)
        {
            setBankName(bankName);
        }
        String bankAddress = (String) attributes.get("bankAddress");
        if (bankAddress != null)
        {
            setBankAddress(bankAddress);
        }
        String bankAccountName = (String) attributes.get("bankAccountName");
        if (bankAccountName != null)
        {
            setBankAccountName(bankAccountName);
        }
        String bankAccountNumber = (String) attributes.get("bankAccountNumber");
        if (bankAccountNumber != null)
        {
            setBankAccountNumber(bankAccountNumber);
        }
        String transferCurrencyType = (String) attributes.get("transferCurrencyType");
        if (transferCurrencyType != null)
        {
            setTransferCurrencyType(transferCurrencyType);
        }
        Integer newPlanIndex = (Integer) attributes.get("newPlanIndex");
        if (newPlanIndex != null)
        {
            setNewPlanIndex(newPlanIndex);
        }
        String language = (String) attributes.get("language");
        if (language != null)
        {
            setLanguage(language);
        }
        String preferredCurrency = (String) attributes.get("preferredCurrency");
        if (preferredCurrency != null)
        {
            setPreferredCurrency(preferredCurrency);
        }
        String userCategory = (String) attributes.get("userCategory");
        if (userCategory != null)
        {
            setUserCategory(userCategory);
        }
        String userSubCategory = (String) attributes.get("userSubCategory");
        if (userSubCategory != null)
        {
            setUserSubCategory(userSubCategory);
        }
        String userIdentificationNo = (String) attributes.get("userIdentificationNo");
        if (userIdentificationNo != null)
        {
            setUserIdentificationNo(userIdentificationNo);
        }
        String mobile = (String) attributes.get("mobile");
        if (mobile != null)
        {
            setMobile(mobile);
        }
        String securityQuestion = (String) attributes.get("securityQuestion");
        if (securityQuestion != null)
        {
            setSecurityQuestion(securityQuestion);
        }
        String securityAnswer = (String) attributes.get("securityAnswer");
        if (securityAnswer != null)
        {
            setSecurityAnswer(securityAnswer);
        }
        String faxHome = (String) attributes.get("faxHome");
        if (faxHome != null)
        {
            setFaxHome(faxHome);
        }
        String salutation = (String) attributes.get("salutation");
        if (salutation != null)
        {
            setSalutation(salutation);
        }
        Date dateOfBirth = (Date) attributes.get("dateOfBirth");
        if (dateOfBirth != null)
        {
            setDateOfBirth(dateOfBirth);
        }
        Integer gender = (Integer) attributes.get("gender");
        if (gender != null)
        {
            setGender(gender);
        }
        String userFieldsUpdateFor = (String) attributes.get("userFieldsUpdateFor");
        if (userFieldsUpdateFor != null)
        {
            setUserFieldsUpdateFor(userFieldsUpdateFor);
        }
        Date lastselfcarelogin = (Date) attributes.get("lastselfcarelogin");
        if (lastselfcarelogin != null)
        {
            setLastselfcarelogin(lastselfcarelogin);
        }
        Integer paymentResponsible = (Integer) attributes.get("paymentResponsible");
        if (paymentResponsible != null)
        {
            setPaymentResponsible(paymentResponsible);
        }
        Date lastRenewalDate = (Date) attributes.get("lastRenewalDate");
        if (lastRenewalDate != null)
        {
            setLastRenewalDate(lastRenewalDate);
        }
        Date customDate1 = (Date) attributes.get("customDate1");
        if (customDate1 != null)
        {
            setCustomDate1(customDate1);
        }
        Date customDate2 = (Date) attributes.get("customDate2");
        if (customDate2 != null)
        {
            setCustomDate2(customDate2);
        }
        Date customDate3 = (Date) attributes.get("customDate3");
        if (customDate3 != null)
        {
            setCustomDate3(customDate3);
        }
        Date customDate4 = (Date) attributes.get("customDate4");
        if (customDate4 != null)
        {
            setCustomDate4(customDate4);
        }
        Date customDate5 = (Date) attributes.get("customDate5");
        if (customDate5 != null)
        {
            setCustomDate5(customDate5);
        }
        Integer invoicePreference = (Integer) attributes.get("invoicePreference");
        if (invoicePreference != null)
        {
            setInvoicePreference(invoicePreference);
        }
        String shippingaddress1 = (String) attributes.get("shippingaddress1");
        if (shippingaddress1 != null)
        {
            setShippingaddress1(shippingaddress1);
        }
        String shippingaddress2 = (String) attributes.get("shippingaddress2");
        if (shippingaddress2 != null)
        {
            setShippingaddress2(shippingaddress2);
        }
        String shippingcity = (String) attributes.get("shippingcity");
        if (shippingcity != null)
        {
            setShippingcity(shippingcity);
        }
        String shippingstate = (String) attributes.get("shippingstate");
        if (shippingstate != null)
        {
            setShippingstate(shippingstate);
        }
        String shippingcountry = (String) attributes.get("shippingcountry");
        if (shippingcountry != null)
        {
            setShippingcountry(shippingcountry);
        }
        String shippingzip = (String) attributes.get("shippingzip");
        if (shippingzip != null)
        {
            setShippingzip(shippingzip);
        }
        String tags = (String) attributes.get("tags");
        if (tags != null)
        {
            setTags(tags);
        }
        String taxExemptionCode = (String) attributes.get("taxExemptionCode");
        if (taxExemptionCode != null)
        {
            setTaxExemptionCode(taxExemptionCode);
        }
        String paymentGatewayIndex = (String) attributes.get("paymentGatewayIndex");
        if (paymentGatewayIndex != null)
        {
            setPaymentGatewayIndex(paymentGatewayIndex);
        }
        Boolean isAutoDebitEnabled = (Boolean) attributes.get("isAutoDebitEnabled");
        if (isAutoDebitEnabled != null)
        {
            setIsAutoDebitEnabled(isAutoDebitEnabled);
        }
        String paymentGatewayCustomerId = (String) attributes.get("paymentGatewayCustomerId");
        if (paymentGatewayCustomerId != null)
        {
            setPaymentGatewayCustomerId(paymentGatewayCustomerId);
        }
        String paymentGatewayTokenId = (String) attributes.get("paymentGatewayTokenId");
        if (paymentGatewayTokenId != null)
        {
            setPaymentGatewayTokenId(paymentGatewayTokenId);
        }
        String paymentTransactionIdentifier = (String) attributes.get("paymentTransactionIdentifier");
        if (paymentTransactionIdentifier != null)
        {
            setPaymentTransactionIdentifier(paymentTransactionIdentifier);
        }
    }


    /**
     * Returns the address1 of this subscriber detail history.
     *
     * @return the address1 of this subscriber detail history
     */
    @Override
    public String getAddress1()
    {
        return model.getAddress1();
    }


    /**
     * Returns the address2 of this subscriber detail history.
     *
     * @return the address2 of this subscriber detail history
     */
    @Override
    public String getAddress2()
    {
        return model.getAddress2();
    }


    /**
     * Returns the affiliate index of this subscriber detail history.
     *
     * @return the affiliate index of this subscriber detail history
     */
    @Override
    public int getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the bank account name of this subscriber detail history.
     *
     * @return the bank account name of this subscriber detail history
     */
    @Override
    public String getBankAccountName()
    {
        return model.getBankAccountName();
    }


    /**
     * Returns the bank account number of this subscriber detail history.
     *
     * @return the bank account number of this subscriber detail history
     */
    @Override
    public String getBankAccountNumber()
    {
        return model.getBankAccountNumber();
    }


    /**
     * Returns the bank address of this subscriber detail history.
     *
     * @return the bank address of this subscriber detail history
     */
    @Override
    public String getBankAddress()
    {
        return model.getBankAddress();
    }


    /**
     * Returns the bank name of this subscriber detail history.
     *
     * @return the bank name of this subscriber detail history
     */
    @Override
    public String getBankName()
    {
        return model.getBankName();
    }


    /**
     * Returns the cc encryption method of this subscriber detail history.
     *
     * @return the cc encryption method of this subscriber detail history
     */
    @Override
    public String getCcEncryptionMethod()
    {
        return model.getCcEncryptionMethod();
    }


    /**
     * Returns the city of this subscriber detail history.
     *
     * @return the city of this subscriber detail history
     */
    @Override
    public String getCity()
    {
        return model.getCity();
    }


    /**
     * Returns the comments of this subscriber detail history.
     *
     * @return the comments of this subscriber detail history
     */
    @Override
    public String getComments()
    {
        return model.getComments();
    }


    /**
     * Returns the company of this subscriber detail history.
     *
     * @return the company of this subscriber detail history
     */
    @Override
    public String getCompany()
    {
        return model.getCompany();
    }


    /**
     * Returns the company ID of this subscriber detail history.
     *
     * @return the company ID of this subscriber detail history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the country of this subscriber detail history.
     *
     * @return the country of this subscriber detail history
     */
    @Override
    public long getCountry()
    {
        return model.getCountry();
    }


    /**
     * Returns the create date of this subscriber detail history.
     *
     * @return the create date of this subscriber detail history
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the credit card number of this subscriber detail history.
     *
     * @return the credit card number of this subscriber detail history
     */
    @Override
    public String getCreditCardNumber()
    {
        return model.getCreditCardNumber();
    }


    /**
     * Returns the credit card type of this subscriber detail history.
     *
     * @return the credit card type of this subscriber detail history
     */
    @Override
    public int getCreditCardType()
    {
        return model.getCreditCardType();
    }


    /**
     * Returns the credit expiration of this subscriber detail history.
     *
     * @return the credit expiration of this subscriber detail history
     */
    @Override
    public int getCreditExpiration()
    {
        return model.getCreditExpiration();
    }


    /**
     * Returns the credit holder address of this subscriber detail history.
     *
     * @return the credit holder address of this subscriber detail history
     */
    @Override
    public String getCreditHolderAddress()
    {
        return model.getCreditHolderAddress();
    }


    /**
     * Returns the credit holder city of this subscriber detail history.
     *
     * @return the credit holder city of this subscriber detail history
     */
    @Override
    public String getCreditHolderCity()
    {
        return model.getCreditHolderCity();
    }


    /**
     * Returns the credit holder city zip of this subscriber detail history.
     *
     * @return the credit holder city zip of this subscriber detail history
     */
    @Override
    public String getCreditHolderCityZip()
    {
        return model.getCreditHolderCityZip();
    }


    /**
     * Returns the credit holder country of this subscriber detail history.
     *
     * @return the credit holder country of this subscriber detail history
     */
    @Override
    public String getCreditHolderCountry()
    {
        return model.getCreditHolderCountry();
    }


    /**
     * Returns the credit holder name of this subscriber detail history.
     *
     * @return the credit holder name of this subscriber detail history
     */
    @Override
    public String getCreditHolderName()
    {
        return model.getCreditHolderName();
    }


    /**
     * Returns the credit holder state of this subscriber detail history.
     *
     * @return the credit holder state of this subscriber detail history
     */
    @Override
    public String getCreditHolderState()
    {
        return model.getCreditHolderState();
    }


    /**
     * Returns the custom date1 of this subscriber detail history.
     *
     * @return the custom date1 of this subscriber detail history
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this subscriber detail history.
     *
     * @return the custom date2 of this subscriber detail history
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this subscriber detail history.
     *
     * @return the custom date3 of this subscriber detail history
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this subscriber detail history.
     *
     * @return the custom date4 of this subscriber detail history
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this subscriber detail history.
     *
     * @return the custom date5 of this subscriber detail history
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the custom info1 of this subscriber detail history.
     *
     * @return the custom info1 of this subscriber detail history
     */
    @Override
    public String getCustomInfo1()
    {
        return model.getCustomInfo1();
    }


    /**
     * Returns the custom info10 of this subscriber detail history.
     *
     * @return the custom info10 of this subscriber detail history
     */
    @Override
    public String getCustomInfo10()
    {
        return model.getCustomInfo10();
    }


    /**
     * Returns the custom info11 of this subscriber detail history.
     *
     * @return the custom info11 of this subscriber detail history
     */
    @Override
    public String getCustomInfo11()
    {
        return model.getCustomInfo11();
    }


    /**
     * Returns the custom info12 of this subscriber detail history.
     *
     * @return the custom info12 of this subscriber detail history
     */
    @Override
    public String getCustomInfo12()
    {
        return model.getCustomInfo12();
    }


    /**
     * Returns the custom info13 of this subscriber detail history.
     *
     * @return the custom info13 of this subscriber detail history
     */
    @Override
    public String getCustomInfo13()
    {
        return model.getCustomInfo13();
    }


    /**
     * Returns the custom info14 of this subscriber detail history.
     *
     * @return the custom info14 of this subscriber detail history
     */
    @Override
    public String getCustomInfo14()
    {
        return model.getCustomInfo14();
    }


    /**
     * Returns the custom info15 of this subscriber detail history.
     *
     * @return the custom info15 of this subscriber detail history
     */
    @Override
    public String getCustomInfo15()
    {
        return model.getCustomInfo15();
    }


    /**
     * Returns the custom info16 of this subscriber detail history.
     *
     * @return the custom info16 of this subscriber detail history
     */
    @Override
    public String getCustomInfo16()
    {
        return model.getCustomInfo16();
    }


    /**
     * Returns the custom info17 of this subscriber detail history.
     *
     * @return the custom info17 of this subscriber detail history
     */
    @Override
    public String getCustomInfo17()
    {
        return model.getCustomInfo17();
    }


    /**
     * Returns the custom info18 of this subscriber detail history.
     *
     * @return the custom info18 of this subscriber detail history
     */
    @Override
    public String getCustomInfo18()
    {
        return model.getCustomInfo18();
    }


    /**
     * Returns the custom info19 of this subscriber detail history.
     *
     * @return the custom info19 of this subscriber detail history
     */
    @Override
    public String getCustomInfo19()
    {
        return model.getCustomInfo19();
    }


    /**
     * Returns the custom info2 of this subscriber detail history.
     *
     * @return the custom info2 of this subscriber detail history
     */
    @Override
    public String getCustomInfo2()
    {
        return model.getCustomInfo2();
    }


    /**
     * Returns the custom info20 of this subscriber detail history.
     *
     * @return the custom info20 of this subscriber detail history
     */
    @Override
    public String getCustomInfo20()
    {
        return model.getCustomInfo20();
    }


    /**
     * Returns the custom info21 of this subscriber detail history.
     *
     * @return the custom info21 of this subscriber detail history
     */
    @Override
    public String getCustomInfo21()
    {
        return model.getCustomInfo21();
    }


    /**
     * Returns the custom info22 of this subscriber detail history.
     *
     * @return the custom info22 of this subscriber detail history
     */
    @Override
    public String getCustomInfo22()
    {
        return model.getCustomInfo22();
    }


    /**
     * Returns the custom info23 of this subscriber detail history.
     *
     * @return the custom info23 of this subscriber detail history
     */
    @Override
    public String getCustomInfo23()
    {
        return model.getCustomInfo23();
    }


    /**
     * Returns the custom info24 of this subscriber detail history.
     *
     * @return the custom info24 of this subscriber detail history
     */
    @Override
    public String getCustomInfo24()
    {
        return model.getCustomInfo24();
    }


    /**
     * Returns the custom info25 of this subscriber detail history.
     *
     * @return the custom info25 of this subscriber detail history
     */
    @Override
    public String getCustomInfo25()
    {
        return model.getCustomInfo25();
    }


    /**
     * Returns the custom info26 of this subscriber detail history.
     *
     * @return the custom info26 of this subscriber detail history
     */
    @Override
    public String getCustomInfo26()
    {
        return model.getCustomInfo26();
    }


    /**
     * Returns the custom info27 of this subscriber detail history.
     *
     * @return the custom info27 of this subscriber detail history
     */
    @Override
    public String getCustomInfo27()
    {
        return model.getCustomInfo27();
    }


    /**
     * Returns the custom info28 of this subscriber detail history.
     *
     * @return the custom info28 of this subscriber detail history
     */
    @Override
    public String getCustomInfo28()
    {
        return model.getCustomInfo28();
    }


    /**
     * Returns the custom info29 of this subscriber detail history.
     *
     * @return the custom info29 of this subscriber detail history
     */
    @Override
    public String getCustomInfo29()
    {
        return model.getCustomInfo29();
    }


    /**
     * Returns the custom info3 of this subscriber detail history.
     *
     * @return the custom info3 of this subscriber detail history
     */
    @Override
    public String getCustomInfo3()
    {
        return model.getCustomInfo3();
    }


    /**
     * Returns the custom info30 of this subscriber detail history.
     *
     * @return the custom info30 of this subscriber detail history
     */
    @Override
    public String getCustomInfo30()
    {
        return model.getCustomInfo30();
    }


    /**
     * Returns the custom info4 of this subscriber detail history.
     *
     * @return the custom info4 of this subscriber detail history
     */
    @Override
    public String getCustomInfo4()
    {
        return model.getCustomInfo4();
    }


    /**
     * Returns the custom info5 of this subscriber detail history.
     *
     * @return the custom info5 of this subscriber detail history
     */
    @Override
    public String getCustomInfo5()
    {
        return model.getCustomInfo5();
    }


    /**
     * Returns the custom info6 of this subscriber detail history.
     *
     * @return the custom info6 of this subscriber detail history
     */
    @Override
    public String getCustomInfo6()
    {
        return model.getCustomInfo6();
    }


    /**
     * Returns the custom info7 of this subscriber detail history.
     *
     * @return the custom info7 of this subscriber detail history
     */
    @Override
    public String getCustomInfo7()
    {
        return model.getCustomInfo7();
    }


    /**
     * Returns the custom info8 of this subscriber detail history.
     *
     * @return the custom info8 of this subscriber detail history
     */
    @Override
    public String getCustomInfo8()
    {
        return model.getCustomInfo8();
    }


    /**
     * Returns the custom info9 of this subscriber detail history.
     *
     * @return the custom info9 of this subscriber detail history
     */
    @Override
    public String getCustomInfo9()
    {
        return model.getCustomInfo9();
    }


    /**
     * Returns the date of birth of this subscriber detail history.
     *
     * @return the date of birth of this subscriber detail history
     */
    @Override
    public Date getDateOfBirth()
    {
        return model.getDateOfBirth();
    }


    /**
     * Returns the email of this subscriber detail history.
     *
     * @return the email of this subscriber detail history
     */
    @Override
    public String getEmail()
    {
        return model.getEmail();
    }


    /**
     * Returns the fax home of this subscriber detail history.
     *
     * @return the fax home of this subscriber detail history
     */
    @Override
    public String getFaxHome()
    {
        return model.getFaxHome();
    }


    /**
     * Returns the first name of this subscriber detail history.
     *
     * @return the first name of this subscriber detail history
     */
    @Override
    public String getFirstName()
    {
        return model.getFirstName();
    }


    /**
     * Returns the gender of this subscriber detail history.
     *
     * @return the gender of this subscriber detail history
     */
    @Override
    public int getGender()
    {
        return model.getGender();
    }


    /**
     * Returns the history date of this subscriber detail history.
     *
     * @return the history date of this subscriber detail history
     */
    @Override
    public Date getHistoryDate()
    {
        return model.getHistoryDate();
    }


    /**
     * Returns the invoice preference of this subscriber detail history.
     *
     * @return the invoice preference of this subscriber detail history
     */
    @Override
    public int getInvoicePreference()
    {
        return model.getInvoicePreference();
    }


    /**
     * Returns the is auto debit enabled of this subscriber detail history.
     *
     * @return the is auto debit enabled of this subscriber detail history
     */
    @Override
    public boolean getIsAutoDebitEnabled()
    {
        return model.getIsAutoDebitEnabled();
    }


    /**
     * Returns the is mbr of this subscriber detail history.
     *
     * @return the is mbr of this subscriber detail history
     */
    @Override
    public boolean getIsMbr()
    {
        return model.getIsMbr();
    }


    /**
     * Returns the language of this subscriber detail history.
     *
     * @return the language of this subscriber detail history
     */
    @Override
    public String getLanguage()
    {
        return model.getLanguage();
    }


    /**
     * Returns the last modify of this subscriber detail history.
     *
     * @return the last modify of this subscriber detail history
     */
    @Override
    public Date getLastModify()
    {
        return model.getLastModify();
    }


    /**
     * Returns the last name of this subscriber detail history.
     *
     * @return the last name of this subscriber detail history
     */
    @Override
    public String getLastName()
    {
        return model.getLastName();
    }


    /**
     * Returns the last renewal date of this subscriber detail history.
     *
     * @return the last renewal date of this subscriber detail history
     */
    @Override
    public Date getLastRenewalDate()
    {
        return model.getLastRenewalDate();
    }


    /**
     * Returns the lastselfcarelogin of this subscriber detail history.
     *
     * @return the lastselfcarelogin of this subscriber detail history
     */
    @Override
    public Date getLastselfcarelogin()
    {
        return model.getLastselfcarelogin();
    }


    /**
     * Returns the mbr user index of this subscriber detail history.
     *
     * @return the mbr user index of this subscriber detail history
     */
    @Override
    public Integer getMbrUserIndex()
    {
        return model.getMbrUserIndex();
    }


    /**
     * Returns the middle name of this subscriber detail history.
     *
     * @return the middle name of this subscriber detail history
     */
    @Override
    public String getMiddleName()
    {
        return model.getMiddleName();
    }


    /**
     * Returns the mobile of this subscriber detail history.
     *
     * @return the mobile of this subscriber detail history
     */
    @Override
    public String getMobile()
    {
        return model.getMobile();
    }


    /**
     * Returns the new plan index of this subscriber detail history.
     *
     * @return the new plan index of this subscriber detail history
     */
    @Override
    public int getNewPlanIndex()
    {
        return model.getNewPlanIndex();
    }


    /**
     * Returns the new user of this subscriber detail history.
     *
     * @return the new user of this subscriber detail history
     */
    @Override
    public int getNewUser()
    {
        return model.getNewUser();
    }


    /**
     * Returns the new user bill of this subscriber detail history.
     *
     * @return the new user bill of this subscriber detail history
     */
    @Override
    public int getNewUserBill()
    {
        return model.getNewUserBill();
    }


    /**
     * Returns the on expire action of this subscriber detail history.
     *
     * @return the on expire action of this subscriber detail history
     */
    @Override
    public int getOnExpireAction()
    {
        return model.getOnExpireAction();
    }


    /**
     * Returns the payment gateway customer ID of this subscriber detail history.
     *
     * @return the payment gateway customer ID of this subscriber detail history
     */
    @Override
    public String getPaymentGatewayCustomerId()
    {
        return model.getPaymentGatewayCustomerId();
    }


    /**
     * Returns the payment gateway index of this subscriber detail history.
     *
     * @return the payment gateway index of this subscriber detail history
     */
    @Override
    public String getPaymentGatewayIndex()
    {
        return model.getPaymentGatewayIndex();
    }


    /**
     * Returns the payment gateway token ID of this subscriber detail history.
     *
     * @return the payment gateway token ID of this subscriber detail history
     */
    @Override
    public String getPaymentGatewayTokenId()
    {
        return model.getPaymentGatewayTokenId();
    }


    /**
     * Returns the payment method of this subscriber detail history.
     *
     * @return the payment method of this subscriber detail history
     */
    @Override
    public int getPaymentMethod()
    {
        return model.getPaymentMethod();
    }


    /**
     * Returns the payment responsible of this subscriber detail history.
     *
     * @return the payment responsible of this subscriber detail history
     */
    @Override
    public int getPaymentResponsible()
    {
        return model.getPaymentResponsible();
    }


    /**
     * Returns the payment transaction identifier of this subscriber detail history.
     *
     * @return the payment transaction identifier of this subscriber detail history
     */
    @Override
    public String getPaymentTransactionIdentifier()
    {
        return model.getPaymentTransactionIdentifier();
    }


    /**
     * Returns the phone fax of this subscriber detail history.
     *
     * @return the phone fax of this subscriber detail history
     */
    @Override
    public String getPhoneFax()
    {
        return model.getPhoneFax();
    }


    /**
     * Returns the phone home of this subscriber detail history.
     *
     * @return the phone home of this subscriber detail history
     */
    @Override
    public String getPhoneHome()
    {
        return model.getPhoneHome();
    }


    /**
     * Returns the phone work of this subscriber detail history.
     *
     * @return the phone work of this subscriber detail history
     */
    @Override
    public String getPhoneWork()
    {
        return model.getPhoneWork();
    }


    /**
     * Returns the preferred currency of this subscriber detail history.
     *
     * @return the preferred currency of this subscriber detail history
     */
    @Override
    public String getPreferredCurrency()
    {
        return model.getPreferredCurrency();
    }


    /**
     * Returns the primary key of this subscriber detail history.
     *
     * @return the primary key of this subscriber detail history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the salutation of this subscriber detail history.
     *
     * @return the salutation of this subscriber detail history
     */
    @Override
    public String getSalutation()
    {
        return model.getSalutation();
    }


    /**
     * Returns the security answer of this subscriber detail history.
     *
     * @return the security answer of this subscriber detail history
     */
    @Override
    public String getSecurityAnswer()
    {
        return model.getSecurityAnswer();
    }


    /**
     * Returns the security question of this subscriber detail history.
     *
     * @return the security question of this subscriber detail history
     */
    @Override
    public String getSecurityQuestion()
    {
        return model.getSecurityQuestion();
    }


    /**
     * Returns the shippingaddress1 of this subscriber detail history.
     *
     * @return the shippingaddress1 of this subscriber detail history
     */
    @Override
    public String getShippingaddress1()
    {
        return model.getShippingaddress1();
    }


    /**
     * Returns the shippingaddress2 of this subscriber detail history.
     *
     * @return the shippingaddress2 of this subscriber detail history
     */
    @Override
    public String getShippingaddress2()
    {
        return model.getShippingaddress2();
    }


    /**
     * Returns the shippingcity of this subscriber detail history.
     *
     * @return the shippingcity of this subscriber detail history
     */
    @Override
    public String getShippingcity()
    {
        return model.getShippingcity();
    }


    /**
     * Returns the shippingcountry of this subscriber detail history.
     *
     * @return the shippingcountry of this subscriber detail history
     */
    @Override
    public String getShippingcountry()
    {
        return model.getShippingcountry();
    }


    /**
     * Returns the shippingstate of this subscriber detail history.
     *
     * @return the shippingstate of this subscriber detail history
     */
    @Override
    public String getShippingstate()
    {
        return model.getShippingstate();
    }


    /**
     * Returns the shippingzip of this subscriber detail history.
     *
     * @return the shippingzip of this subscriber detail history
     */
    @Override
    public String getShippingzip()
    {
        return model.getShippingzip();
    }


    /**
     * Returns the state of this subscriber detail history.
     *
     * @return the state of this subscriber detail history
     */
    @Override
    public String getState()
    {
        return model.getState();
    }


    /**
     * Returns the tags of this subscriber detail history.
     *
     * @return the tags of this subscriber detail history
     */
    @Override
    public String getTags()
    {
        return model.getTags();
    }


    /**
     * Returns the tax exemption code of this subscriber detail history.
     *
     * @return the tax exemption code of this subscriber detail history
     */
    @Override
    public String getTaxExemptionCode()
    {
        return model.getTaxExemptionCode();
    }


    /**
     * Returns the tax type of this subscriber detail history.
     *
     * @return the tax type of this subscriber detail history
     */
    @Override
    public int getTaxType()
    {
        return model.getTaxType();
    }


    /**
     * Returns the token of this subscriber detail history.
     *
     * @return the token of this subscriber detail history
     */
    @Override
    public String getToken()
    {
        return model.getToken();
    }


    /**
     * Returns the transfer currency type of this subscriber detail history.
     *
     * @return the transfer currency type of this subscriber detail history
     */
    @Override
    public String getTransferCurrencyType()
    {
        return model.getTransferCurrencyType();
    }


    /**
     * Returns the user category of this subscriber detail history.
     *
     * @return the user category of this subscriber detail history
     */
    @Override
    public String getUserCategory()
    {
        return model.getUserCategory();
    }


    /**
     * Returns the user fields update for of this subscriber detail history.
     *
     * @return the user fields update for of this subscriber detail history
     */
    @Override
    public String getUserFieldsUpdateFor()
    {
        return model.getUserFieldsUpdateFor();
    }


    /**
     * Returns the user identification no of this subscriber detail history.
     *
     * @return the user identification no of this subscriber detail history
     */
    @Override
    public String getUserIdentificationNo()
    {
        return model.getUserIdentificationNo();
    }


    /**
     * Returns the user index of this subscriber detail history.
     *
     * @return the user index of this subscriber detail history
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    /**
     * Returns the user sub category of this subscriber detail history.
     *
     * @return the user sub category of this subscriber detail history
     */
    @Override
    public String getUserSubCategory()
    {
        return model.getUserSubCategory();
    }


    /**
     * Returns the zip of this subscriber detail history.
     *
     * @return the zip of this subscriber detail history
     */
    @Override
    public String getZip()
    {
        return model.getZip();
    }


    /**
     * Returns <code>true</code> if this subscriber detail history is is auto debit
     * enabled.
     *
     * @return <code>true</code> if this subscriber detail history is is auto debit
     *         enabled; <code>false</code> otherwise
     */
    @Override
    public boolean isIsAutoDebitEnabled()
    {
        return model.isIsAutoDebitEnabled();
    }


    /**
     * Returns <code>true</code> if this subscriber detail history is is mbr.
     *
     * @return <code>true</code> if this subscriber detail history is is mbr;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsMbr()
    {
        return model.isIsMbr();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the address1 of this subscriber detail history.
     *
     * @param address1 the address1 of this subscriber detail history
     */
    @Override
    public void setAddress1(String address1)
    {
        model.setAddress1(address1);
    }


    /**
     * Sets the address2 of this subscriber detail history.
     *
     * @param address2 the address2 of this subscriber detail history
     */
    @Override
    public void setAddress2(String address2)
    {
        model.setAddress2(address2);
    }


    /**
     * Sets the affiliate index of this subscriber detail history.
     *
     * @param affiliateIndex the affiliate index of this subscriber detail history
     */
    @Override
    public void setAffiliateIndex(int affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the bank account name of this subscriber detail history.
     *
     * @param bankAccountName the bank account name of this subscriber detail history
     */
    @Override
    public void setBankAccountName(String bankAccountName)
    {
        model.setBankAccountName(bankAccountName);
    }


    /**
     * Sets the bank account number of this subscriber detail history.
     *
     * @param bankAccountNumber the bank account number of this subscriber detail history
     */
    @Override
    public void setBankAccountNumber(String bankAccountNumber)
    {
        model.setBankAccountNumber(bankAccountNumber);
    }


    /**
     * Sets the bank address of this subscriber detail history.
     *
     * @param bankAddress the bank address of this subscriber detail history
     */
    @Override
    public void setBankAddress(String bankAddress)
    {
        model.setBankAddress(bankAddress);
    }


    /**
     * Sets the bank name of this subscriber detail history.
     *
     * @param bankName the bank name of this subscriber detail history
     */
    @Override
    public void setBankName(String bankName)
    {
        model.setBankName(bankName);
    }


    /**
     * Sets the cc encryption method of this subscriber detail history.
     *
     * @param ccEncryptionMethod the cc encryption method of this subscriber detail
     *            history
     */
    @Override
    public void setCcEncryptionMethod(String ccEncryptionMethod)
    {
        model.setCcEncryptionMethod(ccEncryptionMethod);
    }


    /**
     * Sets the city of this subscriber detail history.
     *
     * @param city the city of this subscriber detail history
     */
    @Override
    public void setCity(String city)
    {
        model.setCity(city);
    }


    /**
     * Sets the comments of this subscriber detail history.
     *
     * @param comments the comments of this subscriber detail history
     */
    @Override
    public void setComments(String comments)
    {
        model.setComments(comments);
    }


    /**
     * Sets the company of this subscriber detail history.
     *
     * @param company the company of this subscriber detail history
     */
    @Override
    public void setCompany(String company)
    {
        model.setCompany(company);
    }


    /**
     * Sets the company ID of this subscriber detail history.
     *
     * @param companyId the company ID of this subscriber detail history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the country of this subscriber detail history.
     *
     * @param country the country of this subscriber detail history
     */
    @Override
    public void setCountry(long country)
    {
        model.setCountry(country);
    }


    /**
     * Sets the create date of this subscriber detail history.
     *
     * @param createDate the create date of this subscriber detail history
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the credit card number of this subscriber detail history.
     *
     * @param creditCardNumber the credit card number of this subscriber detail history
     */
    @Override
    public void setCreditCardNumber(String creditCardNumber)
    {
        model.setCreditCardNumber(creditCardNumber);
    }


    /**
     * Sets the credit card type of this subscriber detail history.
     *
     * @param creditCardType the credit card type of this subscriber detail history
     */
    @Override
    public void setCreditCardType(int creditCardType)
    {
        model.setCreditCardType(creditCardType);
    }


    /**
     * Sets the credit expiration of this subscriber detail history.
     *
     * @param creditExpiration the credit expiration of this subscriber detail history
     */
    @Override
    public void setCreditExpiration(int creditExpiration)
    {
        model.setCreditExpiration(creditExpiration);
    }


    /**
     * Sets the credit holder address of this subscriber detail history.
     *
     * @param creditHolderAddress the credit holder address of this subscriber detail
     *            history
     */
    @Override
    public void setCreditHolderAddress(String creditHolderAddress)
    {
        model.setCreditHolderAddress(creditHolderAddress);
    }


    /**
     * Sets the credit holder city of this subscriber detail history.
     *
     * @param creditHolderCity the credit holder city of this subscriber detail history
     */
    @Override
    public void setCreditHolderCity(String creditHolderCity)
    {
        model.setCreditHolderCity(creditHolderCity);
    }


    /**
     * Sets the credit holder city zip of this subscriber detail history.
     *
     * @param creditHolderCityZip the credit holder city zip of this subscriber detail
     *            history
     */
    @Override
    public void setCreditHolderCityZip(String creditHolderCityZip)
    {
        model.setCreditHolderCityZip(creditHolderCityZip);
    }


    /**
     * Sets the credit holder country of this subscriber detail history.
     *
     * @param creditHolderCountry the credit holder country of this subscriber detail
     *            history
     */
    @Override
    public void setCreditHolderCountry(String creditHolderCountry)
    {
        model.setCreditHolderCountry(creditHolderCountry);
    }


    /**
     * Sets the credit holder name of this subscriber detail history.
     *
     * @param creditHolderName the credit holder name of this subscriber detail history
     */
    @Override
    public void setCreditHolderName(String creditHolderName)
    {
        model.setCreditHolderName(creditHolderName);
    }


    /**
     * Sets the credit holder state of this subscriber detail history.
     *
     * @param creditHolderState the credit holder state of this subscriber detail history
     */
    @Override
    public void setCreditHolderState(String creditHolderState)
    {
        model.setCreditHolderState(creditHolderState);
    }


    /**
     * Sets the custom date1 of this subscriber detail history.
     *
     * @param customDate1 the custom date1 of this subscriber detail history
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this subscriber detail history.
     *
     * @param customDate2 the custom date2 of this subscriber detail history
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this subscriber detail history.
     *
     * @param customDate3 the custom date3 of this subscriber detail history
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this subscriber detail history.
     *
     * @param customDate4 the custom date4 of this subscriber detail history
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this subscriber detail history.
     *
     * @param customDate5 the custom date5 of this subscriber detail history
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the custom info1 of this subscriber detail history.
     *
     * @param customInfo1 the custom info1 of this subscriber detail history
     */
    @Override
    public void setCustomInfo1(String customInfo1)
    {
        model.setCustomInfo1(customInfo1);
    }


    /**
     * Sets the custom info10 of this subscriber detail history.
     *
     * @param customInfo10 the custom info10 of this subscriber detail history
     */
    @Override
    public void setCustomInfo10(String customInfo10)
    {
        model.setCustomInfo10(customInfo10);
    }


    /**
     * Sets the custom info11 of this subscriber detail history.
     *
     * @param customInfo11 the custom info11 of this subscriber detail history
     */
    @Override
    public void setCustomInfo11(String customInfo11)
    {
        model.setCustomInfo11(customInfo11);
    }


    /**
     * Sets the custom info12 of this subscriber detail history.
     *
     * @param customInfo12 the custom info12 of this subscriber detail history
     */
    @Override
    public void setCustomInfo12(String customInfo12)
    {
        model.setCustomInfo12(customInfo12);
    }


    /**
     * Sets the custom info13 of this subscriber detail history.
     *
     * @param customInfo13 the custom info13 of this subscriber detail history
     */
    @Override
    public void setCustomInfo13(String customInfo13)
    {
        model.setCustomInfo13(customInfo13);
    }


    /**
     * Sets the custom info14 of this subscriber detail history.
     *
     * @param customInfo14 the custom info14 of this subscriber detail history
     */
    @Override
    public void setCustomInfo14(String customInfo14)
    {
        model.setCustomInfo14(customInfo14);
    }


    /**
     * Sets the custom info15 of this subscriber detail history.
     *
     * @param customInfo15 the custom info15 of this subscriber detail history
     */
    @Override
    public void setCustomInfo15(String customInfo15)
    {
        model.setCustomInfo15(customInfo15);
    }


    /**
     * Sets the custom info16 of this subscriber detail history.
     *
     * @param customInfo16 the custom info16 of this subscriber detail history
     */
    @Override
    public void setCustomInfo16(String customInfo16)
    {
        model.setCustomInfo16(customInfo16);
    }


    /**
     * Sets the custom info17 of this subscriber detail history.
     *
     * @param customInfo17 the custom info17 of this subscriber detail history
     */
    @Override
    public void setCustomInfo17(String customInfo17)
    {
        model.setCustomInfo17(customInfo17);
    }


    /**
     * Sets the custom info18 of this subscriber detail history.
     *
     * @param customInfo18 the custom info18 of this subscriber detail history
     */
    @Override
    public void setCustomInfo18(String customInfo18)
    {
        model.setCustomInfo18(customInfo18);
    }


    /**
     * Sets the custom info19 of this subscriber detail history.
     *
     * @param customInfo19 the custom info19 of this subscriber detail history
     */
    @Override
    public void setCustomInfo19(String customInfo19)
    {
        model.setCustomInfo19(customInfo19);
    }


    /**
     * Sets the custom info2 of this subscriber detail history.
     *
     * @param customInfo2 the custom info2 of this subscriber detail history
     */
    @Override
    public void setCustomInfo2(String customInfo2)
    {
        model.setCustomInfo2(customInfo2);
    }


    /**
     * Sets the custom info20 of this subscriber detail history.
     *
     * @param customInfo20 the custom info20 of this subscriber detail history
     */
    @Override
    public void setCustomInfo20(String customInfo20)
    {
        model.setCustomInfo20(customInfo20);
    }


    /**
     * Sets the custom info21 of this subscriber detail history.
     *
     * @param customInfo21 the custom info21 of this subscriber detail history
     */
    @Override
    public void setCustomInfo21(String customInfo21)
    {
        model.setCustomInfo21(customInfo21);
    }


    /**
     * Sets the custom info22 of this subscriber detail history.
     *
     * @param customInfo22 the custom info22 of this subscriber detail history
     */
    @Override
    public void setCustomInfo22(String customInfo22)
    {
        model.setCustomInfo22(customInfo22);
    }


    /**
     * Sets the custom info23 of this subscriber detail history.
     *
     * @param customInfo23 the custom info23 of this subscriber detail history
     */
    @Override
    public void setCustomInfo23(String customInfo23)
    {
        model.setCustomInfo23(customInfo23);
    }


    /**
     * Sets the custom info24 of this subscriber detail history.
     *
     * @param customInfo24 the custom info24 of this subscriber detail history
     */
    @Override
    public void setCustomInfo24(String customInfo24)
    {
        model.setCustomInfo24(customInfo24);
    }


    /**
     * Sets the custom info25 of this subscriber detail history.
     *
     * @param customInfo25 the custom info25 of this subscriber detail history
     */
    @Override
    public void setCustomInfo25(String customInfo25)
    {
        model.setCustomInfo25(customInfo25);
    }


    /**
     * Sets the custom info26 of this subscriber detail history.
     *
     * @param customInfo26 the custom info26 of this subscriber detail history
     */
    @Override
    public void setCustomInfo26(String customInfo26)
    {
        model.setCustomInfo26(customInfo26);
    }


    /**
     * Sets the custom info27 of this subscriber detail history.
     *
     * @param customInfo27 the custom info27 of this subscriber detail history
     */
    @Override
    public void setCustomInfo27(String customInfo27)
    {
        model.setCustomInfo27(customInfo27);
    }


    /**
     * Sets the custom info28 of this subscriber detail history.
     *
     * @param customInfo28 the custom info28 of this subscriber detail history
     */
    @Override
    public void setCustomInfo28(String customInfo28)
    {
        model.setCustomInfo28(customInfo28);
    }


    /**
     * Sets the custom info29 of this subscriber detail history.
     *
     * @param customInfo29 the custom info29 of this subscriber detail history
     */
    @Override
    public void setCustomInfo29(String customInfo29)
    {
        model.setCustomInfo29(customInfo29);
    }


    /**
     * Sets the custom info3 of this subscriber detail history.
     *
     * @param customInfo3 the custom info3 of this subscriber detail history
     */
    @Override
    public void setCustomInfo3(String customInfo3)
    {
        model.setCustomInfo3(customInfo3);
    }


    /**
     * Sets the custom info30 of this subscriber detail history.
     *
     * @param customInfo30 the custom info30 of this subscriber detail history
     */
    @Override
    public void setCustomInfo30(String customInfo30)
    {
        model.setCustomInfo30(customInfo30);
    }


    /**
     * Sets the custom info4 of this subscriber detail history.
     *
     * @param customInfo4 the custom info4 of this subscriber detail history
     */
    @Override
    public void setCustomInfo4(String customInfo4)
    {
        model.setCustomInfo4(customInfo4);
    }


    /**
     * Sets the custom info5 of this subscriber detail history.
     *
     * @param customInfo5 the custom info5 of this subscriber detail history
     */
    @Override
    public void setCustomInfo5(String customInfo5)
    {
        model.setCustomInfo5(customInfo5);
    }


    /**
     * Sets the custom info6 of this subscriber detail history.
     *
     * @param customInfo6 the custom info6 of this subscriber detail history
     */
    @Override
    public void setCustomInfo6(String customInfo6)
    {
        model.setCustomInfo6(customInfo6);
    }


    /**
     * Sets the custom info7 of this subscriber detail history.
     *
     * @param customInfo7 the custom info7 of this subscriber detail history
     */
    @Override
    public void setCustomInfo7(String customInfo7)
    {
        model.setCustomInfo7(customInfo7);
    }


    /**
     * Sets the custom info8 of this subscriber detail history.
     *
     * @param customInfo8 the custom info8 of this subscriber detail history
     */
    @Override
    public void setCustomInfo8(String customInfo8)
    {
        model.setCustomInfo8(customInfo8);
    }


    /**
     * Sets the custom info9 of this subscriber detail history.
     *
     * @param customInfo9 the custom info9 of this subscriber detail history
     */
    @Override
    public void setCustomInfo9(String customInfo9)
    {
        model.setCustomInfo9(customInfo9);
    }


    /**
     * Sets the date of birth of this subscriber detail history.
     *
     * @param dateOfBirth the date of birth of this subscriber detail history
     */
    @Override
    public void setDateOfBirth(Date dateOfBirth)
    {
        model.setDateOfBirth(dateOfBirth);
    }


    /**
     * Sets the email of this subscriber detail history.
     *
     * @param email the email of this subscriber detail history
     */
    @Override
    public void setEmail(String email)
    {
        model.setEmail(email);
    }


    /**
     * Sets the fax home of this subscriber detail history.
     *
     * @param faxHome the fax home of this subscriber detail history
     */
    @Override
    public void setFaxHome(String faxHome)
    {
        model.setFaxHome(faxHome);
    }


    /**
     * Sets the first name of this subscriber detail history.
     *
     * @param firstName the first name of this subscriber detail history
     */
    @Override
    public void setFirstName(String firstName)
    {
        model.setFirstName(firstName);
    }


    /**
     * Sets the gender of this subscriber detail history.
     *
     * @param gender the gender of this subscriber detail history
     */
    @Override
    public void setGender(int gender)
    {
        model.setGender(gender);
    }


    /**
     * Sets the history date of this subscriber detail history.
     *
     * @param historyDate the history date of this subscriber detail history
     */
    @Override
    public void setHistoryDate(Date historyDate)
    {
        model.setHistoryDate(historyDate);
    }


    /**
     * Sets the invoice preference of this subscriber detail history.
     *
     * @param invoicePreference the invoice preference of this subscriber detail history
     */
    @Override
    public void setInvoicePreference(int invoicePreference)
    {
        model.setInvoicePreference(invoicePreference);
    }


    /**
     * Sets whether this subscriber detail history is is auto debit enabled.
     *
     * @param isAutoDebitEnabled the is auto debit enabled of this subscriber detail
     *            history
     */
    @Override
    public void setIsAutoDebitEnabled(boolean isAutoDebitEnabled)
    {
        model.setIsAutoDebitEnabled(isAutoDebitEnabled);
    }


    /**
     * Sets whether this subscriber detail history is is mbr.
     *
     * @param isMbr the is mbr of this subscriber detail history
     */
    @Override
    public void setIsMbr(boolean isMbr)
    {
        model.setIsMbr(isMbr);
    }


    /**
     * Sets the language of this subscriber detail history.
     *
     * @param language the language of this subscriber detail history
     */
    @Override
    public void setLanguage(String language)
    {
        model.setLanguage(language);
    }


    /**
     * Sets the last modify of this subscriber detail history.
     *
     * @param lastModify the last modify of this subscriber detail history
     */
    @Override
    public void setLastModify(Date lastModify)
    {
        model.setLastModify(lastModify);
    }


    /**
     * Sets the last name of this subscriber detail history.
     *
     * @param lastName the last name of this subscriber detail history
     */
    @Override
    public void setLastName(String lastName)
    {
        model.setLastName(lastName);
    }


    /**
     * Sets the last renewal date of this subscriber detail history.
     *
     * @param lastRenewalDate the last renewal date of this subscriber detail history
     */
    @Override
    public void setLastRenewalDate(Date lastRenewalDate)
    {
        model.setLastRenewalDate(lastRenewalDate);
    }


    /**
     * Sets the lastselfcarelogin of this subscriber detail history.
     *
     * @param lastselfcarelogin the lastselfcarelogin of this subscriber detail history
     */
    @Override
    public void setLastselfcarelogin(Date lastselfcarelogin)
    {
        model.setLastselfcarelogin(lastselfcarelogin);
    }


    /**
     * Sets the mbr user index of this subscriber detail history.
     *
     * @param mbrUserIndex the mbr user index of this subscriber detail history
     */
    @Override
    public void setMbrUserIndex(Integer mbrUserIndex)
    {
        model.setMbrUserIndex(mbrUserIndex);
    }


    /**
     * Sets the middle name of this subscriber detail history.
     *
     * @param middleName the middle name of this subscriber detail history
     */
    @Override
    public void setMiddleName(String middleName)
    {
        model.setMiddleName(middleName);
    }


    /**
     * Sets the mobile of this subscriber detail history.
     *
     * @param mobile the mobile of this subscriber detail history
     */
    @Override
    public void setMobile(String mobile)
    {
        model.setMobile(mobile);
    }


    /**
     * Sets the new plan index of this subscriber detail history.
     *
     * @param newPlanIndex the new plan index of this subscriber detail history
     */
    @Override
    public void setNewPlanIndex(int newPlanIndex)
    {
        model.setNewPlanIndex(newPlanIndex);
    }


    /**
     * Sets the new user of this subscriber detail history.
     *
     * @param newUser the new user of this subscriber detail history
     */
    @Override
    public void setNewUser(int newUser)
    {
        model.setNewUser(newUser);
    }


    /**
     * Sets the new user bill of this subscriber detail history.
     *
     * @param newUserBill the new user bill of this subscriber detail history
     */
    @Override
    public void setNewUserBill(int newUserBill)
    {
        model.setNewUserBill(newUserBill);
    }


    /**
     * Sets the on expire action of this subscriber detail history.
     *
     * @param onExpireAction the on expire action of this subscriber detail history
     */
    @Override
    public void setOnExpireAction(int onExpireAction)
    {
        model.setOnExpireAction(onExpireAction);
    }


    /**
     * Sets the payment gateway customer ID of this subscriber detail history.
     *
     * @param paymentGatewayCustomerId the payment gateway customer ID of this subscriber
     *            detail history
     */
    @Override
    public void setPaymentGatewayCustomerId(String paymentGatewayCustomerId)
    {
        model.setPaymentGatewayCustomerId(paymentGatewayCustomerId);
    }


    /**
     * Sets the payment gateway index of this subscriber detail history.
     *
     * @param paymentGatewayIndex the payment gateway index of this subscriber detail
     *            history
     */
    @Override
    public void setPaymentGatewayIndex(String paymentGatewayIndex)
    {
        model.setPaymentGatewayIndex(paymentGatewayIndex);
    }


    /**
     * Sets the payment gateway token ID of this subscriber detail history.
     *
     * @param paymentGatewayTokenId the payment gateway token ID of this subscriber detail
     *            history
     */
    @Override
    public void setPaymentGatewayTokenId(String paymentGatewayTokenId)
    {
        model.setPaymentGatewayTokenId(paymentGatewayTokenId);
    }


    /**
     * Sets the payment method of this subscriber detail history.
     *
     * @param paymentMethod the payment method of this subscriber detail history
     */
    @Override
    public void setPaymentMethod(int paymentMethod)
    {
        model.setPaymentMethod(paymentMethod);
    }


    /**
     * Sets the payment responsible of this subscriber detail history.
     *
     * @param paymentResponsible the payment responsible of this subscriber detail history
     */
    @Override
    public void setPaymentResponsible(int paymentResponsible)
    {
        model.setPaymentResponsible(paymentResponsible);
    }


    /**
     * Sets the payment transaction identifier of this subscriber detail history.
     *
     * @param paymentTransactionIdentifier the payment transaction identifier of this
     *            subscriber detail history
     */
    @Override
    public void setPaymentTransactionIdentifier(String paymentTransactionIdentifier)
    {
        model.setPaymentTransactionIdentifier(paymentTransactionIdentifier);
    }


    /**
     * Sets the phone fax of this subscriber detail history.
     *
     * @param phoneFax the phone fax of this subscriber detail history
     */
    @Override
    public void setPhoneFax(String phoneFax)
    {
        model.setPhoneFax(phoneFax);
    }


    /**
     * Sets the phone home of this subscriber detail history.
     *
     * @param phoneHome the phone home of this subscriber detail history
     */
    @Override
    public void setPhoneHome(String phoneHome)
    {
        model.setPhoneHome(phoneHome);
    }


    /**
     * Sets the phone work of this subscriber detail history.
     *
     * @param phoneWork the phone work of this subscriber detail history
     */
    @Override
    public void setPhoneWork(String phoneWork)
    {
        model.setPhoneWork(phoneWork);
    }


    /**
     * Sets the preferred currency of this subscriber detail history.
     *
     * @param preferredCurrency the preferred currency of this subscriber detail history
     */
    @Override
    public void setPreferredCurrency(String preferredCurrency)
    {
        model.setPreferredCurrency(preferredCurrency);
    }


    /**
     * Sets the primary key of this subscriber detail history.
     *
     * @param primaryKey the primary key of this subscriber detail history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the salutation of this subscriber detail history.
     *
     * @param salutation the salutation of this subscriber detail history
     */
    @Override
    public void setSalutation(String salutation)
    {
        model.setSalutation(salutation);
    }


    /**
     * Sets the security answer of this subscriber detail history.
     *
     * @param securityAnswer the security answer of this subscriber detail history
     */
    @Override
    public void setSecurityAnswer(String securityAnswer)
    {
        model.setSecurityAnswer(securityAnswer);
    }


    /**
     * Sets the security question of this subscriber detail history.
     *
     * @param securityQuestion the security question of this subscriber detail history
     */
    @Override
    public void setSecurityQuestion(String securityQuestion)
    {
        model.setSecurityQuestion(securityQuestion);
    }


    /**
     * Sets the shippingaddress1 of this subscriber detail history.
     *
     * @param shippingaddress1 the shippingaddress1 of this subscriber detail history
     */
    @Override
    public void setShippingaddress1(String shippingaddress1)
    {
        model.setShippingaddress1(shippingaddress1);
    }


    /**
     * Sets the shippingaddress2 of this subscriber detail history.
     *
     * @param shippingaddress2 the shippingaddress2 of this subscriber detail history
     */
    @Override
    public void setShippingaddress2(String shippingaddress2)
    {
        model.setShippingaddress2(shippingaddress2);
    }


    /**
     * Sets the shippingcity of this subscriber detail history.
     *
     * @param shippingcity the shippingcity of this subscriber detail history
     */
    @Override
    public void setShippingcity(String shippingcity)
    {
        model.setShippingcity(shippingcity);
    }


    /**
     * Sets the shippingcountry of this subscriber detail history.
     *
     * @param shippingcountry the shippingcountry of this subscriber detail history
     */
    @Override
    public void setShippingcountry(String shippingcountry)
    {
        model.setShippingcountry(shippingcountry);
    }


    /**
     * Sets the shippingstate of this subscriber detail history.
     *
     * @param shippingstate the shippingstate of this subscriber detail history
     */
    @Override
    public void setShippingstate(String shippingstate)
    {
        model.setShippingstate(shippingstate);
    }


    /**
     * Sets the shippingzip of this subscriber detail history.
     *
     * @param shippingzip the shippingzip of this subscriber detail history
     */
    @Override
    public void setShippingzip(String shippingzip)
    {
        model.setShippingzip(shippingzip);
    }


    /**
     * Sets the state of this subscriber detail history.
     *
     * @param state the state of this subscriber detail history
     */
    @Override
    public void setState(String state)
    {
        model.setState(state);
    }


    /**
     * Sets the tags of this subscriber detail history.
     *
     * @param tags the tags of this subscriber detail history
     */
    @Override
    public void setTags(String tags)
    {
        model.setTags(tags);
    }


    /**
     * Sets the tax exemption code of this subscriber detail history.
     *
     * @param taxExemptionCode the tax exemption code of this subscriber detail history
     */
    @Override
    public void setTaxExemptionCode(String taxExemptionCode)
    {
        model.setTaxExemptionCode(taxExemptionCode);
    }


    /**
     * Sets the tax type of this subscriber detail history.
     *
     * @param taxType the tax type of this subscriber detail history
     */
    @Override
    public void setTaxType(int taxType)
    {
        model.setTaxType(taxType);
    }


    /**
     * Sets the token of this subscriber detail history.
     *
     * @param token the token of this subscriber detail history
     */
    @Override
    public void setToken(String token)
    {
        model.setToken(token);
    }


    /**
     * Sets the transfer currency type of this subscriber detail history.
     *
     * @param transferCurrencyType the transfer currency type of this subscriber detail
     *            history
     */
    @Override
    public void setTransferCurrencyType(String transferCurrencyType)
    {
        model.setTransferCurrencyType(transferCurrencyType);
    }


    /**
     * Sets the user category of this subscriber detail history.
     *
     * @param userCategory the user category of this subscriber detail history
     */
    @Override
    public void setUserCategory(String userCategory)
    {
        model.setUserCategory(userCategory);
    }


    /**
     * Sets the user fields update for of this subscriber detail history.
     *
     * @param userFieldsUpdateFor the user fields update for of this subscriber detail
     *            history
     */
    @Override
    public void setUserFieldsUpdateFor(String userFieldsUpdateFor)
    {
        model.setUserFieldsUpdateFor(userFieldsUpdateFor);
    }


    /**
     * Sets the user identification no of this subscriber detail history.
     *
     * @param userIdentificationNo the user identification no of this subscriber detail
     *            history
     */
    @Override
    public void setUserIdentificationNo(String userIdentificationNo)
    {
        model.setUserIdentificationNo(userIdentificationNo);
    }


    /**
     * Sets the user index of this subscriber detail history.
     *
     * @param userIndex the user index of this subscriber detail history
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    /**
     * Sets the user sub category of this subscriber detail history.
     *
     * @param userSubCategory the user sub category of this subscriber detail history
     */
    @Override
    public void setUserSubCategory(String userSubCategory)
    {
        model.setUserSubCategory(userSubCategory);
    }


    /**
     * Sets the zip of this subscriber detail history.
     *
     * @param zip the zip of this subscriber detail history
     */
    @Override
    public void setZip(String zip)
    {
        model.setZip(zip);
    }


    @Override
    protected SubscriberDetailHistoryWrapper wrap(SubscriberDetailHistory subscriberDetailHistory)
    {
        return new SubscriberDetailHistoryWrapper(subscriberDetailHistory);
    }
}