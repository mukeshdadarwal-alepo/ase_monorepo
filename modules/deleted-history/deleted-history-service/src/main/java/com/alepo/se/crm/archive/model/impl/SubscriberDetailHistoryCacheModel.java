/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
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
public class SubscriberDetailHistoryCacheModel
	implements CacheModel<SubscriberDetailHistory>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof SubscriberDetailHistoryCacheModel)) {
			return false;
		}

		SubscriberDetailHistoryCacheModel subscriberDetailHistoryCacheModel =
			(SubscriberDetailHistoryCacheModel)object;

		if (userIndex == subscriberDetailHistoryCacheModel.userIndex) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, userIndex);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(183);

		sb.append("{historyDate=");
		sb.append(historyDate);
		sb.append(", userIndex=");
		sb.append(userIndex);
		sb.append(", encryptedFirstName=");
		sb.append(encryptedFirstName);
		sb.append(", encryptedMiddleName=");
		sb.append(encryptedMiddleName);
		sb.append(", encryptedLastName=");
		sb.append(encryptedLastName);
		sb.append(", encryptedCompany=");
		sb.append(encryptedCompany);
		sb.append(", encryptedAddress1=");
		sb.append(encryptedAddress1);
		sb.append(", encryptedAddress2=");
		sb.append(encryptedAddress2);
		sb.append(", encryptedCity=");
		sb.append(encryptedCity);
		sb.append(", state=");
		sb.append(state);
		sb.append(", country=");
		sb.append(country);
		sb.append(", encryptedZip=");
		sb.append(encryptedZip);
		sb.append(", encryptedPhoneHome=");
		sb.append(encryptedPhoneHome);
		sb.append(", encryptedPhoneWork=");
		sb.append(encryptedPhoneWork);
		sb.append(", encryptedPhoneFax=");
		sb.append(encryptedPhoneFax);
		sb.append(", encryptedEmail=");
		sb.append(encryptedEmail);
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
		sb.append(", creditExpiration=");
		sb.append(creditExpiration);
		sb.append(", encryptedCreditHolderName=");
		sb.append(encryptedCreditHolderName);
		sb.append(", encryptedCreditHolderAddress=");
		sb.append(encryptedCreditHolderAddress);
		sb.append(", encryptedCreditHolderCity=");
		sb.append(encryptedCreditHolderCity);
		sb.append(", encryptedCreditHolderState=");
		sb.append(encryptedCreditHolderState);
		sb.append(", encryptedCreditHolderCountry=");
		sb.append(encryptedCreditHolderCountry);
		sb.append(", encryptedCreditHolderCityZip=");
		sb.append(encryptedCreditHolderCityZip);
		sb.append(", encryptedCustomInfo1=");
		sb.append(encryptedCustomInfo1);
		sb.append(", encryptedCustomInfo2=");
		sb.append(encryptedCustomInfo2);
		sb.append(", encryptedCustomInfo3=");
		sb.append(encryptedCustomInfo3);
		sb.append(", encryptedCustomInfo4=");
		sb.append(encryptedCustomInfo4);
		sb.append(", encryptedCustomInfo5=");
		sb.append(encryptedCustomInfo5);
		sb.append(", encryptedCustomInfo6=");
		sb.append(encryptedCustomInfo6);
		sb.append(", encryptedCustomInfo7=");
		sb.append(encryptedCustomInfo7);
		sb.append(", encryptedCustomInfo8=");
		sb.append(encryptedCustomInfo8);
		sb.append(", encryptedCustomInfo9=");
		sb.append(encryptedCustomInfo9);
		sb.append(", encryptedCustomInfo10=");
		sb.append(encryptedCustomInfo10);
		sb.append(", encryptedCustomInfo11=");
		sb.append(encryptedCustomInfo11);
		sb.append(", encryptedCustomInfo12=");
		sb.append(encryptedCustomInfo12);
		sb.append(", encryptedCustomInfo13=");
		sb.append(encryptedCustomInfo13);
		sb.append(", encryptedCustomInfo14=");
		sb.append(encryptedCustomInfo14);
		sb.append(", encryptedCustomInfo15=");
		sb.append(encryptedCustomInfo15);
		sb.append(", encryptedCustomInfo16=");
		sb.append(encryptedCustomInfo16);
		sb.append(", encryptedCustomInfo17=");
		sb.append(encryptedCustomInfo17);
		sb.append(", encryptedCustomInfo18=");
		sb.append(encryptedCustomInfo18);
		sb.append(", encryptedCustomInfo19=");
		sb.append(encryptedCustomInfo19);
		sb.append(", encryptedCustomInfo20=");
		sb.append(encryptedCustomInfo20);
		sb.append(", encryptedCustomInfo21=");
		sb.append(encryptedCustomInfo21);
		sb.append(", encryptedCustomInfo22=");
		sb.append(encryptedCustomInfo22);
		sb.append(", encryptedCustomInfo23=");
		sb.append(encryptedCustomInfo23);
		sb.append(", encryptedCustomInfo24=");
		sb.append(encryptedCustomInfo24);
		sb.append(", encryptedCustomInfo25=");
		sb.append(encryptedCustomInfo25);
		sb.append(", encryptedCustomInfo26=");
		sb.append(encryptedCustomInfo26);
		sb.append(", encryptedCustomInfo27=");
		sb.append(encryptedCustomInfo27);
		sb.append(", encryptedCustomInfo28=");
		sb.append(encryptedCustomInfo28);
		sb.append(", encryptedCustomInfo29=");
		sb.append(encryptedCustomInfo29);
		sb.append(", encryptedCustomInfo30=");
		sb.append(encryptedCustomInfo30);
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
		sb.append(", encryptedBankName=");
		sb.append(encryptedBankName);
		sb.append(", encryptedBankAddress=");
		sb.append(encryptedBankAddress);
		sb.append(", encryptedBankAccountName=");
		sb.append(encryptedBankAccountName);
		sb.append(", encryptedBankAccountNumber=");
		sb.append(encryptedBankAccountNumber);
		sb.append(", transferCurrencyType=");
		sb.append(transferCurrencyType);
		sb.append(", newPlanIndex=");
		sb.append(newPlanIndex);
		sb.append(", language=");
		sb.append(language);
		sb.append(", preferredCurrency=");
		sb.append(preferredCurrency);
		sb.append(", encryptedUserCategory=");
		sb.append(encryptedUserCategory);
		sb.append(", userIdentificationNo=");
		sb.append(userIdentificationNo);
		sb.append(", encryptedMobile=");
		sb.append(encryptedMobile);
		sb.append(", encryptedSecurityQuestion=");
		sb.append(encryptedSecurityQuestion);
		sb.append(", encryptedSecurityAnswer=");
		sb.append(encryptedSecurityAnswer);
		sb.append(", encryptedFaxHome=");
		sb.append(encryptedFaxHome);
		sb.append(", encryptedSalutation=");
		sb.append(encryptedSalutation);
		sb.append(", dateOfBirth=");
		sb.append(dateOfBirth);
		sb.append(", userFieldsUpdateFor=");
		sb.append(userFieldsUpdateFor);
		sb.append(", lastselfcarelogin=");
		sb.append(lastselfcarelogin);
		sb.append(", paymentResponsible=");
		sb.append(paymentResponsible);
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
		sb.append("}");

		return sb.toString();
	}

	@Override
	public SubscriberDetailHistory toEntityModel() {
		SubscriberDetailHistoryImpl subscriberDetailHistoryImpl =
			new SubscriberDetailHistoryImpl();

		if (historyDate == Long.MIN_VALUE) {
			subscriberDetailHistoryImpl.setHistoryDate(null);
		}
		else {
			subscriberDetailHistoryImpl.setHistoryDate(new Date(historyDate));
		}

		subscriberDetailHistoryImpl.setUserIndex(userIndex);

		if (encryptedFirstName == null) {
			subscriberDetailHistoryImpl.setEncryptedFirstName("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedFirstName(
				encryptedFirstName);
		}

		if (encryptedMiddleName == null) {
			subscriberDetailHistoryImpl.setEncryptedMiddleName("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedMiddleName(
				encryptedMiddleName);
		}

		if (encryptedLastName == null) {
			subscriberDetailHistoryImpl.setEncryptedLastName("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedLastName(encryptedLastName);
		}

		if (encryptedCompany == null) {
			subscriberDetailHistoryImpl.setEncryptedCompany("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCompany(encryptedCompany);
		}

		if (encryptedAddress1 == null) {
			subscriberDetailHistoryImpl.setEncryptedAddress1("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedAddress1(encryptedAddress1);
		}

		if (encryptedAddress2 == null) {
			subscriberDetailHistoryImpl.setEncryptedAddress2("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedAddress2(encryptedAddress2);
		}

		if (encryptedCity == null) {
			subscriberDetailHistoryImpl.setEncryptedCity("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCity(encryptedCity);
		}

		if (state == null) {
			subscriberDetailHistoryImpl.setState("");
		}
		else {
			subscriberDetailHistoryImpl.setState(state);
		}

		if (country == null) {
			subscriberDetailHistoryImpl.setCountry("");
		}
		else {
			subscriberDetailHistoryImpl.setCountry(country);
		}

		if (encryptedZip == null) {
			subscriberDetailHistoryImpl.setEncryptedZip("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedZip(encryptedZip);
		}

		if (encryptedPhoneHome == null) {
			subscriberDetailHistoryImpl.setEncryptedPhoneHome("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedPhoneHome(
				encryptedPhoneHome);
		}

		if (encryptedPhoneWork == null) {
			subscriberDetailHistoryImpl.setEncryptedPhoneWork("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedPhoneWork(
				encryptedPhoneWork);
		}

		if (encryptedPhoneFax == null) {
			subscriberDetailHistoryImpl.setEncryptedPhoneFax("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedPhoneFax(encryptedPhoneFax);
		}

		if (encryptedEmail == null) {
			subscriberDetailHistoryImpl.setEncryptedEmail("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedEmail(encryptedEmail);
		}

		if (createDate == Long.MIN_VALUE) {
			subscriberDetailHistoryImpl.setCreateDate(null);
		}
		else {
			subscriberDetailHistoryImpl.setCreateDate(new Date(createDate));
		}

		if (lastModify == Long.MIN_VALUE) {
			subscriberDetailHistoryImpl.setLastModify(null);
		}
		else {
			subscriberDetailHistoryImpl.setLastModify(new Date(lastModify));
		}

		subscriberDetailHistoryImpl.setNewUser(newUser);
		subscriberDetailHistoryImpl.setTaxType(taxType);
		subscriberDetailHistoryImpl.setCreditCardType(creditCardType);

		if (creditCardNumber == null) {
			subscriberDetailHistoryImpl.setCreditCardNumber("");
		}
		else {
			subscriberDetailHistoryImpl.setCreditCardNumber(creditCardNumber);
		}

		subscriberDetailHistoryImpl.setCreditExpiration(creditExpiration);

		if (encryptedCreditHolderName == null) {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderName("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderName(
				encryptedCreditHolderName);
		}

		if (encryptedCreditHolderAddress == null) {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderAddress("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderAddress(
				encryptedCreditHolderAddress);
		}

		if (encryptedCreditHolderCity == null) {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderCity("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderCity(
				encryptedCreditHolderCity);
		}

		if (encryptedCreditHolderState == null) {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderState("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderState(
				encryptedCreditHolderState);
		}

		if (encryptedCreditHolderCountry == null) {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderCountry("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderCountry(
				encryptedCreditHolderCountry);
		}

		if (encryptedCreditHolderCityZip == null) {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderCityZip("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCreditHolderCityZip(
				encryptedCreditHolderCityZip);
		}

		if (encryptedCustomInfo1 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo1("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo1(
				encryptedCustomInfo1);
		}

		if (encryptedCustomInfo2 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo2("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo2(
				encryptedCustomInfo2);
		}

		if (encryptedCustomInfo3 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo3("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo3(
				encryptedCustomInfo3);
		}

		if (encryptedCustomInfo4 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo4("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo4(
				encryptedCustomInfo4);
		}

		if (encryptedCustomInfo5 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo5("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo5(
				encryptedCustomInfo5);
		}

		if (encryptedCustomInfo6 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo6("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo6(
				encryptedCustomInfo6);
		}

		if (encryptedCustomInfo7 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo7("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo7(
				encryptedCustomInfo7);
		}

		if (encryptedCustomInfo8 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo8("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo8(
				encryptedCustomInfo8);
		}

		if (encryptedCustomInfo9 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo9("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo9(
				encryptedCustomInfo9);
		}

		if (encryptedCustomInfo10 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo10("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo10(
				encryptedCustomInfo10);
		}

		if (encryptedCustomInfo11 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo11("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo11(
				encryptedCustomInfo11);
		}

		if (encryptedCustomInfo12 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo12("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo12(
				encryptedCustomInfo12);
		}

		if (encryptedCustomInfo13 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo13("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo13(
				encryptedCustomInfo13);
		}

		if (encryptedCustomInfo14 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo14("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo14(
				encryptedCustomInfo14);
		}

		if (encryptedCustomInfo15 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo15("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo15(
				encryptedCustomInfo15);
		}

		if (encryptedCustomInfo16 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo16("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo16(
				encryptedCustomInfo16);
		}

		if (encryptedCustomInfo17 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo17("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo17(
				encryptedCustomInfo17);
		}

		if (encryptedCustomInfo18 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo18("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo18(
				encryptedCustomInfo18);
		}

		if (encryptedCustomInfo19 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo19("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo19(
				encryptedCustomInfo19);
		}

		if (encryptedCustomInfo20 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo20("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo20(
				encryptedCustomInfo20);
		}

		if (encryptedCustomInfo21 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo21("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo21(
				encryptedCustomInfo21);
		}

		if (encryptedCustomInfo22 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo22("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo22(
				encryptedCustomInfo22);
		}

		if (encryptedCustomInfo23 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo23("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo23(
				encryptedCustomInfo23);
		}

		if (encryptedCustomInfo24 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo24("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo24(
				encryptedCustomInfo24);
		}

		if (encryptedCustomInfo25 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo25("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo25(
				encryptedCustomInfo25);
		}

		if (encryptedCustomInfo26 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo26("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo26(
				encryptedCustomInfo26);
		}

		if (encryptedCustomInfo27 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo27("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo27(
				encryptedCustomInfo27);
		}

		if (encryptedCustomInfo28 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo28("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo28(
				encryptedCustomInfo28);
		}

		if (encryptedCustomInfo29 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo29("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo29(
				encryptedCustomInfo29);
		}

		if (encryptedCustomInfo30 == null) {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo30("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedCustomInfo30(
				encryptedCustomInfo30);
		}

		if (comments == null) {
			subscriberDetailHistoryImpl.setComments("");
		}
		else {
			subscriberDetailHistoryImpl.setComments(comments);
		}

		subscriberDetailHistoryImpl.setOnExpireAction(onExpireAction);
		subscriberDetailHistoryImpl.setNewUserBill(newUserBill);
		subscriberDetailHistoryImpl.setMbrUserIndex(mbrUserIndex);
		subscriberDetailHistoryImpl.setIsMbr(isMbr);
		subscriberDetailHistoryImpl.setAffiliateIndex(affiliateIndex);
		subscriberDetailHistoryImpl.setPaymentMethod(paymentMethod);

		if (token == null) {
			subscriberDetailHistoryImpl.setToken("");
		}
		else {
			subscriberDetailHistoryImpl.setToken(token);
		}

		if (encryptedBankName == null) {
			subscriberDetailHistoryImpl.setEncryptedBankName("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedBankName(encryptedBankName);
		}

		if (encryptedBankAddress == null) {
			subscriberDetailHistoryImpl.setEncryptedBankAddress("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedBankAddress(
				encryptedBankAddress);
		}

		if (encryptedBankAccountName == null) {
			subscriberDetailHistoryImpl.setEncryptedBankAccountName("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedBankAccountName(
				encryptedBankAccountName);
		}

		if (encryptedBankAccountNumber == null) {
			subscriberDetailHistoryImpl.setEncryptedBankAccountNumber("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedBankAccountNumber(
				encryptedBankAccountNumber);
		}

		if (transferCurrencyType == null) {
			subscriberDetailHistoryImpl.setTransferCurrencyType("");
		}
		else {
			subscriberDetailHistoryImpl.setTransferCurrencyType(
				transferCurrencyType);
		}

		subscriberDetailHistoryImpl.setNewPlanIndex(newPlanIndex);

		if (language == null) {
			subscriberDetailHistoryImpl.setLanguage("");
		}
		else {
			subscriberDetailHistoryImpl.setLanguage(language);
		}

		if (preferredCurrency == null) {
			subscriberDetailHistoryImpl.setPreferredCurrency("");
		}
		else {
			subscriberDetailHistoryImpl.setPreferredCurrency(preferredCurrency);
		}

		if (encryptedUserCategory == null) {
			subscriberDetailHistoryImpl.setEncryptedUserCategory("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedUserCategory(
				encryptedUserCategory);
		}

		if (userIdentificationNo == null) {
			subscriberDetailHistoryImpl.setUserIdentificationNo("");
		}
		else {
			subscriberDetailHistoryImpl.setUserIdentificationNo(
				userIdentificationNo);
		}

		if (encryptedMobile == null) {
			subscriberDetailHistoryImpl.setEncryptedMobile("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedMobile(encryptedMobile);
		}

		if (encryptedSecurityQuestion == null) {
			subscriberDetailHistoryImpl.setEncryptedSecurityQuestion("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedSecurityQuestion(
				encryptedSecurityQuestion);
		}

		if (encryptedSecurityAnswer == null) {
			subscriberDetailHistoryImpl.setEncryptedSecurityAnswer("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedSecurityAnswer(
				encryptedSecurityAnswer);
		}

		if (encryptedFaxHome == null) {
			subscriberDetailHistoryImpl.setEncryptedFaxHome("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedFaxHome(encryptedFaxHome);
		}

		if (encryptedSalutation == null) {
			subscriberDetailHistoryImpl.setEncryptedSalutation("");
		}
		else {
			subscriberDetailHistoryImpl.setEncryptedSalutation(
				encryptedSalutation);
		}

		if (dateOfBirth == Long.MIN_VALUE) {
			subscriberDetailHistoryImpl.setDateOfBirth(null);
		}
		else {
			subscriberDetailHistoryImpl.setDateOfBirth(new Date(dateOfBirth));
		}

		if (userFieldsUpdateFor == null) {
			subscriberDetailHistoryImpl.setUserFieldsUpdateFor("");
		}
		else {
			subscriberDetailHistoryImpl.setUserFieldsUpdateFor(
				userFieldsUpdateFor);
		}

		if (lastselfcarelogin == Long.MIN_VALUE) {
			subscriberDetailHistoryImpl.setLastselfcarelogin(null);
		}
		else {
			subscriberDetailHistoryImpl.setLastselfcarelogin(
				new Date(lastselfcarelogin));
		}

		subscriberDetailHistoryImpl.setPaymentResponsible(paymentResponsible);

		if (customDate1 == Long.MIN_VALUE) {
			subscriberDetailHistoryImpl.setCustomDate1(null);
		}
		else {
			subscriberDetailHistoryImpl.setCustomDate1(new Date(customDate1));
		}

		if (customDate2 == Long.MIN_VALUE) {
			subscriberDetailHistoryImpl.setCustomDate2(null);
		}
		else {
			subscriberDetailHistoryImpl.setCustomDate2(new Date(customDate2));
		}

		if (customDate3 == Long.MIN_VALUE) {
			subscriberDetailHistoryImpl.setCustomDate3(null);
		}
		else {
			subscriberDetailHistoryImpl.setCustomDate3(new Date(customDate3));
		}

		if (customDate4 == Long.MIN_VALUE) {
			subscriberDetailHistoryImpl.setCustomDate4(null);
		}
		else {
			subscriberDetailHistoryImpl.setCustomDate4(new Date(customDate4));
		}

		if (customDate5 == Long.MIN_VALUE) {
			subscriberDetailHistoryImpl.setCustomDate5(null);
		}
		else {
			subscriberDetailHistoryImpl.setCustomDate5(new Date(customDate5));
		}

		subscriberDetailHistoryImpl.resetOriginalValues();

		return subscriberDetailHistoryImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		historyDate = objectInput.readLong();

		userIndex = objectInput.readLong();
		encryptedFirstName = objectInput.readUTF();
		encryptedMiddleName = objectInput.readUTF();
		encryptedLastName = objectInput.readUTF();
		encryptedCompany = objectInput.readUTF();
		encryptedAddress1 = objectInput.readUTF();
		encryptedAddress2 = objectInput.readUTF();
		encryptedCity = objectInput.readUTF();
		state = objectInput.readUTF();
		country = objectInput.readUTF();
		encryptedZip = objectInput.readUTF();
		encryptedPhoneHome = objectInput.readUTF();
		encryptedPhoneWork = objectInput.readUTF();
		encryptedPhoneFax = objectInput.readUTF();
		encryptedEmail = objectInput.readUTF();
		createDate = objectInput.readLong();
		lastModify = objectInput.readLong();

		newUser = objectInput.readInt();

		taxType = objectInput.readInt();

		creditCardType = objectInput.readInt();
		creditCardNumber = objectInput.readUTF();

		creditExpiration = objectInput.readInt();
		encryptedCreditHolderName = objectInput.readUTF();
		encryptedCreditHolderAddress = objectInput.readUTF();
		encryptedCreditHolderCity = objectInput.readUTF();
		encryptedCreditHolderState = objectInput.readUTF();
		encryptedCreditHolderCountry = objectInput.readUTF();
		encryptedCreditHolderCityZip = objectInput.readUTF();
		encryptedCustomInfo1 = objectInput.readUTF();
		encryptedCustomInfo2 = objectInput.readUTF();
		encryptedCustomInfo3 = objectInput.readUTF();
		encryptedCustomInfo4 = objectInput.readUTF();
		encryptedCustomInfo5 = objectInput.readUTF();
		encryptedCustomInfo6 = objectInput.readUTF();
		encryptedCustomInfo7 = objectInput.readUTF();
		encryptedCustomInfo8 = objectInput.readUTF();
		encryptedCustomInfo9 = objectInput.readUTF();
		encryptedCustomInfo10 = objectInput.readUTF();
		encryptedCustomInfo11 = objectInput.readUTF();
		encryptedCustomInfo12 = objectInput.readUTF();
		encryptedCustomInfo13 = objectInput.readUTF();
		encryptedCustomInfo14 = objectInput.readUTF();
		encryptedCustomInfo15 = objectInput.readUTF();
		encryptedCustomInfo16 = objectInput.readUTF();
		encryptedCustomInfo17 = objectInput.readUTF();
		encryptedCustomInfo18 = objectInput.readUTF();
		encryptedCustomInfo19 = objectInput.readUTF();
		encryptedCustomInfo20 = objectInput.readUTF();
		encryptedCustomInfo21 = objectInput.readUTF();
		encryptedCustomInfo22 = objectInput.readUTF();
		encryptedCustomInfo23 = objectInput.readUTF();
		encryptedCustomInfo24 = objectInput.readUTF();
		encryptedCustomInfo25 = objectInput.readUTF();
		encryptedCustomInfo26 = objectInput.readUTF();
		encryptedCustomInfo27 = objectInput.readUTF();
		encryptedCustomInfo28 = objectInput.readUTF();
		encryptedCustomInfo29 = objectInput.readUTF();
		encryptedCustomInfo30 = objectInput.readUTF();
		comments = objectInput.readUTF();

		onExpireAction = objectInput.readInt();

		newUserBill = objectInput.readInt();

		mbrUserIndex = objectInput.readInt();

		isMbr = objectInput.readBoolean();

		affiliateIndex = objectInput.readInt();

		paymentMethod = objectInput.readInt();
		token = objectInput.readUTF();
		encryptedBankName = objectInput.readUTF();
		encryptedBankAddress = objectInput.readUTF();
		encryptedBankAccountName = objectInput.readUTF();
		encryptedBankAccountNumber = objectInput.readUTF();
		transferCurrencyType = objectInput.readUTF();

		newPlanIndex = objectInput.readInt();
		language = objectInput.readUTF();
		preferredCurrency = objectInput.readUTF();
		encryptedUserCategory = objectInput.readUTF();
		userIdentificationNo = objectInput.readUTF();
		encryptedMobile = objectInput.readUTF();
		encryptedSecurityQuestion = objectInput.readUTF();
		encryptedSecurityAnswer = objectInput.readUTF();
		encryptedFaxHome = objectInput.readUTF();
		encryptedSalutation = objectInput.readUTF();
		dateOfBirth = objectInput.readLong();
		userFieldsUpdateFor = objectInput.readUTF();
		lastselfcarelogin = objectInput.readLong();

		paymentResponsible = objectInput.readInt();
		customDate1 = objectInput.readLong();
		customDate2 = objectInput.readLong();
		customDate3 = objectInput.readLong();
		customDate4 = objectInput.readLong();
		customDate5 = objectInput.readLong();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(historyDate);

		objectOutput.writeLong(userIndex);

		if (encryptedFirstName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedFirstName);
		}

		if (encryptedMiddleName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedMiddleName);
		}

		if (encryptedLastName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedLastName);
		}

		if (encryptedCompany == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCompany);
		}

		if (encryptedAddress1 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedAddress1);
		}

		if (encryptedAddress2 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedAddress2);
		}

		if (encryptedCity == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCity);
		}

		if (state == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(state);
		}

		if (country == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(country);
		}

		if (encryptedZip == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedZip);
		}

		if (encryptedPhoneHome == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedPhoneHome);
		}

		if (encryptedPhoneWork == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedPhoneWork);
		}

		if (encryptedPhoneFax == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedPhoneFax);
		}

		if (encryptedEmail == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedEmail);
		}

		objectOutput.writeLong(createDate);
		objectOutput.writeLong(lastModify);

		objectOutput.writeInt(newUser);

		objectOutput.writeInt(taxType);

		objectOutput.writeInt(creditCardType);

		if (creditCardNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(creditCardNumber);
		}

		objectOutput.writeInt(creditExpiration);

		if (encryptedCreditHolderName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCreditHolderName);
		}

		if (encryptedCreditHolderAddress == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCreditHolderAddress);
		}

		if (encryptedCreditHolderCity == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCreditHolderCity);
		}

		if (encryptedCreditHolderState == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCreditHolderState);
		}

		if (encryptedCreditHolderCountry == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCreditHolderCountry);
		}

		if (encryptedCreditHolderCityZip == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCreditHolderCityZip);
		}

		if (encryptedCustomInfo1 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo1);
		}

		if (encryptedCustomInfo2 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo2);
		}

		if (encryptedCustomInfo3 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo3);
		}

		if (encryptedCustomInfo4 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo4);
		}

		if (encryptedCustomInfo5 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo5);
		}

		if (encryptedCustomInfo6 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo6);
		}

		if (encryptedCustomInfo7 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo7);
		}

		if (encryptedCustomInfo8 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo8);
		}

		if (encryptedCustomInfo9 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo9);
		}

		if (encryptedCustomInfo10 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo10);
		}

		if (encryptedCustomInfo11 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo11);
		}

		if (encryptedCustomInfo12 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo12);
		}

		if (encryptedCustomInfo13 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo13);
		}

		if (encryptedCustomInfo14 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo14);
		}

		if (encryptedCustomInfo15 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo15);
		}

		if (encryptedCustomInfo16 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo16);
		}

		if (encryptedCustomInfo17 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo17);
		}

		if (encryptedCustomInfo18 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo18);
		}

		if (encryptedCustomInfo19 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo19);
		}

		if (encryptedCustomInfo20 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo20);
		}

		if (encryptedCustomInfo21 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo21);
		}

		if (encryptedCustomInfo22 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo22);
		}

		if (encryptedCustomInfo23 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo23);
		}

		if (encryptedCustomInfo24 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo24);
		}

		if (encryptedCustomInfo25 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo25);
		}

		if (encryptedCustomInfo26 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo26);
		}

		if (encryptedCustomInfo27 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo27);
		}

		if (encryptedCustomInfo28 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo28);
		}

		if (encryptedCustomInfo29 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo29);
		}

		if (encryptedCustomInfo30 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedCustomInfo30);
		}

		if (comments == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(comments);
		}

		objectOutput.writeInt(onExpireAction);

		objectOutput.writeInt(newUserBill);

		objectOutput.writeInt(mbrUserIndex);

		objectOutput.writeBoolean(isMbr);

		objectOutput.writeInt(affiliateIndex);

		objectOutput.writeInt(paymentMethod);

		if (token == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(token);
		}

		if (encryptedBankName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedBankName);
		}

		if (encryptedBankAddress == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedBankAddress);
		}

		if (encryptedBankAccountName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedBankAccountName);
		}

		if (encryptedBankAccountNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedBankAccountNumber);
		}

		if (transferCurrencyType == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(transferCurrencyType);
		}

		objectOutput.writeInt(newPlanIndex);

		if (language == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(language);
		}

		if (preferredCurrency == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(preferredCurrency);
		}

		if (encryptedUserCategory == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedUserCategory);
		}

		if (userIdentificationNo == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(userIdentificationNo);
		}

		if (encryptedMobile == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedMobile);
		}

		if (encryptedSecurityQuestion == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedSecurityQuestion);
		}

		if (encryptedSecurityAnswer == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedSecurityAnswer);
		}

		if (encryptedFaxHome == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedFaxHome);
		}

		if (encryptedSalutation == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encryptedSalutation);
		}

		objectOutput.writeLong(dateOfBirth);

		if (userFieldsUpdateFor == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(userFieldsUpdateFor);
		}

		objectOutput.writeLong(lastselfcarelogin);

		objectOutput.writeInt(paymentResponsible);
		objectOutput.writeLong(customDate1);
		objectOutput.writeLong(customDate2);
		objectOutput.writeLong(customDate3);
		objectOutput.writeLong(customDate4);
		objectOutput.writeLong(customDate5);
	}

	public long historyDate;
	public long userIndex;
	public String encryptedFirstName;
	public String encryptedMiddleName;
	public String encryptedLastName;
	public String encryptedCompany;
	public String encryptedAddress1;
	public String encryptedAddress2;
	public String encryptedCity;
	public String state;
	public String country;
	public String encryptedZip;
	public String encryptedPhoneHome;
	public String encryptedPhoneWork;
	public String encryptedPhoneFax;
	public String encryptedEmail;
	public long createDate;
	public long lastModify;
	public int newUser;
	public int taxType;
	public int creditCardType;
	public String creditCardNumber;
	public int creditExpiration;
	public String encryptedCreditHolderName;
	public String encryptedCreditHolderAddress;
	public String encryptedCreditHolderCity;
	public String encryptedCreditHolderState;
	public String encryptedCreditHolderCountry;
	public String encryptedCreditHolderCityZip;
	public String encryptedCustomInfo1;
	public String encryptedCustomInfo2;
	public String encryptedCustomInfo3;
	public String encryptedCustomInfo4;
	public String encryptedCustomInfo5;
	public String encryptedCustomInfo6;
	public String encryptedCustomInfo7;
	public String encryptedCustomInfo8;
	public String encryptedCustomInfo9;
	public String encryptedCustomInfo10;
	public String encryptedCustomInfo11;
	public String encryptedCustomInfo12;
	public String encryptedCustomInfo13;
	public String encryptedCustomInfo14;
	public String encryptedCustomInfo15;
	public String encryptedCustomInfo16;
	public String encryptedCustomInfo17;
	public String encryptedCustomInfo18;
	public String encryptedCustomInfo19;
	public String encryptedCustomInfo20;
	public String encryptedCustomInfo21;
	public String encryptedCustomInfo22;
	public String encryptedCustomInfo23;
	public String encryptedCustomInfo24;
	public String encryptedCustomInfo25;
	public String encryptedCustomInfo26;
	public String encryptedCustomInfo27;
	public String encryptedCustomInfo28;
	public String encryptedCustomInfo29;
	public String encryptedCustomInfo30;
	public String comments;
	public int onExpireAction;
	public int newUserBill;
	public int mbrUserIndex;
	public boolean isMbr;
	public int affiliateIndex;
	public int paymentMethod;
	public String token;
	public String encryptedBankName;
	public String encryptedBankAddress;
	public String encryptedBankAccountName;
	public String encryptedBankAccountNumber;
	public String transferCurrencyType;
	public int newPlanIndex;
	public String language;
	public String preferredCurrency;
	public String encryptedUserCategory;
	public String userIdentificationNo;
	public String encryptedMobile;
	public String encryptedSecurityQuestion;
	public String encryptedSecurityAnswer;
	public String encryptedFaxHome;
	public String encryptedSalutation;
	public long dateOfBirth;
	public String userFieldsUpdateFor;
	public long lastselfcarelogin;
	public int paymentResponsible;
	public long customDate1;
	public long customDate2;
	public long customDate3;
	public long customDate4;
	public long customDate5;

}