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
 * The table class for the &quot;ProvisioningLogs&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningLogs
 * @generated
 */
public class ProvisioningLogsTable extends BaseTable<ProvisioningLogsTable>
{

    public static final ProvisioningLogsTable INSTANCE = new ProvisioningLogsTable();
    public final Column<ProvisioningLogsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, Long> provisioningLogIndex = createColumn("provisioningLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ProvisioningLogsTable, String> provisioningLogIdentifier = createColumn("provisioningLogIdentifier", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, Long> userIndex = createColumn("userIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, String> command = createColumn("command", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, Integer> errorCode = createColumn("errorCode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, String> errorMessage = createColumn("errorMessage", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, Integer> retryCount = createColumn("retryCount", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, Date> dateOfProvisioning = createColumn("dateOfProvisioning", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, Date> lastProvisionedDate = createColumn("lastProvisionedDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, String> commandName = createColumn("commandName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, Long> provisioningTargetIndex = createColumn("provisioningTargetIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, Long> serviceTransactionIndex = createColumn("ServiceTransactionIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, String> provisioningTransactionId = createColumn("provisioningTransactionId", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, String> operationName = createColumn("operationName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningLogsTable, String> jobName = createColumn("jobName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private ProvisioningLogsTable()
    {
        super("ProvisioningLogs", ProvisioningLogsTable::new);
    }
}