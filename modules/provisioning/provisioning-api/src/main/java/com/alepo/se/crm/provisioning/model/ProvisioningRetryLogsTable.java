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
 * The table class for the &quot;ProvisioningRetryLogs&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningRetryLogs
 * @generated
 */
public class ProvisioningRetryLogsTable extends BaseTable<ProvisioningRetryLogsTable>
{

    public static final ProvisioningRetryLogsTable INSTANCE = new ProvisioningRetryLogsTable();
    public final Column<ProvisioningRetryLogsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ProvisioningRetryLogsTable, Long> provisioningRetryLogIndex = createColumn("provisioningRetryLogIndex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ProvisioningRetryLogsTable, Long> provisioningLogIndex = createColumn("provisioningLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningRetryLogsTable, String> command = createColumn("command", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ProvisioningRetryLogsTable, Date> dateOfProvisioning = createColumn("dateOfProvisioning", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningRetryLogsTable, Long> retriedByUser = createColumn("retriedByUser", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningRetryLogsTable, String> errorMessage = createColumn("ErrorMessage", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningRetryLogsTable, String> errorCode = createColumn("ErrorCode", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private ProvisioningRetryLogsTable()
    {
        super("ProvisioningRetryLogs", ProvisioningRetryLogsTable::new);
    }
}