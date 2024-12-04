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
 * The table class for the &quot;zonerates&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ZoneRates
 * @generated
 */
public class ZoneRatesTable extends BaseTable<ZoneRatesTable>
{

    public static final ZoneRatesTable INSTANCE = new ZoneRatesTable();
    public final Column<ZoneRatesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ZoneRatesTable, Long> zoneRateID = createColumn("ZoneRateID", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ZoneRatesTable, String> numberPrefix = createColumn("NumberPrefix", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
    public final Column<ZoneRatesTable, Float> connectFee = createColumn("ConnectFee", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<ZoneRatesTable, Integer> firstUnitSec = createColumn("FirstUnitSec", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ZoneRatesTable, Integer> nextUnitSec = createColumn("NextUnitSec", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ZoneRatesTable, Float> perMinFeeFirstUnit = createColumn("PerMinFeeFirstUnit", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<ZoneRatesTable, Float> perMinFeeNextUnit = createColumn("PerMinFeeNextUnit", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<ZoneRatesTable, String> countryCode = createColumn("CountryCode", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ZoneRatesTable, String> area = createColumn("Area", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ZoneRatesTable, String> routeHints = createColumn("RouteHints", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ZoneRatesTable, Boolean> blockNumberPrefix = createColumn("BlockNumberPrefix", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<ZoneRatesTable, Integer> timeBillingMetaGroupIndex = createColumn("TimeBillingMetaGroupIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ZoneRatesTable, String> destinationBanks = createColumn("DestinationBanks", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private ZoneRatesTable()
    {
        super("zonerates", ZoneRatesTable::new);
    }
}