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
 * The table class for the &quot;DispatchOrderDetail&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see DispatchOrderDetail
 * @generated
 */
public class DispatchOrderDetailTable extends BaseTable<DispatchOrderDetailTable>
{

    public static final DispatchOrderDetailTable INSTANCE = new DispatchOrderDetailTable();
    public final Column<DispatchOrderDetailTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Long> dispatchOrderDetailIndex = createColumn("DispatchOrderDetailIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<DispatchOrderDetailTable, Long> dispatchOrderIndex = createColumn("DispatchOrderIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Long> inventoryTypeIndex = createColumn("InventoryTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, String> deviceType = createColumn("DeviceType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Long> quantity = createColumn("Quantity", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Double> cost = createColumn("Cost", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, String> serialNumber = createColumn("SerialNumber", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Double> taxPercent = createColumn("TaxPercent", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Double> taxTotal = createColumn("TaxTotal", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Double> discountPercent = createColumn("DiscountPercent", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Double> discountTotal = createColumn("DiscountTotal", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Double> itemTotal = createColumn("ItemTotal", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Boolean> isReturned = createColumn("isReturned", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Double> discountFlat = createColumn("DiscountFlat", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Double> taxExclusiveAmount = createColumn("taxExclusiveAmount", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<DispatchOrderDetailTable, Long> taxTypeIndex = createColumn("taxTypeIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);


    private DispatchOrderDetailTable()
    {
        super("DispatchOrderDetail", DispatchOrderDetailTable::new);
    }
}