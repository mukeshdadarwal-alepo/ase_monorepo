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

package com.alepo.se.crm.rc.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;

/**
 * The table class for the &quot;accountinglog&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see AccountingLog
 * @generated
 */
public class AccountingLogTable extends BaseTable<AccountingLogTable> {

	public static final AccountingLogTable INSTANCE = new AccountingLogTable();

	public final Column<AccountingLogTable, String> alepoEdrId = createColumn(
		"AlepoEDRId", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
	public final Column<AccountingLogTable, String> parentSessionId =
		createColumn(
			"ParentSessionId", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> nasIdentifier =
		createColumn(
			"NASIdentifier", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> nasPort = createColumn(
		"NASPort", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> acctSessionId =
		createColumn(
			"AcctSessionId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> acctStatusType =
		createColumn(
			"AcctStatusType", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> acctTimeMark =
		createColumn(
			"AcctTimeMark", Integer.class, Types.INTEGER, Column.FLAG_PRIMARY);
	public final Column<AccountingLogTable, Date> acctDate = createColumn(
		"AcctDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> userId = createColumn(
		"UserId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> acctAuthentic =
		createColumn(
			"AcctAuthentic", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> ispService = createColumn(
		"ISPService", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> serviceType = createColumn(
		"ServiceType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> framedProtocol =
		createColumn(
			"FramedProtocol", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> framedCompression =
		createColumn(
			"FramedCompression", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Long> framedAddress = createColumn(
		"FramedAddress", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> loginService =
		createColumn(
			"LoginService", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> loginHost = createColumn(
		"LoginHost", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> acctDelayTime =
		createColumn(
			"AcctDelayTime", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> acctSessionTime =
		createColumn(
			"AcctSessionTime", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Double> acctInputOctets =
		createColumn(
			"AcctInputOctets", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Double> acctOutputOctets =
		createColumn(
			"AcctOutputOctets", Double.class, Types.DOUBLE,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> nasPortType = createColumn(
		"NASPortType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> acctTerminateCause =
		createColumn(
			"AcctTerminateCause", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> callerId = createColumn(
		"CallerId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> callLeg = createColumn(
		"CallLeg", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> calledStationId =
		createColumn(
			"CalledStationId", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> originalUserId =
		createColumn(
			"OriginalUserId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Float> acctCharge = createColumn(
		"AcctCharge", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> timeCharged = createColumn(
		"TimeCharged", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Long> bytesCharged = createColumn(
		"BytesCharged", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Float> dollarBankDeducted =
		createColumn(
			"DollarBankDeducted", Float.class, Types.FLOAT,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> timeBankDeducted =
		createColumn(
			"TimeBankDeducted", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> kbBankDeducted =
		createColumn(
			"KBBankDeducted", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> userName = createColumn(
		"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> usageSectionCode =
		createColumn(
			"usageSectionCode", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> supplierId = createColumn(
		"SupplierId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> buyNumberPrefix =
		createColumn(
			"BuyNumberPrefix", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> sellNumberPrefix =
		createColumn(
			"SellNumberPrefix", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Boolean> callSuccess = createColumn(
		"CallSuccess", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Float> buyCharge = createColumn(
		"BuyCharge", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> eventTimestamp =
		createColumn(
			"eventTimestamp", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> rated = createColumn(
		"Rated", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> tieredTariffName =
		createColumn(
			"TieredTariffName", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> loggedByInterimPacket =
		createColumn(
			"LoggedByInterimPacket", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> nasPortId = createColumn(
		"NASPortId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> authoritative =
		createColumn(
			"Authoritative", Integer.class, Types.INTEGER, Column.FLAG_PRIMARY);
	public final Column<AccountingLogTable, String> pdfId = createColumn(
		"PDFID", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> sdfID = createColumn(
		"SDFID", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> cugId = createColumn(
		"CugId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> volumeQuotaLog =
		createColumn(
			"VolumeQuotaLog", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> nasLocation = createColumn(
		"NasLocation", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Float> acctPacketsIn = createColumn(
		"AcctPacketsIn", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Float> acctPacketsOut =
		createColumn(
			"AcctPacketsOut", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> acctMultiSessionId =
		createColumn(
			"acctMultiSessionId", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> customField1 = createColumn(
		"CustomField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> customField2 = createColumn(
		"CustomField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> customField3 = createColumn(
		"CustomField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> customField4 = createColumn(
		"CustomField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> customField5 = createColumn(
		"CustomField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> customField6 = createColumn(
		"CustomField6", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> customField7 = createColumn(
		"CustomField7", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> customField8 = createColumn(
		"CustomField8", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> customField9 = createColumn(
		"CustomField9", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> customField10 =
		createColumn(
			"CustomField10", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> framedInterfaceId =
		createColumn(
			"FramedInterfaceId", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> framedIPv6Prefix =
		createColumn(
			"FramedIPv6Prefix", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> bankDeducted = createColumn(
		"BankDeducted", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> sharedBankDeducted =
		createColumn(
			"SharedBankDeducted", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> serviceidentifier =
		createColumn(
			"Serviceidentifier", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> ratinggroupidentifier =
		createColumn(
			"Ratinggroupidentifier", Integer.class, Types.INTEGER,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> rerated = createColumn(
		"Rerated", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> applicationId =
		createColumn(
			"ApplicationId", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Integer> connectFee = createColumn(
		"ConnectFee", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, Long> acctTotalOctets =
		createColumn(
			"AcctTotalOctets", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);

	public final Column<AccountingLogTable, String> ECI = createColumn(
		"ECI", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	public final Column<AccountingLogTable, String> originatingPartyAddress =
		createColumn(
			"OriginatingPartyAddress", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> destinationPartyAddress =
		createColumn(
			"DestinationPartyAddress", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> numberPrefix = createColumn(
		"NumberPrefix", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<AccountingLogTable, String> chargelabel = createColumn(
		"Chargelabel", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private AccountingLogTable() {
		super("accountinglog", AccountingLogTable::new);
	}

}