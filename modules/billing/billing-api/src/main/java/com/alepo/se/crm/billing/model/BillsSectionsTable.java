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
package com.alepo.se.crm.billing.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;billssections&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see BillsSections
 * @generated
 */
public class BillsSectionsTable extends BaseTable<BillsSectionsTable>
{

    public static final BillsSectionsTable INSTANCE = new BillsSectionsTable();
    public final Column<BillsSectionsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, Long> billSectionIndex = createColumn("BillSectionIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<BillsSectionsTable, Integer> billIndex = createColumn("BillIndex", Integer.class, Types.INTEGER, Column.FLAG_PRIMARY);
    public final Column<BillsSectionsTable, Integer> type = createColumn("Type", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, Float> charge = createColumn("Charge", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, Integer> infoOne = createColumn("Info1", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, Integer> infoTwo = createColumn("Info2", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, Integer> infoThree = createColumn("Info3", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, String> remark = createColumn("Remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, Integer> glCode = createColumn("GLCode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, Float> foreignCurrencyCharge = createColumn("ForeignCurrencyCharge", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, Long> serviceTransactionIndex = createColumn("ServiceTransactionIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, Integer> serviceOptionIndex = createColumn("ServiceOptionIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, Integer> productIndex = createColumn("ProductIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsSectionsTable, String> serviceIdentifier = createColumn("serviceIdentifier", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private BillsSectionsTable()
    {
        super("billssections", BillsSectionsTable::new);
    }
}