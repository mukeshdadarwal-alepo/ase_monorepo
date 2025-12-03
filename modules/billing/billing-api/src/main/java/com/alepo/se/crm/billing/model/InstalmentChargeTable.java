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

import java.util.Date;


/**
 * The table class for the &quot;instalmentcharge&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see InstalmentCharge
 * @generated
 */
public class InstalmentChargeTable extends BaseTable<InstalmentChargeTable>
{

    public static final InstalmentChargeTable INSTANCE = new InstalmentChargeTable();
    public final Column<InstalmentChargeTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InstalmentChargeTable, Long> instalmentChargeIndex = createColumn("InstalmentChargeIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<InstalmentChargeTable, Long> serviceOptionIndex = createColumn("ServiceOptionIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<InstalmentChargeTable, Long> serviceIndex = createColumn("ServiceIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InstalmentChargeTable, Integer> billed = createColumn("Billed", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<InstalmentChargeTable, Double> charge = createColumn("Charge", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<InstalmentChargeTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InstalmentChargeTable, Date> chargeDate = createColumn("ChargeDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<InstalmentChargeTable, Date> billDate = createColumn("BillDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<InstalmentChargeTable, Long> productIndex = createColumn("ProductIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InstalmentChargeTable, Integer> chargeType = createColumn("ChargeType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<InstalmentChargeTable, Integer> instalmentNumber = createColumn("instalmentNumber", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InstalmentChargeTable, Long> billIndex = createColumn("billIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);


    private InstalmentChargeTable()
    {
        super("instalmentcharge", InstalmentChargeTable::new);
    }
}