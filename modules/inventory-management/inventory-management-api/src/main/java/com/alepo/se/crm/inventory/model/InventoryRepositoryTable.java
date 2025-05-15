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

import java.util.Date;


/**
 * The table class for the &quot;inventoryrepository&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepository
 * @generated
 */
public class InventoryRepositoryTable extends BaseTable<InventoryRepositoryTable>
{

    public static final InventoryRepositoryTable INSTANCE = new InventoryRepositoryTable();
    public final Column<InventoryRepositoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Long> inventoryRepositoryIndex = createColumn("InventoryRepositoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<InventoryRepositoryTable, String> inventoryItem = createColumn("InventoryItem", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Date> dateOfUse = createColumn("DateOfUse", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Integer> inventoryTypeIndex = createColumn("InventoryTypeIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData1 = createColumn("InputData1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData2 = createColumn("InputData2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData3 = createColumn("InputData3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData4 = createColumn("InputData4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData5 = createColumn("InputData5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData6 = createColumn("InputData6", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData7 = createColumn("InputData7", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData8 = createColumn("InputData8", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData9 = createColumn("InputData9", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData10 = createColumn("InputData10", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData11 = createColumn("InputData11", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData12 = createColumn("InputData12", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData13 = createColumn("InputData13", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData14 = createColumn("InputData14", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData15 = createColumn("InputData15", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData16 = createColumn("InputData16", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData17 = createColumn("InputData17", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData18 = createColumn("InputData18", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData19 = createColumn("InputData19", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData20 = createColumn("InputData20", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData21 = createColumn("InputData21", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData22 = createColumn("InputData22", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData23 = createColumn("InputData23", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData24 = createColumn("InputData24", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData25 = createColumn("InputData25", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData26 = createColumn("InputData26", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData27 = createColumn("InputData27", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData28 = createColumn("InputData28", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData29 = createColumn("InputData29", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> inputData30 = createColumn("InputData30", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Date> releaseDate = createColumn("ReleaseDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Integer> inventoryType = createColumn("InventoryType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Integer> quarantinePeriod = createColumn("QuarantinePeriod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> batchNumber = createColumn("BatchNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> location = createColumn("Location", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Double> cost = createColumn("cost", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, String> serialNumber = createColumn("serialNumber", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Integer> totalCapacity = createColumn("totalCapacity", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Integer> availableCapacity = createColumn("availableCapacity", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Integer> reservedCapacity = createColumn("reservedCapacity", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryTable, Integer> esimStatus = createColumn("esimStatus", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private InventoryRepositoryTable()
    {
        super("inventoryrepository", InventoryRepositoryTable::new);
    }
}