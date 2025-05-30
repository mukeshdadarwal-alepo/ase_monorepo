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
public class SubscriberDetailHistoryTable extends BaseTable<SubscriberDetailHistoryTable>
{

    public static final SubscriberDetailHistoryTable INSTANCE = new SubscriberDetailHistoryTable();
    public final Column<SubscriberDetailHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Date> historyDate = createColumn("HistoryDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<SubscriberDetailHistoryTable, String> firstName = createColumn("Firstname", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> middleName = createColumn("MiddleName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> lastName = createColumn("LastName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> company = createColumn("Company", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> address1 = createColumn("Address1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> address2 = createColumn("Address2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> city = createColumn("City", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> state = createColumn("State", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Long> country = createColumn("Country", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> zip = createColumn("Zip", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> phoneHome = createColumn("PhoneHome", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> phoneWork = createColumn("PhoneWork", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> phoneFax = createColumn("PhoneFax", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> email = createColumn("Email", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Date> lastModify = createColumn("LastModify", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> newUser = createColumn("NewUser", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> taxType = createColumn("TaxType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> creditCardType = createColumn("CreditCardType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> creditCardNumber = createColumn("CreditCardNumber", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> ccEncryptionMethod = createColumn("CCEncryptionMethod", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> creditExpiration = createColumn("CreditExpiration", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> creditHolderName = createColumn("CreditHolderName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> creditHolderAddress = createColumn("CreditHolderAddress", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> creditHolderCity = createColumn("CreditHolderCity", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> creditHolderState = createColumn("CreditHolderState", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> creditHolderCountry = createColumn("CreditHolderCountry", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> creditHolderCityZip = createColumn("CreditHolderCityZip", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo1 = createColumn("CustomInfo1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo2 = createColumn("CustomInfo2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo3 = createColumn("CustomInfo3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo4 = createColumn("CustomInfo4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo5 = createColumn("CustomInfo5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo6 = createColumn("CustomInfo6", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo7 = createColumn("CustomInfo7", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo8 = createColumn("CustomInfo8", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo9 = createColumn("CustomInfo9", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo10 = createColumn("CustomInfo10", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo11 = createColumn("CustomInfo11", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo12 = createColumn("CustomInfo12", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo13 = createColumn("CustomInfo13", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo14 = createColumn("CustomInfo14", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo15 = createColumn("CustomInfo15", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo16 = createColumn("CustomInfo16", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo17 = createColumn("CustomInfo17", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo18 = createColumn("CustomInfo18", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo19 = createColumn("CustomInfo19", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo20 = createColumn("CustomInfo20", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo21 = createColumn("CustomInfo21", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo22 = createColumn("CustomInfo22", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo23 = createColumn("CustomInfo23", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo24 = createColumn("CustomInfo24", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo25 = createColumn("CustomInfo25", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo26 = createColumn("CustomInfo26", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo27 = createColumn("CustomInfo27", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo28 = createColumn("CustomInfo28", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo29 = createColumn("CustomInfo29", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> customInfo30 = createColumn("CustomInfo30", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> comments = createColumn("Comments", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> onExpireAction = createColumn("OnExpireAction", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> newUserBill = createColumn("NewUserBill", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> mbrUserIndex = createColumn("MbrUserindex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Boolean> isMbr = createColumn("IsMbr", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> affiliateIndex = createColumn("AffiliateIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> paymentMethod = createColumn("PaymentMethod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> token = createColumn("Token", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> bankName = createColumn("BankName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> bankAddress = createColumn("BankAddress", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> bankAccountName = createColumn("BankAccountName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> bankAccountNumber = createColumn("BankAccountNumber", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> transferCurrencyType = createColumn("TransferCurrencyType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> newPlanIndex = createColumn("NewPlanIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> language = createColumn("Language", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> preferredCurrency = createColumn("PreferredCurrency", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> userCategory = createColumn("UserCategory", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> userSubCategory = createColumn("UserSubCategory", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> userIdentificationNo = createColumn("UserIdentificationNo", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> mobile = createColumn("Mobile", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> securityQuestion = createColumn("SecurityQuestion", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> securityAnswer = createColumn("SecurityAnswer", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> faxHome = createColumn("FaxHome", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> salutation = createColumn("Salutation", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Date> dateOfBirth = createColumn("DateOfBirth", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> gender = createColumn("Gender", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> userFieldsUpdateFor = createColumn("UserFieldsUpdateFor", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Date> lastselfcarelogin = createColumn("lastselfcarelogin", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> paymentResponsible = createColumn("paymentResponsible", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Date> lastRenewalDate = createColumn("LastRenewalDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Date> customDate1 = createColumn("customDate1", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Date> customDate2 = createColumn("customDate2", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Date> customDate3 = createColumn("customDate3", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Date> customDate4 = createColumn("customDate4", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Date> customDate5 = createColumn("customDate5", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Integer> invoicePreference = createColumn("invoicePreference", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> shippingaddress1 = createColumn("ShippingAddress1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> shippingaddress2 = createColumn("ShippingAddress2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> shippingcity = createColumn("ShippingCity", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> shippingstate = createColumn("ShippingState", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> shippingcountry = createColumn("ShippingCountry", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> shippingzip = createColumn("ShippingZip", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> tags = createColumn("tags", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> taxExemptionCode = createColumn("TaxExemptionCode", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> paymentGatewayIndex = createColumn("paymentGatewayIndex", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, Boolean> isAutoDebitEnabled = createColumn("isAutoDebitEnabled", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> paymentGatewayCustomerId = createColumn("paymentGatewayCustomerId", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> paymentGatewayTokenId = createColumn("paymentGatewayTokenId", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailHistoryTable, String> paymentTransactionIdentifier = createColumn("paymentTransactionIdentifier",
            String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private SubscriberDetailHistoryTable()
    {
        super("userdetailshistory", SubscriberDetailHistoryTable::new);
    }
}