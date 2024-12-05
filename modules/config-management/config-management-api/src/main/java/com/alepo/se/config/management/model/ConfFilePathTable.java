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
 * The table class for the &quot;conffilepaths&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ConfFilePath
 * @generated
 */
public class ConfFilePathTable extends BaseTable<ConfFilePathTable>
{

    public static final ConfFilePathTable INSTANCE = new ConfFilePathTable();
    public final Column<ConfFilePathTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfFilePathTable, Long> recId = createColumn("recid", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ConfFilePathTable, Long> nodeType = createColumn("nodeType", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfFilePathTable, String> pathName = createColumn("pathName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfFilePathTable, String> path = createColumn("path_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfFilePathTable, Integer> isGlobal = createColumn("isGlobal", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ConfFilePathTable, String> operationIds = createColumn("operationIds", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfFilePathTable, Integer> isHidden = createColumn("isHidden", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ConfFilePathTable, Integer> isSpecial = createColumn("isSpecial", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private ConfFilePathTable()
    {
        super("conffilepaths", ConfFilePathTable::new);
    }
}