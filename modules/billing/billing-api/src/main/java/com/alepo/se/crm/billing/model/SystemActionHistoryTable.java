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
 * The table class for the &quot;systemactionhistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SystemActionHistory
 * @generated
 */
public class SystemActionHistoryTable extends BaseTable<SystemActionHistoryTable>
{

    public static final SystemActionHistoryTable INSTANCE = new SystemActionHistoryTable();
    public final Column<SystemActionHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SystemActionHistoryTable, Integer> actionType = createColumn("ActionType", Integer.class, Types.INTEGER, Column.FLAG_PRIMARY);
    public final Column<SystemActionHistoryTable, Date> actionDate = createColumn("ActionDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SystemActionHistoryTable, Date> startTime = createColumn("StartTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SystemActionHistoryTable, Date> endTime = createColumn("EndTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SystemActionHistoryTable, String> status = createColumn("Status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SystemActionHistoryTable, Integer> maxBillingErrorAllowed = createColumn("MaxBillingErrorAllowed", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);


    private SystemActionHistoryTable()
    {
        super("systemactionhistory", SystemActionHistoryTable::new);
    }
}