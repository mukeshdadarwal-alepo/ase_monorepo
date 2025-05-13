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
 * The table class for the &quot;taxtypes&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TaxTypes
 * @generated
 */
public class TaxTypesTable extends BaseTable<TaxTypesTable>
{

    public static final TaxTypesTable INSTANCE = new TaxTypesTable();
    public final Column<TaxTypesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Long> taxTypeIndex = createColumn("TaxTypeIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<TaxTypesTable, String> name = createColumn("Name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, String> state = createColumn("State", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, String> taxOneDesc = createColumn("Tax1Desc", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Float> taxOneRate = createColumn("Tax1Rate", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Boolean> taxOneApplyState = createColumn("Tax1ApplyState", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, String> taxTwoDesc = createColumn("Tax2Desc", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Float> taxTwoRate = createColumn("Tax2Rate", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Boolean> taxTwoApplyState = createColumn("Tax2ApplyState", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, String> taxThreeDesc = createColumn("Tax3Desc", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Float> taxThreeRate = createColumn("Tax3Rate", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Boolean> taxThreeApplyState = createColumn("Tax3ApplyState", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Integer> taxOneGlCode = createColumn("Tax1GLCode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Integer> taxTwoGlCode = createColumn("Tax2GLCode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Integer> taxThreeGlCode = createColumn("Tax3GLCode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Boolean> inclusive = createColumn("inclusive", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<TaxTypesTable, Boolean> useExternalTaxService = createColumn("UseExternalTaxService", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);


    private TaxTypesTable()
    {
        super("taxtypes", TaxTypesTable::new);
    }
}