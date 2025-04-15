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
 * The table class for the &quot;inventoryRepositoryHistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryHistory
 * @generated
 */
public class InventoryRepositoryHistoryTable extends BaseTable<InventoryRepositoryHistoryTable>
{

    public static final InventoryRepositoryHistoryTable INSTANCE = new InventoryRepositoryHistoryTable();
    public final Column<InventoryRepositoryHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Long> inventoryRepositoryHistoryIndex = createColumn("inventoryRepositoryHistoryIndex",
            Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<InventoryRepositoryHistoryTable, Long> inventoryRepositoryIndex = createColumn("inventoryRepositoryIndex", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Integer> quarantinePeriod = createColumn("QuarantinePeriod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Date> releaseDate = createColumn("ReleaseDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> operation = createColumn("operation", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Date> performedOn = createColumn("performedOn", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> performedBy = createColumn("performedBy", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> performedByType = createColumn("performedByType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> toLocation = createColumn("toLocation", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> toLocationType = createColumn("toLocationType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> fromLocation = createColumn("fromLocation", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> fromLocationType = createColumn("fromLocationType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Integer> oldStatus = createColumn("oldStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Integer> newStatus = createColumn("newStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Integer> oldEsimStatus = createColumn("oldEsimStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Integer> newEsimStatus = createColumn("newEsimStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Double> customNumField1 = createColumn("CustomNumField1", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Double> customNumField2 = createColumn("CustomNumField2", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Double> customNumField3 = createColumn("CustomNumField3", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Double> customNumField4 = createColumn("CustomNumField4", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Double> customNumField5 = createColumn("CustomNumField5", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Date> customDate1 = createColumn("customDateField1", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Date> customDate2 = createColumn("customDateField2", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Date> customDate3 = createColumn("customDateField3", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Date> customDate4 = createColumn("customDateField4", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<InventoryRepositoryHistoryTable, Date> customDate5 = createColumn("customDateField5", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);


    private InventoryRepositoryHistoryTable()
    {
        super("inventoryRepositoryHistory", InventoryRepositoryHistoryTable::new);
    }
}