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
 * The table class for the &quot;sqlquery&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SqlQuery
 * @generated
 */
public class SqlQueryTable extends BaseTable<SqlQueryTable>
{

    public static final SqlQueryTable INSTANCE = new SqlQueryTable();
    public final Column<SqlQueryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SqlQueryTable, Long> sqlid = createColumn("sqlid", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<SqlQueryTable, String> queryid = createColumn("queryid", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SqlQueryTable, String> sqlquery = createColumn("sqlquery", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SqlQueryTable, String> databasetype = createColumn("databasetype", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SqlQueryTable, String> description = createColumn("description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SqlQueryTable, Boolean> exportEnabled = createColumn("exportEnabled", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);


    private SqlQueryTable()
    {
        super("sqlquery", SqlQueryTable::new);
    }
}