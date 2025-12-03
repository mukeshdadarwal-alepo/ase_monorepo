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
 * The table class for the &quot;dunningnotificationlogs&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see DunningNotificationLogs
 * @generated
 */
public class DunningNotificationLogsTable extends BaseTable<DunningNotificationLogsTable>
{

    public static final DunningNotificationLogsTable INSTANCE = new DunningNotificationLogsTable();
    public final Column<DunningNotificationLogsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<DunningNotificationLogsTable, Long> notificationLogIndex = createColumn("notificationLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<DunningNotificationLogsTable, Integer> userIndex = createColumn("userIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<DunningNotificationLogsTable, Integer> hotLineStatus = createColumn("hotLineStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<DunningNotificationLogsTable, Date> timeStamp = createColumn("timeStamp", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<DunningNotificationLogsTable, Integer> isAcknowledged = createColumn("isAcknowledged", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private DunningNotificationLogsTable()
    {
        super("dunningnotificationlogs", DunningNotificationLogsTable::new);
    }
}