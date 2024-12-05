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
 * The table class for the &quot;operationsevent&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see OperationsEvent
 * @generated
 */
public class OperationsEventTable extends BaseTable<OperationsEventTable>
{

    public static final OperationsEventTable INSTANCE = new OperationsEventTable();
    public final Column<OperationsEventTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<OperationsEventTable, Long> operationsEventIndex = createColumn("OperationsEventIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<OperationsEventTable, String> commandName = createColumn("CommandName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsEventTable, String> displayEventName = createColumn("DisplayEventName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<OperationsEventTable, String> fieldsUpdated = createColumn("FieldsUpdated", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsEventTable, String> entityClass = createColumn("EntityClass", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsEventTable, Boolean> isCommentable = createColumn("AllowInsert", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<OperationsEventTable, Boolean> relative = createColumn("relative", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<OperationsEventTable, String> rolesLimit = createColumn("rolesLimit", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<OperationsEventTable, Boolean> rollBackSupported = createColumn("rollBackSupported", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<OperationsEventTable, String> fieldPermissionKey = createColumn("fieldPermissionKey", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<OperationsEventTable, Boolean> operationHistorySupported = createColumn("operationHistorySupported", Boolean.class,
            Types.BOOLEAN, Column.FLAG_DEFAULT);


    private OperationsEventTable()
    {
        super("operationsevent", OperationsEventTable::new);
    }
}