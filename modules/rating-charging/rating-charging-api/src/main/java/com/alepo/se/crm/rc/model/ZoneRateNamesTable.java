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
 * The table class for the &quot;zoneratenames&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ZoneRateNames
 * @generated
 */
public class ZoneRateNamesTable extends BaseTable<ZoneRateNamesTable>
{

    public static final ZoneRateNamesTable INSTANCE = new ZoneRateNamesTable();
    public final Column<ZoneRateNamesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ZoneRateNamesTable, Long> zoneRateID = createColumn("ZoneRateID", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ZoneRateNamesTable, String> zoneRateName = createColumn("ZoneRateName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ZoneRateNamesTable, String> zoneRateDescription = createColumn("ZoneRateDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ZoneRateNamesTable, Integer> affiliateIndex = createColumn("AffiliateIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ZoneRateNamesTable, Integer> isRoute = createColumn("IsRoute", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private ZoneRateNamesTable()
    {
        super("zoneratenames", ZoneRateNamesTable::new);
    }
}