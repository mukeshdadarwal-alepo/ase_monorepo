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
 * The table class for the &quot;ChargeableEvent&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ChargeableEvent
 * @generated
 */
public class ChargeableEventTable extends BaseTable<ChargeableEventTable>
{

    public static final ChargeableEventTable INSTANCE = new ChargeableEventTable();
    public final Column<ChargeableEventTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Long> chargeableEventIndex = createColumn("ChargeableEventIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ChargeableEventTable, String> eventName = createColumn("EventName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Integer> applicationInterface = createColumn("ApplicationInterface", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, String> eventDescription = createColumn("EventDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Boolean> isActive = createColumn("isActive", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Integer> command = createColumn("Command", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Integer> priority = createColumn("Priority", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Integer> service = createColumn("Service", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, String> messageType = createColumn("MessageType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, String> messageClass = createColumn("MessageClass", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, String> direction = createColumn("Direction", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, String> destCategory = createColumn("DestCategory", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, String> subscriberLocation = createColumn("SubscriberLocation", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, String> chargingEventLabel = createColumn("ChargingEventLabel", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, String> configuredRequest = createColumn("ConfiguredRequest", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, String> generatedRequestScript = createColumn("GeneratedRequestScript", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Integer> generatedScriptHash = createColumn("GeneratedScriptHash", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, String> modifiedRequestScript = createColumn("ModifiedRequestScript", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Date> requestLuaUpdatedOn = createColumn("RequestLuaUpdatedOn", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Integer> requestLuaUpdatedby = createColumn("RequestLuaUpdatedby", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Date> createdOn = createColumn("CreatedOn", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Integer> createdBy = createColumn("CreatedBy", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Date> lastUpdatedOn = createColumn("LastUpdatedOn", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ChargeableEventTable, Integer> lastUpdatedBy = createColumn("LastUpdatedBy", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private ChargeableEventTable()
    {
        super("ChargeableEvent", ChargeableEventTable::new);
    }
}