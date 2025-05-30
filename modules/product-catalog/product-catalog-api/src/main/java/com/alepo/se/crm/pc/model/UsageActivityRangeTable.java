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
 * The table class for the &quot;usageactivityrange&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see UsageActivityRange
 * @generated
 */
public class UsageActivityRangeTable extends BaseTable<UsageActivityRangeTable>
{

    public static final UsageActivityRangeTable INSTANCE = new UsageActivityRangeTable();
    public final Column<UsageActivityRangeTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<UsageActivityRangeTable, Long> activityRangeID = createColumn("ActivityRangeID", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<UsageActivityRangeTable, Integer> activityID = createColumn("ActivityID", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<UsageActivityRangeTable, String> activityRangePeriod = createColumn("ActivityRangePeriod", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<UsageActivityRangeTable, Integer> lowUsageValue = createColumn("LowUsageValue", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<UsageActivityRangeTable, Integer> normalUsageValue = createColumn("NormalUsageValue", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<UsageActivityRangeTable, Integer> heavyUsageValue = createColumn("HeavyUsageValue", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private UsageActivityRangeTable()
    {
        super("usageactivityrange", UsageActivityRangeTable::new);
    }
}