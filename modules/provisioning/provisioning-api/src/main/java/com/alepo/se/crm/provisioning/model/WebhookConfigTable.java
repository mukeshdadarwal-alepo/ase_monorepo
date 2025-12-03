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
 * The table class for the &quot;webhook_config&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see WebhookConfig
 * @generated
 */
public class WebhookConfigTable extends BaseTable<WebhookConfigTable>
{

    public static final WebhookConfigTable INSTANCE = new WebhookConfigTable();
    public final Column<WebhookConfigTable, Long> webhookConfigId = createColumn("webhookConfigId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<WebhookConfigTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<WebhookConfigTable, Date> createDate = createColumn("createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<WebhookConfigTable, Date> modifiedDate = createColumn("modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<WebhookConfigTable, String> name = createColumn("name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookConfigTable, String> description = createColumn("description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookConfigTable, String> eventType = createColumn("eventType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookConfigTable, String> url = createColumn("url", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookConfigTable, String> httpMethod = createColumn("httpMethod", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookConfigTable, Boolean> active = createColumn("active", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<WebhookConfigTable, String> secret = createColumn("secret", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookConfigTable, String> httpBody = createColumn("httpBody", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookConfigTable, String> serviceTags = createColumn("serviceTags", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

    private WebhookConfigTable()
    {
        super("webhook_config", WebhookConfigTable::new);
    }
}