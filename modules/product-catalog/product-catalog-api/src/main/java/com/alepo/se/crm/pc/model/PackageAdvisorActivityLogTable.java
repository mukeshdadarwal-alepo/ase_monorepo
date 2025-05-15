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
 * The table class for the &quot;packageadvisoractivitylog&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorActivityLog
 * @generated
 */
public class PackageAdvisorActivityLogTable extends BaseTable<PackageAdvisorActivityLogTable>
{

    public static final PackageAdvisorActivityLogTable INSTANCE = new PackageAdvisorActivityLogTable();
    public final Column<PackageAdvisorActivityLogTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorActivityLogTable, Long> packageAdvisorActivityLogID = createColumn("PackageAdvisorActivityLogID", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<PackageAdvisorActivityLogTable, Long> packageAdvisorLogIndex = createColumn("PackageAdvisorLogIndex", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorActivityLogTable, String> activityName = createColumn("ActivityName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorActivityLogTable, Integer> ActivityUsageValue = createColumn("ActivityUsageValue", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorActivityLogTable, String> activityUsagePeriod = createColumn("ActivityUsagePeriod", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private PackageAdvisorActivityLogTable()
    {
        super("packageadvisoractivitylog", PackageAdvisorActivityLogTable::new);
    }
}