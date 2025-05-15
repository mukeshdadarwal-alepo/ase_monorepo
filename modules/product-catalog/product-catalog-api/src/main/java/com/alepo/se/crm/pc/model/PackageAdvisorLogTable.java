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
 * The table class for the &quot;packageadvisorlog&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorLog
 * @generated
 */
public class PackageAdvisorLogTable extends BaseTable<PackageAdvisorLogTable>
{

    public static final PackageAdvisorLogTable INSTANCE = new PackageAdvisorLogTable();
    public final Column<PackageAdvisorLogTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorLogTable, Long> packageAdvisorLogIndex = createColumn("PackageAdvisorLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<PackageAdvisorLogTable, String> sessionID = createColumn("sessionID", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorLogTable, Integer> userID = createColumn("UserID", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorLogTable, Integer> totalUsage = createColumn("TotalUsage", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorLogTable, String> inputPlanPeriod = createColumn("InputPlanPeriod", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorLogTable, String> inputBillType = createColumn("InputBillType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorLogTable, Date> timestamp = createColumn("Timestamp", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorLogTable, String> suggestedPlanList = createColumn("SuggestedPlanList", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private PackageAdvisorLogTable()
    {
        super("packageadvisorlog", PackageAdvisorLogTable::new);
    }
}