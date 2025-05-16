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
 * The table class for the &quot;switchproductconfigeopdetails&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPDetails
 * @generated
 */
public class SwitchProductConfigEOPDetailsTable extends BaseTable<SwitchProductConfigEOPDetailsTable>
{

    public static final SwitchProductConfigEOPDetailsTable INSTANCE = new SwitchProductConfigEOPDetailsTable();
    public final Column<SwitchProductConfigEOPDetailsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Long> planChangeDetailsIndex = createColumn("PlanChangeDetailsIndex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<SwitchProductConfigEOPDetailsTable, Long> planChangeRequestIndex = createColumn("PlanChangeRequestIndex", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Long> serviceTransactionIndex = createColumn("ServiceTransactionIndex", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> subscriptionIndex = createColumn("SubscriptionIndex", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> serviceIndex = createColumn("ServiceIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Date> startDate = createColumn("StartDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Date> endDate = createColumn("EndDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Date> lastModify = createColumn("LastModify", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData1 = createColumn("InputData1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData2 = createColumn("InputData2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData3 = createColumn("InputData3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData4 = createColumn("InputData4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData5 = createColumn("InputData5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData6 = createColumn("InputData6", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData7 = createColumn("InputData7", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData8 = createColumn("InputData8", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData9 = createColumn("InputData9", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData10 = createColumn("InputData10", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> provisioningStatus = createColumn("ProvisioningStatus", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> state = createColumn("State", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> serviceBillState = createColumn("ServiceBillState", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> serviceCycleCount = createColumn("ServiceCycleCount", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> alertsCount = createColumn("AlertsCount", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> serviceOptionIndex = createColumn("ServiceOptionIndex", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData11 = createColumn("InputData11", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData12 = createColumn("InputData12", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData13 = createColumn("InputData13", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData14 = createColumn("InputData14", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData15 = createColumn("InputData15", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData16 = createColumn("InputData16", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData17 = createColumn("InputData17", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData18 = createColumn("InputData18", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData19 = createColumn("InputData19", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData20 = createColumn("InputData20", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData21 = createColumn("InputData21", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData22 = createColumn("InputData22", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData23 = createColumn("InputData23", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData24 = createColumn("InputData24", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData25 = createColumn("InputData25", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData26 = createColumn("InputData26", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData27 = createColumn("InputData27", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData28 = createColumn("InputData28", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData29 = createColumn("InputData29", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> inputData30 = createColumn("InputData30", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Long> planIndex = createColumn("PlanIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> serviceTokens = createColumn("ServiceTokens", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> ratingTokens = createColumn("RatingTokens", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> priorityTokens = createColumn("PriorityTokens", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Date> suspendDate = createColumn("SuspendDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> barringStatus = createColumn("BarringStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Long> lastHistoryIndex = createColumn("LastHistoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> deposit = createColumn("Deposit", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> depositWaiverAmount = createColumn("DepositWaiverAmount", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Double> prorateCoefficient = createColumn("ProrateCoefficient", Double.class,
            Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Long> subscriptionIdentifierIndex = createColumn("SubscriptionIdentifierIndex",
            Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> setupFeeWaiverAmount = createColumn("SetupFeeWaiverAmount", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, String> item = createColumn("Item", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> renewalOptions = createColumn("RenewalOptions", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> billingActionCode = createColumn("BillingActionPerformed", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPDetailsTable, Integer> commandState = createColumn("CommandState", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private SwitchProductConfigEOPDetailsTable()
    {
        super("switchproductconfigeopdetails", SwitchProductConfigEOPDetailsTable::new);
    }
}