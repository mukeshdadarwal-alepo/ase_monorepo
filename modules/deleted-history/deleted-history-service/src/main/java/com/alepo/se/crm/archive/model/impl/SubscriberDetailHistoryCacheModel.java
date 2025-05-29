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
package com.alepo.se.crm.archive.model.impl;

import com.alepo.se.crm.archive.model.SubscriberDetailHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SubscriberDetailHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriberDetailHistoryCacheModel implements CacheModel<SubscriberDetailHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriberDetailHistoryCacheModel))
        {
            return false;
        }
        SubscriberDetailHistoryCacheModel subscriberDetailHistoryCacheModel = (SubscriberDetailHistoryCacheModel) object;
        if (userIndex == subscriberDetailHistoryCacheModel.userIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, userIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(221);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", historyDate=");
        sb.append(historyDate);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", firstName=");
        sb.append(firstName);
        sb.append(", middleName=");
        sb.append(middleName);
        sb.append(", lastName=");
        sb.append(lastName);
        sb.append(", company=");
        sb.append(company);
        sb.append(", address1=");
        sb.append(address1);
        sb.append(", address2=");
        sb.append(address2);
        sb.append(", city=");
        sb.append(city);
        sb.append(", state=");
        sb.append(state);
        sb.append(", country=");
        sb.append(country);
        sb.append(", zip=");
        sb.append(zip);
        sb.append(", phoneHome=");
        sb.append(phoneHome);
        sb.append(", phoneWork=");
        sb.append(phoneWork);
        sb.append(", phoneFax=");
        sb.append(phoneFax);
        sb.append(", email=");
        sb.append(email);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", lastModify=");
        sb.append(lastModify);
        sb.append(", newUser=");
        sb.append(newUser);
        sb.append(", taxType=");
        sb.append(taxType);
        sb.append(", creditCardType=");
        sb.append(creditCardType);
        sb.append(", creditCardNumber=");
        sb.append(creditCardNumber);
        sb.append(", ccEncryptionMethod=");
        sb.append(ccEncryptionMethod);
        sb.append(", creditExpiration=");
        sb.append(creditExpiration);
        sb.append(", creditHolderName=");
        sb.append(creditHolderName);
        sb.append(", creditHolderAddress=");
        sb.append(creditHolderAddress);
        sb.append(", creditHolderCity=");
        sb.append(creditHolderCity);
        sb.append(", creditHolderState=");
        sb.append(creditHolderState);
        sb.append(", creditHolderCountry=");
        sb.append(creditHolderCountry);
        sb.append(", creditHolderCityZip=");
        sb.append(creditHolderCityZip);
        sb.append(", customInfo1=");
        sb.append(customInfo1);
        sb.append(", customInfo2=");
        sb.append(customInfo2);
        sb.append(", customInfo3=");
        sb.append(customInfo3);
        sb.append(", customInfo4=");
        sb.append(customInfo4);
        sb.append(", customInfo5=");
        sb.append(customInfo5);
        sb.append(", customInfo6=");
        sb.append(customInfo6);
        sb.append(", customInfo7=");
        sb.append(customInfo7);
        sb.append(", customInfo8=");
        sb.append(customInfo8);
        sb.append(", customInfo9=");
        sb.append(customInfo9);
        sb.append(", customInfo10=");
        sb.append(customInfo10);
        sb.append(", customInfo11=");
        sb.append(customInfo11);
        sb.append(", customInfo12=");
        sb.append(customInfo12);
        sb.append(", customInfo13=");
        sb.append(customInfo13);
        sb.append(", customInfo14=");
        sb.append(customInfo14);
        sb.append(", customInfo15=");
        sb.append(customInfo15);
        sb.append(", customInfo16=");
        sb.append(customInfo16);
        sb.append(", customInfo17=");
        sb.append(customInfo17);
        sb.append(", customInfo18=");
        sb.append(customInfo18);
        sb.append(", customInfo19=");
        sb.append(customInfo19);
        sb.append(", customInfo20=");
        sb.append(customInfo20);
        sb.append(", customInfo21=");
        sb.append(customInfo21);
        sb.append(", customInfo22=");
        sb.append(customInfo22);
        sb.append(", customInfo23=");
        sb.append(customInfo23);
        sb.append(", customInfo24=");
        sb.append(customInfo24);
        sb.append(", customInfo25=");
        sb.append(customInfo25);
        sb.append(", customInfo26=");
        sb.append(customInfo26);
        sb.append(", customInfo27=");
        sb.append(customInfo27);
        sb.append(", customInfo28=");
        sb.append(customInfo28);
        sb.append(", customInfo29=");
        sb.append(customInfo29);
        sb.append(", customInfo30=");
        sb.append(customInfo30);
        sb.append(", comments=");
        sb.append(comments);
        sb.append(", onExpireAction=");
        sb.append(onExpireAction);
        sb.append(", newUserBill=");
        sb.append(newUserBill);
        sb.append(", mbrUserIndex=");
        sb.append(mbrUserIndex);
        sb.append(", isMbr=");
        sb.append(isMbr);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", paymentMethod=");
        sb.append(paymentMethod);
        sb.append(", token=");
        sb.append(token);
        sb.append(", bankName=");
        sb.append(bankName);
        sb.append(", bankAddress=");
        sb.append(bankAddress);
        sb.append(", bankAccountName=");
        sb.append(bankAccountName);
        sb.append(", bankAccountNumber=");
        sb.append(bankAccountNumber);
        sb.append(", transferCurrencyType=");
        sb.append(transferCurrencyType);
        sb.append(", newPlanIndex=");
        sb.append(newPlanIndex);
        sb.append(", language=");
        sb.append(language);
        sb.append(", preferredCurrency=");
        sb.append(preferredCurrency);
        sb.append(", userCategory=");
        sb.append(userCategory);
        sb.append(", userSubCategory=");
        sb.append(userSubCategory);
        sb.append(", userIdentificationNo=");
        sb.append(userIdentificationNo);
        sb.append(", mobile=");
        sb.append(mobile);
        sb.append(", securityQuestion=");
        sb.append(securityQuestion);
        sb.append(", securityAnswer=");
        sb.append(securityAnswer);
        sb.append(", faxHome=");
        sb.append(faxHome);
        sb.append(", salutation=");
        sb.append(salutation);
        sb.append(", dateOfBirth=");
        sb.append(dateOfBirth);
        sb.append(", gender=");
        sb.append(gender);
        sb.append(", userFieldsUpdateFor=");
        sb.append(userFieldsUpdateFor);
        sb.append(", lastselfcarelogin=");
        sb.append(lastselfcarelogin);
        sb.append(", paymentResponsible=");
        sb.append(paymentResponsible);
        sb.append(", lastRenewalDate=");
        sb.append(lastRenewalDate);
        sb.append(", customDate1=");
        sb.append(customDate1);
        sb.append(", customDate2=");
        sb.append(customDate2);
        sb.append(", customDate3=");
        sb.append(customDate3);
        sb.append(", customDate4=");
        sb.append(customDate4);
        sb.append(", customDate5=");
        sb.append(customDate5);
        sb.append(", invoicePreference=");
        sb.append(invoicePreference);
        sb.append(", shippingaddress1=");
        sb.append(shippingaddress1);
        sb.append(", shippingaddress2=");
        sb.append(shippingaddress2);
        sb.append(", shippingcity=");
        sb.append(shippingcity);
        sb.append(", shippingstate=");
        sb.append(shippingstate);
        sb.append(", shippingcountry=");
        sb.append(shippingcountry);
        sb.append(", shippingzip=");
        sb.append(shippingzip);
        sb.append(", tags=");
        sb.append(tags);
        sb.append(", taxExemptionCode=");
        sb.append(taxExemptionCode);
        sb.append(", paymentGatewayIndex=");
        sb.append(paymentGatewayIndex);
        sb.append(", isAutoDebitEnabled=");
        sb.append(isAutoDebitEnabled);
        sb.append(", paymentGatewayCustomerId=");
        sb.append(paymentGatewayCustomerId);
        sb.append(", paymentGatewayTokenId=");
        sb.append(paymentGatewayTokenId);
        sb.append(", paymentTransactionIdentifier=");
        sb.append(paymentTransactionIdentifier);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SubscriberDetailHistory toEntityModel()
    {
        SubscriberDetailHistoryImpl subscriberDetailHistoryImpl = new SubscriberDetailHistoryImpl();
        subscriberDetailHistoryImpl.setCompanyId(companyId);
        if (historyDate == Long.MIN_VALUE)
        {
            subscriberDetailHistoryImpl.setHistoryDate(null);
        }
        else
        {
            subscriberDetailHistoryImpl.setHistoryDate(new Date(historyDate));
        }
        subscriberDetailHistoryImpl.setUserIndex(userIndex);
        if (firstName == null)
        {
            subscriberDetailHistoryImpl.setFirstName("");
        }
        else
        {
            subscriberDetailHistoryImpl.setFirstName(firstName);
        }
        if (middleName == null)
        {
            subscriberDetailHistoryImpl.setMiddleName("");
        }
        else
        {
            subscriberDetailHistoryImpl.setMiddleName(middleName);
        }
        if (lastName == null)
        {
            subscriberDetailHistoryImpl.setLastName("");
        }
        else
        {
            subscriberDetailHistoryImpl.setLastName(lastName);
        }
        if (company == null)
        {
            subscriberDetailHistoryImpl.setCompany("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCompany(company);
        }
        if (address1 == null)
        {
            subscriberDetailHistoryImpl.setAddress1("");
        }
        else
        {
            subscriberDetailHistoryImpl.setAddress1(address1);
        }
        if (address2 == null)
        {
            subscriberDetailHistoryImpl.setAddress2("");
        }
        else
        {
            subscriberDetailHistoryImpl.setAddress2(address2);
        }
        if (city == null)
        {
            subscriberDetailHistoryImpl.setCity("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCity(city);
        }
        if (state == null)
        {
            subscriberDetailHistoryImpl.setState("");
        }
        else
        {
            subscriberDetailHistoryImpl.setState(state);
        }
        subscriberDetailHistoryImpl.setCountry(country);
        if (zip == null)
        {
            subscriberDetailHistoryImpl.setZip("");
        }
        else
        {
            subscriberDetailHistoryImpl.setZip(zip);
        }
        if (phoneHome == null)
        {
            subscriberDetailHistoryImpl.setPhoneHome("");
        }
        else
        {
            subscriberDetailHistoryImpl.setPhoneHome(phoneHome);
        }
        if (phoneWork == null)
        {
            subscriberDetailHistoryImpl.setPhoneWork("");
        }
        else
        {
            subscriberDetailHistoryImpl.setPhoneWork(phoneWork);
        }
        if (phoneFax == null)
        {
            subscriberDetailHistoryImpl.setPhoneFax("");
        }
        else
        {
            subscriberDetailHistoryImpl.setPhoneFax(phoneFax);
        }
        if (email == null)
        {
            subscriberDetailHistoryImpl.setEmail("");
        }
        else
        {
            subscriberDetailHistoryImpl.setEmail(email);
        }
        if (createDate == Long.MIN_VALUE)
        {
            subscriberDetailHistoryImpl.setCreateDate(null);
        }
        else
        {
            subscriberDetailHistoryImpl.setCreateDate(new Date(createDate));
        }
        if (lastModify == Long.MIN_VALUE)
        {
            subscriberDetailHistoryImpl.setLastModify(null);
        }
        else
        {
            subscriberDetailHistoryImpl.setLastModify(new Date(lastModify));
        }
        subscriberDetailHistoryImpl.setNewUser(newUser);
        subscriberDetailHistoryImpl.setTaxType(taxType);
        subscriberDetailHistoryImpl.setCreditCardType(creditCardType);
        if (creditCardNumber == null)
        {
            subscriberDetailHistoryImpl.setCreditCardNumber("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCreditCardNumber(creditCardNumber);
        }
        if (ccEncryptionMethod == null)
        {
            subscriberDetailHistoryImpl.setCcEncryptionMethod("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCcEncryptionMethod(ccEncryptionMethod);
        }
        subscriberDetailHistoryImpl.setCreditExpiration(creditExpiration);
        if (creditHolderName == null)
        {
            subscriberDetailHistoryImpl.setCreditHolderName("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCreditHolderName(creditHolderName);
        }
        if (creditHolderAddress == null)
        {
            subscriberDetailHistoryImpl.setCreditHolderAddress("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCreditHolderAddress(creditHolderAddress);
        }
        if (creditHolderCity == null)
        {
            subscriberDetailHistoryImpl.setCreditHolderCity("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCreditHolderCity(creditHolderCity);
        }
        if (creditHolderState == null)
        {
            subscriberDetailHistoryImpl.setCreditHolderState("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCreditHolderState(creditHolderState);
        }
        if (creditHolderCountry == null)
        {
            subscriberDetailHistoryImpl.setCreditHolderCountry("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCreditHolderCountry(creditHolderCountry);
        }
        if (creditHolderCityZip == null)
        {
            subscriberDetailHistoryImpl.setCreditHolderCityZip("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCreditHolderCityZip(creditHolderCityZip);
        }
        if (customInfo1 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo1("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo1(customInfo1);
        }
        if (customInfo2 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo2("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo2(customInfo2);
        }
        if (customInfo3 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo3("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo3(customInfo3);
        }
        if (customInfo4 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo4("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo4(customInfo4);
        }
        if (customInfo5 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo5("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo5(customInfo5);
        }
        if (customInfo6 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo6("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo6(customInfo6);
        }
        if (customInfo7 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo7("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo7(customInfo7);
        }
        if (customInfo8 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo8("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo8(customInfo8);
        }
        if (customInfo9 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo9("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo9(customInfo9);
        }
        if (customInfo10 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo10("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo10(customInfo10);
        }
        if (customInfo11 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo11("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo11(customInfo11);
        }
        if (customInfo12 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo12("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo12(customInfo12);
        }
        if (customInfo13 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo13("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo13(customInfo13);
        }
        if (customInfo14 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo14("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo14(customInfo14);
        }
        if (customInfo15 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo15("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo15(customInfo15);
        }
        if (customInfo16 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo16("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo16(customInfo16);
        }
        if (customInfo17 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo17("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo17(customInfo17);
        }
        if (customInfo18 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo18("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo18(customInfo18);
        }
        if (customInfo19 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo19("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo19(customInfo19);
        }
        if (customInfo20 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo20("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo20(customInfo20);
        }
        if (customInfo21 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo21("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo21(customInfo21);
        }
        if (customInfo22 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo22("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo22(customInfo22);
        }
        if (customInfo23 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo23("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo23(customInfo23);
        }
        if (customInfo24 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo24("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo24(customInfo24);
        }
        if (customInfo25 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo25("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo25(customInfo25);
        }
        if (customInfo26 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo26("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo26(customInfo26);
        }
        if (customInfo27 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo27("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo27(customInfo27);
        }
        if (customInfo28 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo28("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo28(customInfo28);
        }
        if (customInfo29 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo29("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo29(customInfo29);
        }
        if (customInfo30 == null)
        {
            subscriberDetailHistoryImpl.setCustomInfo30("");
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomInfo30(customInfo30);
        }
        if (comments == null)
        {
            subscriberDetailHistoryImpl.setComments("");
        }
        else
        {
            subscriberDetailHistoryImpl.setComments(comments);
        }
        subscriberDetailHistoryImpl.setOnExpireAction(onExpireAction);
        subscriberDetailHistoryImpl.setNewUserBill(newUserBill);
        subscriberDetailHistoryImpl.setMbrUserIndex(mbrUserIndex);
        subscriberDetailHistoryImpl.setIsMbr(isMbr);
        subscriberDetailHistoryImpl.setAffiliateIndex(affiliateIndex);
        subscriberDetailHistoryImpl.setPaymentMethod(paymentMethod);
        if (token == null)
        {
            subscriberDetailHistoryImpl.setToken("");
        }
        else
        {
            subscriberDetailHistoryImpl.setToken(token);
        }
        if (bankName == null)
        {
            subscriberDetailHistoryImpl.setBankName("");
        }
        else
        {
            subscriberDetailHistoryImpl.setBankName(bankName);
        }
        if (bankAddress == null)
        {
            subscriberDetailHistoryImpl.setBankAddress("");
        }
        else
        {
            subscriberDetailHistoryImpl.setBankAddress(bankAddress);
        }
        if (bankAccountName == null)
        {
            subscriberDetailHistoryImpl.setBankAccountName("");
        }
        else
        {
            subscriberDetailHistoryImpl.setBankAccountName(bankAccountName);
        }
        if (bankAccountNumber == null)
        {
            subscriberDetailHistoryImpl.setBankAccountNumber("");
        }
        else
        {
            subscriberDetailHistoryImpl.setBankAccountNumber(bankAccountNumber);
        }
        if (transferCurrencyType == null)
        {
            subscriberDetailHistoryImpl.setTransferCurrencyType("");
        }
        else
        {
            subscriberDetailHistoryImpl.setTransferCurrencyType(transferCurrencyType);
        }
        subscriberDetailHistoryImpl.setNewPlanIndex(newPlanIndex);
        if (language == null)
        {
            subscriberDetailHistoryImpl.setLanguage("");
        }
        else
        {
            subscriberDetailHistoryImpl.setLanguage(language);
        }
        if (preferredCurrency == null)
        {
            subscriberDetailHistoryImpl.setPreferredCurrency("");
        }
        else
        {
            subscriberDetailHistoryImpl.setPreferredCurrency(preferredCurrency);
        }
        if (userCategory == null)
        {
            subscriberDetailHistoryImpl.setUserCategory("");
        }
        else
        {
            subscriberDetailHistoryImpl.setUserCategory(userCategory);
        }
        if (userSubCategory == null)
        {
            subscriberDetailHistoryImpl.setUserSubCategory("");
        }
        else
        {
            subscriberDetailHistoryImpl.setUserSubCategory(userSubCategory);
        }
        if (userIdentificationNo == null)
        {
            subscriberDetailHistoryImpl.setUserIdentificationNo("");
        }
        else
        {
            subscriberDetailHistoryImpl.setUserIdentificationNo(userIdentificationNo);
        }
        if (mobile == null)
        {
            subscriberDetailHistoryImpl.setMobile("");
        }
        else
        {
            subscriberDetailHistoryImpl.setMobile(mobile);
        }
        if (securityQuestion == null)
        {
            subscriberDetailHistoryImpl.setSecurityQuestion("");
        }
        else
        {
            subscriberDetailHistoryImpl.setSecurityQuestion(securityQuestion);
        }
        if (securityAnswer == null)
        {
            subscriberDetailHistoryImpl.setSecurityAnswer("");
        }
        else
        {
            subscriberDetailHistoryImpl.setSecurityAnswer(securityAnswer);
        }
        if (faxHome == null)
        {
            subscriberDetailHistoryImpl.setFaxHome("");
        }
        else
        {
            subscriberDetailHistoryImpl.setFaxHome(faxHome);
        }
        if (salutation == null)
        {
            subscriberDetailHistoryImpl.setSalutation("");
        }
        else
        {
            subscriberDetailHistoryImpl.setSalutation(salutation);
        }
        if (dateOfBirth == Long.MIN_VALUE)
        {
            subscriberDetailHistoryImpl.setDateOfBirth(null);
        }
        else
        {
            subscriberDetailHistoryImpl.setDateOfBirth(new Date(dateOfBirth));
        }
        subscriberDetailHistoryImpl.setGender(gender);
        if (userFieldsUpdateFor == null)
        {
            subscriberDetailHistoryImpl.setUserFieldsUpdateFor("");
        }
        else
        {
            subscriberDetailHistoryImpl.setUserFieldsUpdateFor(userFieldsUpdateFor);
        }
        if (lastselfcarelogin == Long.MIN_VALUE)
        {
            subscriberDetailHistoryImpl.setLastselfcarelogin(null);
        }
        else
        {
            subscriberDetailHistoryImpl.setLastselfcarelogin(new Date(lastselfcarelogin));
        }
        subscriberDetailHistoryImpl.setPaymentResponsible(paymentResponsible);
        if (lastRenewalDate == Long.MIN_VALUE)
        {
            subscriberDetailHistoryImpl.setLastRenewalDate(null);
        }
        else
        {
            subscriberDetailHistoryImpl.setLastRenewalDate(new Date(lastRenewalDate));
        }
        if (customDate1 == Long.MIN_VALUE)
        {
            subscriberDetailHistoryImpl.setCustomDate1(null);
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            subscriberDetailHistoryImpl.setCustomDate2(null);
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            subscriberDetailHistoryImpl.setCustomDate3(null);
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            subscriberDetailHistoryImpl.setCustomDate4(null);
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            subscriberDetailHistoryImpl.setCustomDate5(null);
        }
        else
        {
            subscriberDetailHistoryImpl.setCustomDate5(new Date(customDate5));
        }
        subscriberDetailHistoryImpl.setInvoicePreference(invoicePreference);
        if (shippingaddress1 == null)
        {
            subscriberDetailHistoryImpl.setShippingaddress1("");
        }
        else
        {
            subscriberDetailHistoryImpl.setShippingaddress1(shippingaddress1);
        }
        if (shippingaddress2 == null)
        {
            subscriberDetailHistoryImpl.setShippingaddress2("");
        }
        else
        {
            subscriberDetailHistoryImpl.setShippingaddress2(shippingaddress2);
        }
        if (shippingcity == null)
        {
            subscriberDetailHistoryImpl.setShippingcity("");
        }
        else
        {
            subscriberDetailHistoryImpl.setShippingcity(shippingcity);
        }
        if (shippingstate == null)
        {
            subscriberDetailHistoryImpl.setShippingstate("");
        }
        else
        {
            subscriberDetailHistoryImpl.setShippingstate(shippingstate);
        }
        if (shippingcountry == null)
        {
            subscriberDetailHistoryImpl.setShippingcountry("");
        }
        else
        {
            subscriberDetailHistoryImpl.setShippingcountry(shippingcountry);
        }
        if (shippingzip == null)
        {
            subscriberDetailHistoryImpl.setShippingzip("");
        }
        else
        {
            subscriberDetailHistoryImpl.setShippingzip(shippingzip);
        }
        if (tags == null)
        {
            subscriberDetailHistoryImpl.setTags("");
        }
        else
        {
            subscriberDetailHistoryImpl.setTags(tags);
        }
        if (taxExemptionCode == null)
        {
            subscriberDetailHistoryImpl.setTaxExemptionCode("");
        }
        else
        {
            subscriberDetailHistoryImpl.setTaxExemptionCode(taxExemptionCode);
        }
        if (paymentGatewayIndex == null)
        {
            subscriberDetailHistoryImpl.setPaymentGatewayIndex("");
        }
        else
        {
            subscriberDetailHistoryImpl.setPaymentGatewayIndex(paymentGatewayIndex);
        }
        subscriberDetailHistoryImpl.setIsAutoDebitEnabled(isAutoDebitEnabled);
        if (paymentGatewayCustomerId == null)
        {
            subscriberDetailHistoryImpl.setPaymentGatewayCustomerId("");
        }
        else
        {
            subscriberDetailHistoryImpl.setPaymentGatewayCustomerId(paymentGatewayCustomerId);
        }
        if (paymentGatewayTokenId == null)
        {
            subscriberDetailHistoryImpl.setPaymentGatewayTokenId("");
        }
        else
        {
            subscriberDetailHistoryImpl.setPaymentGatewayTokenId(paymentGatewayTokenId);
        }
        if (paymentTransactionIdentifier == null)
        {
            subscriberDetailHistoryImpl.setPaymentTransactionIdentifier("");
        }
        else
        {
            subscriberDetailHistoryImpl.setPaymentTransactionIdentifier(paymentTransactionIdentifier);
        }
        subscriberDetailHistoryImpl.resetOriginalValues();
        return subscriberDetailHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        historyDate = objectInput.readLong();
        userIndex = objectInput.readLong();
        firstName = objectInput.readUTF();
        middleName = objectInput.readUTF();
        lastName = objectInput.readUTF();
        company = objectInput.readUTF();
        address1 = objectInput.readUTF();
        address2 = objectInput.readUTF();
        city = objectInput.readUTF();
        state = objectInput.readUTF();
        country = objectInput.readLong();
        zip = objectInput.readUTF();
        phoneHome = objectInput.readUTF();
        phoneWork = objectInput.readUTF();
        phoneFax = objectInput.readUTF();
        email = objectInput.readUTF();
        createDate = objectInput.readLong();
        lastModify = objectInput.readLong();
        newUser = objectInput.readInt();
        taxType = objectInput.readInt();
        creditCardType = objectInput.readInt();
        creditCardNumber = objectInput.readUTF();
        ccEncryptionMethod = objectInput.readUTF();
        creditExpiration = objectInput.readInt();
        creditHolderName = objectInput.readUTF();
        creditHolderAddress = objectInput.readUTF();
        creditHolderCity = objectInput.readUTF();
        creditHolderState = objectInput.readUTF();
        creditHolderCountry = objectInput.readUTF();
        creditHolderCityZip = objectInput.readUTF();
        customInfo1 = objectInput.readUTF();
        customInfo2 = objectInput.readUTF();
        customInfo3 = objectInput.readUTF();
        customInfo4 = objectInput.readUTF();
        customInfo5 = objectInput.readUTF();
        customInfo6 = objectInput.readUTF();
        customInfo7 = objectInput.readUTF();
        customInfo8 = objectInput.readUTF();
        customInfo9 = objectInput.readUTF();
        customInfo10 = objectInput.readUTF();
        customInfo11 = objectInput.readUTF();
        customInfo12 = objectInput.readUTF();
        customInfo13 = objectInput.readUTF();
        customInfo14 = objectInput.readUTF();
        customInfo15 = objectInput.readUTF();
        customInfo16 = objectInput.readUTF();
        customInfo17 = objectInput.readUTF();
        customInfo18 = objectInput.readUTF();
        customInfo19 = objectInput.readUTF();
        customInfo20 = objectInput.readUTF();
        customInfo21 = objectInput.readUTF();
        customInfo22 = objectInput.readUTF();
        customInfo23 = objectInput.readUTF();
        customInfo24 = objectInput.readUTF();
        customInfo25 = objectInput.readUTF();
        customInfo26 = objectInput.readUTF();
        customInfo27 = objectInput.readUTF();
        customInfo28 = objectInput.readUTF();
        customInfo29 = objectInput.readUTF();
        customInfo30 = objectInput.readUTF();
        comments = objectInput.readUTF();
        onExpireAction = objectInput.readInt();
        newUserBill = objectInput.readInt();
        mbrUserIndex = objectInput.readInt();
        isMbr = objectInput.readBoolean();
        affiliateIndex = objectInput.readInt();
        paymentMethod = objectInput.readInt();
        token = objectInput.readUTF();
        bankName = objectInput.readUTF();
        bankAddress = objectInput.readUTF();
        bankAccountName = objectInput.readUTF();
        bankAccountNumber = objectInput.readUTF();
        transferCurrencyType = objectInput.readUTF();
        newPlanIndex = objectInput.readInt();
        language = objectInput.readUTF();
        preferredCurrency = objectInput.readUTF();
        userCategory = objectInput.readUTF();
        userSubCategory = objectInput.readUTF();
        userIdentificationNo = objectInput.readUTF();
        mobile = objectInput.readUTF();
        securityQuestion = objectInput.readUTF();
        securityAnswer = objectInput.readUTF();
        faxHome = objectInput.readUTF();
        salutation = objectInput.readUTF();
        dateOfBirth = objectInput.readLong();
        gender = objectInput.readInt();
        userFieldsUpdateFor = objectInput.readUTF();
        lastselfcarelogin = objectInput.readLong();
        paymentResponsible = objectInput.readInt();
        lastRenewalDate = objectInput.readLong();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        customDate3 = objectInput.readLong();
        customDate4 = objectInput.readLong();
        customDate5 = objectInput.readLong();
        invoicePreference = objectInput.readInt();
        shippingaddress1 = objectInput.readUTF();
        shippingaddress2 = objectInput.readUTF();
        shippingcity = objectInput.readUTF();
        shippingstate = objectInput.readUTF();
        shippingcountry = objectInput.readUTF();
        shippingzip = objectInput.readUTF();
        tags = objectInput.readUTF();
        taxExemptionCode = objectInput.readUTF();
        paymentGatewayIndex = objectInput.readUTF();
        isAutoDebitEnabled = objectInput.readBoolean();
        paymentGatewayCustomerId = objectInput.readUTF();
        paymentGatewayTokenId = objectInput.readUTF();
        paymentTransactionIdentifier = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(historyDate);
        objectOutput.writeLong(userIndex);
        if (firstName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(firstName);
        }
        if (middleName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(middleName);
        }
        if (lastName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(lastName);
        }
        if (company == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(company);
        }
        if (address1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(address1);
        }
        if (address2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(address2);
        }
        if (city == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(city);
        }
        if (state == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(state);
        }
        objectOutput.writeLong(country);
        if (zip == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(zip);
        }
        if (phoneHome == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(phoneHome);
        }
        if (phoneWork == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(phoneWork);
        }
        if (phoneFax == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(phoneFax);
        }
        if (email == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(email);
        }
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(lastModify);
        objectOutput.writeInt(newUser);
        objectOutput.writeInt(taxType);
        objectOutput.writeInt(creditCardType);
        if (creditCardNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(creditCardNumber);
        }
        if (ccEncryptionMethod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ccEncryptionMethod);
        }
        objectOutput.writeInt(creditExpiration);
        if (creditHolderName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(creditHolderName);
        }
        if (creditHolderAddress == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(creditHolderAddress);
        }
        if (creditHolderCity == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(creditHolderCity);
        }
        if (creditHolderState == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(creditHolderState);
        }
        if (creditHolderCountry == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(creditHolderCountry);
        }
        if (creditHolderCityZip == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(creditHolderCityZip);
        }
        if (customInfo1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo1);
        }
        if (customInfo2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo2);
        }
        if (customInfo3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo3);
        }
        if (customInfo4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo4);
        }
        if (customInfo5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo5);
        }
        if (customInfo6 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo6);
        }
        if (customInfo7 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo7);
        }
        if (customInfo8 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo8);
        }
        if (customInfo9 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo9);
        }
        if (customInfo10 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo10);
        }
        if (customInfo11 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo11);
        }
        if (customInfo12 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo12);
        }
        if (customInfo13 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo13);
        }
        if (customInfo14 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo14);
        }
        if (customInfo15 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo15);
        }
        if (customInfo16 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo16);
        }
        if (customInfo17 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo17);
        }
        if (customInfo18 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo18);
        }
        if (customInfo19 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo19);
        }
        if (customInfo20 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo20);
        }
        if (customInfo21 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo21);
        }
        if (customInfo22 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo22);
        }
        if (customInfo23 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo23);
        }
        if (customInfo24 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo24);
        }
        if (customInfo25 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo25);
        }
        if (customInfo26 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo26);
        }
        if (customInfo27 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo27);
        }
        if (customInfo28 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo28);
        }
        if (customInfo29 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo29);
        }
        if (customInfo30 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo30);
        }
        if (comments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(comments);
        }
        objectOutput.writeInt(onExpireAction);
        objectOutput.writeInt(newUserBill);
        objectOutput.writeInt(mbrUserIndex);
        objectOutput.writeBoolean(isMbr);
        objectOutput.writeInt(affiliateIndex);
        objectOutput.writeInt(paymentMethod);
        if (token == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(token);
        }
        if (bankName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(bankName);
        }
        if (bankAddress == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(bankAddress);
        }
        if (bankAccountName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(bankAccountName);
        }
        if (bankAccountNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(bankAccountNumber);
        }
        if (transferCurrencyType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transferCurrencyType);
        }
        objectOutput.writeInt(newPlanIndex);
        if (language == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(language);
        }
        if (preferredCurrency == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(preferredCurrency);
        }
        if (userCategory == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userCategory);
        }
        if (userSubCategory == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userSubCategory);
        }
        if (userIdentificationNo == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userIdentificationNo);
        }
        if (mobile == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(mobile);
        }
        if (securityQuestion == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(securityQuestion);
        }
        if (securityAnswer == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(securityAnswer);
        }
        if (faxHome == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(faxHome);
        }
        if (salutation == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(salutation);
        }
        objectOutput.writeLong(dateOfBirth);
        objectOutput.writeInt(gender);
        if (userFieldsUpdateFor == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userFieldsUpdateFor);
        }
        objectOutput.writeLong(lastselfcarelogin);
        objectOutput.writeInt(paymentResponsible);
        objectOutput.writeLong(lastRenewalDate);
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeLong(customDate3);
        objectOutput.writeLong(customDate4);
        objectOutput.writeLong(customDate5);
        objectOutput.writeInt(invoicePreference);
        if (shippingaddress1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(shippingaddress1);
        }
        if (shippingaddress2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(shippingaddress2);
        }
        if (shippingcity == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(shippingcity);
        }
        if (shippingstate == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(shippingstate);
        }
        if (shippingcountry == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(shippingcountry);
        }
        if (shippingzip == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(shippingzip);
        }
        if (tags == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(tags);
        }
        if (taxExemptionCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(taxExemptionCode);
        }
        if (paymentGatewayIndex == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentGatewayIndex);
        }
        objectOutput.writeBoolean(isAutoDebitEnabled);
        if (paymentGatewayCustomerId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentGatewayCustomerId);
        }
        if (paymentGatewayTokenId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentGatewayTokenId);
        }
        if (paymentTransactionIdentifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentTransactionIdentifier);
        }
    }

    public long companyId;
    public long historyDate;
    public long userIndex;
    public String firstName;
    public String middleName;
    public String lastName;
    public String company;
    public String address1;
    public String address2;
    public String city;
    public String state;
    public long country;
    public String zip;
    public String phoneHome;
    public String phoneWork;
    public String phoneFax;
    public String email;
    public long createDate;
    public long lastModify;
    public int newUser;
    public int taxType;
    public int creditCardType;
    public String creditCardNumber;
    public String ccEncryptionMethod;
    public int creditExpiration;
    public String creditHolderName;
    public String creditHolderAddress;
    public String creditHolderCity;
    public String creditHolderState;
    public String creditHolderCountry;
    public String creditHolderCityZip;
    public String customInfo1;
    public String customInfo2;
    public String customInfo3;
    public String customInfo4;
    public String customInfo5;
    public String customInfo6;
    public String customInfo7;
    public String customInfo8;
    public String customInfo9;
    public String customInfo10;
    public String customInfo11;
    public String customInfo12;
    public String customInfo13;
    public String customInfo14;
    public String customInfo15;
    public String customInfo16;
    public String customInfo17;
    public String customInfo18;
    public String customInfo19;
    public String customInfo20;
    public String customInfo21;
    public String customInfo22;
    public String customInfo23;
    public String customInfo24;
    public String customInfo25;
    public String customInfo26;
    public String customInfo27;
    public String customInfo28;
    public String customInfo29;
    public String customInfo30;
    public String comments;
    public int onExpireAction;
    public int newUserBill;
    public int mbrUserIndex;
    public boolean isMbr;
    public int affiliateIndex;
    public int paymentMethod;
    public String token;
    public String bankName;
    public String bankAddress;
    public String bankAccountName;
    public String bankAccountNumber;
    public String transferCurrencyType;
    public int newPlanIndex;
    public String language;
    public String preferredCurrency;
    public String userCategory;
    public String userSubCategory;
    public String userIdentificationNo;
    public String mobile;
    public String securityQuestion;
    public String securityAnswer;
    public String faxHome;
    public String salutation;
    public long dateOfBirth;
    public int gender;
    public String userFieldsUpdateFor;
    public long lastselfcarelogin;
    public int paymentResponsible;
    public long lastRenewalDate;
    public long customDate1;
    public long customDate2;
    public long customDate3;
    public long customDate4;
    public long customDate5;
    public int invoicePreference;
    public String shippingaddress1;
    public String shippingaddress2;
    public String shippingcity;
    public String shippingstate;
    public String shippingcountry;
    public String shippingzip;
    public String tags;
    public String taxExemptionCode;
    public String paymentGatewayIndex;
    public boolean isAutoDebitEnabled;
    public String paymentGatewayCustomerId;
    public String paymentGatewayTokenId;
    public String paymentTransactionIdentifier;
}