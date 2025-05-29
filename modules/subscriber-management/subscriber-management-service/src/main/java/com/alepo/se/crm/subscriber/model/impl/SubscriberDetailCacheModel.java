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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.crm.subscriber.model.SubscriberDetail;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SubscriberDetail in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriberDetailCacheModel implements CacheModel<SubscriberDetail>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriberDetailCacheModel))
        {
            return false;
        }
        SubscriberDetailCacheModel subscriberDetailCacheModel = (SubscriberDetailCacheModel) object;
        if (userIndex == subscriberDetailCacheModel.userIndex)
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
        StringBundler sb = new StringBundler(217);
        sb.append("{companyId=");
        sb.append(companyId);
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
        sb.append(", encryptedCreditCardNumber=");
        sb.append(encryptedCreditCardNumber);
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
        sb.append(", tags=");
        sb.append(tags);
        sb.append(", userSubCategory=");
        sb.append(userSubCategory);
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
    public SubscriberDetail toEntityModel()
    {
        SubscriberDetailImpl subscriberDetailImpl = new SubscriberDetailImpl();
        subscriberDetailImpl.setCompanyId(companyId);
        subscriberDetailImpl.setUserIndex(userIndex);
        if (firstName == null)
        {
            subscriberDetailImpl.setFirstName("");
        }
        else
        {
            subscriberDetailImpl.setFirstName(firstName);
        }
        if (middleName == null)
        {
            subscriberDetailImpl.setMiddleName("");
        }
        else
        {
            subscriberDetailImpl.setMiddleName(middleName);
        }
        if (lastName == null)
        {
            subscriberDetailImpl.setLastName("");
        }
        else
        {
            subscriberDetailImpl.setLastName(lastName);
        }
        if (company == null)
        {
            subscriberDetailImpl.setCompany("");
        }
        else
        {
            subscriberDetailImpl.setCompany(company);
        }
        if (address1 == null)
        {
            subscriberDetailImpl.setAddress1("");
        }
        else
        {
            subscriberDetailImpl.setAddress1(address1);
        }
        if (address2 == null)
        {
            subscriberDetailImpl.setAddress2("");
        }
        else
        {
            subscriberDetailImpl.setAddress2(address2);
        }
        if (city == null)
        {
            subscriberDetailImpl.setCity("");
        }
        else
        {
            subscriberDetailImpl.setCity(city);
        }
        if (state == null)
        {
            subscriberDetailImpl.setState("");
        }
        else
        {
            subscriberDetailImpl.setState(state);
        }
        subscriberDetailImpl.setCountry(country);
        if (zip == null)
        {
            subscriberDetailImpl.setZip("");
        }
        else
        {
            subscriberDetailImpl.setZip(zip);
        }
        if (shippingaddress1 == null)
        {
            subscriberDetailImpl.setShippingaddress1("");
        }
        else
        {
            subscriberDetailImpl.setShippingaddress1(shippingaddress1);
        }
        if (shippingaddress2 == null)
        {
            subscriberDetailImpl.setShippingaddress2("");
        }
        else
        {
            subscriberDetailImpl.setShippingaddress2(shippingaddress2);
        }
        if (shippingcity == null)
        {
            subscriberDetailImpl.setShippingcity("");
        }
        else
        {
            subscriberDetailImpl.setShippingcity(shippingcity);
        }
        if (shippingstate == null)
        {
            subscriberDetailImpl.setShippingstate("");
        }
        else
        {
            subscriberDetailImpl.setShippingstate(shippingstate);
        }
        if (shippingcountry == null)
        {
            subscriberDetailImpl.setShippingcountry("");
        }
        else
        {
            subscriberDetailImpl.setShippingcountry(shippingcountry);
        }
        if (shippingzip == null)
        {
            subscriberDetailImpl.setShippingzip("");
        }
        else
        {
            subscriberDetailImpl.setShippingzip(shippingzip);
        }
        if (phoneHome == null)
        {
            subscriberDetailImpl.setPhoneHome("");
        }
        else
        {
            subscriberDetailImpl.setPhoneHome(phoneHome);
        }
        if (phoneWork == null)
        {
            subscriberDetailImpl.setPhoneWork("");
        }
        else
        {
            subscriberDetailImpl.setPhoneWork(phoneWork);
        }
        if (phoneFax == null)
        {
            subscriberDetailImpl.setPhoneFax("");
        }
        else
        {
            subscriberDetailImpl.setPhoneFax(phoneFax);
        }
        if (email == null)
        {
            subscriberDetailImpl.setEmail("");
        }
        else
        {
            subscriberDetailImpl.setEmail(email);
        }
        if (createDate == Long.MIN_VALUE)
        {
            subscriberDetailImpl.setCreateDate(null);
        }
        else
        {
            subscriberDetailImpl.setCreateDate(new Date(createDate));
        }
        if (lastModify == Long.MIN_VALUE)
        {
            subscriberDetailImpl.setLastModify(null);
        }
        else
        {
            subscriberDetailImpl.setLastModify(new Date(lastModify));
        }
        subscriberDetailImpl.setNewUser(newUser);
        subscriberDetailImpl.setTaxType(taxType);
        subscriberDetailImpl.setCreditCardType(creditCardType);
        if (encryptedCreditCardNumber == null)
        {
            subscriberDetailImpl.setEncryptedCreditCardNumber("");
        }
        else
        {
            subscriberDetailImpl.setEncryptedCreditCardNumber(encryptedCreditCardNumber);
        }
        subscriberDetailImpl.setCcEncryptionMethod(ccEncryptionMethod);
        subscriberDetailImpl.setCreditExpiration(creditExpiration);
        if (creditHolderName == null)
        {
            subscriberDetailImpl.setCreditHolderName("");
        }
        else
        {
            subscriberDetailImpl.setCreditHolderName(creditHolderName);
        }
        if (creditHolderAddress == null)
        {
            subscriberDetailImpl.setCreditHolderAddress("");
        }
        else
        {
            subscriberDetailImpl.setCreditHolderAddress(creditHolderAddress);
        }
        if (creditHolderCity == null)
        {
            subscriberDetailImpl.setCreditHolderCity("");
        }
        else
        {
            subscriberDetailImpl.setCreditHolderCity(creditHolderCity);
        }
        if (creditHolderState == null)
        {
            subscriberDetailImpl.setCreditHolderState("");
        }
        else
        {
            subscriberDetailImpl.setCreditHolderState(creditHolderState);
        }
        if (creditHolderCountry == null)
        {
            subscriberDetailImpl.setCreditHolderCountry("");
        }
        else
        {
            subscriberDetailImpl.setCreditHolderCountry(creditHolderCountry);
        }
        if (creditHolderCityZip == null)
        {
            subscriberDetailImpl.setCreditHolderCityZip("");
        }
        else
        {
            subscriberDetailImpl.setCreditHolderCityZip(creditHolderCityZip);
        }
        if (customInfo1 == null)
        {
            subscriberDetailImpl.setCustomInfo1("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo1(customInfo1);
        }
        if (customInfo2 == null)
        {
            subscriberDetailImpl.setCustomInfo2("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo2(customInfo2);
        }
        if (customInfo3 == null)
        {
            subscriberDetailImpl.setCustomInfo3("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo3(customInfo3);
        }
        if (customInfo4 == null)
        {
            subscriberDetailImpl.setCustomInfo4("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo4(customInfo4);
        }
        if (customInfo5 == null)
        {
            subscriberDetailImpl.setCustomInfo5("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo5(customInfo5);
        }
        if (customInfo6 == null)
        {
            subscriberDetailImpl.setCustomInfo6("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo6(customInfo6);
        }
        if (customInfo7 == null)
        {
            subscriberDetailImpl.setCustomInfo7("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo7(customInfo7);
        }
        if (customInfo8 == null)
        {
            subscriberDetailImpl.setCustomInfo8("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo8(customInfo8);
        }
        if (customInfo9 == null)
        {
            subscriberDetailImpl.setCustomInfo9("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo9(customInfo9);
        }
        if (customInfo10 == null)
        {
            subscriberDetailImpl.setCustomInfo10("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo10(customInfo10);
        }
        if (customInfo11 == null)
        {
            subscriberDetailImpl.setCustomInfo11("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo11(customInfo11);
        }
        if (customInfo12 == null)
        {
            subscriberDetailImpl.setCustomInfo12("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo12(customInfo12);
        }
        if (customInfo13 == null)
        {
            subscriberDetailImpl.setCustomInfo13("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo13(customInfo13);
        }
        if (customInfo14 == null)
        {
            subscriberDetailImpl.setCustomInfo14("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo14(customInfo14);
        }
        if (customInfo15 == null)
        {
            subscriberDetailImpl.setCustomInfo15("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo15(customInfo15);
        }
        if (customInfo16 == null)
        {
            subscriberDetailImpl.setCustomInfo16("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo16(customInfo16);
        }
        if (customInfo17 == null)
        {
            subscriberDetailImpl.setCustomInfo17("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo17(customInfo17);
        }
        if (customInfo18 == null)
        {
            subscriberDetailImpl.setCustomInfo18("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo18(customInfo18);
        }
        if (customInfo19 == null)
        {
            subscriberDetailImpl.setCustomInfo19("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo19(customInfo19);
        }
        if (customInfo20 == null)
        {
            subscriberDetailImpl.setCustomInfo20("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo20(customInfo20);
        }
        if (customInfo21 == null)
        {
            subscriberDetailImpl.setCustomInfo21("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo21(customInfo21);
        }
        if (customInfo22 == null)
        {
            subscriberDetailImpl.setCustomInfo22("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo22(customInfo22);
        }
        if (customInfo23 == null)
        {
            subscriberDetailImpl.setCustomInfo23("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo23(customInfo23);
        }
        if (customInfo24 == null)
        {
            subscriberDetailImpl.setCustomInfo24("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo24(customInfo24);
        }
        if (customInfo25 == null)
        {
            subscriberDetailImpl.setCustomInfo25("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo25(customInfo25);
        }
        if (customInfo26 == null)
        {
            subscriberDetailImpl.setCustomInfo26("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo26(customInfo26);
        }
        if (customInfo27 == null)
        {
            subscriberDetailImpl.setCustomInfo27("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo27(customInfo27);
        }
        if (customInfo28 == null)
        {
            subscriberDetailImpl.setCustomInfo28("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo28(customInfo28);
        }
        if (customInfo29 == null)
        {
            subscriberDetailImpl.setCustomInfo29("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo29(customInfo29);
        }
        if (customInfo30 == null)
        {
            subscriberDetailImpl.setCustomInfo30("");
        }
        else
        {
            subscriberDetailImpl.setCustomInfo30(customInfo30);
        }
        if (comments == null)
        {
            subscriberDetailImpl.setComments("");
        }
        else
        {
            subscriberDetailImpl.setComments(comments);
        }
        subscriberDetailImpl.setOnExpireAction(onExpireAction);
        subscriberDetailImpl.setNewUserBill(newUserBill);
        subscriberDetailImpl.setMbrUserIndex(mbrUserIndex);
        subscriberDetailImpl.setIsMbr(isMbr);
        subscriberDetailImpl.setAffiliateIndex(affiliateIndex);
        subscriberDetailImpl.setPaymentMethod(paymentMethod);
        if (bankName == null)
        {
            subscriberDetailImpl.setBankName("");
        }
        else
        {
            subscriberDetailImpl.setBankName(bankName);
        }
        if (bankAddress == null)
        {
            subscriberDetailImpl.setBankAddress("");
        }
        else
        {
            subscriberDetailImpl.setBankAddress(bankAddress);
        }
        if (bankAccountName == null)
        {
            subscriberDetailImpl.setBankAccountName("");
        }
        else
        {
            subscriberDetailImpl.setBankAccountName(bankAccountName);
        }
        if (bankAccountNumber == null)
        {
            subscriberDetailImpl.setBankAccountNumber("");
        }
        else
        {
            subscriberDetailImpl.setBankAccountNumber(bankAccountNumber);
        }
        if (transferCurrencyType == null)
        {
            subscriberDetailImpl.setTransferCurrencyType("");
        }
        else
        {
            subscriberDetailImpl.setTransferCurrencyType(transferCurrencyType);
        }
        subscriberDetailImpl.setNewPlanIndex(newPlanIndex);
        if (language == null)
        {
            subscriberDetailImpl.setLanguage("");
        }
        else
        {
            subscriberDetailImpl.setLanguage(language);
        }
        if (preferredCurrency == null)
        {
            subscriberDetailImpl.setPreferredCurrency("");
        }
        else
        {
            subscriberDetailImpl.setPreferredCurrency(preferredCurrency);
        }
        if (userCategory == null)
        {
            subscriberDetailImpl.setUserCategory("");
        }
        else
        {
            subscriberDetailImpl.setUserCategory(userCategory);
        }
        if (userIdentificationNo == null)
        {
            subscriberDetailImpl.setUserIdentificationNo("");
        }
        else
        {
            subscriberDetailImpl.setUserIdentificationNo(userIdentificationNo);
        }
        if (mobile == null)
        {
            subscriberDetailImpl.setMobile("");
        }
        else
        {
            subscriberDetailImpl.setMobile(mobile);
        }
        if (securityQuestion == null)
        {
            subscriberDetailImpl.setSecurityQuestion("");
        }
        else
        {
            subscriberDetailImpl.setSecurityQuestion(securityQuestion);
        }
        if (securityAnswer == null)
        {
            subscriberDetailImpl.setSecurityAnswer("");
        }
        else
        {
            subscriberDetailImpl.setSecurityAnswer(securityAnswer);
        }
        if (faxHome == null)
        {
            subscriberDetailImpl.setFaxHome("");
        }
        else
        {
            subscriberDetailImpl.setFaxHome(faxHome);
        }
        if (salutation == null)
        {
            subscriberDetailImpl.setSalutation("");
        }
        else
        {
            subscriberDetailImpl.setSalutation(salutation);
        }
        if (dateOfBirth == Long.MIN_VALUE)
        {
            subscriberDetailImpl.setDateOfBirth(null);
        }
        else
        {
            subscriberDetailImpl.setDateOfBirth(new Date(dateOfBirth));
        }
        subscriberDetailImpl.setGender(gender);
        if (userFieldsUpdateFor == null)
        {
            subscriberDetailImpl.setUserFieldsUpdateFor("");
        }
        else
        {
            subscriberDetailImpl.setUserFieldsUpdateFor(userFieldsUpdateFor);
        }
        if (lastselfcarelogin == Long.MIN_VALUE)
        {
            subscriberDetailImpl.setLastselfcarelogin(null);
        }
        else
        {
            subscriberDetailImpl.setLastselfcarelogin(new Date(lastselfcarelogin));
        }
        subscriberDetailImpl.setPaymentResponsible(paymentResponsible);
        if (lastRenewalDate == Long.MIN_VALUE)
        {
            subscriberDetailImpl.setLastRenewalDate(null);
        }
        else
        {
            subscriberDetailImpl.setLastRenewalDate(new Date(lastRenewalDate));
        }
        if (customDate1 == Long.MIN_VALUE)
        {
            subscriberDetailImpl.setCustomDate1(null);
        }
        else
        {
            subscriberDetailImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            subscriberDetailImpl.setCustomDate2(null);
        }
        else
        {
            subscriberDetailImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            subscriberDetailImpl.setCustomDate3(null);
        }
        else
        {
            subscriberDetailImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            subscriberDetailImpl.setCustomDate4(null);
        }
        else
        {
            subscriberDetailImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            subscriberDetailImpl.setCustomDate5(null);
        }
        else
        {
            subscriberDetailImpl.setCustomDate5(new Date(customDate5));
        }
        subscriberDetailImpl.setInvoicePreference(invoicePreference);
        if (tags == null)
        {
            subscriberDetailImpl.setTags("");
        }
        else
        {
            subscriberDetailImpl.setTags(tags);
        }
        if (userSubCategory == null)
        {
            subscriberDetailImpl.setUserSubCategory("");
        }
        else
        {
            subscriberDetailImpl.setUserSubCategory(userSubCategory);
        }
        if (taxExemptionCode == null)
        {
            subscriberDetailImpl.setTaxExemptionCode("");
        }
        else
        {
            subscriberDetailImpl.setTaxExemptionCode(taxExemptionCode);
        }
        if (paymentGatewayIndex == null)
        {
            subscriberDetailImpl.setPaymentGatewayIndex("");
        }
        else
        {
            subscriberDetailImpl.setPaymentGatewayIndex(paymentGatewayIndex);
        }
        subscriberDetailImpl.setIsAutoDebitEnabled(isAutoDebitEnabled);
        if (paymentGatewayCustomerId == null)
        {
            subscriberDetailImpl.setPaymentGatewayCustomerId("");
        }
        else
        {
            subscriberDetailImpl.setPaymentGatewayCustomerId(paymentGatewayCustomerId);
        }
        if (paymentGatewayTokenId == null)
        {
            subscriberDetailImpl.setPaymentGatewayTokenId("");
        }
        else
        {
            subscriberDetailImpl.setPaymentGatewayTokenId(paymentGatewayTokenId);
        }
        if (paymentTransactionIdentifier == null)
        {
            subscriberDetailImpl.setPaymentTransactionIdentifier("");
        }
        else
        {
            subscriberDetailImpl.setPaymentTransactionIdentifier(paymentTransactionIdentifier);
        }
        subscriberDetailImpl.resetOriginalValues();
        return subscriberDetailImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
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
        shippingaddress1 = objectInput.readUTF();
        shippingaddress2 = objectInput.readUTF();
        shippingcity = objectInput.readUTF();
        shippingstate = objectInput.readUTF();
        shippingcountry = objectInput.readUTF();
        shippingzip = objectInput.readUTF();
        phoneHome = objectInput.readUTF();
        phoneWork = objectInput.readUTF();
        phoneFax = objectInput.readUTF();
        email = objectInput.readUTF();
        createDate = objectInput.readLong();
        lastModify = objectInput.readLong();
        newUser = objectInput.readInt();
        taxType = objectInput.readInt();
        creditCardType = objectInput.readInt();
        encryptedCreditCardNumber = objectInput.readUTF();
        ccEncryptionMethod = objectInput.readInt();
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
        bankName = objectInput.readUTF();
        bankAddress = objectInput.readUTF();
        bankAccountName = objectInput.readUTF();
        bankAccountNumber = objectInput.readUTF();
        transferCurrencyType = objectInput.readUTF();
        newPlanIndex = objectInput.readInt();
        language = objectInput.readUTF();
        preferredCurrency = objectInput.readUTF();
        userCategory = objectInput.readUTF();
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
        paymentResponsible = objectInput.readBoolean();
        lastRenewalDate = objectInput.readLong();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        customDate3 = objectInput.readLong();
        customDate4 = objectInput.readLong();
        customDate5 = objectInput.readLong();
        invoicePreference = objectInput.readLong();
        tags = objectInput.readUTF();
        userSubCategory = objectInput.readUTF();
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
        if (encryptedCreditCardNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedCreditCardNumber);
        }
        objectOutput.writeInt(ccEncryptionMethod);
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
        objectOutput.writeBoolean(paymentResponsible);
        objectOutput.writeLong(lastRenewalDate);
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeLong(customDate3);
        objectOutput.writeLong(customDate4);
        objectOutput.writeLong(customDate5);
        objectOutput.writeLong(invoicePreference);
        if (tags == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(tags);
        }
        if (userSubCategory == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userSubCategory);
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
    public String shippingaddress1;
    public String shippingaddress2;
    public String shippingcity;
    public String shippingstate;
    public String shippingcountry;
    public String shippingzip;
    public String phoneHome;
    public String phoneWork;
    public String phoneFax;
    public String email;
    public long createDate;
    public long lastModify;
    public int newUser;
    public int taxType;
    public int creditCardType;
    public String encryptedCreditCardNumber;
    public int ccEncryptionMethod;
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
    public String bankName;
    public String bankAddress;
    public String bankAccountName;
    public String bankAccountNumber;
    public String transferCurrencyType;
    public int newPlanIndex;
    public String language;
    public String preferredCurrency;
    public String userCategory;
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
    public boolean paymentResponsible;
    public long lastRenewalDate;
    public long customDate1;
    public long customDate2;
    public long customDate3;
    public long customDate4;
    public long customDate5;
    public long invoicePreference;
    public String tags;
    public String userSubCategory;
    public String taxExemptionCode;
    public String paymentGatewayIndex;
    public boolean isAutoDebitEnabled;
    public String paymentGatewayCustomerId;
    public String paymentGatewayTokenId;
    public String paymentTransactionIdentifier;
}