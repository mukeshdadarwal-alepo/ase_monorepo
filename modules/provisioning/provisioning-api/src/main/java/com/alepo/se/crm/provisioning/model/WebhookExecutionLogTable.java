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
package com.alepo.se.crm.provisioning.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;WebhookExecutionLog&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see WebhookExecutionLog
 * @generated
 */
public class WebhookExecutionLogTable extends BaseTable<WebhookExecutionLogTable>
{

    public static final WebhookExecutionLogTable INSTANCE = new WebhookExecutionLogTable();
    public final Column<WebhookExecutionLogTable, Long> executionLogId = createColumn("executionLogId", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<WebhookExecutionLogTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, Date> createDate = createColumn("createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, Long> webhookConfigId = createColumn("webhookConfigId", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, String> eventType = createColumn("eventType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, String> modelName = createColumn("modelName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, String> modelId = createColumn("modelId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, String> requestUrl = createColumn("requestUrl", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, String> requestMethod = createColumn("requestMethod", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, String> requestBody = createColumn("requestBody", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, Integer> responseCode = createColumn("responseCode", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, String> responseBody = createColumn("responseBody", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, Boolean> status = createColumn("status", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, String> errorMessage = createColumn("errorMessage", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<WebhookExecutionLogTable, Long> userIndex = createColumn("userIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);

    private WebhookExecutionLogTable()
    {
        super("WebhookExecutionLog", WebhookExecutionLogTable::new);
    }
}