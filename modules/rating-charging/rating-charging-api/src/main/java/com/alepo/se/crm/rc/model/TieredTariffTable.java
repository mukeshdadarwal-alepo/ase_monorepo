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
 * The table class for the &quot;TieredTariff&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariff
 * @generated
 */
public class TieredTariffTable extends BaseTable<TieredTariffTable>
{

    public static final TieredTariffTable INSTANCE = new TieredTariffTable();
    public final Column<TieredTariffTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TieredTariffTable, Long> tieredTariffIndex = createColumn("TieredTariffIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<TieredTariffTable, Integer> tieredTariffPolicyIndex = createColumn("TieredTariffPolicyIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TieredTariffTable, Integer> timeOnline = createColumn("TimeOnline", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TieredTariffTable, Double> tier = createColumn("Tier", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<TieredTariffTable, Integer> tierUnit = createColumn("TierUnit", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TieredTariffTable, Integer> ratePlanIndex = createColumn("RatePlanIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TieredTariffTable, Double> fixedCharge = createColumn("FixedCharge", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<TieredTariffTable, Integer> bankForFixedCharge = createColumn("BankForFixedCharge", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private TieredTariffTable()
    {
        super("TieredTariff", TieredTariffTable::new);
    }
}