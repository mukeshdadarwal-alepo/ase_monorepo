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
package com.alepo.se.crm.rc.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;TieredTariffPolicy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariffPolicy
 * @generated
 */
public class TieredTariffPolicyTable extends BaseTable<TieredTariffPolicyTable>
{

    public static final TieredTariffPolicyTable INSTANCE = new TieredTariffPolicyTable();
    public final Column<TieredTariffPolicyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, Long> tieredTariffPolicyIndex = createColumn("TieredTariffPolicyIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<TieredTariffPolicyTable, String> name = createColumn("Name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, Integer> countFreeTime = createColumn("CountFreeTime", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, Integer> accumulation = createColumn("accumulation", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, Boolean> nonAccumulated = createColumn("NonAccumulated", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, Integer> affiliateIndex = createColumn("AffiliateIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, Integer> serviceIdentifier = createColumn("ServiceIdentifier", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, Integer> ratingGroupidentifier = createColumn("RatingGroupidentifier", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, Integer> isActive = createColumn("IsActive", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, String> usageAccumulator = createColumn("UsageAccumulator", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, String> serviceUnitType = createColumn("ServiceUnitType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TieredTariffPolicyTable, Integer> isPcrf = createColumn("IsPcrf", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private TieredTariffPolicyTable()
    {
        super("TieredTariffPolicy", TieredTariffPolicyTable::new);
    }
}