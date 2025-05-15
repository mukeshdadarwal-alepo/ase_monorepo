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
package com.alepo.se.administrator.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;systemconfigurations&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SystemConfigurations
 * @generated
 */
public class SystemConfigurationsTable extends BaseTable<SystemConfigurationsTable>
{

    public static final SystemConfigurationsTable INSTANCE = new SystemConfigurationsTable();
    public final Column<SystemConfigurationsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SystemConfigurationsTable, Long> subSystemIndex = createColumn("SubSystemIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<SystemConfigurationsTable, String> configGroup = createColumn("ConfigGroup", String.class, Types.VARCHAR,
            Column.FLAG_PRIMARY);
    public final Column<SystemConfigurationsTable, String> configKey = createColumn("ConfigKey", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
    public final Column<SystemConfigurationsTable, String> configValue = createColumn("ConfigValue", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemConfigurationsTable, String> valueType = createColumn("ValueType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SystemConfigurationsTable, String> description = createColumn("Description", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemConfigurationsTable, String> listValue = createColumn("ListValue", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SystemConfigurationsTable, Boolean> disabled = createColumn("Disabled", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SystemConfigurationsTable, Integer> whoCanUpdate = createColumn("WhoCanUpdate", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SystemConfigurationsTable, String> tags = createColumn("tags", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private SystemConfigurationsTable()
    {
        super("systemconfigurations", SystemConfigurationsTable::new);
    }
}