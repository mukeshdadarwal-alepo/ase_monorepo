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
 * The table class for the &quot;operationlimits&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see OperationLimits
 * @generated
 */
public class OperationLimitsTable extends BaseTable<OperationLimitsTable>
{

    public static final OperationLimitsTable INSTANCE = new OperationLimitsTable();
    public final Column<OperationLimitsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<OperationLimitsTable, Long> operationLimitIndex = createColumn("OperationLimitIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<OperationLimitsTable, Long> operationsEventIndex = createColumn("OperationsEventIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<OperationLimitsTable, Integer> applyLimitFor = createColumn("ApplyLimitFor", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<OperationLimitsTable, Long> roleId = createColumn("RoleId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<OperationLimitsTable, Integer> limitType = createColumn("LimitType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<OperationLimitsTable, String> limitConfiguration = createColumn("LimitConfiguration", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<OperationLimitsTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private OperationLimitsTable()
    {
        super("operationlimits", OperationLimitsTable::new);
    }
}