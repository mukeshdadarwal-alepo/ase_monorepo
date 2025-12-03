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
 * The table class for the &quot;packageadvisor&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisor
 * @generated
 */
public class PackageAdvisorTable extends BaseTable<PackageAdvisorTable>
{

    public static final PackageAdvisorTable INSTANCE = new PackageAdvisorTable();
    public final Column<PackageAdvisorTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorTable, Long> packageAdvisorID = createColumn("PackageAdvisorID", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<PackageAdvisorTable, Integer> planID = createColumn("PlanID", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorTable, Double> minUsageIndicator = createColumn("MinUsageIndicator", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorTable, Double> maxUsageIndicator = createColumn("MaxUsageIndicator", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorTable, String> usageIndicatorUnit = createColumn("UsageIndicatorUnit", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorTable, Integer> minBandwidthIndicator = createColumn("MinBandwidthIndicator", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorTable, Integer> maxBandwidthIndicator = createColumn("MaxBandwidthIndicator", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorTable, String> bandwidthUnit = createColumn("BandwidthUnit", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PackageAdvisorTable, String> SuitablePlanPeriod = createColumn("SuitablePlanPeriod", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private PackageAdvisorTable()
    {
        super("packageadvisor", PackageAdvisorTable::new);
    }
}