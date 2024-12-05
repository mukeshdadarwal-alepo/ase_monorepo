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
package com.alepo.se.config.management.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;configurations&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Configurations
 * @generated
 */
public class ConfigurationsTable extends BaseTable<ConfigurationsTable>
{

    public static final ConfigurationsTable INSTANCE = new ConfigurationsTable();
    public final Column<ConfigurationsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfigurationsTable, Long> configId = createColumn("configId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ConfigurationsTable, String> updatingHost = createColumn("updatingHost", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfigurationsTable, String> operationIds = createColumn("operationIds", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfigurationsTable, Long> confPathId = createColumn("confPathId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfigurationsTable, String> configurationFile = createColumn("configurationFile", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ConfigurationsTable, Date> dateAdded = createColumn("dateAdded", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ConfigurationsTable, String> configType = createColumn("configType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfigurationsTable, Integer> clusterOperation = createColumn("clusterOperation", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ConfigurationsTable, Long> nodeTypeId = createColumn("nodeTypeId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfigurationsTable, String> updatingUser = createColumn("updatingUser", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private ConfigurationsTable()
    {
        super("configurations", ConfigurationsTable::new);
    }
}