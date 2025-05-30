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
 * The table class for the &quot;StockTransferNotes&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferNotes
 * @generated
 */
public class StockTransferNotesTable extends BaseTable<StockTransferNotesTable>
{

    public static final StockTransferNotesTable INSTANCE = new StockTransferNotesTable();
    public final Column<StockTransferNotesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<StockTransferNotesTable, Long> noteIndex = createColumn("NoteIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<StockTransferNotesTable, String> transferType = createColumn("TransferType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferNotesTable, Date> creationTime = createColumn("CreationTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<StockTransferNotesTable, String> createdBy = createColumn("CreatedBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<StockTransferNotesTable, Date> issuedWhen = createColumn("IssuedWhen", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<StockTransferNotesTable, String> issuedBy = createColumn("IssuedBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<StockTransferNotesTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<StockTransferNotesTable, Integer> salesTerm = createColumn("SalesTerm", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<StockTransferNotesTable, String> transferFrom = createColumn("TransferFrom", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferNotesTable, String> transferTo = createColumn("TransferTo", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<StockTransferNotesTable, String> comment = createColumn("Remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private StockTransferNotesTable()
    {
        super("StockTransferNotes", StockTransferNotesTable::new);
    }
}