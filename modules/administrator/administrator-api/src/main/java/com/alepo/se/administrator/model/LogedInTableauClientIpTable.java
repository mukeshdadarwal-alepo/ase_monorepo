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


/**
 * The table class for the &quot;logedInTableauClientIp&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see LogedInTableauClientIp
 * @generated
 */
public class LogedInTableauClientIpTable extends BaseTable<LogedInTableauClientIpTable>
{

    public static final LogedInTableauClientIpTable INSTANCE = new LogedInTableauClientIpTable();
    public final Column<LogedInTableauClientIpTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<LogedInTableauClientIpTable, String> clientIp = createColumn("ClientIp", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
    public final Column<LogedInTableauClientIpTable, String> tableauTicket = createColumn("TableauTicket", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<LogedInTableauClientIpTable, Integer> accessCount = createColumn("AccessCount", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private LogedInTableauClientIpTable()
    {
        super("logedInTableauClientIp", LogedInTableauClientIpTable::new);
    }
}