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
package com.alepo.se.crm.pc.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;planserviceoptions&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PlanServiceOptions
 * @generated
 */
public class PlanServiceOptionsTable extends BaseTable<PlanServiceOptionsTable>
{

    public static final PlanServiceOptionsTable INSTANCE = new PlanServiceOptionsTable();
    public final Column<PlanServiceOptionsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PlanServiceOptionsTable, Long> planServiceOptionIndex = createColumn("planserviceoptionindex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<PlanServiceOptionsTable, Long> serviceIndex = createColumn("serviceindex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PlanServiceOptionsTable, Long> serviceOptionIndex = createColumn("serviceoptionindex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<PlanServiceOptionsTable, Long> planIndex = createColumn("planindex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);


    private PlanServiceOptionsTable()
    {
        super("planserviceoptions", PlanServiceOptionsTable::new);
    }
}