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

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;

/**
 * The table class for the &quot;userdetailshistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailHistory
 * @generated
 */
public class SubscriberDetailHistoryTable
	extends BaseTable<SubscriberDetailHistoryTable> {

	public static final SubscriberDetailHistoryTable INSTANCE =
		new SubscriberDetailHistoryTable();

	public final Column<SubscriberDetailHistoryTable, Date> historyDate =
		createColumn(
			"HistoryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Long> userIndex =
		createColumn(
			"UserIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedFirstName = createColumn(
			"Firstname", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedMiddleName = createColumn(
			"MiddleName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedLastName = createColumn(
			"LastName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> encryptedCompany =
		createColumn(
			"Company", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedAddress1 = createColumn(
			"Address1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedAddress2 = createColumn(
			"Address2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> encryptedCity =
		createColumn("City", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> state =
		createColumn("State", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> country =
		createColumn(
			"Country", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> encryptedZip =
		createColumn("Zip", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedPhoneHome = createColumn(
			"PhoneHome", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedPhoneWork = createColumn(
			"PhoneWork", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedPhoneFax = createColumn(
			"PhoneFax", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> encryptedEmail =
		createColumn("Email", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Date> createDate =
		createColumn(
			"CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Date> lastModify =
		createColumn(
			"LastModify", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Integer> newUser =
		createColumn(
			"NewUser", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Integer> taxType =
		createColumn(
			"TaxType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Integer> creditCardType =
		createColumn(
			"CreditCardType", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> creditCardNumber =
		createColumn(
			"CreditCardNumber", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Integer>
		creditExpiration = createColumn(
			"CreditExpiration", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCreditHolderName = createColumn(
			"CreditHolderName", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCreditHolderAddress = createColumn(
			"CreditHolderAddress", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCreditHolderCity = createColumn(
			"CreditHolderCity", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCreditHolderState = createColumn(
			"CreditHolderState", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCreditHolderCountry = createColumn(
			"CreditHolderCountry", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCreditHolderCityZip = createColumn(
			"CreditHolderCityZip", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo1 = createColumn(
			"CustomInfo1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo2 = createColumn(
			"CustomInfo2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo3 = createColumn(
			"CustomInfo3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo4 = createColumn(
			"CustomInfo4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo5 = createColumn(
			"CustomInfo5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo6 = createColumn(
			"CustomInfo6", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo7 = createColumn(
			"CustomInfo7", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo8 = createColumn(
			"CustomInfo8", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo9 = createColumn(
			"CustomInfo9", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo10 = createColumn(
			"CustomInfo10", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo11 = createColumn(
			"CustomInfo11", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo12 = createColumn(
			"CustomInfo12", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo13 = createColumn(
			"CustomInfo13", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo14 = createColumn(
			"CustomInfo14", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo15 = createColumn(
			"CustomInfo15", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo16 = createColumn(
			"CustomInfo16", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo17 = createColumn(
			"CustomInfo17", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo18 = createColumn(
			"CustomInfo18", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo19 = createColumn(
			"CustomInfo19", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo20 = createColumn(
			"CustomInfo20", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo21 = createColumn(
			"CustomInfo21", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo22 = createColumn(
			"CustomInfo22", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo23 = createColumn(
			"CustomInfo23", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo24 = createColumn(
			"CustomInfo24", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo25 = createColumn(
			"CustomInfo25", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo26 = createColumn(
			"CustomInfo26", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo27 = createColumn(
			"CustomInfo27", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo28 = createColumn(
			"CustomInfo28", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo29 = createColumn(
			"CustomInfo29", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedCustomInfo30 = createColumn(
			"CustomInfo30", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> comments =
		createColumn(
			"Comments", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Integer> onExpireAction =
		createColumn(
			"OnExpireAction", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Integer> newUserBill =
		createColumn(
			"NewUserBill", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Integer> mbrUserIndex =
		createColumn(
			"MbrUserindex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Boolean> isMbr =
		createColumn(
			"IsMbr", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Integer> affiliateIndex =
		createColumn(
			"AffiliateIndex", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Integer> paymentMethod =
		createColumn(
			"PaymentMethod", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> token =
		createColumn("Token", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedBankName = createColumn(
			"BankName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedBankAddress = createColumn(
			"BankAddress", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedBankAccountName = createColumn(
			"BankAccountName", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedBankAccountNumber = createColumn(
			"BankAccountNumber", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		transferCurrencyType = createColumn(
			"TransferCurrencyType", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Integer> newPlanIndex =
		createColumn(
			"NewPlanIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> language =
		createColumn(
			"Language", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		preferredCurrency = createColumn(
			"PreferredCurrency", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedUserCategory = createColumn(
			"UserCategory", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		userIdentificationNo = createColumn(
			"UserIdentificationNo", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> encryptedMobile =
		createColumn(
			"Mobile", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedSecurityQuestion = createColumn(
			"SecurityQuestion", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedSecurityAnswer = createColumn(
			"SecurityAnswer", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String> encryptedFaxHome =
		createColumn(
			"FaxHome", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		encryptedSalutation = createColumn(
			"Salutation", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Date> dateOfBirth =
		createColumn(
			"DateOfBirth", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, String>
		userFieldsUpdateFor = createColumn(
			"UserFieldsUpdateFor", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Date> lastselfcarelogin =
		createColumn(
			"lastselfcarelogin", Date.class, Types.TIMESTAMP,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Integer>
		paymentResponsible = createColumn(
			"paymentResponsible", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Date> customDate1 =
		createColumn(
			"customDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Date> customDate2 =
		createColumn(
			"customDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Date> customDate3 =
		createColumn(
			"customDate3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Date> customDate4 =
		createColumn(
			"customDate4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<SubscriberDetailHistoryTable, Date> customDate5 =
		createColumn(
			"customDate5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);

	private SubscriberDetailHistoryTable() {
		super("userdetailshistory", SubscriberDetailHistoryTable::new);
	}

}