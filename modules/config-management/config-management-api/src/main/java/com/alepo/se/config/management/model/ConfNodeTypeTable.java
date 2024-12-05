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
 * The table class for the &quot;confnodetypes&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ConfNodeType
 * @generated
 */
public class ConfNodeTypeTable extends BaseTable<ConfNodeTypeTable>
{

    public static final ConfNodeTypeTable INSTANCE = new ConfNodeTypeTable();
    public final Column<ConfNodeTypeTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTypeTable, Long> recId = createColumn("recid", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ConfNodeTypeTable, String> typeName = createColumn("typeName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTypeTable, String> description = createColumn("description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTypeTable, String> params = createColumn("params", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfNodeTypeTable, String> installationPath = createColumn("installationPath", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private ConfNodeTypeTable()
    {
        super("confnodetypes", ConfNodeTypeTable::new);
    }
}