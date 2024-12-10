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
 * The table class for the &quot;InventoryDepletionThreshold&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryDepletionThreshold
 * @generated
 */
public class InventoryDepletionThresholdTable extends BaseTable<InventoryDepletionThresholdTable>
{

    public static final InventoryDepletionThresholdTable INSTANCE = new InventoryDepletionThresholdTable();
    public final Column<InventoryDepletionThresholdTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InventoryDepletionThresholdTable, Long> thresholdIndex = createColumn("thresholdIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<InventoryDepletionThresholdTable, Long> inventoryTypeIndex = createColumn("InventoryTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<InventoryDepletionThresholdTable, Long> affiliateIndex = createColumn("affiliateIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<InventoryDepletionThresholdTable, Long> depletionAlertThreshold = createColumn("depletionAlertThreshold", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);


    private InventoryDepletionThresholdTable()
    {
        super("InventoryDepletionThreshold", InventoryDepletionThresholdTable::new);
    }
}