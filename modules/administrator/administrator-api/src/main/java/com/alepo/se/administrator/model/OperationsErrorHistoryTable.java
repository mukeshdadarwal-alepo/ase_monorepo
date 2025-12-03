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
package com.alepo.se.administrator.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;operationsErrorhistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see OperationsErrorHistory
 * @generated
 */
public class OperationsErrorHistoryTable extends BaseTable<OperationsErrorHistoryTable>
{

    public static final OperationsErrorHistoryTable INSTANCE = new OperationsErrorHistoryTable();
    public final Column<OperationsErrorHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<OperationsErrorHistoryTable, Long> eventLogIndex = createColumn("EventLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<OperationsErrorHistoryTable, String> userId = createColumn("userId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsErrorHistoryTable, Long> operationsEventIndex = createColumn("OperationsEventIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<OperationsErrorHistoryTable, Date> eventDate = createColumn("EventDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<OperationsErrorHistoryTable, String> operationErrorMessage = createColumn("OperationErrorMessage", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsErrorHistoryTable, String> operationErrorCode = createColumn("OperationErrorCode", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<OperationsErrorHistoryTable, String> operationComment = createColumn("Comments", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<OperationsErrorHistoryTable, String> source = createColumn("Source", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsErrorHistoryTable, String> operatorID = createColumn("OperatorID", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<OperationsErrorHistoryTable, String> transactionID = createColumn("transactionID", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<OperationsErrorHistoryTable, String> channelId = createColumn("ChannelId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsErrorHistoryTable, String> instanceId = createColumn("instanceId", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private OperationsErrorHistoryTable()
    {
        super("operationsErrorhistory", OperationsErrorHistoryTable::new);
    }
}