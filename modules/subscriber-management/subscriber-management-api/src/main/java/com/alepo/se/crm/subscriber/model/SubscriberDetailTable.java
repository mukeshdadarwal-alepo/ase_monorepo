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
package com.alepo.se.crm.subscriber.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;userdetails&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetail
 * @generated
 */
public class SubscriberDetailTable extends BaseTable<SubscriberDetailTable>
{

    public static final SubscriberDetailTable INSTANCE = new SubscriberDetailTable();
    public final Column<SubscriberDetailTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<SubscriberDetailTable, String> firstName = createColumn("Firstname", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> middleName = createColumn("MiddleName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> lastName = createColumn("LastName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> company = createColumn("Company", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> address1 = createColumn("Address1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> address2 = createColumn("Address2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> city = createColumn("City", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> state = createColumn("State", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Long> country = createColumn("Country", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> zip = createColumn("Zip", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> shippingaddress1 = createColumn("ShippingAddress1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> shippingaddress2 = createColumn("ShippingAddress2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> shippingcity = createColumn("ShippingCity", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> shippingstate = createColumn("ShippingState", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> shippingcountry = createColumn("ShippingCountry", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> shippingzip = createColumn("ShippingZip", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> phoneHome = createColumn("PhoneHome", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> phoneWork = createColumn("PhoneWork", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> phoneFax = createColumn("PhoneFax", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> email = createColumn("Email", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Date> lastModify = createColumn("LastModify", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> newUser = createColumn("NewUser", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> taxType = createColumn("TaxType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> creditCardType = createColumn("CreditCardType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> encryptedCreditCardNumber = createColumn("CreditCardNumber", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> ccEncryptionMethod = createColumn("CCEncryptionMethod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> creditExpiration = createColumn("CreditExpiration", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> creditHolderName = createColumn("CreditHolderName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> creditHolderAddress = createColumn("CreditHolderAddress", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> creditHolderCity = createColumn("CreditHolderCity", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> creditHolderState = createColumn("CreditHolderState", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> creditHolderCountry = createColumn("CreditHolderCountry", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> creditHolderCityZip = createColumn("CreditHolderCityZip", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo1 = createColumn("CustomInfo1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo2 = createColumn("CustomInfo2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo3 = createColumn("CustomInfo3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo4 = createColumn("CustomInfo4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo5 = createColumn("CustomInfo5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo6 = createColumn("CustomInfo6", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo7 = createColumn("CustomInfo7", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo8 = createColumn("CustomInfo8", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo9 = createColumn("CustomInfo9", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo10 = createColumn("CustomInfo10", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo11 = createColumn("CustomInfo11", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo12 = createColumn("CustomInfo12", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo13 = createColumn("CustomInfo13", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo14 = createColumn("CustomInfo14", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo15 = createColumn("CustomInfo15", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo16 = createColumn("CustomInfo16", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo17 = createColumn("CustomInfo17", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo18 = createColumn("CustomInfo18", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo19 = createColumn("CustomInfo19", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo20 = createColumn("CustomInfo20", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo21 = createColumn("CustomInfo21", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo22 = createColumn("CustomInfo22", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo23 = createColumn("CustomInfo23", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo24 = createColumn("CustomInfo24", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo25 = createColumn("CustomInfo25", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo26 = createColumn("CustomInfo26", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo27 = createColumn("CustomInfo27", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo28 = createColumn("CustomInfo28", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo29 = createColumn("CustomInfo29", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> customInfo30 = createColumn("CustomInfo30", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> comments = createColumn("Comments", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> onExpireAction = createColumn("OnExpireAction", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> newUserBill = createColumn("NewUserBill", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> mbrUserIndex = createColumn("MbrUserindex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Boolean> isMbr = createColumn("IsMbr", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> affiliateIndex = createColumn("AffiliateIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> paymentMethod = createColumn("PaymentMethod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> bankName = createColumn("BankName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> bankAddress = createColumn("BankAddress", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> bankAccountName = createColumn("BankAccountName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> bankAccountNumber = createColumn("BankAccountNumber", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> transferCurrencyType = createColumn("TransferCurrencyType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> newPlanIndex = createColumn("NewPlanIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> language = createColumn("Language", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> preferredCurrency = createColumn("PreferredCurrency", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> userCategory = createColumn("UserCategory", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> userIdentificationNo = createColumn("UserIdentificationNo", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> mobile = createColumn("Mobile", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> securityQuestion = createColumn("SecurityQuestion", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> securityAnswer = createColumn("SecurityAnswer", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> faxHome = createColumn("FaxHome", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> salutation = createColumn("Salutation", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Date> dateOfBirth = createColumn("DateOfBirth", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Integer> gender = createColumn("Gender", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> userFieldsUpdateFor = createColumn("userFieldsUpdateFor", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Date> lastselfcarelogin = createColumn("lastselfcarelogin", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Boolean> paymentResponsible = createColumn("paymentResponsible", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Date> lastRenewalDate = createColumn("lastRenewalDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Date> customDate1 = createColumn("customDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Date> customDate2 = createColumn("customDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Date> customDate3 = createColumn("customDate3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Date> customDate4 = createColumn("customDate4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Date> customDate5 = createColumn("customDate5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Long> invoicePreference = createColumn("InvoicePreference", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> tags = createColumn("tags", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> userSubCategory = createColumn("UserSubCategory", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> taxExemptionCode = createColumn("TaxExemptionCode", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> paymentGatewayIndex = createColumn("paymentGatewayIndex", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, Boolean> isAutoDebitEnabled = createColumn("isAutoDebitEnabled", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> paymentGatewayCustomerId = createColumn("paymentGatewayCustomerId", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> paymentGatewayTokenId = createColumn("paymentGatewayTokenId", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberDetailTable, String> paymentTransactionIdentifier = createColumn("paymentTransactionIdentifier", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);


    private SubscriberDetailTable()
    {
        super("userdetails", SubscriberDetailTable::new);
    }
}