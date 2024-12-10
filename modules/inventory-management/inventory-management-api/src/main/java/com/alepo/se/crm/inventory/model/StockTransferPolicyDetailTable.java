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
 * The table class for the &quot;stockTransferPolicyDetail&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyDetail
 * @generated
 */
public class StockTransferPolicyDetailTable extends BaseTable<StockTransferPolicyDetailTable>
{

    public static final StockTransferPolicyDetailTable INSTANCE = new StockTransferPolicyDetailTable();
    public final Column<StockTransferPolicyDetailTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyDetailTable, Long> policyDetailIndex = createColumn("policyDetailIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<StockTransferPolicyDetailTable, Long> policyIndex = createColumn("policyIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyDetailTable, Long> taxTypeIndex = createColumn("taxTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyDetailTable, Integer> discountType = createColumn("discountType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyDetailTable, Double> discount = createColumn("discount", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyDetailTable, Long> inventoryTypeIndex = createColumn("InventoryTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<StockTransferPolicyDetailTable, Double> cost = createColumn("cost", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);


    private StockTransferPolicyDetailTable()
    {
        super("stockTransferPolicyDetail", StockTransferPolicyDetailTable::new);
    }
}