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
 * The table class for the &quot;DataTableViewPreferences&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see DataTableViewPreferences
 * @generated
 */
public class DataTableViewPreferencesTable extends BaseTable<DataTableViewPreferencesTable>
{

    public static final DataTableViewPreferencesTable INSTANCE = new DataTableViewPreferencesTable();
    public final Column<DataTableViewPreferencesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<DataTableViewPreferencesTable, Long> plId = createColumn("plId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<DataTableViewPreferencesTable, Long> userId = createColumn("userid", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<DataTableViewPreferencesTable, String> tableId = createColumn("tableId", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
    public final Column<DataTableViewPreferencesTable, String> hiddenColumns = createColumn("hiddenColumns", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<DataTableViewPreferencesTable, String> searchColumns = createColumn("searchColumns", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<DataTableViewPreferencesTable, String> columnOrder = createColumn("columnOrder", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private DataTableViewPreferencesTable()
    {
        super("DataTableViewPreferences", DataTableViewPreferencesTable::new);
    }
}