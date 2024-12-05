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
 * The table class for the &quot;bankinstanceshistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesHistory
 * @generated
 */
public class BankInstancesHistoryTable extends BaseTable<BankInstancesHistoryTable>
{

    public static final BankInstancesHistoryTable INSTANCE = new BankInstancesHistoryTable();
    public final Column<BankInstancesHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Long> bankInstanceIndex = createColumn("BankInstanceIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<BankInstancesHistoryTable, Long> subscriptionIndex = createColumn("SubscriptionIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Long> bankTypeIndex = createColumn("BankTypeIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, String> crmSystemId = createColumn("CrmSystemId", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Double> balance = createColumn("Balance", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Date> startDate = createColumn("StartDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Date> validityDate = createColumn("ValidityDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Double> accumulatedUsage = createColumn("AccumulatedUsage", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Double> creditLimit = createColumn("CreditLimit", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Double> creditLine = createColumn("CreditLine", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, String> associatedServices = createColumn("AssociatedServices", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Integer> isUnlimitedBank = createColumn("IsUnlimitedBank", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Double> reservedUnits = createColumn("ReservedUnits", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Long> subscriptionIdentifierIndex = createColumn("SubscriptionIdentifierIndex", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, String> features = createColumn("Features", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Float> previousBalance = createColumn("PreviousBalance", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Float> recurringBalance = createColumn("RecurringBalance", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesHistoryTable, Date> historyDate = createColumn("HistoryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private BankInstancesHistoryTable()
    {
        super("bankinstanceshistory", BankInstancesHistoryTable::new);
    }
}