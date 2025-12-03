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
package com.alepo.se.notification.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;notificationlogs&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see NotificationLog
 * @generated
 */
public class NotificationLogTable extends BaseTable<NotificationLogTable>
{

    public static final NotificationLogTable INSTANCE = new NotificationLogTable();
    public final Column<NotificationLogTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, Long> notificationLogId = createColumn("notificationLogId", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<NotificationLogTable, Long> notificationId = createColumn("notificationId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, Date> createdDate = createColumn("createdDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, Date> processDate = createColumn("processDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, Integer> responseCode = createColumn("responseCode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, String> responseString = createColumn("responseString", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, Integer> currentRetryCount = createColumn("currentRetryCount", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, String> contents = createColumn("Contents", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, String> eventName = createColumn("EventName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, Long> eventTypeIndex = createColumn("EventTypeIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, Long> timeToLive = createColumn("TimeToLive", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, Boolean> sync = createColumn("Sync", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<NotificationLogTable, String> serializedObj = createColumn("SerializedObj", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private NotificationLogTable()
    {
        super("notificationlogs", NotificationLogTable::new);
    }
}