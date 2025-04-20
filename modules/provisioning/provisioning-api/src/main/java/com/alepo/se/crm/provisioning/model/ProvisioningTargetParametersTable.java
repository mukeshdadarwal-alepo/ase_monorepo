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
 * The table class for the &quot;ProvisioningTargetParameters&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetParameters
 * @generated
 */
public class ProvisioningTargetParametersTable extends BaseTable<ProvisioningTargetParametersTable>
{

    public static final ProvisioningTargetParametersTable INSTANCE = new ProvisioningTargetParametersTable();
    public final Column<ProvisioningTargetParametersTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetParametersTable, Long> targetParameterIndex = createColumn("targetParameterIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ProvisioningTargetParametersTable, String> targetParameterName = createColumn("targetParameterName", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetParametersTable, Long> provisioningTargetIndex = createColumn("provisioningTargetIndex", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTargetParametersTable, String> parameterDescription = createColumn("description", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private ProvisioningTargetParametersTable()
    {
        super("ProvisioningTargetParameters", ProvisioningTargetParametersTable::new);
    }
}