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
 * The table class for the &quot;ProvisioningScript&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningScript
 * @generated
 */
public class ProvisioningScriptTable extends BaseTable<ProvisioningScriptTable>
{

    public static final ProvisioningScriptTable INSTANCE = new ProvisioningScriptTable();
    public final Column<ProvisioningScriptTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ProvisioningScriptTable, Long> scriptIndex = createColumn("scriptIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ProvisioningScriptTable, String> scriptName = createColumn("scriptName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ProvisioningScriptTable, String> scriptContent = createColumn("scriptContent", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningScriptTable, Date> createDate = createColumn("createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ProvisioningScriptTable, Date> modifiedDate = createColumn("modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private ProvisioningScriptTable()
    {
        super("ProvisioningScript", ProvisioningScriptTable::new);
    }
}