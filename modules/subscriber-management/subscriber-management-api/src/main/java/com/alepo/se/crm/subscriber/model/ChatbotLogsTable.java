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
 * The table class for the &quot;chatbotlogs&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ChatbotLogs
 * @generated
 */
public class ChatbotLogsTable extends BaseTable<ChatbotLogsTable>
{

    public static final ChatbotLogsTable INSTANCE = new ChatbotLogsTable();
    public final Column<ChatbotLogsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ChatbotLogsTable, Long> chatbotLogIndex = createColumn("chatbotlogindex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ChatbotLogsTable, String> subscriberId = createColumn("subscriberid", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChatbotLogsTable, Long> subscriberIndex = createColumn("subscriberindex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ChatbotLogsTable, String> operationName = createColumn("operationname", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChatbotLogsTable, Date> timestamp = createColumn("timestamp", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ChatbotLogsTable, String> transactionId = createColumn("transactionid", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChatbotLogsTable, Integer> status = createColumn("status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private ChatbotLogsTable()
    {
        super("chatbotlogs", ChatbotLogsTable::new);
    }
}