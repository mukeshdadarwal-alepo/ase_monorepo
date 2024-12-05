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


/**
 * The table class for the &quot;ProvisioningTargets&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargets
 * @generated
 */
public class ProvisioningTargetsTable extends BaseTable<ProvisioningTargetsTable>
{

    public static final ProvisioningTargetsTable INSTANCE = new ProvisioningTargetsTable();
    public final Column<ProvisioningTargetsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, Long> provisioningTargetIndex = createColumn("provisioningTargetIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ProvisioningTargetsTable, String> provisioningTargetName = createColumn("provisioningTargetName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, String> provisioningTargetLabel = createColumn("provisioningTargetLabel", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, String> targetDescription = createColumn("description", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, Integer> executionOrder = createColumn("executionOrder", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, String> webServiceEndPoint = createColumn("webServiceEndPoint", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, String> webServiceEndPointUser = createColumn("webServiceEndPointUser", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, String> encryptedWebServiceEndPointPassword = createColumn("webServiceEndPointPassword",
            String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, Integer> passwordEncryptionMethod = createColumn("passwordEncryptionMethod", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, Boolean> basicAuth = createColumn("BasicAuth", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, Boolean> async = createColumn("async", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, Boolean> active = createColumn("active", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetsTable, String> dateFormat = createColumn("dateFormat", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private ProvisioningTargetsTable()
    {
        super("ProvisioningTargets", ProvisioningTargetsTable::new);
    }
}