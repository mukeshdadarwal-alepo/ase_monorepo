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

package com.alepo.se.crm.archive.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * This class is used by SOAP remote services, specifically {@link com.alepo.se.crm.archive.service.http.SubscriberDetailHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubscriberDetailHistorySoap implements Serializable {

	public static SubscriberDetailHistorySoap toSoapModel(
		SubscriberDetailHistory model) {

		SubscriberDetailHistorySoap soapModel =
			new SubscriberDetailHistorySoap();

		soapModel.setHistoryDate(model.getHistoryDate());
		soapModel.setUserIndex(model.getUserIndex());
		soapModel.setEncryptedFirstName(model.getEncryptedFirstName());
		soapModel.setEncryptedMiddleName(model.getEncryptedMiddleName());
		soapModel.setEncryptedLastName(model.getEncryptedLastName());
		soapModel.setEncryptedCompany(model.getEncryptedCompany());
		soapModel.setEncryptedAddress1(model.getEncryptedAddress1());
		soapModel.setEncryptedAddress2(model.getEncryptedAddress2());
		soapModel.setEncryptedCity(model.getEncryptedCity());
		soapModel.setState(model.getState());
		soapModel.setCountry(model.getCountry());
		soapModel.setEncryptedZip(model.getEncryptedZip());
		soapModel.setEncryptedPhoneHome(model.getEncryptedPhoneHome());
		soapModel.setEncryptedPhoneWork(model.getEncryptedPhoneWork());
		soapModel.setEncryptedPhoneFax(model.getEncryptedPhoneFax());
		soapModel.setEncryptedEmail(model.getEncryptedEmail());
		soapModel.setCreateDate(model.getCreateDate());
		soapModel.setLastModify(model.getLastModify());
		soapModel.setNewUser(model.getNewUser());
		soapModel.setTaxType(model.getTaxType());
		soapModel.setCreditCardType(model.getCreditCardType());
		soapModel.setCreditCardNumber(model.getCreditCardNumber());
		soapModel.setCreditExpiration(model.getCreditExpiration());
		soapModel.setEncryptedCreditHolderName(
			model.getEncryptedCreditHolderName());
		soapModel.setEncryptedCreditHolderAddress(
			model.getEncryptedCreditHolderAddress());
		soapModel.setEncryptedCreditHolderCity(
			model.getEncryptedCreditHolderCity());
		soapModel.setEncryptedCreditHolderState(
			model.getEncryptedCreditHolderState());
		soapModel.setEncryptedCreditHolderCountry(
			model.getEncryptedCreditHolderCountry());
		soapModel.setEncryptedCreditHolderCityZip(
			model.getEncryptedCreditHolderCityZip());
		soapModel.setEncryptedCustomInfo1(model.getEncryptedCustomInfo1());
		soapModel.setEncryptedCustomInfo2(model.getEncryptedCustomInfo2());
		soapModel.setEncryptedCustomInfo3(model.getEncryptedCustomInfo3());
		soapModel.setEncryptedCustomInfo4(model.getEncryptedCustomInfo4());
		soapModel.setEncryptedCustomInfo5(model.getEncryptedCustomInfo5());
		soapModel.setEncryptedCustomInfo6(model.getEncryptedCustomInfo6());
		soapModel.setEncryptedCustomInfo7(model.getEncryptedCustomInfo7());
		soapModel.setEncryptedCustomInfo8(model.getEncryptedCustomInfo8());
		soapModel.setEncryptedCustomInfo9(model.getEncryptedCustomInfo9());
		soapModel.setEncryptedCustomInfo10(model.getEncryptedCustomInfo10());
		soapModel.setEncryptedCustomInfo11(model.getEncryptedCustomInfo11());
		soapModel.setEncryptedCustomInfo12(model.getEncryptedCustomInfo12());
		soapModel.setEncryptedCustomInfo13(model.getEncryptedCustomInfo13());
		soapModel.setEncryptedCustomInfo14(model.getEncryptedCustomInfo14());
		soapModel.setEncryptedCustomInfo15(model.getEncryptedCustomInfo15());
		soapModel.setEncryptedCustomInfo16(model.getEncryptedCustomInfo16());
		soapModel.setEncryptedCustomInfo17(model.getEncryptedCustomInfo17());
		soapModel.setEncryptedCustomInfo18(model.getEncryptedCustomInfo18());
		soapModel.setEncryptedCustomInfo19(model.getEncryptedCustomInfo19());
		soapModel.setEncryptedCustomInfo20(model.getEncryptedCustomInfo20());
		soapModel.setEncryptedCustomInfo21(model.getEncryptedCustomInfo21());
		soapModel.setEncryptedCustomInfo22(model.getEncryptedCustomInfo22());
		soapModel.setEncryptedCustomInfo23(model.getEncryptedCustomInfo23());
		soapModel.setEncryptedCustomInfo24(model.getEncryptedCustomInfo24());
		soapModel.setEncryptedCustomInfo25(model.getEncryptedCustomInfo25());
		soapModel.setEncryptedCustomInfo26(model.getEncryptedCustomInfo26());
		soapModel.setEncryptedCustomInfo27(model.getEncryptedCustomInfo27());
		soapModel.setEncryptedCustomInfo28(model.getEncryptedCustomInfo28());
		soapModel.setEncryptedCustomInfo29(model.getEncryptedCustomInfo29());
		soapModel.setEncryptedCustomInfo30(model.getEncryptedCustomInfo30());
		soapModel.setComments(model.getComments());
		soapModel.setOnExpireAction(model.getOnExpireAction());
		soapModel.setNewUserBill(model.getNewUserBill());
		soapModel.setMbrUserIndex(model.getMbrUserIndex());
		soapModel.setIsMbr(model.isIsMbr());
		soapModel.setAffiliateIndex(model.getAffiliateIndex());
		soapModel.setPaymentMethod(model.getPaymentMethod());
		soapModel.setToken(model.getToken());
		soapModel.setEncryptedBankName(model.getEncryptedBankName());
		soapModel.setEncryptedBankAddress(model.getEncryptedBankAddress());
		soapModel.setEncryptedBankAccountName(
			model.getEncryptedBankAccountName());
		soapModel.setEncryptedBankAccountNumber(
			model.getEncryptedBankAccountNumber());
		soapModel.setTransferCurrencyType(model.getTransferCurrencyType());
		soapModel.setNewPlanIndex(model.getNewPlanIndex());
		soapModel.setLanguage(model.getLanguage());
		soapModel.setPreferredCurrency(model.getPreferredCurrency());
		soapModel.setEncryptedUserCategory(model.getEncryptedUserCategory());
		soapModel.setUserIdentificationNo(model.getUserIdentificationNo());
		soapModel.setEncryptedMobile(model.getEncryptedMobile());
		soapModel.setEncryptedSecurityQuestion(
			model.getEncryptedSecurityQuestion());
		soapModel.setEncryptedSecurityAnswer(
			model.getEncryptedSecurityAnswer());
		soapModel.setEncryptedFaxHome(model.getEncryptedFaxHome());
		soapModel.setEncryptedSalutation(model.getEncryptedSalutation());
		soapModel.setDateOfBirth(model.getDateOfBirth());
		soapModel.setUserFieldsUpdateFor(model.getUserFieldsUpdateFor());
		soapModel.setLastselfcarelogin(model.getLastselfcarelogin());
		soapModel.setPaymentResponsible(model.getPaymentResponsible());
		soapModel.setCustomDate1(model.getCustomDate1());
		soapModel.setCustomDate2(model.getCustomDate2());
		soapModel.setCustomDate3(model.getCustomDate3());
		soapModel.setCustomDate4(model.getCustomDate4());
		soapModel.setCustomDate5(model.getCustomDate5());

		return soapModel;
	}

	public static SubscriberDetailHistorySoap[] toSoapModels(
		SubscriberDetailHistory[] models) {

		SubscriberDetailHistorySoap[] soapModels =
			new SubscriberDetailHistorySoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static SubscriberDetailHistorySoap[][] toSoapModels(
		SubscriberDetailHistory[][] models) {

		SubscriberDetailHistorySoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels =
				new SubscriberDetailHistorySoap
					[models.length][models[0].length];
		}
		else {
			soapModels = new SubscriberDetailHistorySoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static SubscriberDetailHistorySoap[] toSoapModels(
		List<SubscriberDetailHistory> models) {

		List<SubscriberDetailHistorySoap> soapModels =
			new ArrayList<SubscriberDetailHistorySoap>(models.size());

		for (SubscriberDetailHistory model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(
			new SubscriberDetailHistorySoap[soapModels.size()]);
	}

	public SubscriberDetailHistorySoap() {
	}

	public long getPrimaryKey() {
		return _userIndex;
	}

	public void setPrimaryKey(long pk) {
		setUserIndex(pk);
	}

	public Date getHistoryDate() {
		return _historyDate;
	}

	public void setHistoryDate(Date historyDate) {
		_historyDate = historyDate;
	}

	public long getUserIndex() {
		return _userIndex;
	}

	public void setUserIndex(long userIndex) {
		_userIndex = userIndex;
	}

	public String getEncryptedFirstName() {
		return _encryptedFirstName;
	}

	public void setEncryptedFirstName(String encryptedFirstName) {
		_encryptedFirstName = encryptedFirstName;
	}

	public String getEncryptedMiddleName() {
		return _encryptedMiddleName;
	}

	public void setEncryptedMiddleName(String encryptedMiddleName) {
		_encryptedMiddleName = encryptedMiddleName;
	}

	public String getEncryptedLastName() {
		return _encryptedLastName;
	}

	public void setEncryptedLastName(String encryptedLastName) {
		_encryptedLastName = encryptedLastName;
	}

	public String getEncryptedCompany() {
		return _encryptedCompany;
	}

	public void setEncryptedCompany(String encryptedCompany) {
		_encryptedCompany = encryptedCompany;
	}

	public String getEncryptedAddress1() {
		return _encryptedAddress1;
	}

	public void setEncryptedAddress1(String encryptedAddress1) {
		_encryptedAddress1 = encryptedAddress1;
	}

	public String getEncryptedAddress2() {
		return _encryptedAddress2;
	}

	public void setEncryptedAddress2(String encryptedAddress2) {
		_encryptedAddress2 = encryptedAddress2;
	}

	public String getEncryptedCity() {
		return _encryptedCity;
	}

	public void setEncryptedCity(String encryptedCity) {
		_encryptedCity = encryptedCity;
	}

	public String getState() {
		return _state;
	}

	public void setState(String state) {
		_state = state;
	}

	public String getCountry() {
		return _country;
	}

	public void setCountry(String country) {
		_country = country;
	}

	public String getEncryptedZip() {
		return _encryptedZip;
	}

	public void setEncryptedZip(String encryptedZip) {
		_encryptedZip = encryptedZip;
	}

	public String getEncryptedPhoneHome() {
		return _encryptedPhoneHome;
	}

	public void setEncryptedPhoneHome(String encryptedPhoneHome) {
		_encryptedPhoneHome = encryptedPhoneHome;
	}

	public String getEncryptedPhoneWork() {
		return _encryptedPhoneWork;
	}

	public void setEncryptedPhoneWork(String encryptedPhoneWork) {
		_encryptedPhoneWork = encryptedPhoneWork;
	}

	public String getEncryptedPhoneFax() {
		return _encryptedPhoneFax;
	}

	public void setEncryptedPhoneFax(String encryptedPhoneFax) {
		_encryptedPhoneFax = encryptedPhoneFax;
	}

	public String getEncryptedEmail() {
		return _encryptedEmail;
	}

	public void setEncryptedEmail(String encryptedEmail) {
		_encryptedEmail = encryptedEmail;
	}

	public Date getCreateDate() {
		return _createDate;
	}

	public void setCreateDate(Date createDate) {
		_createDate = createDate;
	}

	public Date getLastModify() {
		return _lastModify;
	}

	public void setLastModify(Date lastModify) {
		_lastModify = lastModify;
	}

	public int getNewUser() {
		return _newUser;
	}

	public void setNewUser(int newUser) {
		_newUser = newUser;
	}

	public int getTaxType() {
		return _taxType;
	}

	public void setTaxType(int taxType) {
		_taxType = taxType;
	}

	public int getCreditCardType() {
		return _creditCardType;
	}

	public void setCreditCardType(int creditCardType) {
		_creditCardType = creditCardType;
	}

	public String getCreditCardNumber() {
		return _creditCardNumber;
	}

	public void setCreditCardNumber(String creditCardNumber) {
		_creditCardNumber = creditCardNumber;
	}

	public int getCreditExpiration() {
		return _creditExpiration;
	}

	public void setCreditExpiration(int creditExpiration) {
		_creditExpiration = creditExpiration;
	}

	public String getEncryptedCreditHolderName() {
		return _encryptedCreditHolderName;
	}

	public void setEncryptedCreditHolderName(String encryptedCreditHolderName) {
		_encryptedCreditHolderName = encryptedCreditHolderName;
	}

	public String getEncryptedCreditHolderAddress() {
		return _encryptedCreditHolderAddress;
	}

	public void setEncryptedCreditHolderAddress(
		String encryptedCreditHolderAddress) {

		_encryptedCreditHolderAddress = encryptedCreditHolderAddress;
	}

	public String getEncryptedCreditHolderCity() {
		return _encryptedCreditHolderCity;
	}

	public void setEncryptedCreditHolderCity(String encryptedCreditHolderCity) {
		_encryptedCreditHolderCity = encryptedCreditHolderCity;
	}

	public String getEncryptedCreditHolderState() {
		return _encryptedCreditHolderState;
	}

	public void setEncryptedCreditHolderState(
		String encryptedCreditHolderState) {

		_encryptedCreditHolderState = encryptedCreditHolderState;
	}

	public String getEncryptedCreditHolderCountry() {
		return _encryptedCreditHolderCountry;
	}

	public void setEncryptedCreditHolderCountry(
		String encryptedCreditHolderCountry) {

		_encryptedCreditHolderCountry = encryptedCreditHolderCountry;
	}

	public String getEncryptedCreditHolderCityZip() {
		return _encryptedCreditHolderCityZip;
	}

	public void setEncryptedCreditHolderCityZip(
		String encryptedCreditHolderCityZip) {

		_encryptedCreditHolderCityZip = encryptedCreditHolderCityZip;
	}

	public String getEncryptedCustomInfo1() {
		return _encryptedCustomInfo1;
	}

	public void setEncryptedCustomInfo1(String encryptedCustomInfo1) {
		_encryptedCustomInfo1 = encryptedCustomInfo1;
	}

	public String getEncryptedCustomInfo2() {
		return _encryptedCustomInfo2;
	}

	public void setEncryptedCustomInfo2(String encryptedCustomInfo2) {
		_encryptedCustomInfo2 = encryptedCustomInfo2;
	}

	public String getEncryptedCustomInfo3() {
		return _encryptedCustomInfo3;
	}

	public void setEncryptedCustomInfo3(String encryptedCustomInfo3) {
		_encryptedCustomInfo3 = encryptedCustomInfo3;
	}

	public String getEncryptedCustomInfo4() {
		return _encryptedCustomInfo4;
	}

	public void setEncryptedCustomInfo4(String encryptedCustomInfo4) {
		_encryptedCustomInfo4 = encryptedCustomInfo4;
	}

	public String getEncryptedCustomInfo5() {
		return _encryptedCustomInfo5;
	}

	public void setEncryptedCustomInfo5(String encryptedCustomInfo5) {
		_encryptedCustomInfo5 = encryptedCustomInfo5;
	}

	public String getEncryptedCustomInfo6() {
		return _encryptedCustomInfo6;
	}

	public void setEncryptedCustomInfo6(String encryptedCustomInfo6) {
		_encryptedCustomInfo6 = encryptedCustomInfo6;
	}

	public String getEncryptedCustomInfo7() {
		return _encryptedCustomInfo7;
	}

	public void setEncryptedCustomInfo7(String encryptedCustomInfo7) {
		_encryptedCustomInfo7 = encryptedCustomInfo7;
	}

	public String getEncryptedCustomInfo8() {
		return _encryptedCustomInfo8;
	}

	public void setEncryptedCustomInfo8(String encryptedCustomInfo8) {
		_encryptedCustomInfo8 = encryptedCustomInfo8;
	}

	public String getEncryptedCustomInfo9() {
		return _encryptedCustomInfo9;
	}

	public void setEncryptedCustomInfo9(String encryptedCustomInfo9) {
		_encryptedCustomInfo9 = encryptedCustomInfo9;
	}

	public String getEncryptedCustomInfo10() {
		return _encryptedCustomInfo10;
	}

	public void setEncryptedCustomInfo10(String encryptedCustomInfo10) {
		_encryptedCustomInfo10 = encryptedCustomInfo10;
	}

	public String getEncryptedCustomInfo11() {
		return _encryptedCustomInfo11;
	}

	public void setEncryptedCustomInfo11(String encryptedCustomInfo11) {
		_encryptedCustomInfo11 = encryptedCustomInfo11;
	}

	public String getEncryptedCustomInfo12() {
		return _encryptedCustomInfo12;
	}

	public void setEncryptedCustomInfo12(String encryptedCustomInfo12) {
		_encryptedCustomInfo12 = encryptedCustomInfo12;
	}

	public String getEncryptedCustomInfo13() {
		return _encryptedCustomInfo13;
	}

	public void setEncryptedCustomInfo13(String encryptedCustomInfo13) {
		_encryptedCustomInfo13 = encryptedCustomInfo13;
	}

	public String getEncryptedCustomInfo14() {
		return _encryptedCustomInfo14;
	}

	public void setEncryptedCustomInfo14(String encryptedCustomInfo14) {
		_encryptedCustomInfo14 = encryptedCustomInfo14;
	}

	public String getEncryptedCustomInfo15() {
		return _encryptedCustomInfo15;
	}

	public void setEncryptedCustomInfo15(String encryptedCustomInfo15) {
		_encryptedCustomInfo15 = encryptedCustomInfo15;
	}

	public String getEncryptedCustomInfo16() {
		return _encryptedCustomInfo16;
	}

	public void setEncryptedCustomInfo16(String encryptedCustomInfo16) {
		_encryptedCustomInfo16 = encryptedCustomInfo16;
	}

	public String getEncryptedCustomInfo17() {
		return _encryptedCustomInfo17;
	}

	public void setEncryptedCustomInfo17(String encryptedCustomInfo17) {
		_encryptedCustomInfo17 = encryptedCustomInfo17;
	}

	public String getEncryptedCustomInfo18() {
		return _encryptedCustomInfo18;
	}

	public void setEncryptedCustomInfo18(String encryptedCustomInfo18) {
		_encryptedCustomInfo18 = encryptedCustomInfo18;
	}

	public String getEncryptedCustomInfo19() {
		return _encryptedCustomInfo19;
	}

	public void setEncryptedCustomInfo19(String encryptedCustomInfo19) {
		_encryptedCustomInfo19 = encryptedCustomInfo19;
	}

	public String getEncryptedCustomInfo20() {
		return _encryptedCustomInfo20;
	}

	public void setEncryptedCustomInfo20(String encryptedCustomInfo20) {
		_encryptedCustomInfo20 = encryptedCustomInfo20;
	}

	public String getEncryptedCustomInfo21() {
		return _encryptedCustomInfo21;
	}

	public void setEncryptedCustomInfo21(String encryptedCustomInfo21) {
		_encryptedCustomInfo21 = encryptedCustomInfo21;
	}

	public String getEncryptedCustomInfo22() {
		return _encryptedCustomInfo22;
	}

	public void setEncryptedCustomInfo22(String encryptedCustomInfo22) {
		_encryptedCustomInfo22 = encryptedCustomInfo22;
	}

	public String getEncryptedCustomInfo23() {
		return _encryptedCustomInfo23;
	}

	public void setEncryptedCustomInfo23(String encryptedCustomInfo23) {
		_encryptedCustomInfo23 = encryptedCustomInfo23;
	}

	public String getEncryptedCustomInfo24() {
		return _encryptedCustomInfo24;
	}

	public void setEncryptedCustomInfo24(String encryptedCustomInfo24) {
		_encryptedCustomInfo24 = encryptedCustomInfo24;
	}

	public String getEncryptedCustomInfo25() {
		return _encryptedCustomInfo25;
	}

	public void setEncryptedCustomInfo25(String encryptedCustomInfo25) {
		_encryptedCustomInfo25 = encryptedCustomInfo25;
	}

	public String getEncryptedCustomInfo26() {
		return _encryptedCustomInfo26;
	}

	public void setEncryptedCustomInfo26(String encryptedCustomInfo26) {
		_encryptedCustomInfo26 = encryptedCustomInfo26;
	}

	public String getEncryptedCustomInfo27() {
		return _encryptedCustomInfo27;
	}

	public void setEncryptedCustomInfo27(String encryptedCustomInfo27) {
		_encryptedCustomInfo27 = encryptedCustomInfo27;
	}

	public String getEncryptedCustomInfo28() {
		return _encryptedCustomInfo28;
	}

	public void setEncryptedCustomInfo28(String encryptedCustomInfo28) {
		_encryptedCustomInfo28 = encryptedCustomInfo28;
	}

	public String getEncryptedCustomInfo29() {
		return _encryptedCustomInfo29;
	}

	public void setEncryptedCustomInfo29(String encryptedCustomInfo29) {
		_encryptedCustomInfo29 = encryptedCustomInfo29;
	}

	public String getEncryptedCustomInfo30() {
		return _encryptedCustomInfo30;
	}

	public void setEncryptedCustomInfo30(String encryptedCustomInfo30) {
		_encryptedCustomInfo30 = encryptedCustomInfo30;
	}

	public String getComments() {
		return _comments;
	}

	public void setComments(String comments) {
		_comments = comments;
	}

	public int getOnExpireAction() {
		return _onExpireAction;
	}

	public void setOnExpireAction(int onExpireAction) {
		_onExpireAction = onExpireAction;
	}

	public int getNewUserBill() {
		return _newUserBill;
	}

	public void setNewUserBill(int newUserBill) {
		_newUserBill = newUserBill;
	}

	public Integer getMbrUserIndex() {
		return _mbrUserIndex;
	}

	public void setMbrUserIndex(Integer mbrUserIndex) {
		_mbrUserIndex = mbrUserIndex;
	}

	public boolean getIsMbr() {
		return _isMbr;
	}

	public boolean isIsMbr() {
		return _isMbr;
	}

	public void setIsMbr(boolean isMbr) {
		_isMbr = isMbr;
	}

	public int getAffiliateIndex() {
		return _affiliateIndex;
	}

	public void setAffiliateIndex(int affiliateIndex) {
		_affiliateIndex = affiliateIndex;
	}

	public int getPaymentMethod() {
		return _paymentMethod;
	}

	public void setPaymentMethod(int paymentMethod) {
		_paymentMethod = paymentMethod;
	}

	public String getToken() {
		return _token;
	}

	public void setToken(String token) {
		_token = token;
	}

	public String getEncryptedBankName() {
		return _encryptedBankName;
	}

	public void setEncryptedBankName(String encryptedBankName) {
		_encryptedBankName = encryptedBankName;
	}

	public String getEncryptedBankAddress() {
		return _encryptedBankAddress;
	}

	public void setEncryptedBankAddress(String encryptedBankAddress) {
		_encryptedBankAddress = encryptedBankAddress;
	}

	public String getEncryptedBankAccountName() {
		return _encryptedBankAccountName;
	}

	public void setEncryptedBankAccountName(String encryptedBankAccountName) {
		_encryptedBankAccountName = encryptedBankAccountName;
	}

	public String getEncryptedBankAccountNumber() {
		return _encryptedBankAccountNumber;
	}

	public void setEncryptedBankAccountNumber(
		String encryptedBankAccountNumber) {

		_encryptedBankAccountNumber = encryptedBankAccountNumber;
	}

	public String getTransferCurrencyType() {
		return _transferCurrencyType;
	}

	public void setTransferCurrencyType(String transferCurrencyType) {
		_transferCurrencyType = transferCurrencyType;
	}

	public int getNewPlanIndex() {
		return _newPlanIndex;
	}

	public void setNewPlanIndex(int newPlanIndex) {
		_newPlanIndex = newPlanIndex;
	}

	public String getLanguage() {
		return _language;
	}

	public void setLanguage(String language) {
		_language = language;
	}

	public String getPreferredCurrency() {
		return _preferredCurrency;
	}

	public void setPreferredCurrency(String preferredCurrency) {
		_preferredCurrency = preferredCurrency;
	}

	public String getEncryptedUserCategory() {
		return _encryptedUserCategory;
	}

	public void setEncryptedUserCategory(String encryptedUserCategory) {
		_encryptedUserCategory = encryptedUserCategory;
	}

	public String getUserIdentificationNo() {
		return _userIdentificationNo;
	}

	public void setUserIdentificationNo(String userIdentificationNo) {
		_userIdentificationNo = userIdentificationNo;
	}

	public String getEncryptedMobile() {
		return _encryptedMobile;
	}

	public void setEncryptedMobile(String encryptedMobile) {
		_encryptedMobile = encryptedMobile;
	}

	public String getEncryptedSecurityQuestion() {
		return _encryptedSecurityQuestion;
	}

	public void setEncryptedSecurityQuestion(String encryptedSecurityQuestion) {
		_encryptedSecurityQuestion = encryptedSecurityQuestion;
	}

	public String getEncryptedSecurityAnswer() {
		return _encryptedSecurityAnswer;
	}

	public void setEncryptedSecurityAnswer(String encryptedSecurityAnswer) {
		_encryptedSecurityAnswer = encryptedSecurityAnswer;
	}

	public String getEncryptedFaxHome() {
		return _encryptedFaxHome;
	}

	public void setEncryptedFaxHome(String encryptedFaxHome) {
		_encryptedFaxHome = encryptedFaxHome;
	}

	public String getEncryptedSalutation() {
		return _encryptedSalutation;
	}

	public void setEncryptedSalutation(String encryptedSalutation) {
		_encryptedSalutation = encryptedSalutation;
	}

	public Date getDateOfBirth() {
		return _dateOfBirth;
	}

	public void setDateOfBirth(Date dateOfBirth) {
		_dateOfBirth = dateOfBirth;
	}

	public String getUserFieldsUpdateFor() {
		return _userFieldsUpdateFor;
	}

	public void setUserFieldsUpdateFor(String userFieldsUpdateFor) {
		_userFieldsUpdateFor = userFieldsUpdateFor;
	}

	public Date getLastselfcarelogin() {
		return _lastselfcarelogin;
	}

	public void setLastselfcarelogin(Date lastselfcarelogin) {
		_lastselfcarelogin = lastselfcarelogin;
	}

	public int getPaymentResponsible() {
		return _paymentResponsible;
	}

	public void setPaymentResponsible(int paymentResponsible) {
		_paymentResponsible = paymentResponsible;
	}

	public Date getCustomDate1() {
		return _customDate1;
	}

	public void setCustomDate1(Date customDate1) {
		_customDate1 = customDate1;
	}

	public Date getCustomDate2() {
		return _customDate2;
	}

	public void setCustomDate2(Date customDate2) {
		_customDate2 = customDate2;
	}

	public Date getCustomDate3() {
		return _customDate3;
	}

	public void setCustomDate3(Date customDate3) {
		_customDate3 = customDate3;
	}

	public Date getCustomDate4() {
		return _customDate4;
	}

	public void setCustomDate4(Date customDate4) {
		_customDate4 = customDate4;
	}

	public Date getCustomDate5() {
		return _customDate5;
	}

	public void setCustomDate5(Date customDate5) {
		_customDate5 = customDate5;
	}

	private Date _historyDate;
	private long _userIndex;
	private String _encryptedFirstName;
	private String _encryptedMiddleName;
	private String _encryptedLastName;
	private String _encryptedCompany;
	private String _encryptedAddress1;
	private String _encryptedAddress2;
	private String _encryptedCity;
	private String _state;
	private String _country;
	private String _encryptedZip;
	private String _encryptedPhoneHome;
	private String _encryptedPhoneWork;
	private String _encryptedPhoneFax;
	private String _encryptedEmail;
	private Date _createDate;
	private Date _lastModify;
	private int _newUser;
	private int _taxType;
	private int _creditCardType;
	private String _creditCardNumber;
	private int _creditExpiration;
	private String _encryptedCreditHolderName;
	private String _encryptedCreditHolderAddress;
	private String _encryptedCreditHolderCity;
	private String _encryptedCreditHolderState;
	private String _encryptedCreditHolderCountry;
	private String _encryptedCreditHolderCityZip;
	private String _encryptedCustomInfo1;
	private String _encryptedCustomInfo2;
	private String _encryptedCustomInfo3;
	private String _encryptedCustomInfo4;
	private String _encryptedCustomInfo5;
	private String _encryptedCustomInfo6;
	private String _encryptedCustomInfo7;
	private String _encryptedCustomInfo8;
	private String _encryptedCustomInfo9;
	private String _encryptedCustomInfo10;
	private String _encryptedCustomInfo11;
	private String _encryptedCustomInfo12;
	private String _encryptedCustomInfo13;
	private String _encryptedCustomInfo14;
	private String _encryptedCustomInfo15;
	private String _encryptedCustomInfo16;
	private String _encryptedCustomInfo17;
	private String _encryptedCustomInfo18;
	private String _encryptedCustomInfo19;
	private String _encryptedCustomInfo20;
	private String _encryptedCustomInfo21;
	private String _encryptedCustomInfo22;
	private String _encryptedCustomInfo23;
	private String _encryptedCustomInfo24;
	private String _encryptedCustomInfo25;
	private String _encryptedCustomInfo26;
	private String _encryptedCustomInfo27;
	private String _encryptedCustomInfo28;
	private String _encryptedCustomInfo29;
	private String _encryptedCustomInfo30;
	private String _comments;
	private int _onExpireAction;
	private int _newUserBill;
	private Integer _mbrUserIndex;
	private boolean _isMbr;
	private int _affiliateIndex;
	private int _paymentMethod;
	private String _token;
	private String _encryptedBankName;
	private String _encryptedBankAddress;
	private String _encryptedBankAccountName;
	private String _encryptedBankAccountNumber;
	private String _transferCurrencyType;
	private int _newPlanIndex;
	private String _language;
	private String _preferredCurrency;
	private String _encryptedUserCategory;
	private String _userIdentificationNo;
	private String _encryptedMobile;
	private String _encryptedSecurityQuestion;
	private String _encryptedSecurityAnswer;
	private String _encryptedFaxHome;
	private String _encryptedSalutation;
	private Date _dateOfBirth;
	private String _userFieldsUpdateFor;
	private Date _lastselfcarelogin;
	private int _paymentResponsible;
	private Date _customDate1;
	private Date _customDate2;
	private Date _customDate3;
	private Date _customDate4;
	private Date _customDate5;

}