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
package com.alepo.se.extension.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;logintracker&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see LoginTracker
 * @generated
 */
public class LoginTrackerTable extends BaseTable<LoginTrackerTable>
{

    public static final LoginTrackerTable INSTANCE = new LoginTrackerTable();
    public final Column<LoginTrackerTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<LoginTrackerTable, Long> loginTrackerIndex = createColumn("LoginTrackerIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<LoginTrackerTable, Date> eventDate = createColumn("EventDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<LoginTrackerTable, String> userId = createColumn("UserId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<LoginTrackerTable, String> host = createColumn("Host", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<LoginTrackerTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<LoginTrackerTable, String> comments = createColumn("Comments", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private LoginTrackerTable()
    {
        super("logintracker", LoginTrackerTable::new);
    }
}