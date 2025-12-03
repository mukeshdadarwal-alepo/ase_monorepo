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
 * The table class for the &quot;smdprequestlogs&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SMDPRequestLogs
 * @generated
 */
public class SMDPRequestLogsTable extends BaseTable<SMDPRequestLogsTable>
{

    public static final SMDPRequestLogsTable INSTANCE = new SMDPRequestLogsTable();
    public final Column<SMDPRequestLogsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SMDPRequestLogsTable, Long> smdpRequestLogIndex = createColumn("smdpRequestLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<SMDPRequestLogsTable, String> subscriberId = createColumn("subscriberid", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMDPRequestLogsTable, Long> subscriberIndex = createColumn("subscriberindex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SMDPRequestLogsTable, String> operationName = createColumn("operationname", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMDPRequestLogsTable, String> apiName = createColumn("apiName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMDPRequestLogsTable, Date> timestamp = createColumn("timestamp", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SMDPRequestLogsTable, String> transactionId = createColumn("transactionid", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMDPRequestLogsTable, Integer> status = createColumn("status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SMDPRequestLogsTable, String> request = createColumn("request", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMDPRequestLogsTable, String> response = createColumn("response", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMDPRequestLogsTable, Integer> retryCount = createColumn("retryCount", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private SMDPRequestLogsTable()
    {
        super("smdprequestlogs", SMDPRequestLogsTable::new);
    }
}