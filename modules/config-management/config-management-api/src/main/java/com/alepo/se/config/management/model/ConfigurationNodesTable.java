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
 * The table class for the &quot;configurationnodes&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ConfigurationNodes
 * @generated
 */
public class ConfigurationNodesTable extends BaseTable<ConfigurationNodesTable>
{

    public static final ConfigurationNodesTable INSTANCE = new ConfigurationNodesTable();
    public final Column<ConfigurationNodesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfigurationNodesTable, Long> recId = createColumn("recid", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ConfigurationNodesTable, Long> nodeId = createColumn("nodeId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfigurationNodesTable, Long> svnVersion = createColumn("svnVersion", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfigurationNodesTable, Long> configId = createColumn("configId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfigurationNodesTable, Integer> isProcessed = createColumn("isProcessed", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ConfigurationNodesTable, Date> updatedDate = createColumn("updatedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private ConfigurationNodesTable()
    {
        super("configurationnodes", ConfigurationNodesTable::new);
    }
}