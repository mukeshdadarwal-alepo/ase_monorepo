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
 * The table class for the &quot;operationshistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see OperationsHistory
 * @generated
 */
public class OperationsHistoryTable extends BaseTable<OperationsHistoryTable>
{

    public static final OperationsHistoryTable INSTANCE = new OperationsHistoryTable();
    public final Column<OperationsHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<OperationsHistoryTable, Long> eventLogIndex = createColumn("EventLogIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<OperationsHistoryTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<OperationsHistoryTable, Long> operationsEventIndex = createColumn("OperationsEventIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<OperationsHistoryTable, Long> sourceIp = createColumn("SourceIp", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<OperationsHistoryTable, Date> eventDate = createColumn("EventDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<OperationsHistoryTable, String> updateSummary = createColumn("UpdateSummary", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<OperationsHistoryTable, String> operationComment = createColumn("Comments", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsHistoryTable, String> source = createColumn("Source", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsHistoryTable, String> operatorID = createColumn("OperatorID", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsHistoryTable, String> transactionID = createColumn("transactionID", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<OperationsHistoryTable, String> channelId = createColumn("ChannelId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsHistoryTable, String> instanceId = createColumn("instanceId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private OperationsHistoryTable()
    {
        super("operationshistory", OperationsHistoryTable::new);
    }
}