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
package com.alepo.se.crm.inventory.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;SalesOrderDetail&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SalesOrderDetail
 * @generated
 */
public class SalesOrderDetailTable extends BaseTable<SalesOrderDetailTable>
{

    public static final SalesOrderDetailTable INSTANCE = new SalesOrderDetailTable();
    public final Column<SalesOrderDetailTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SalesOrderDetailTable, Long> salesOrderDetailIndex = createColumn("SalesOrderDetailIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<SalesOrderDetailTable, Long> salesOrderIndex = createColumn("SalesOrderIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SalesOrderDetailTable, Long> inventoryTypeIndex = createColumn("InventoryTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<SalesOrderDetailTable, String> deviceType = createColumn("DeviceType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SalesOrderDetailTable, Long> quantity = createColumn("quantity", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SalesOrderDetailTable, Double> cost = createColumn("cost", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<SalesOrderDetailTable, Double> taxPercent = createColumn("taxPercent", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<SalesOrderDetailTable, Double> discountPercent = createColumn("discountPercent", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<SalesOrderDetailTable, String> serialNumber = createColumn("SerialNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SalesOrderDetailTable, Double> discountFlat = createColumn("DiscountFlat", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<SalesOrderDetailTable, Double> taxExclusiveAmount = createColumn("taxExclusiveAmount", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<SalesOrderDetailTable, Long> taxTypeIndex = createColumn("taxTypeIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);


    private SalesOrderDetailTable()
    {
        super("SalesOrderDetail", SalesOrderDetailTable::new);
    }
}