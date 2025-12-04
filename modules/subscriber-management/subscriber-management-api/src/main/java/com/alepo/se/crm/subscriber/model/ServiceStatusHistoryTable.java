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
 * The table class for the &quot;ServiceStatusHistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceStatusHistory
 * @generated
 */
public class ServiceStatusHistoryTable extends BaseTable<ServiceStatusHistoryTable>
{

    public static final ServiceStatusHistoryTable INSTANCE = new ServiceStatusHistoryTable();
    public final Column<ServiceStatusHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Long> serviceStatusHistoryIndex = createColumn("serviceStatusHistoryIndex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ServiceStatusHistoryTable, Long> subscriberIndex = createColumn("subscriberIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Long> serviceTransactionIndex = createColumn("serviceTransactionIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Integer> oldStatus = createColumn("oldStatus", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Integer> newStatus = createColumn("newStatus", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Date> eventDate = createColumn("eventDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, String> customField1 = createColumn("customField1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, String> customField2 = createColumn("customField2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, String> customField3 = createColumn("customField3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, String> customField4 = createColumn("customField4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, String> customField5 = createColumn("customField5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Long> customNumField1 = createColumn("customNumField1", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Long> customNumField2 = createColumn("customNumField2", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Long> customNumField3 = createColumn("customNumField3", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Long> customNumField4 = createColumn("customNumField4", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Long> customNumField5 = createColumn("customNumField5", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Date> customDate1 = createColumn("customDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Date> customDate2 = createColumn("customDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Date> customDate3 = createColumn("customDate3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Date> customDate4 = createColumn("customDate4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ServiceStatusHistoryTable, Date> customDate5 = createColumn("customDate5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private ServiceStatusHistoryTable()
    {
        super("ServiceStatusHistory", ServiceStatusHistoryTable::new);
    }
}