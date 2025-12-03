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
 * The table class for the &quot;confnodes&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ConfNode
 * @generated
 */
public class ConfNodeTable extends BaseTable<ConfNodeTable>
{

    public static final ConfNodeTable INSTANCE = new ConfNodeTable();
    public final Column<ConfNodeTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTable, Long> recId = createColumn("recid", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ConfNodeTable, Long> nodeType = createColumn("nodeType", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTable, String> host = createColumn("host", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTable, String> hostAddress = createColumn("hostAddress", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTable, String> jmxUri = createColumn("jmxUri", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTable, String> jmxUser = createColumn("jmxUser", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTable, String> jmxPassword = createColumn("jmxPassword", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTable, Integer> isMaster = createColumn("isMaster", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTable, Integer> port = createColumn("port", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private ConfNodeTable()
    {
        super("confnodes", ConfNodeTable::new);
    }
}