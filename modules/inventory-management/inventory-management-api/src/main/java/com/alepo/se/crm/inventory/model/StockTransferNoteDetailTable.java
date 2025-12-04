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
 * The table class for the &quot;StockTransferNoteDetail&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferNoteDetail
 * @generated
 */
public class StockTransferNoteDetailTable extends BaseTable<StockTransferNoteDetailTable>
{

    public static final StockTransferNoteDetailTable INSTANCE = new StockTransferNoteDetailTable();
    public final Column<StockTransferNoteDetailTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Long> stockTransferNoteDetailIndex = createColumn("stockTransferNoteDetailIndex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<StockTransferNoteDetailTable, Long> noteIndex = createColumn("NoteIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Long> inventoryTypeIndex = createColumn("InventoryTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Long> quantity = createColumn("quantity", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Double> cost = createColumn("cost", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Double> tax = createColumn("tax", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Double> calculatedTax = createColumn("calculatedTax", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Double> discount = createColumn("discount", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Double> calculatedDiscount = createColumn("calculatedDiscount", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Double> taxExclusiveAmount = createColumn("taxExclusiveAmount", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Integer> discountType = createColumn("discountType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Double> total = createColumn("total", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Double> totalWaiverAmount = createColumn("totalWaiverAmount", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferNoteDetailTable, Long> taxTypeIndex = createColumn("taxTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private StockTransferNoteDetailTable()
    {
        super("StockTransferNoteDetail", StockTransferNoteDetailTable::new);
    }
}