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
 * The table class for the &quot;InventoryTypeConfig&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypeConfig
 * @generated
 */
public class InventoryTypeConfigTable extends BaseTable<InventoryTypeConfigTable>
{

    public static final InventoryTypeConfigTable INSTANCE = new InventoryTypeConfigTable();
    public final Column<InventoryTypeConfigTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InventoryTypeConfigTable, Long> configIndex = createColumn("configIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<InventoryTypeConfigTable, String> inventorySalesConfigName = createColumn("inventorySalesConfigName", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryTypeConfigTable, String> description = createColumn("description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryTypeConfigTable, Long> inventoryTypeIndex = createColumn("InventoryTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeConfigTable, Long> discountPolicyIndex = createColumn("discountPolicyIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeConfigTable, Long> globalTaxPolicyIndex = createColumn("globalTaxPolicyIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeConfigTable, String> stateTaxPolicyIndex = createColumn("stateTaxPolicyIndex", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private InventoryTypeConfigTable()
    {
        super("InventoryTypeConfig", InventoryTypeConfigTable::new);
    }
}