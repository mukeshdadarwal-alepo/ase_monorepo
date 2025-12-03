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
 * The table class for the &quot;internetusageactivity&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see InternetUsageActivity
 * @generated
 */
public class InternetUsageActivityTable extends BaseTable<InternetUsageActivityTable>
{

    public static final InternetUsageActivityTable INSTANCE = new InternetUsageActivityTable();
    public final Column<InternetUsageActivityTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InternetUsageActivityTable, Long> activityID = createColumn("ActivityID", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<InternetUsageActivityTable, String> activityGroupID = createColumn("ActivityGroup", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InternetUsageActivityTable, String> activityName = createColumn("ActivityName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InternetUsageActivityTable, String> activityUnitName = createColumn("ActivityUnitName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InternetUsageActivityTable, String> activityDescription = createColumn("ActivityDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InternetUsageActivityTable, Integer> usageCalcFactor = createColumn("UsageCalcFactor", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InternetUsageActivityTable, String> calcFactorDataUnit = createColumn("CalcFactorDataUnit", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InternetUsageActivityTable, Long> usageCalcFactorInBytes = createColumn("UsageCalcFactorInBytes", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<InternetUsageActivityTable, Boolean> isActive = createColumn("isActive", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);


    private InternetUsageActivityTable()
    {
        super("internetusageactivity", InternetUsageActivityTable::new);
    }
}