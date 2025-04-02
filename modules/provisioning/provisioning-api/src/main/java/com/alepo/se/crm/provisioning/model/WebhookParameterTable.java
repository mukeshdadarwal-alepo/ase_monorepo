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
 * The table class for the &quot;webhook_parameter&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see WebhookParameter
 * @generated
 */
public class WebhookParameterTable extends BaseTable<WebhookParameterTable>
{

    public static final WebhookParameterTable INSTANCE = new WebhookParameterTable();
    public final Column<WebhookParameterTable, Long> webhookParameterId = createColumn("webhookParameterId", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<WebhookParameterTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<WebhookParameterTable, Date> createDate = createColumn("createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<WebhookParameterTable, Date> modifiedDate = createColumn("modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<WebhookParameterTable, Long> webhookConfigId = createColumn("webhookConfigId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<WebhookParameterTable, String> name = createColumn("name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookParameterTable, String> value = createColumn("value", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebhookParameterTable, String> type = createColumn("type_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private WebhookParameterTable()
    {
        super("webhook_parameter", WebhookParameterTable::new);
    }
}