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
 * The table class for the &quot;actionlog&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ActionLog
 * @generated
 */
public class ActionLogTable extends BaseTable<ActionLogTable>
{

    public static final ActionLogTable INSTANCE = new ActionLogTable();
    public final Column<ActionLogTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ActionLogTable, Long> actionLogIndex = createColumn("ActionLogIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ActionLogTable, Date> actionTime = createColumn("ActionTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ActionLogTable, String> userId = createColumn("userId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ActionLogTable, Integer> operation = createColumn("operation", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ActionLogTable, String> tableName = createColumn("tableName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ActionLogTable, String> recordId = createColumn("recordId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ActionLogTable, Long> IPAddress = createColumn("IPAddress", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ActionLogTable, String> comments = createColumn("comments", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ActionLogTable, String> actionLogData = createColumn("actionLogData", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ActionLogTable, String> reason = createColumn("Reason", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ActionLogTable, String> sourceIp = createColumn("SourceIp", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private ActionLogTable()
    {
        super("actionlog", ActionLogTable::new);
    }
}