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


/**
 * The table class for the &quot;event&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Event
 * @generated
 */
public class EventTable extends BaseTable<EventTable>
{

    public static final EventTable INSTANCE = new EventTable();
    public final Column<EventTable, Long> eventIndex = createColumn("eventIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<EventTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<EventTable, String> eventname = createColumn("eventname", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EventTable, Integer> eventtype = createColumn("eventtype", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<EventTable, String> subject = createColumn("subject", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EventTable, String> contents = createColumn("contents", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EventTable, String> sentfrom = createColumn("sentfrom", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EventTable, String> beforesc = createColumn("beforesc", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EventTable, String> aftersc = createColumn("aftersc", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EventTable, String> custom1 = createColumn("custom1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EventTable, String> custom2 = createColumn("custom2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EventTable, String> custom3 = createColumn("custom3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EventTable, String> custom4 = createColumn("custom4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EventTable, Boolean> isUpdatableByCustomer = createColumn("isUpdatableByCustomer", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<EventTable, String> displayName = createColumn("displayName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EventTable, Integer> eventCategory = createColumn("eventCategory", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private EventTable()
    {
        super("event", EventTable::new);
    }
}