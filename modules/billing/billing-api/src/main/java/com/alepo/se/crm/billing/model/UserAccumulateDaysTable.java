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
package com.alepo.se.crm.billing.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;useraccumulatedays&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see UserAccumulateDays
 * @generated
 */
public class UserAccumulateDaysTable extends BaseTable<UserAccumulateDaysTable>
{

    public static final UserAccumulateDaysTable INSTANCE = new UserAccumulateDaysTable();
    public final Column<UserAccumulateDaysTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, Long> accumulateDaysIndex = createColumn("AccumulateDaysIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<UserAccumulateDaysTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, Date> adjustedOnDate = createColumn("AdjustedOnDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, Integer> days = createColumn("Days", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, Integer> months = createColumn("Months", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, Integer> minutes = createColumn("Minutes", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, Integer> transactionType = createColumn("TransactionType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, String> comments = createColumn("Comments", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, String> adminUser = createColumn("AdminUser", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, Long> operationEventIndex = createColumn("OperationEventIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, String> bankName = createColumn("BankName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, Integer> bankCategory = createColumn("BankCategory", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, String> serviceIndices = createColumn("ServiceIndices", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<UserAccumulateDaysTable, String> serviceIdentifier = createColumn("ServiceIdentifier", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private UserAccumulateDaysTable()
    {
        super("useraccumulatedays", UserAccumulateDaysTable::new);
    }
}