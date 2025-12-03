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
 * The table class for the &quot;taxtypesextended&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TaxTypesExtended
 * @generated
 */
public class TaxTypesExtendedTable extends BaseTable<TaxTypesExtendedTable>
{

    public static final TaxTypesExtendedTable INSTANCE = new TaxTypesExtendedTable();
    public final Column<TaxTypesExtendedTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Long> taxTypeExtendedIndex = createColumn("TAXTYPEEXTENDEDINDEX", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<TaxTypesExtendedTable, Long> taxTypeIndex = createColumn("TAXTYPEINDEX", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, String> taxFourDesc = createColumn("TAX4DESC", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Float> taxFourRate = createColumn("TAX4RATE", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Boolean> taxFourApplyState = createColumn("TAX4APPLYSTATE", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Integer> taxFourGlCode = createColumn("TAX4GLCODE", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, String> taxFiveDesc = createColumn("TAX5DESC", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Float> taxFiveRate = createColumn("TAX5RATE", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Boolean> taxFiveApplyState = createColumn("TAX5APPLYSTATE", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Integer> taxFiveGlCode = createColumn("TAX5GLCODE", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, String> taxSixDesc = createColumn("TAX6DESC", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Float> taxSixRate = createColumn("TAX6RATE", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Boolean> taxSixApplyState = createColumn("TAX6APPLYSTATE", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Integer> taxSixGlCode = createColumn("TAX6GLCODE", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, String> taxSevenDesc = createColumn("TAX7DESC", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Float> taxSevenRate = createColumn("TAX7RATE", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Boolean> taxSevenApplyState = createColumn("TAX7APPLYSTATE", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Integer> taxSevenGlCode = createColumn("TAX7GLCODE", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, String> taxEightDesc = createColumn("TAX8DESC", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Float> taxEightRate = createColumn("TAX8RATE", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Boolean> taxEightApplyState = createColumn("TAX8APPLYSTATE", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Integer> taxEightGlCode = createColumn("TAX8GLCODE", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, String> taxNineDesc = createColumn("TAX9DESC", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Float> taxNineRate = createColumn("TAX9RATE", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Boolean> taxNineApplyState = createColumn("TAX9APPLYSTATE", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Integer> taxNineGlCode = createColumn("TAX9GLCODE", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, String> taxTenDesc = createColumn("TAX10DESC", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Float> taxTenRate = createColumn("TAX10RATE", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Boolean> taxTenApplyState = createColumn("TAX10APPLYSTATE", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<TaxTypesExtendedTable, Integer> taxTenGlCode = createColumn("TAX10GLCODE", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private TaxTypesExtendedTable()
    {
        super("taxtypesextended", TaxTypesExtendedTable::new);
    }
}