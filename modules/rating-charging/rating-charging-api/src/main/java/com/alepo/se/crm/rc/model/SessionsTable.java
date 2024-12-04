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
package com.alepo.se.crm.rc.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;sessions&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Sessions
 * @generated
 */
public class SessionsTable extends BaseTable<SessionsTable>
{

    public static final SessionsTable INSTANCE = new SessionsTable();
    public final Column<SessionsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SessionsTable, String> sessionId = createColumn("sessionId", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
    public final Column<SessionsTable, String> originHost = createColumn("originHost", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SessionsTable, String> destinationHost = createColumn("destinationHost", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SessionsTable, String> originRealm = createColumn("originRealm", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SessionsTable, Integer> framedIpAddress = createColumn("framedIpAddress", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SessionsTable, Date> startDateTime = createColumn("startDateTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SessionsTable, Date> lastUpdateTime = createColumn("lastUpdateTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SessionsTable, String> policyName = createColumn("policyName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SessionsTable, Long> subscriptionIndex = createColumn("subscriptionIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SessionsTable, String> destinationRealm = createColumn("destinationRealm", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SessionsTable, String> chargeLabel = createColumn("chargeLabel", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SessionsTable, String> acculumulatedBanks = createColumn("acculumulatedBanks", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private SessionsTable()
    {
        super("sessions", SessionsTable::new);
    }
}