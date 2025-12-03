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
 * The table class for the &quot;confoperations&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ConfOperations
 * @generated
 */
public class ConfOperationsTable extends BaseTable<ConfOperationsTable>
{

    public static final ConfOperationsTable INSTANCE = new ConfOperationsTable();
    public final Column<ConfOperationsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfOperationsTable, Long> recId = createColumn("recid", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ConfOperationsTable, String> operationName = createColumn("operationName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfOperationsTable, String> operationType = createColumn("operationType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfOperationsTable, String> operationDescription = createColumn("operationDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ConfOperationsTable, String> filePath = createColumn("filePath", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ConfOperationsTable, Long> nodeType = createColumn("nodeType", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ConfOperationsTable, Integer> isGlobal = createColumn("isGlobal", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ConfOperationsTable, Integer> isAsync = createColumn("isAsync", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private ConfOperationsTable()
    {
        super("confoperations", ConfOperationsTable::new);
    }
}