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

import java.util.Date;


/**
 * The table class for the &quot;plans&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Plan
 * @generated
 */
public class PlanTable extends BaseTable<PlanTable>
{

    public static final PlanTable INSTANCE = new PlanTable();
    public final Column<PlanTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PlanTable, Long> planIndex = createColumn("planIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<PlanTable, String> planName = createColumn("planName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PlanTable, String> description = createColumn("description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PlanTable, Long> billingPolicyIndex = createColumn("billingPolicyIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PlanTable, Boolean> active = createColumn("active", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<PlanTable, Boolean> autoApprove = createColumn("autoApprove", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<PlanTable, String> customInfo1 = createColumn("customInfo1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PlanTable, String> customInfo2 = createColumn("customInfo2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PlanTable, String> customInfo3 = createColumn("customInfo3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PlanTable, String> customInfo4 = createColumn("customInfo4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PlanTable, String> allowedRoles = createColumn("allowedRoles", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PlanTable, Date> startDate = createColumn("startDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PlanTable, Date> endDate = createColumn("endDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PlanTable, Integer> availableOnDays = createColumn("availableOnDays", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private PlanTable()
    {
        super("plans", PlanTable::new);
    }
}