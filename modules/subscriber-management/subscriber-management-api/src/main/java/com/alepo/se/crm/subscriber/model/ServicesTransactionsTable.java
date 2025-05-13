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
 * The table class for the &quot;servicestransactions&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactions
 * @generated
 */
public class ServicesTransactionsTable extends BaseTable<ServicesTransactionsTable>
{

    public static final ServicesTransactionsTable INSTANCE = new ServicesTransactionsTable();
    public final Column<ServicesTransactionsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Long> serviceTransactionIndex = createColumn("ServiceTransactionIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ServicesTransactionsTable, Integer> serviceIndex = createColumn("ServiceIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Long> userIndex = createColumn("userIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Date> servicePurchaseDate = createColumn("ServicePurchaseDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Date> serviceActivationDate = createColumn("ServiceActivationDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Date> startDate = createColumn("StartDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Date> endDate = createColumn("EndDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData1 = createColumn("InputData1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData2 = createColumn("InputData2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData3 = createColumn("InputData3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData4 = createColumn("InputData4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData5 = createColumn("InputData5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData6 = createColumn("InputData6", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData7 = createColumn("InputData7", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData8 = createColumn("InputData8", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData9 = createColumn("InputData9", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData10 = createColumn("InputData10", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Integer> provisioningStatus = createColumn("ProvisioningStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Integer> state = createColumn("State", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Integer> serviceBillState = createColumn("ServiceBillState", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Integer> serviceCycleCount = createColumn("ServiceCycleCount", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Integer> alertsCount = createColumn("AlertsCount", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Integer> serviceOptionIndex = createColumn("ServiceOptionIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData11 = createColumn("inputData11", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData12 = createColumn("InputData12", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData13 = createColumn("InputData13", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData14 = createColumn("InputData14", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData15 = createColumn("InputData15", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData16 = createColumn("InputData16", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData17 = createColumn("InputData17", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData18 = createColumn("InputData18", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData19 = createColumn("InputData19", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData20 = createColumn("InputData20", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData21 = createColumn("InputData21", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData22 = createColumn("InputData22", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData23 = createColumn("InputData23", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData24 = createColumn("InputData24", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData25 = createColumn("InputData25", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData26 = createColumn("InputData26", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData27 = createColumn("InputData27", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData28 = createColumn("InputData28", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData29 = createColumn("InputData29", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> inputData30 = createColumn("InputData30", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Long> planIndex = createColumn("PlanIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> serviceTokens = createColumn("ServiceTokens", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> ratingTokens = createColumn("RatingTokens", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> priorityTokens = createColumn("PriorityTokens", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Date> suspendDate = createColumn("SuspendDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Integer> barringStatus = createColumn("barringStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Long> lastHistoryIndex = createColumn("lastHistoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> deposit = createColumn("Deposit", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> depositWaiverAmount = createColumn("DepositWaiverAmount", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Long> subscriptionIdentifierIndex = createColumn("subscriptionIdentifierIndex", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> setupFeeWaiverAmount = createColumn("SetupFeeWaiverAmount", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> item = createColumn("Item", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Integer> renewalOptions = createColumn("renewalOptions", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Integer> billingActionCode = createColumn("billingActionPerformed", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Date> LastModify = createColumn("LastModify", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Integer> SubscriptionIndex = createColumn("SubscriptionIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, Float> ProrateCoefficient = createColumn("ProrateCoefficient", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> taxExemptionCode = createColumn("TaxExemptionCode", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> taxSitusRule = createColumn("TaxSitusRule", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServicesTransactionsTable, String> regulatoryCode = createColumn("RegulatoryCode", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private ServicesTransactionsTable()
    {
        super("servicestransactions", ServicesTransactionsTable::new);
    }
}