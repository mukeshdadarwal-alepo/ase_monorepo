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
 * The table class for the &quot;freezeAccountPolicy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see FreezeAccountPolicy
 * @generated
 */
public class FreezeAccountPolicyTable extends BaseTable<FreezeAccountPolicyTable>
{

    public static final FreezeAccountPolicyTable INSTANCE = new FreezeAccountPolicyTable();
    public final Column<FreezeAccountPolicyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<FreezeAccountPolicyTable, Long> freezeAccountPolicyIndex = createColumn("FreezeAccountPolicyIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<FreezeAccountPolicyTable, String> freezeAccountPolicyName = createColumn("FreezeAccountPolicyName", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<FreezeAccountPolicyTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<FreezeAccountPolicyTable, Integer> maxFreezePeriod = createColumn("MaxFreezePeriod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<FreezeAccountPolicyTable, Integer> minInterval = createColumn("MinInterval", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<FreezeAccountPolicyTable, Integer> maxTimesInYear = createColumn("MaxTimesInYear", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<FreezeAccountPolicyTable, Double> fixedFreezeFee = createColumn("FixedFreezeFee", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<FreezeAccountPolicyTable, Integer> glCodeForFixedFreezeFee = createColumn("GlCodeForFixedFreezeFee", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<FreezeAccountPolicyTable, Boolean> active = createColumn("Active", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<FreezeAccountPolicyTable, Double> freezeFeePerBillingCycle = createColumn("FreezeFeePerBillingCycle", Double.class,
            Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<FreezeAccountPolicyTable, Integer> glCodePerBillingCycle = createColumn("GlCodePerBillingCycle", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private FreezeAccountPolicyTable()
    {
        super("freezeAccountPolicy", FreezeAccountPolicyTable::new);
    }
}