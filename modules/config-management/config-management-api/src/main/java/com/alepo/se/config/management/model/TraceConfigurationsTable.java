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


/**
 * The table class for the &quot;TraceConfigurations&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TraceConfigurations
 * @generated
 */
public class TraceConfigurationsTable extends BaseTable<TraceConfigurationsTable>
{

    public static final TraceConfigurationsTable INSTANCE = new TraceConfigurationsTable();
    public final Column<TraceConfigurationsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TraceConfigurationsTable, Long> recId = createColumn("recid", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<TraceConfigurationsTable, String> attributeName = createColumn("attributeName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TraceConfigurationsTable, String> attributeValue = createColumn("attributeValue", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TraceConfigurationsTable, String> fileName = createColumn("fileName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TraceConfigurationsTable, Integer> isGlobal = createColumn("isGlobal", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TraceConfigurationsTable, Long> nodeType = createColumn("nodeType", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TraceConfigurationsTable, String> hostAddress = createColumn("hostAddress", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TraceConfigurationsTable, Boolean> TraceFlag = createColumn("TraceFlag", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);


    private TraceConfigurationsTable()
    {
        super("TraceConfigurations", TraceConfigurationsTable::new);
    }
}