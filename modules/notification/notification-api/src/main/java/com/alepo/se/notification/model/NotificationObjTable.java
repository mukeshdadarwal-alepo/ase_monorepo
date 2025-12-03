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
 * The table class for the &quot;notifications&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see NotificationObj
 * @generated
 */
public class NotificationObjTable extends BaseTable<NotificationObjTable>
{

    public static final NotificationObjTable INSTANCE = new NotificationObjTable();
    public final Column<NotificationObjTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<NotificationObjTable, Long> notificationId = createColumn("notificationId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<NotificationObjTable, String> contents = createColumn("contents", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<NotificationObjTable, Date> createdDate = createColumn("createdDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<NotificationObjTable, Date> lastProcessDate = createColumn("lastProcessDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<NotificationObjTable, Integer> responseCode = createColumn("responseCode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<NotificationObjTable, String> responseString = createColumn("responseString", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<NotificationObjTable, Integer> retryCount = createColumn("retryCount", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<NotificationObjTable, Long> timetolive = createColumn("timetolive", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<NotificationObjTable, Boolean> sync = createColumn("sync", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<NotificationObjTable, String> eventName = createColumn("eventName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<NotificationObjTable, Long> eventTypeIndex = createColumn("eventTypeIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<NotificationObjTable, String> serializedObj = createColumn("serializedObj", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private NotificationObjTable()
    {
        super("notifications", NotificationObjTable::new);
    }
}