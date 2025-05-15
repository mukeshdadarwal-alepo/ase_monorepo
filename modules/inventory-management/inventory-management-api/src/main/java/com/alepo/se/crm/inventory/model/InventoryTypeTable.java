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
 * The table class for the &quot;inventorytype&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryType
 * @generated
 */
public class InventoryTypeTable extends BaseTable<InventoryTypeTable>
{

    public static final InventoryTypeTable INSTANCE = new InventoryTypeTable();
    public final Column<InventoryTypeTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, Long> inventoryTypeIndex = createColumn("InventoryTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<InventoryTypeTable, String> inventoryTypeName = createColumn("InventoryTypeName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, Integer> category = createColumn("InventoryType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, Integer> subcategory = createColumn("InventorySubType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, Integer> quarantinePeriod = createColumn("QuarantinePeriod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, Integer> threshold = createColumn("DepletionalertThreshold", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel1 = createColumn("InputDataLabel1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel2 = createColumn("InputDataLabel2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel3 = createColumn("InputDataLabel3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel4 = createColumn("InputDataLabel4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel5 = createColumn("InputDataLabel5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel6 = createColumn("InputDataLabel6", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel7 = createColumn("InputDataLabel7", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel8 = createColumn("InputDataLabel8", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel9 = createColumn("InputDataLabel9", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel10 = createColumn("InputDataLabel10", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel11 = createColumn("InputDataLabel11", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel12 = createColumn("InputDataLabel12", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel13 = createColumn("InputDataLabel13", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel14 = createColumn("InputDataLabel14", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel15 = createColumn("InputDataLabel15", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel16 = createColumn("InputDataLabel16", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel17 = createColumn("InputDataLabel17", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel18 = createColumn("InputDataLabel18", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel19 = createColumn("InputDataLabel19", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel20 = createColumn("InputDataLabel20", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel21 = createColumn("InputDataLabel21", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel22 = createColumn("InputDataLabel22", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel23 = createColumn("InputDataLabel23", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel24 = createColumn("InputDataLabel24", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel25 = createColumn("InputDataLabel25", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel26 = createColumn("InputDataLabel26", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel27 = createColumn("InputDataLabel27", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel28 = createColumn("InputDataLabel28", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel29 = createColumn("InputDataLabel29", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> inputDataLabel30 = createColumn("InputDataLabel30", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, Double> cost = createColumn("cost", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, Boolean> isSaleable = createColumn("isSaleable", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, String> saleableTag = createColumn("SaleableTag", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, Integer> totalCapacity = createColumn("totalCapacity", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<InventoryTypeTable, Boolean> isAutoAccept = createColumn("isAutoAccept", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);


    private InventoryTypeTable()
    {
        super("inventorytype", InventoryTypeTable::new);
    }
}