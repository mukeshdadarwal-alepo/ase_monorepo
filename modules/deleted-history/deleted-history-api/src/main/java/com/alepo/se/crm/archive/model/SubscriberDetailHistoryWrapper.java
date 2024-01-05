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
public class SubscriberDetailHistoryWrapper
	extends BaseModelWrapper<SubscriberDetailHistory>
	implements ModelWrapper<SubscriberDetailHistory>, SubscriberDetailHistory {

	public SubscriberDetailHistoryWrapper(
		SubscriberDetailHistory subscriberDetailHistory) {

		super(subscriberDetailHistory);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("historyDate", getHistoryDate());
		attributes.put("userIndex", getUserIndex());
		attributes.put("encryptedFirstName", getEncryptedFirstName());
		attributes.put("encryptedMiddleName", getEncryptedMiddleName());
		attributes.put("encryptedLastName", getEncryptedLastName());
		attributes.put("encryptedCompany", getEncryptedCompany());
		attributes.put("encryptedAddress1", getEncryptedAddress1());
		attributes.put("encryptedAddress2", getEncryptedAddress2());
		attributes.put("encryptedCity", getEncryptedCity());
		attributes.put("state", getState());
		attributes.put("country", getCountry());
		attributes.put("encryptedZip", getEncryptedZip());
		attributes.put("encryptedPhoneHome", getEncryptedPhoneHome());
		attributes.put("encryptedPhoneWork", getEncryptedPhoneWork());
		attributes.put("encryptedPhoneFax", getEncryptedPhoneFax());
		attributes.put("encryptedEmail", getEncryptedEmail());
		attributes.put("createDate", getCreateDate());
		attributes.put("lastModify", getLastModify());
		attributes.put("newUser", getNewUser());
		attributes.put("taxType", getTaxType());
		attributes.put("creditCardType", getCreditCardType());
		attributes.put("creditCardNumber", getCreditCardNumber());
		attributes.put("creditExpiration", getCreditExpiration());
		attributes.put(
			"encryptedCreditHolderName", getEncryptedCreditHolderName());
		attributes.put(
			"encryptedCreditHolderAddress", getEncryptedCreditHolderAddress());
		attributes.put(
			"encryptedCreditHolderCity", getEncryptedCreditHolderCity());
		attributes.put(
			"encryptedCreditHolderState", getEncryptedCreditHolderState());
		attributes.put(
			"encryptedCreditHolderCountry", getEncryptedCreditHolderCountry());
		attributes.put(
			"encryptedCreditHolderCityZip", getEncryptedCreditHolderCityZip());
		attributes.put("encryptedCustomInfo1", getEncryptedCustomInfo1());
		attributes.put("encryptedCustomInfo2", getEncryptedCustomInfo2());
		attributes.put("encryptedCustomInfo3", getEncryptedCustomInfo3());
		attributes.put("encryptedCustomInfo4", getEncryptedCustomInfo4());
		attributes.put("encryptedCustomInfo5", getEncryptedCustomInfo5());
		attributes.put("encryptedCustomInfo6", getEncryptedCustomInfo6());
		attributes.put("encryptedCustomInfo7", getEncryptedCustomInfo7());
		attributes.put("encryptedCustomInfo8", getEncryptedCustomInfo8());
		attributes.put("encryptedCustomInfo9", getEncryptedCustomInfo9());
		attributes.put("encryptedCustomInfo10", getEncryptedCustomInfo10());
		attributes.put("encryptedCustomInfo11", getEncryptedCustomInfo11());
		attributes.put("encryptedCustomInfo12", getEncryptedCustomInfo12());
		attributes.put("encryptedCustomInfo13", getEncryptedCustomInfo13());
		attributes.put("encryptedCustomInfo14", getEncryptedCustomInfo14());
		attributes.put("encryptedCustomInfo15", getEncryptedCustomInfo15());
		attributes.put("encryptedCustomInfo16", getEncryptedCustomInfo16());
		attributes.put("encryptedCustomInfo17", getEncryptedCustomInfo17());
		attributes.put("encryptedCustomInfo18", getEncryptedCustomInfo18());
		attributes.put("encryptedCustomInfo19", getEncryptedCustomInfo19());
		attributes.put("encryptedCustomInfo20", getEncryptedCustomInfo20());
		attributes.put("encryptedCustomInfo21", getEncryptedCustomInfo21());
		attributes.put("encryptedCustomInfo22", getEncryptedCustomInfo22());
		attributes.put("encryptedCustomInfo23", getEncryptedCustomInfo23());
		attributes.put("encryptedCustomInfo24", getEncryptedCustomInfo24());
		attributes.put("encryptedCustomInfo25", getEncryptedCustomInfo25());
		attributes.put("encryptedCustomInfo26", getEncryptedCustomInfo26());
		attributes.put("encryptedCustomInfo27", getEncryptedCustomInfo27());
		attributes.put("encryptedCustomInfo28", getEncryptedCustomInfo28());
		attributes.put("encryptedCustomInfo29", getEncryptedCustomInfo29());
		attributes.put("encryptedCustomInfo30", getEncryptedCustomInfo30());
		attributes.put("comments", getComments());
		attributes.put("onExpireAction", getOnExpireAction());
		attributes.put("newUserBill", getNewUserBill());
		attributes.put("mbrUserIndex", getMbrUserIndex());
		attributes.put("isMbr", isIsMbr());
		attributes.put("affiliateIndex", getAffiliateIndex());
		attributes.put("paymentMethod", getPaymentMethod());
		attributes.put("token", getToken());
		attributes.put("encryptedBankName", getEncryptedBankName());
		attributes.put("encryptedBankAddress", getEncryptedBankAddress());
		attributes.put(
			"encryptedBankAccountName", getEncryptedBankAccountName());
		attributes.put(
			"encryptedBankAccountNumber", getEncryptedBankAccountNumber());
		attributes.put("transferCurrencyType", getTransferCurrencyType());
		attributes.put("newPlanIndex", getNewPlanIndex());
		attributes.put("language", getLanguage());
		attributes.put("preferredCurrency", getPreferredCurrency());
		attributes.put("encryptedUserCategory", getEncryptedUserCategory());
		attributes.put("userIdentificationNo", getUserIdentificationNo());
		attributes.put("encryptedMobile", getEncryptedMobile());
		attributes.put(
			"encryptedSecurityQuestion", getEncryptedSecurityQuestion());
		attributes.put("encryptedSecurityAnswer", getEncryptedSecurityAnswer());
		attributes.put("encryptedFaxHome", getEncryptedFaxHome());
		attributes.put("encryptedSalutation", getEncryptedSalutation());
		attributes.put("dateOfBirth", getDateOfBirth());
		attributes.put("userFieldsUpdateFor", getUserFieldsUpdateFor());
		attributes.put("lastselfcarelogin", getLastselfcarelogin());
		attributes.put("paymentResponsible", getPaymentResponsible());
		attributes.put("customDate1", getCustomDate1());
		attributes.put("customDate2", getCustomDate2());
		attributes.put("customDate3", getCustomDate3());
		attributes.put("customDate4", getCustomDate4());
		attributes.put("customDate5", getCustomDate5());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Date historyDate = (Date)attributes.get("historyDate");

		if (historyDate != null) {
			setHistoryDate(historyDate);
		}

		Long userIndex = (Long)attributes.get("userIndex");

		if (userIndex != null) {
			setUserIndex(userIndex);
		}

		String encryptedFirstName = (String)attributes.get(
			"encryptedFirstName");

		if (encryptedFirstName != null) {
			setEncryptedFirstName(encryptedFirstName);
		}

		String encryptedMiddleName = (String)attributes.get(
			"encryptedMiddleName");

		if (encryptedMiddleName != null) {
			setEncryptedMiddleName(encryptedMiddleName);
		}

		String encryptedLastName = (String)attributes.get("encryptedLastName");

		if (encryptedLastName != null) {
			setEncryptedLastName(encryptedLastName);
		}

		String encryptedCompany = (String)attributes.get("encryptedCompany");

		if (encryptedCompany != null) {
			setEncryptedCompany(encryptedCompany);
		}

		String encryptedAddress1 = (String)attributes.get("encryptedAddress1");

		if (encryptedAddress1 != null) {
			setEncryptedAddress1(encryptedAddress1);
		}

		String encryptedAddress2 = (String)attributes.get("encryptedAddress2");

		if (encryptedAddress2 != null) {
			setEncryptedAddress2(encryptedAddress2);
		}

		String encryptedCity = (String)attributes.get("encryptedCity");

		if (encryptedCity != null) {
			setEncryptedCity(encryptedCity);
		}

		String state = (String)attributes.get("state");

		if (state != null) {
			setState(state);
		}

		String country = (String)attributes.get("country");

		if (country != null) {
			setCountry(country);
		}

		String encryptedZip = (String)attributes.get("encryptedZip");

		if (encryptedZip != null) {
			setEncryptedZip(encryptedZip);
		}

		String encryptedPhoneHome = (String)attributes.get(
			"encryptedPhoneHome");

		if (encryptedPhoneHome != null) {
			setEncryptedPhoneHome(encryptedPhoneHome);
		}

		String encryptedPhoneWork = (String)attributes.get(
			"encryptedPhoneWork");

		if (encryptedPhoneWork != null) {
			setEncryptedPhoneWork(encryptedPhoneWork);
		}

		String encryptedPhoneFax = (String)attributes.get("encryptedPhoneFax");

		if (encryptedPhoneFax != null) {
			setEncryptedPhoneFax(encryptedPhoneFax);
		}

		String encryptedEmail = (String)attributes.get("encryptedEmail");

		if (encryptedEmail != null) {
			setEncryptedEmail(encryptedEmail);
		}

		Date createDate = (Date)attributes.get("createDate");

		if (createDate != null) {
			setCreateDate(createDate);
		}

		Date lastModify = (Date)attributes.get("lastModify");

		if (lastModify != null) {
			setLastModify(lastModify);
		}

		Integer newUser = (Integer)attributes.get("newUser");

		if (newUser != null) {
			setNewUser(newUser);
		}

		Integer taxType = (Integer)attributes.get("taxType");

		if (taxType != null) {
			setTaxType(taxType);
		}

		Integer creditCardType = (Integer)attributes.get("creditCardType");

		if (creditCardType != null) {
			setCreditCardType(creditCardType);
		}

		String creditCardNumber = (String)attributes.get("creditCardNumber");

		if (creditCardNumber != null) {
			setCreditCardNumber(creditCardNumber);
		}

		Integer creditExpiration = (Integer)attributes.get("creditExpiration");

		if (creditExpiration != null) {
			setCreditExpiration(creditExpiration);
		}

		String encryptedCreditHolderName = (String)attributes.get(
			"encryptedCreditHolderName");

		if (encryptedCreditHolderName != null) {
			setEncryptedCreditHolderName(encryptedCreditHolderName);
		}

		String encryptedCreditHolderAddress = (String)attributes.get(
			"encryptedCreditHolderAddress");

		if (encryptedCreditHolderAddress != null) {
			setEncryptedCreditHolderAddress(encryptedCreditHolderAddress);
		}

		String encryptedCreditHolderCity = (String)attributes.get(
			"encryptedCreditHolderCity");

		if (encryptedCreditHolderCity != null) {
			setEncryptedCreditHolderCity(encryptedCreditHolderCity);
		}

		String encryptedCreditHolderState = (String)attributes.get(
			"encryptedCreditHolderState");

		if (encryptedCreditHolderState != null) {
			setEncryptedCreditHolderState(encryptedCreditHolderState);
		}

		String encryptedCreditHolderCountry = (String)attributes.get(
			"encryptedCreditHolderCountry");

		if (encryptedCreditHolderCountry != null) {
			setEncryptedCreditHolderCountry(encryptedCreditHolderCountry);
		}

		String encryptedCreditHolderCityZip = (String)attributes.get(
			"encryptedCreditHolderCityZip");

		if (encryptedCreditHolderCityZip != null) {
			setEncryptedCreditHolderCityZip(encryptedCreditHolderCityZip);
		}

		String encryptedCustomInfo1 = (String)attributes.get(
			"encryptedCustomInfo1");

		if (encryptedCustomInfo1 != null) {
			setEncryptedCustomInfo1(encryptedCustomInfo1);
		}

		String encryptedCustomInfo2 = (String)attributes.get(
			"encryptedCustomInfo2");

		if (encryptedCustomInfo2 != null) {
			setEncryptedCustomInfo2(encryptedCustomInfo2);
		}

		String encryptedCustomInfo3 = (String)attributes.get(
			"encryptedCustomInfo3");

		if (encryptedCustomInfo3 != null) {
			setEncryptedCustomInfo3(encryptedCustomInfo3);
		}

		String encryptedCustomInfo4 = (String)attributes.get(
			"encryptedCustomInfo4");

		if (encryptedCustomInfo4 != null) {
			setEncryptedCustomInfo4(encryptedCustomInfo4);
		}

		String encryptedCustomInfo5 = (String)attributes.get(
			"encryptedCustomInfo5");

		if (encryptedCustomInfo5 != null) {
			setEncryptedCustomInfo5(encryptedCustomInfo5);
		}

		String encryptedCustomInfo6 = (String)attributes.get(
			"encryptedCustomInfo6");

		if (encryptedCustomInfo6 != null) {
			setEncryptedCustomInfo6(encryptedCustomInfo6);
		}

		String encryptedCustomInfo7 = (String)attributes.get(
			"encryptedCustomInfo7");

		if (encryptedCustomInfo7 != null) {
			setEncryptedCustomInfo7(encryptedCustomInfo7);
		}

		String encryptedCustomInfo8 = (String)attributes.get(
			"encryptedCustomInfo8");

		if (encryptedCustomInfo8 != null) {
			setEncryptedCustomInfo8(encryptedCustomInfo8);
		}

		String encryptedCustomInfo9 = (String)attributes.get(
			"encryptedCustomInfo9");

		if (encryptedCustomInfo9 != null) {
			setEncryptedCustomInfo9(encryptedCustomInfo9);
		}

		String encryptedCustomInfo10 = (String)attributes.get(
			"encryptedCustomInfo10");

		if (encryptedCustomInfo10 != null) {
			setEncryptedCustomInfo10(encryptedCustomInfo10);
		}

		String encryptedCustomInfo11 = (String)attributes.get(
			"encryptedCustomInfo11");

		if (encryptedCustomInfo11 != null) {
			setEncryptedCustomInfo11(encryptedCustomInfo11);
		}

		String encryptedCustomInfo12 = (String)attributes.get(
			"encryptedCustomInfo12");

		if (encryptedCustomInfo12 != null) {
			setEncryptedCustomInfo12(encryptedCustomInfo12);
		}

		String encryptedCustomInfo13 = (String)attributes.get(
			"encryptedCustomInfo13");

		if (encryptedCustomInfo13 != null) {
			setEncryptedCustomInfo13(encryptedCustomInfo13);
		}

		String encryptedCustomInfo14 = (String)attributes.get(
			"encryptedCustomInfo14");

		if (encryptedCustomInfo14 != null) {
			setEncryptedCustomInfo14(encryptedCustomInfo14);
		}

		String encryptedCustomInfo15 = (String)attributes.get(
			"encryptedCustomInfo15");

		if (encryptedCustomInfo15 != null) {
			setEncryptedCustomInfo15(encryptedCustomInfo15);
		}

		String encryptedCustomInfo16 = (String)attributes.get(
			"encryptedCustomInfo16");

		if (encryptedCustomInfo16 != null) {
			setEncryptedCustomInfo16(encryptedCustomInfo16);
		}

		String encryptedCustomInfo17 = (String)attributes.get(
			"encryptedCustomInfo17");

		if (encryptedCustomInfo17 != null) {
			setEncryptedCustomInfo17(encryptedCustomInfo17);
		}

		String encryptedCustomInfo18 = (String)attributes.get(
			"encryptedCustomInfo18");

		if (encryptedCustomInfo18 != null) {
			setEncryptedCustomInfo18(encryptedCustomInfo18);
		}

		String encryptedCustomInfo19 = (String)attributes.get(
			"encryptedCustomInfo19");

		if (encryptedCustomInfo19 != null) {
			setEncryptedCustomInfo19(encryptedCustomInfo19);
		}

		String encryptedCustomInfo20 = (String)attributes.get(
			"encryptedCustomInfo20");

		if (encryptedCustomInfo20 != null) {
			setEncryptedCustomInfo20(encryptedCustomInfo20);
		}

		String encryptedCustomInfo21 = (String)attributes.get(
			"encryptedCustomInfo21");

		if (encryptedCustomInfo21 != null) {
			setEncryptedCustomInfo21(encryptedCustomInfo21);
		}

		String encryptedCustomInfo22 = (String)attributes.get(
			"encryptedCustomInfo22");

		if (encryptedCustomInfo22 != null) {
			setEncryptedCustomInfo22(encryptedCustomInfo22);
		}

		String encryptedCustomInfo23 = (String)attributes.get(
			"encryptedCustomInfo23");

		if (encryptedCustomInfo23 != null) {
			setEncryptedCustomInfo23(encryptedCustomInfo23);
		}

		String encryptedCustomInfo24 = (String)attributes.get(
			"encryptedCustomInfo24");

		if (encryptedCustomInfo24 != null) {
			setEncryptedCustomInfo24(encryptedCustomInfo24);
		}

		String encryptedCustomInfo25 = (String)attributes.get(
			"encryptedCustomInfo25");

		if (encryptedCustomInfo25 != null) {
			setEncryptedCustomInfo25(encryptedCustomInfo25);
		}

		String encryptedCustomInfo26 = (String)attributes.get(
			"encryptedCustomInfo26");

		if (encryptedCustomInfo26 != null) {
			setEncryptedCustomInfo26(encryptedCustomInfo26);
		}

		String encryptedCustomInfo27 = (String)attributes.get(
			"encryptedCustomInfo27");

		if (encryptedCustomInfo27 != null) {
			setEncryptedCustomInfo27(encryptedCustomInfo27);
		}

		String encryptedCustomInfo28 = (String)attributes.get(
			"encryptedCustomInfo28");

		if (encryptedCustomInfo28 != null) {
			setEncryptedCustomInfo28(encryptedCustomInfo28);
		}

		String encryptedCustomInfo29 = (String)attributes.get(
			"encryptedCustomInfo29");

		if (encryptedCustomInfo29 != null) {
			setEncryptedCustomInfo29(encryptedCustomInfo29);
		}

		String encryptedCustomInfo30 = (String)attributes.get(
			"encryptedCustomInfo30");

		if (encryptedCustomInfo30 != null) {
			setEncryptedCustomInfo30(encryptedCustomInfo30);
		}

		String comments = (String)attributes.get("comments");

		if (comments != null) {
			setComments(comments);
		}

		Integer onExpireAction = (Integer)attributes.get("onExpireAction");

		if (onExpireAction != null) {
			setOnExpireAction(onExpireAction);
		}

		Integer newUserBill = (Integer)attributes.get("newUserBill");

		if (newUserBill != null) {
			setNewUserBill(newUserBill);
		}

		Integer mbrUserIndex = (Integer)attributes.get("mbrUserIndex");

		if (mbrUserIndex != null) {
			setMbrUserIndex(mbrUserIndex);
		}

		Boolean isMbr = (Boolean)attributes.get("isMbr");

		if (isMbr != null) {
			setIsMbr(isMbr);
		}

		Integer affiliateIndex = (Integer)attributes.get("affiliateIndex");

		if (affiliateIndex != null) {
			setAffiliateIndex(affiliateIndex);
		}

		Integer paymentMethod = (Integer)attributes.get("paymentMethod");

		if (paymentMethod != null) {
			setPaymentMethod(paymentMethod);
		}

		String token = (String)attributes.get("token");

		if (token != null) {
			setToken(token);
		}

		String encryptedBankName = (String)attributes.get("encryptedBankName");

		if (encryptedBankName != null) {
			setEncryptedBankName(encryptedBankName);
		}

		String encryptedBankAddress = (String)attributes.get(
			"encryptedBankAddress");

		if (encryptedBankAddress != null) {
			setEncryptedBankAddress(encryptedBankAddress);
		}

		String encryptedBankAccountName = (String)attributes.get(
			"encryptedBankAccountName");

		if (encryptedBankAccountName != null) {
			setEncryptedBankAccountName(encryptedBankAccountName);
		}

		String encryptedBankAccountNumber = (String)attributes.get(
			"encryptedBankAccountNumber");

		if (encryptedBankAccountNumber != null) {
			setEncryptedBankAccountNumber(encryptedBankAccountNumber);
		}

		String transferCurrencyType = (String)attributes.get(
			"transferCurrencyType");

		if (transferCurrencyType != null) {
			setTransferCurrencyType(transferCurrencyType);
		}

		Integer newPlanIndex = (Integer)attributes.get("newPlanIndex");

		if (newPlanIndex != null) {
			setNewPlanIndex(newPlanIndex);
		}

		String language = (String)attributes.get("language");

		if (language != null) {
			setLanguage(language);
		}

		String preferredCurrency = (String)attributes.get("preferredCurrency");

		if (preferredCurrency != null) {
			setPreferredCurrency(preferredCurrency);
		}

		String encryptedUserCategory = (String)attributes.get(
			"encryptedUserCategory");

		if (encryptedUserCategory != null) {
			setEncryptedUserCategory(encryptedUserCategory);
		}

		String userIdentificationNo = (String)attributes.get(
			"userIdentificationNo");

		if (userIdentificationNo != null) {
			setUserIdentificationNo(userIdentificationNo);
		}

		String encryptedMobile = (String)attributes.get("encryptedMobile");

		if (encryptedMobile != null) {
			setEncryptedMobile(encryptedMobile);
		}

		String encryptedSecurityQuestion = (String)attributes.get(
			"encryptedSecurityQuestion");

		if (encryptedSecurityQuestion != null) {
			setEncryptedSecurityQuestion(encryptedSecurityQuestion);
		}

		String encryptedSecurityAnswer = (String)attributes.get(
			"encryptedSecurityAnswer");

		if (encryptedSecurityAnswer != null) {
			setEncryptedSecurityAnswer(encryptedSecurityAnswer);
		}

		String encryptedFaxHome = (String)attributes.get("encryptedFaxHome");

		if (encryptedFaxHome != null) {
			setEncryptedFaxHome(encryptedFaxHome);
		}

		String encryptedSalutation = (String)attributes.get(
			"encryptedSalutation");

		if (encryptedSalutation != null) {
			setEncryptedSalutation(encryptedSalutation);
		}

		Date dateOfBirth = (Date)attributes.get("dateOfBirth");

		if (dateOfBirth != null) {
			setDateOfBirth(dateOfBirth);
		}

		String userFieldsUpdateFor = (String)attributes.get(
			"userFieldsUpdateFor");

		if (userFieldsUpdateFor != null) {
			setUserFieldsUpdateFor(userFieldsUpdateFor);
		}

		Date lastselfcarelogin = (Date)attributes.get("lastselfcarelogin");

		if (lastselfcarelogin != null) {
			setLastselfcarelogin(lastselfcarelogin);
		}

		Integer paymentResponsible = (Integer)attributes.get(
			"paymentResponsible");

		if (paymentResponsible != null) {
			setPaymentResponsible(paymentResponsible);
		}

		Date customDate1 = (Date)attributes.get("customDate1");

		if (customDate1 != null) {
			setCustomDate1(customDate1);
		}

		Date customDate2 = (Date)attributes.get("customDate2");

		if (customDate2 != null) {
			setCustomDate2(customDate2);
		}

		Date customDate3 = (Date)attributes.get("customDate3");

		if (customDate3 != null) {
			setCustomDate3(customDate3);
		}

		Date customDate4 = (Date)attributes.get("customDate4");

		if (customDate4 != null) {
			setCustomDate4(customDate4);
		}

		Date customDate5 = (Date)attributes.get("customDate5");

		if (customDate5 != null) {
			setCustomDate5(customDate5);
		}
	}

	/**
	 * Returns the affiliate index of this subscriber detail history.
	 *
	 * @return the affiliate index of this subscriber detail history
	 */
	@Override
	public int getAffiliateIndex() {
		return model.getAffiliateIndex();
	}

	/**
	 * Returns the comments of this subscriber detail history.
	 *
	 * @return the comments of this subscriber detail history
	 */
	@Override
	public String getComments() {
		return model.getComments();
	}

	/**
	 * Returns the country of this subscriber detail history.
	 *
	 * @return the country of this subscriber detail history
	 */
	@Override
	public String getCountry() {
		return model.getCountry();
	}

	/**
	 * Returns the create date of this subscriber detail history.
	 *
	 * @return the create date of this subscriber detail history
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the credit card number of this subscriber detail history.
	 *
	 * @return the credit card number of this subscriber detail history
	 */
	@Override
	public String getCreditCardNumber() {
		return model.getCreditCardNumber();
	}

	/**
	 * Returns the credit card type of this subscriber detail history.
	 *
	 * @return the credit card type of this subscriber detail history
	 */
	@Override
	public int getCreditCardType() {
		return model.getCreditCardType();
	}

	/**
	 * Returns the credit expiration of this subscriber detail history.
	 *
	 * @return the credit expiration of this subscriber detail history
	 */
	@Override
	public int getCreditExpiration() {
		return model.getCreditExpiration();
	}

	/**
	 * Returns the custom date1 of this subscriber detail history.
	 *
	 * @return the custom date1 of this subscriber detail history
	 */
	@Override
	public Date getCustomDate1() {
		return model.getCustomDate1();
	}

	/**
	 * Returns the custom date2 of this subscriber detail history.
	 *
	 * @return the custom date2 of this subscriber detail history
	 */
	@Override
	public Date getCustomDate2() {
		return model.getCustomDate2();
	}

	/**
	 * Returns the custom date3 of this subscriber detail history.
	 *
	 * @return the custom date3 of this subscriber detail history
	 */
	@Override
	public Date getCustomDate3() {
		return model.getCustomDate3();
	}

	/**
	 * Returns the custom date4 of this subscriber detail history.
	 *
	 * @return the custom date4 of this subscriber detail history
	 */
	@Override
	public Date getCustomDate4() {
		return model.getCustomDate4();
	}

	/**
	 * Returns the custom date5 of this subscriber detail history.
	 *
	 * @return the custom date5 of this subscriber detail history
	 */
	@Override
	public Date getCustomDate5() {
		return model.getCustomDate5();
	}

	/**
	 * Returns the date of birth of this subscriber detail history.
	 *
	 * @return the date of birth of this subscriber detail history
	 */
	@Override
	public Date getDateOfBirth() {
		return model.getDateOfBirth();
	}

	/**
	 * Returns the encrypted address1 of this subscriber detail history.
	 *
	 * @return the encrypted address1 of this subscriber detail history
	 */
	@Override
	public String getEncryptedAddress1() {
		return model.getEncryptedAddress1();
	}

	/**
	 * Returns the encrypted address2 of this subscriber detail history.
	 *
	 * @return the encrypted address2 of this subscriber detail history
	 */
	@Override
	public String getEncryptedAddress2() {
		return model.getEncryptedAddress2();
	}

	/**
	 * Returns the encrypted bank account name of this subscriber detail history.
	 *
	 * @return the encrypted bank account name of this subscriber detail history
	 */
	@Override
	public String getEncryptedBankAccountName() {
		return model.getEncryptedBankAccountName();
	}

	/**
	 * Returns the encrypted bank account number of this subscriber detail history.
	 *
	 * @return the encrypted bank account number of this subscriber detail history
	 */
	@Override
	public String getEncryptedBankAccountNumber() {
		return model.getEncryptedBankAccountNumber();
	}

	/**
	 * Returns the encrypted bank address of this subscriber detail history.
	 *
	 * @return the encrypted bank address of this subscriber detail history
	 */
	@Override
	public String getEncryptedBankAddress() {
		return model.getEncryptedBankAddress();
	}

	/**
	 * Returns the encrypted bank name of this subscriber detail history.
	 *
	 * @return the encrypted bank name of this subscriber detail history
	 */
	@Override
	public String getEncryptedBankName() {
		return model.getEncryptedBankName();
	}

	/**
	 * Returns the encrypted city of this subscriber detail history.
	 *
	 * @return the encrypted city of this subscriber detail history
	 */
	@Override
	public String getEncryptedCity() {
		return model.getEncryptedCity();
	}

	/**
	 * Returns the encrypted company of this subscriber detail history.
	 *
	 * @return the encrypted company of this subscriber detail history
	 */
	@Override
	public String getEncryptedCompany() {
		return model.getEncryptedCompany();
	}

	/**
	 * Returns the encrypted credit holder address of this subscriber detail history.
	 *
	 * @return the encrypted credit holder address of this subscriber detail history
	 */
	@Override
	public String getEncryptedCreditHolderAddress() {
		return model.getEncryptedCreditHolderAddress();
	}

	/**
	 * Returns the encrypted credit holder city of this subscriber detail history.
	 *
	 * @return the encrypted credit holder city of this subscriber detail history
	 */
	@Override
	public String getEncryptedCreditHolderCity() {
		return model.getEncryptedCreditHolderCity();
	}

	/**
	 * Returns the encrypted credit holder city zip of this subscriber detail history.
	 *
	 * @return the encrypted credit holder city zip of this subscriber detail history
	 */
	@Override
	public String getEncryptedCreditHolderCityZip() {
		return model.getEncryptedCreditHolderCityZip();
	}

	/**
	 * Returns the encrypted credit holder country of this subscriber detail history.
	 *
	 * @return the encrypted credit holder country of this subscriber detail history
	 */
	@Override
	public String getEncryptedCreditHolderCountry() {
		return model.getEncryptedCreditHolderCountry();
	}

	/**
	 * Returns the encrypted credit holder name of this subscriber detail history.
	 *
	 * @return the encrypted credit holder name of this subscriber detail history
	 */
	@Override
	public String getEncryptedCreditHolderName() {
		return model.getEncryptedCreditHolderName();
	}

	/**
	 * Returns the encrypted credit holder state of this subscriber detail history.
	 *
	 * @return the encrypted credit holder state of this subscriber detail history
	 */
	@Override
	public String getEncryptedCreditHolderState() {
		return model.getEncryptedCreditHolderState();
	}

	/**
	 * Returns the encrypted custom info1 of this subscriber detail history.
	 *
	 * @return the encrypted custom info1 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo1() {
		return model.getEncryptedCustomInfo1();
	}

	/**
	 * Returns the encrypted custom info10 of this subscriber detail history.
	 *
	 * @return the encrypted custom info10 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo10() {
		return model.getEncryptedCustomInfo10();
	}

	/**
	 * Returns the encrypted custom info11 of this subscriber detail history.
	 *
	 * @return the encrypted custom info11 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo11() {
		return model.getEncryptedCustomInfo11();
	}

	/**
	 * Returns the encrypted custom info12 of this subscriber detail history.
	 *
	 * @return the encrypted custom info12 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo12() {
		return model.getEncryptedCustomInfo12();
	}

	/**
	 * Returns the encrypted custom info13 of this subscriber detail history.
	 *
	 * @return the encrypted custom info13 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo13() {
		return model.getEncryptedCustomInfo13();
	}

	/**
	 * Returns the encrypted custom info14 of this subscriber detail history.
	 *
	 * @return the encrypted custom info14 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo14() {
		return model.getEncryptedCustomInfo14();
	}

	/**
	 * Returns the encrypted custom info15 of this subscriber detail history.
	 *
	 * @return the encrypted custom info15 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo15() {
		return model.getEncryptedCustomInfo15();
	}

	/**
	 * Returns the encrypted custom info16 of this subscriber detail history.
	 *
	 * @return the encrypted custom info16 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo16() {
		return model.getEncryptedCustomInfo16();
	}

	/**
	 * Returns the encrypted custom info17 of this subscriber detail history.
	 *
	 * @return the encrypted custom info17 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo17() {
		return model.getEncryptedCustomInfo17();
	}

	/**
	 * Returns the encrypted custom info18 of this subscriber detail history.
	 *
	 * @return the encrypted custom info18 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo18() {
		return model.getEncryptedCustomInfo18();
	}

	/**
	 * Returns the encrypted custom info19 of this subscriber detail history.
	 *
	 * @return the encrypted custom info19 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo19() {
		return model.getEncryptedCustomInfo19();
	}

	/**
	 * Returns the encrypted custom info2 of this subscriber detail history.
	 *
	 * @return the encrypted custom info2 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo2() {
		return model.getEncryptedCustomInfo2();
	}

	/**
	 * Returns the encrypted custom info20 of this subscriber detail history.
	 *
	 * @return the encrypted custom info20 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo20() {
		return model.getEncryptedCustomInfo20();
	}

	/**
	 * Returns the encrypted custom info21 of this subscriber detail history.
	 *
	 * @return the encrypted custom info21 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo21() {
		return model.getEncryptedCustomInfo21();
	}

	/**
	 * Returns the encrypted custom info22 of this subscriber detail history.
	 *
	 * @return the encrypted custom info22 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo22() {
		return model.getEncryptedCustomInfo22();
	}

	/**
	 * Returns the encrypted custom info23 of this subscriber detail history.
	 *
	 * @return the encrypted custom info23 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo23() {
		return model.getEncryptedCustomInfo23();
	}

	/**
	 * Returns the encrypted custom info24 of this subscriber detail history.
	 *
	 * @return the encrypted custom info24 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo24() {
		return model.getEncryptedCustomInfo24();
	}

	/**
	 * Returns the encrypted custom info25 of this subscriber detail history.
	 *
	 * @return the encrypted custom info25 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo25() {
		return model.getEncryptedCustomInfo25();
	}

	/**
	 * Returns the encrypted custom info26 of this subscriber detail history.
	 *
	 * @return the encrypted custom info26 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo26() {
		return model.getEncryptedCustomInfo26();
	}

	/**
	 * Returns the encrypted custom info27 of this subscriber detail history.
	 *
	 * @return the encrypted custom info27 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo27() {
		return model.getEncryptedCustomInfo27();
	}

	/**
	 * Returns the encrypted custom info28 of this subscriber detail history.
	 *
	 * @return the encrypted custom info28 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo28() {
		return model.getEncryptedCustomInfo28();
	}

	/**
	 * Returns the encrypted custom info29 of this subscriber detail history.
	 *
	 * @return the encrypted custom info29 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo29() {
		return model.getEncryptedCustomInfo29();
	}

	/**
	 * Returns the encrypted custom info3 of this subscriber detail history.
	 *
	 * @return the encrypted custom info3 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo3() {
		return model.getEncryptedCustomInfo3();
	}

	/**
	 * Returns the encrypted custom info30 of this subscriber detail history.
	 *
	 * @return the encrypted custom info30 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo30() {
		return model.getEncryptedCustomInfo30();
	}

	/**
	 * Returns the encrypted custom info4 of this subscriber detail history.
	 *
	 * @return the encrypted custom info4 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo4() {
		return model.getEncryptedCustomInfo4();
	}

	/**
	 * Returns the encrypted custom info5 of this subscriber detail history.
	 *
	 * @return the encrypted custom info5 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo5() {
		return model.getEncryptedCustomInfo5();
	}

	/**
	 * Returns the encrypted custom info6 of this subscriber detail history.
	 *
	 * @return the encrypted custom info6 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo6() {
		return model.getEncryptedCustomInfo6();
	}

	/**
	 * Returns the encrypted custom info7 of this subscriber detail history.
	 *
	 * @return the encrypted custom info7 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo7() {
		return model.getEncryptedCustomInfo7();
	}

	/**
	 * Returns the encrypted custom info8 of this subscriber detail history.
	 *
	 * @return the encrypted custom info8 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo8() {
		return model.getEncryptedCustomInfo8();
	}

	/**
	 * Returns the encrypted custom info9 of this subscriber detail history.
	 *
	 * @return the encrypted custom info9 of this subscriber detail history
	 */
	@Override
	public String getEncryptedCustomInfo9() {
		return model.getEncryptedCustomInfo9();
	}

	/**
	 * Returns the encrypted email of this subscriber detail history.
	 *
	 * @return the encrypted email of this subscriber detail history
	 */
	@Override
	public String getEncryptedEmail() {
		return model.getEncryptedEmail();
	}

	/**
	 * Returns the encrypted fax home of this subscriber detail history.
	 *
	 * @return the encrypted fax home of this subscriber detail history
	 */
	@Override
	public String getEncryptedFaxHome() {
		return model.getEncryptedFaxHome();
	}

	/**
	 * Returns the encrypted first name of this subscriber detail history.
	 *
	 * @return the encrypted first name of this subscriber detail history
	 */
	@Override
	public String getEncryptedFirstName() {
		return model.getEncryptedFirstName();
	}

	/**
	 * Returns the encrypted last name of this subscriber detail history.
	 *
	 * @return the encrypted last name of this subscriber detail history
	 */
	@Override
	public String getEncryptedLastName() {
		return model.getEncryptedLastName();
	}

	/**
	 * Returns the encrypted middle name of this subscriber detail history.
	 *
	 * @return the encrypted middle name of this subscriber detail history
	 */
	@Override
	public String getEncryptedMiddleName() {
		return model.getEncryptedMiddleName();
	}

	/**
	 * Returns the encrypted mobile of this subscriber detail history.
	 *
	 * @return the encrypted mobile of this subscriber detail history
	 */
	@Override
	public String getEncryptedMobile() {
		return model.getEncryptedMobile();
	}

	/**
	 * Returns the encrypted phone fax of this subscriber detail history.
	 *
	 * @return the encrypted phone fax of this subscriber detail history
	 */
	@Override
	public String getEncryptedPhoneFax() {
		return model.getEncryptedPhoneFax();
	}

	/**
	 * Returns the encrypted phone home of this subscriber detail history.
	 *
	 * @return the encrypted phone home of this subscriber detail history
	 */
	@Override
	public String getEncryptedPhoneHome() {
		return model.getEncryptedPhoneHome();
	}

	/**
	 * Returns the encrypted phone work of this subscriber detail history.
	 *
	 * @return the encrypted phone work of this subscriber detail history
	 */
	@Override
	public String getEncryptedPhoneWork() {
		return model.getEncryptedPhoneWork();
	}

	/**
	 * Returns the encrypted salutation of this subscriber detail history.
	 *
	 * @return the encrypted salutation of this subscriber detail history
	 */
	@Override
	public String getEncryptedSalutation() {
		return model.getEncryptedSalutation();
	}

	/**
	 * Returns the encrypted security answer of this subscriber detail history.
	 *
	 * @return the encrypted security answer of this subscriber detail history
	 */
	@Override
	public String getEncryptedSecurityAnswer() {
		return model.getEncryptedSecurityAnswer();
	}

	/**
	 * Returns the encrypted security question of this subscriber detail history.
	 *
	 * @return the encrypted security question of this subscriber detail history
	 */
	@Override
	public String getEncryptedSecurityQuestion() {
		return model.getEncryptedSecurityQuestion();
	}

	/**
	 * Returns the encrypted user category of this subscriber detail history.
	 *
	 * @return the encrypted user category of this subscriber detail history
	 */
	@Override
	public String getEncryptedUserCategory() {
		return model.getEncryptedUserCategory();
	}

	/**
	 * Returns the encrypted zip of this subscriber detail history.
	 *
	 * @return the encrypted zip of this subscriber detail history
	 */
	@Override
	public String getEncryptedZip() {
		return model.getEncryptedZip();
	}

	/**
	 * Returns the history date of this subscriber detail history.
	 *
	 * @return the history date of this subscriber detail history
	 */
	@Override
	public Date getHistoryDate() {
		return model.getHistoryDate();
	}

	/**
	 * Returns the is mbr of this subscriber detail history.
	 *
	 * @return the is mbr of this subscriber detail history
	 */
	@Override
	public boolean getIsMbr() {
		return model.getIsMbr();
	}

	/**
	 * Returns the language of this subscriber detail history.
	 *
	 * @return the language of this subscriber detail history
	 */
	@Override
	public String getLanguage() {
		return model.getLanguage();
	}

	/**
	 * Returns the last modify of this subscriber detail history.
	 *
	 * @return the last modify of this subscriber detail history
	 */
	@Override
	public Date getLastModify() {
		return model.getLastModify();
	}

	/**
	 * Returns the lastselfcarelogin of this subscriber detail history.
	 *
	 * @return the lastselfcarelogin of this subscriber detail history
	 */
	@Override
	public Date getLastselfcarelogin() {
		return model.getLastselfcarelogin();
	}

	/**
	 * Returns the mbr user index of this subscriber detail history.
	 *
	 * @return the mbr user index of this subscriber detail history
	 */
	@Override
	public Integer getMbrUserIndex() {
		return model.getMbrUserIndex();
	}

	/**
	 * Returns the new plan index of this subscriber detail history.
	 *
	 * @return the new plan index of this subscriber detail history
	 */
	@Override
	public int getNewPlanIndex() {
		return model.getNewPlanIndex();
	}

	/**
	 * Returns the new user of this subscriber detail history.
	 *
	 * @return the new user of this subscriber detail history
	 */
	@Override
	public int getNewUser() {
		return model.getNewUser();
	}

	/**
	 * Returns the new user bill of this subscriber detail history.
	 *
	 * @return the new user bill of this subscriber detail history
	 */
	@Override
	public int getNewUserBill() {
		return model.getNewUserBill();
	}

	/**
	 * Returns the on expire action of this subscriber detail history.
	 *
	 * @return the on expire action of this subscriber detail history
	 */
	@Override
	public int getOnExpireAction() {
		return model.getOnExpireAction();
	}

	/**
	 * Returns the payment method of this subscriber detail history.
	 *
	 * @return the payment method of this subscriber detail history
	 */
	@Override
	public int getPaymentMethod() {
		return model.getPaymentMethod();
	}

	/**
	 * Returns the payment responsible of this subscriber detail history.
	 *
	 * @return the payment responsible of this subscriber detail history
	 */
	@Override
	public int getPaymentResponsible() {
		return model.getPaymentResponsible();
	}

	/**
	 * Returns the preferred currency of this subscriber detail history.
	 *
	 * @return the preferred currency of this subscriber detail history
	 */
	@Override
	public String getPreferredCurrency() {
		return model.getPreferredCurrency();
	}

	/**
	 * Returns the primary key of this subscriber detail history.
	 *
	 * @return the primary key of this subscriber detail history
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the state of this subscriber detail history.
	 *
	 * @return the state of this subscriber detail history
	 */
	@Override
	public String getState() {
		return model.getState();
	}

	/**
	 * Returns the tax type of this subscriber detail history.
	 *
	 * @return the tax type of this subscriber detail history
	 */
	@Override
	public int getTaxType() {
		return model.getTaxType();
	}

	/**
	 * Returns the token of this subscriber detail history.
	 *
	 * @return the token of this subscriber detail history
	 */
	@Override
	public String getToken() {
		return model.getToken();
	}

	/**
	 * Returns the transfer currency type of this subscriber detail history.
	 *
	 * @return the transfer currency type of this subscriber detail history
	 */
	@Override
	public String getTransferCurrencyType() {
		return model.getTransferCurrencyType();
	}

	/**
	 * Returns the user fields update for of this subscriber detail history.
	 *
	 * @return the user fields update for of this subscriber detail history
	 */
	@Override
	public String getUserFieldsUpdateFor() {
		return model.getUserFieldsUpdateFor();
	}

	/**
	 * Returns the user identification no of this subscriber detail history.
	 *
	 * @return the user identification no of this subscriber detail history
	 */
	@Override
	public String getUserIdentificationNo() {
		return model.getUserIdentificationNo();
	}

	/**
	 * Returns the user index of this subscriber detail history.
	 *
	 * @return the user index of this subscriber detail history
	 */
	@Override
	public long getUserIndex() {
		return model.getUserIndex();
	}

	/**
	 * Returns <code>true</code> if this subscriber detail history is is mbr.
	 *
	 * @return <code>true</code> if this subscriber detail history is is mbr; <code>false</code> otherwise
	 */
	@Override
	public boolean isIsMbr() {
		return model.isIsMbr();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the affiliate index of this subscriber detail history.
	 *
	 * @param affiliateIndex the affiliate index of this subscriber detail history
	 */
	@Override
	public void setAffiliateIndex(int affiliateIndex) {
		model.setAffiliateIndex(affiliateIndex);
	}

	/**
	 * Sets the comments of this subscriber detail history.
	 *
	 * @param comments the comments of this subscriber detail history
	 */
	@Override
	public void setComments(String comments) {
		model.setComments(comments);
	}

	/**
	 * Sets the country of this subscriber detail history.
	 *
	 * @param country the country of this subscriber detail history
	 */
	@Override
	public void setCountry(String country) {
		model.setCountry(country);
	}

	/**
	 * Sets the create date of this subscriber detail history.
	 *
	 * @param createDate the create date of this subscriber detail history
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the credit card number of this subscriber detail history.
	 *
	 * @param creditCardNumber the credit card number of this subscriber detail history
	 */
	@Override
	public void setCreditCardNumber(String creditCardNumber) {
		model.setCreditCardNumber(creditCardNumber);
	}

	/**
	 * Sets the credit card type of this subscriber detail history.
	 *
	 * @param creditCardType the credit card type of this subscriber detail history
	 */
	@Override
	public void setCreditCardType(int creditCardType) {
		model.setCreditCardType(creditCardType);
	}

	/**
	 * Sets the credit expiration of this subscriber detail history.
	 *
	 * @param creditExpiration the credit expiration of this subscriber detail history
	 */
	@Override
	public void setCreditExpiration(int creditExpiration) {
		model.setCreditExpiration(creditExpiration);
	}

	/**
	 * Sets the custom date1 of this subscriber detail history.
	 *
	 * @param customDate1 the custom date1 of this subscriber detail history
	 */
	@Override
	public void setCustomDate1(Date customDate1) {
		model.setCustomDate1(customDate1);
	}

	/**
	 * Sets the custom date2 of this subscriber detail history.
	 *
	 * @param customDate2 the custom date2 of this subscriber detail history
	 */
	@Override
	public void setCustomDate2(Date customDate2) {
		model.setCustomDate2(customDate2);
	}

	/**
	 * Sets the custom date3 of this subscriber detail history.
	 *
	 * @param customDate3 the custom date3 of this subscriber detail history
	 */
	@Override
	public void setCustomDate3(Date customDate3) {
		model.setCustomDate3(customDate3);
	}

	/**
	 * Sets the custom date4 of this subscriber detail history.
	 *
	 * @param customDate4 the custom date4 of this subscriber detail history
	 */
	@Override
	public void setCustomDate4(Date customDate4) {
		model.setCustomDate4(customDate4);
	}

	/**
	 * Sets the custom date5 of this subscriber detail history.
	 *
	 * @param customDate5 the custom date5 of this subscriber detail history
	 */
	@Override
	public void setCustomDate5(Date customDate5) {
		model.setCustomDate5(customDate5);
	}

	/**
	 * Sets the date of birth of this subscriber detail history.
	 *
	 * @param dateOfBirth the date of birth of this subscriber detail history
	 */
	@Override
	public void setDateOfBirth(Date dateOfBirth) {
		model.setDateOfBirth(dateOfBirth);
	}

	/**
	 * Sets the encrypted address1 of this subscriber detail history.
	 *
	 * @param encryptedAddress1 the encrypted address1 of this subscriber detail history
	 */
	@Override
	public void setEncryptedAddress1(String encryptedAddress1) {
		model.setEncryptedAddress1(encryptedAddress1);
	}

	/**
	 * Sets the encrypted address2 of this subscriber detail history.
	 *
	 * @param encryptedAddress2 the encrypted address2 of this subscriber detail history
	 */
	@Override
	public void setEncryptedAddress2(String encryptedAddress2) {
		model.setEncryptedAddress2(encryptedAddress2);
	}

	/**
	 * Sets the encrypted bank account name of this subscriber detail history.
	 *
	 * @param encryptedBankAccountName the encrypted bank account name of this subscriber detail history
	 */
	@Override
	public void setEncryptedBankAccountName(String encryptedBankAccountName) {
		model.setEncryptedBankAccountName(encryptedBankAccountName);
	}

	/**
	 * Sets the encrypted bank account number of this subscriber detail history.
	 *
	 * @param encryptedBankAccountNumber the encrypted bank account number of this subscriber detail history
	 */
	@Override
	public void setEncryptedBankAccountNumber(
		String encryptedBankAccountNumber) {

		model.setEncryptedBankAccountNumber(encryptedBankAccountNumber);
	}

	/**
	 * Sets the encrypted bank address of this subscriber detail history.
	 *
	 * @param encryptedBankAddress the encrypted bank address of this subscriber detail history
	 */
	@Override
	public void setEncryptedBankAddress(String encryptedBankAddress) {
		model.setEncryptedBankAddress(encryptedBankAddress);
	}

	/**
	 * Sets the encrypted bank name of this subscriber detail history.
	 *
	 * @param encryptedBankName the encrypted bank name of this subscriber detail history
	 */
	@Override
	public void setEncryptedBankName(String encryptedBankName) {
		model.setEncryptedBankName(encryptedBankName);
	}

	/**
	 * Sets the encrypted city of this subscriber detail history.
	 *
	 * @param encryptedCity the encrypted city of this subscriber detail history
	 */
	@Override
	public void setEncryptedCity(String encryptedCity) {
		model.setEncryptedCity(encryptedCity);
	}

	/**
	 * Sets the encrypted company of this subscriber detail history.
	 *
	 * @param encryptedCompany the encrypted company of this subscriber detail history
	 */
	@Override
	public void setEncryptedCompany(String encryptedCompany) {
		model.setEncryptedCompany(encryptedCompany);
	}

	/**
	 * Sets the encrypted credit holder address of this subscriber detail history.
	 *
	 * @param encryptedCreditHolderAddress the encrypted credit holder address of this subscriber detail history
	 */
	@Override
	public void setEncryptedCreditHolderAddress(
		String encryptedCreditHolderAddress) {

		model.setEncryptedCreditHolderAddress(encryptedCreditHolderAddress);
	}

	/**
	 * Sets the encrypted credit holder city of this subscriber detail history.
	 *
	 * @param encryptedCreditHolderCity the encrypted credit holder city of this subscriber detail history
	 */
	@Override
	public void setEncryptedCreditHolderCity(String encryptedCreditHolderCity) {
		model.setEncryptedCreditHolderCity(encryptedCreditHolderCity);
	}

	/**
	 * Sets the encrypted credit holder city zip of this subscriber detail history.
	 *
	 * @param encryptedCreditHolderCityZip the encrypted credit holder city zip of this subscriber detail history
	 */
	@Override
	public void setEncryptedCreditHolderCityZip(
		String encryptedCreditHolderCityZip) {

		model.setEncryptedCreditHolderCityZip(encryptedCreditHolderCityZip);
	}

	/**
	 * Sets the encrypted credit holder country of this subscriber detail history.
	 *
	 * @param encryptedCreditHolderCountry the encrypted credit holder country of this subscriber detail history
	 */
	@Override
	public void setEncryptedCreditHolderCountry(
		String encryptedCreditHolderCountry) {

		model.setEncryptedCreditHolderCountry(encryptedCreditHolderCountry);
	}

	/**
	 * Sets the encrypted credit holder name of this subscriber detail history.
	 *
	 * @param encryptedCreditHolderName the encrypted credit holder name of this subscriber detail history
	 */
	@Override
	public void setEncryptedCreditHolderName(String encryptedCreditHolderName) {
		model.setEncryptedCreditHolderName(encryptedCreditHolderName);
	}

	/**
	 * Sets the encrypted credit holder state of this subscriber detail history.
	 *
	 * @param encryptedCreditHolderState the encrypted credit holder state of this subscriber detail history
	 */
	@Override
	public void setEncryptedCreditHolderState(
		String encryptedCreditHolderState) {

		model.setEncryptedCreditHolderState(encryptedCreditHolderState);
	}

	/**
	 * Sets the encrypted custom info1 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo1 the encrypted custom info1 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo1(String encryptedCustomInfo1) {
		model.setEncryptedCustomInfo1(encryptedCustomInfo1);
	}

	/**
	 * Sets the encrypted custom info10 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo10 the encrypted custom info10 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo10(String encryptedCustomInfo10) {
		model.setEncryptedCustomInfo10(encryptedCustomInfo10);
	}

	/**
	 * Sets the encrypted custom info11 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo11 the encrypted custom info11 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo11(String encryptedCustomInfo11) {
		model.setEncryptedCustomInfo11(encryptedCustomInfo11);
	}

	/**
	 * Sets the encrypted custom info12 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo12 the encrypted custom info12 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo12(String encryptedCustomInfo12) {
		model.setEncryptedCustomInfo12(encryptedCustomInfo12);
	}

	/**
	 * Sets the encrypted custom info13 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo13 the encrypted custom info13 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo13(String encryptedCustomInfo13) {
		model.setEncryptedCustomInfo13(encryptedCustomInfo13);
	}

	/**
	 * Sets the encrypted custom info14 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo14 the encrypted custom info14 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo14(String encryptedCustomInfo14) {
		model.setEncryptedCustomInfo14(encryptedCustomInfo14);
	}

	/**
	 * Sets the encrypted custom info15 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo15 the encrypted custom info15 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo15(String encryptedCustomInfo15) {
		model.setEncryptedCustomInfo15(encryptedCustomInfo15);
	}

	/**
	 * Sets the encrypted custom info16 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo16 the encrypted custom info16 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo16(String encryptedCustomInfo16) {
		model.setEncryptedCustomInfo16(encryptedCustomInfo16);
	}

	/**
	 * Sets the encrypted custom info17 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo17 the encrypted custom info17 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo17(String encryptedCustomInfo17) {
		model.setEncryptedCustomInfo17(encryptedCustomInfo17);
	}

	/**
	 * Sets the encrypted custom info18 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo18 the encrypted custom info18 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo18(String encryptedCustomInfo18) {
		model.setEncryptedCustomInfo18(encryptedCustomInfo18);
	}

	/**
	 * Sets the encrypted custom info19 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo19 the encrypted custom info19 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo19(String encryptedCustomInfo19) {
		model.setEncryptedCustomInfo19(encryptedCustomInfo19);
	}

	/**
	 * Sets the encrypted custom info2 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo2 the encrypted custom info2 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo2(String encryptedCustomInfo2) {
		model.setEncryptedCustomInfo2(encryptedCustomInfo2);
	}

	/**
	 * Sets the encrypted custom info20 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo20 the encrypted custom info20 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo20(String encryptedCustomInfo20) {
		model.setEncryptedCustomInfo20(encryptedCustomInfo20);
	}

	/**
	 * Sets the encrypted custom info21 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo21 the encrypted custom info21 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo21(String encryptedCustomInfo21) {
		model.setEncryptedCustomInfo21(encryptedCustomInfo21);
	}

	/**
	 * Sets the encrypted custom info22 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo22 the encrypted custom info22 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo22(String encryptedCustomInfo22) {
		model.setEncryptedCustomInfo22(encryptedCustomInfo22);
	}

	/**
	 * Sets the encrypted custom info23 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo23 the encrypted custom info23 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo23(String encryptedCustomInfo23) {
		model.setEncryptedCustomInfo23(encryptedCustomInfo23);
	}

	/**
	 * Sets the encrypted custom info24 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo24 the encrypted custom info24 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo24(String encryptedCustomInfo24) {
		model.setEncryptedCustomInfo24(encryptedCustomInfo24);
	}

	/**
	 * Sets the encrypted custom info25 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo25 the encrypted custom info25 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo25(String encryptedCustomInfo25) {
		model.setEncryptedCustomInfo25(encryptedCustomInfo25);
	}

	/**
	 * Sets the encrypted custom info26 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo26 the encrypted custom info26 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo26(String encryptedCustomInfo26) {
		model.setEncryptedCustomInfo26(encryptedCustomInfo26);
	}

	/**
	 * Sets the encrypted custom info27 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo27 the encrypted custom info27 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo27(String encryptedCustomInfo27) {
		model.setEncryptedCustomInfo27(encryptedCustomInfo27);
	}

	/**
	 * Sets the encrypted custom info28 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo28 the encrypted custom info28 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo28(String encryptedCustomInfo28) {
		model.setEncryptedCustomInfo28(encryptedCustomInfo28);
	}

	/**
	 * Sets the encrypted custom info29 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo29 the encrypted custom info29 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo29(String encryptedCustomInfo29) {
		model.setEncryptedCustomInfo29(encryptedCustomInfo29);
	}

	/**
	 * Sets the encrypted custom info3 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo3 the encrypted custom info3 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo3(String encryptedCustomInfo3) {
		model.setEncryptedCustomInfo3(encryptedCustomInfo3);
	}

	/**
	 * Sets the encrypted custom info30 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo30 the encrypted custom info30 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo30(String encryptedCustomInfo30) {
		model.setEncryptedCustomInfo30(encryptedCustomInfo30);
	}

	/**
	 * Sets the encrypted custom info4 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo4 the encrypted custom info4 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo4(String encryptedCustomInfo4) {
		model.setEncryptedCustomInfo4(encryptedCustomInfo4);
	}

	/**
	 * Sets the encrypted custom info5 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo5 the encrypted custom info5 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo5(String encryptedCustomInfo5) {
		model.setEncryptedCustomInfo5(encryptedCustomInfo5);
	}

	/**
	 * Sets the encrypted custom info6 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo6 the encrypted custom info6 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo6(String encryptedCustomInfo6) {
		model.setEncryptedCustomInfo6(encryptedCustomInfo6);
	}

	/**
	 * Sets the encrypted custom info7 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo7 the encrypted custom info7 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo7(String encryptedCustomInfo7) {
		model.setEncryptedCustomInfo7(encryptedCustomInfo7);
	}

	/**
	 * Sets the encrypted custom info8 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo8 the encrypted custom info8 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo8(String encryptedCustomInfo8) {
		model.setEncryptedCustomInfo8(encryptedCustomInfo8);
	}

	/**
	 * Sets the encrypted custom info9 of this subscriber detail history.
	 *
	 * @param encryptedCustomInfo9 the encrypted custom info9 of this subscriber detail history
	 */
	@Override
	public void setEncryptedCustomInfo9(String encryptedCustomInfo9) {
		model.setEncryptedCustomInfo9(encryptedCustomInfo9);
	}

	/**
	 * Sets the encrypted email of this subscriber detail history.
	 *
	 * @param encryptedEmail the encrypted email of this subscriber detail history
	 */
	@Override
	public void setEncryptedEmail(String encryptedEmail) {
		model.setEncryptedEmail(encryptedEmail);
	}

	/**
	 * Sets the encrypted fax home of this subscriber detail history.
	 *
	 * @param encryptedFaxHome the encrypted fax home of this subscriber detail history
	 */
	@Override
	public void setEncryptedFaxHome(String encryptedFaxHome) {
		model.setEncryptedFaxHome(encryptedFaxHome);
	}

	/**
	 * Sets the encrypted first name of this subscriber detail history.
	 *
	 * @param encryptedFirstName the encrypted first name of this subscriber detail history
	 */
	@Override
	public void setEncryptedFirstName(String encryptedFirstName) {
		model.setEncryptedFirstName(encryptedFirstName);
	}

	/**
	 * Sets the encrypted last name of this subscriber detail history.
	 *
	 * @param encryptedLastName the encrypted last name of this subscriber detail history
	 */
	@Override
	public void setEncryptedLastName(String encryptedLastName) {
		model.setEncryptedLastName(encryptedLastName);
	}

	/**
	 * Sets the encrypted middle name of this subscriber detail history.
	 *
	 * @param encryptedMiddleName the encrypted middle name of this subscriber detail history
	 */
	@Override
	public void setEncryptedMiddleName(String encryptedMiddleName) {
		model.setEncryptedMiddleName(encryptedMiddleName);
	}

	/**
	 * Sets the encrypted mobile of this subscriber detail history.
	 *
	 * @param encryptedMobile the encrypted mobile of this subscriber detail history
	 */
	@Override
	public void setEncryptedMobile(String encryptedMobile) {
		model.setEncryptedMobile(encryptedMobile);
	}

	/**
	 * Sets the encrypted phone fax of this subscriber detail history.
	 *
	 * @param encryptedPhoneFax the encrypted phone fax of this subscriber detail history
	 */
	@Override
	public void setEncryptedPhoneFax(String encryptedPhoneFax) {
		model.setEncryptedPhoneFax(encryptedPhoneFax);
	}

	/**
	 * Sets the encrypted phone home of this subscriber detail history.
	 *
	 * @param encryptedPhoneHome the encrypted phone home of this subscriber detail history
	 */
	@Override
	public void setEncryptedPhoneHome(String encryptedPhoneHome) {
		model.setEncryptedPhoneHome(encryptedPhoneHome);
	}

	/**
	 * Sets the encrypted phone work of this subscriber detail history.
	 *
	 * @param encryptedPhoneWork the encrypted phone work of this subscriber detail history
	 */
	@Override
	public void setEncryptedPhoneWork(String encryptedPhoneWork) {
		model.setEncryptedPhoneWork(encryptedPhoneWork);
	}

	/**
	 * Sets the encrypted salutation of this subscriber detail history.
	 *
	 * @param encryptedSalutation the encrypted salutation of this subscriber detail history
	 */
	@Override
	public void setEncryptedSalutation(String encryptedSalutation) {
		model.setEncryptedSalutation(encryptedSalutation);
	}

	/**
	 * Sets the encrypted security answer of this subscriber detail history.
	 *
	 * @param encryptedSecurityAnswer the encrypted security answer of this subscriber detail history
	 */
	@Override
	public void setEncryptedSecurityAnswer(String encryptedSecurityAnswer) {
		model.setEncryptedSecurityAnswer(encryptedSecurityAnswer);
	}

	/**
	 * Sets the encrypted security question of this subscriber detail history.
	 *
	 * @param encryptedSecurityQuestion the encrypted security question of this subscriber detail history
	 */
	@Override
	public void setEncryptedSecurityQuestion(String encryptedSecurityQuestion) {
		model.setEncryptedSecurityQuestion(encryptedSecurityQuestion);
	}

	/**
	 * Sets the encrypted user category of this subscriber detail history.
	 *
	 * @param encryptedUserCategory the encrypted user category of this subscriber detail history
	 */
	@Override
	public void setEncryptedUserCategory(String encryptedUserCategory) {
		model.setEncryptedUserCategory(encryptedUserCategory);
	}

	/**
	 * Sets the encrypted zip of this subscriber detail history.
	 *
	 * @param encryptedZip the encrypted zip of this subscriber detail history
	 */
	@Override
	public void setEncryptedZip(String encryptedZip) {
		model.setEncryptedZip(encryptedZip);
	}

	/**
	 * Sets the history date of this subscriber detail history.
	 *
	 * @param historyDate the history date of this subscriber detail history
	 */
	@Override
	public void setHistoryDate(Date historyDate) {
		model.setHistoryDate(historyDate);
	}

	/**
	 * Sets whether this subscriber detail history is is mbr.
	 *
	 * @param isMbr the is mbr of this subscriber detail history
	 */
	@Override
	public void setIsMbr(boolean isMbr) {
		model.setIsMbr(isMbr);
	}

	/**
	 * Sets the language of this subscriber detail history.
	 *
	 * @param language the language of this subscriber detail history
	 */
	@Override
	public void setLanguage(String language) {
		model.setLanguage(language);
	}

	/**
	 * Sets the last modify of this subscriber detail history.
	 *
	 * @param lastModify the last modify of this subscriber detail history
	 */
	@Override
	public void setLastModify(Date lastModify) {
		model.setLastModify(lastModify);
	}

	/**
	 * Sets the lastselfcarelogin of this subscriber detail history.
	 *
	 * @param lastselfcarelogin the lastselfcarelogin of this subscriber detail history
	 */
	@Override
	public void setLastselfcarelogin(Date lastselfcarelogin) {
		model.setLastselfcarelogin(lastselfcarelogin);
	}

	/**
	 * Sets the mbr user index of this subscriber detail history.
	 *
	 * @param mbrUserIndex the mbr user index of this subscriber detail history
	 */
	@Override
	public void setMbrUserIndex(Integer mbrUserIndex) {
		model.setMbrUserIndex(mbrUserIndex);
	}

	/**
	 * Sets the new plan index of this subscriber detail history.
	 *
	 * @param newPlanIndex the new plan index of this subscriber detail history
	 */
	@Override
	public void setNewPlanIndex(int newPlanIndex) {
		model.setNewPlanIndex(newPlanIndex);
	}

	/**
	 * Sets the new user of this subscriber detail history.
	 *
	 * @param newUser the new user of this subscriber detail history
	 */
	@Override
	public void setNewUser(int newUser) {
		model.setNewUser(newUser);
	}

	/**
	 * Sets the new user bill of this subscriber detail history.
	 *
	 * @param newUserBill the new user bill of this subscriber detail history
	 */
	@Override
	public void setNewUserBill(int newUserBill) {
		model.setNewUserBill(newUserBill);
	}

	/**
	 * Sets the on expire action of this subscriber detail history.
	 *
	 * @param onExpireAction the on expire action of this subscriber detail history
	 */
	@Override
	public void setOnExpireAction(int onExpireAction) {
		model.setOnExpireAction(onExpireAction);
	}

	/**
	 * Sets the payment method of this subscriber detail history.
	 *
	 * @param paymentMethod the payment method of this subscriber detail history
	 */
	@Override
	public void setPaymentMethod(int paymentMethod) {
		model.setPaymentMethod(paymentMethod);
	}

	/**
	 * Sets the payment responsible of this subscriber detail history.
	 *
	 * @param paymentResponsible the payment responsible of this subscriber detail history
	 */
	@Override
	public void setPaymentResponsible(int paymentResponsible) {
		model.setPaymentResponsible(paymentResponsible);
	}

	/**
	 * Sets the preferred currency of this subscriber detail history.
	 *
	 * @param preferredCurrency the preferred currency of this subscriber detail history
	 */
	@Override
	public void setPreferredCurrency(String preferredCurrency) {
		model.setPreferredCurrency(preferredCurrency);
	}

	/**
	 * Sets the primary key of this subscriber detail history.
	 *
	 * @param primaryKey the primary key of this subscriber detail history
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the state of this subscriber detail history.
	 *
	 * @param state the state of this subscriber detail history
	 */
	@Override
	public void setState(String state) {
		model.setState(state);
	}

	/**
	 * Sets the tax type of this subscriber detail history.
	 *
	 * @param taxType the tax type of this subscriber detail history
	 */
	@Override
	public void setTaxType(int taxType) {
		model.setTaxType(taxType);
	}

	/**
	 * Sets the token of this subscriber detail history.
	 *
	 * @param token the token of this subscriber detail history
	 */
	@Override
	public void setToken(String token) {
		model.setToken(token);
	}

	/**
	 * Sets the transfer currency type of this subscriber detail history.
	 *
	 * @param transferCurrencyType the transfer currency type of this subscriber detail history
	 */
	@Override
	public void setTransferCurrencyType(String transferCurrencyType) {
		model.setTransferCurrencyType(transferCurrencyType);
	}

	/**
	 * Sets the user fields update for of this subscriber detail history.
	 *
	 * @param userFieldsUpdateFor the user fields update for of this subscriber detail history
	 */
	@Override
	public void setUserFieldsUpdateFor(String userFieldsUpdateFor) {
		model.setUserFieldsUpdateFor(userFieldsUpdateFor);
	}

	/**
	 * Sets the user identification no of this subscriber detail history.
	 *
	 * @param userIdentificationNo the user identification no of this subscriber detail history
	 */
	@Override
	public void setUserIdentificationNo(String userIdentificationNo) {
		model.setUserIdentificationNo(userIdentificationNo);
	}

	/**
	 * Sets the user index of this subscriber detail history.
	 *
	 * @param userIndex the user index of this subscriber detail history
	 */
	@Override
	public void setUserIndex(long userIndex) {
		model.setUserIndex(userIndex);
	}

	@Override
	protected SubscriberDetailHistoryWrapper wrap(
		SubscriberDetailHistory subscriberDetailHistory) {

		return new SubscriberDetailHistoryWrapper(subscriberDetailHistory);
	}

}