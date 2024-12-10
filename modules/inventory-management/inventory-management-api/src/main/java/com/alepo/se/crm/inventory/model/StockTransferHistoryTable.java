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
 * The table class for the &quot;StockTransferHistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferHistory
 * @generated
 */
public class StockTransferHistoryTable extends BaseTable<StockTransferHistoryTable>
{

    public static final StockTransferHistoryTable INSTANCE = new StockTransferHistoryTable();
    public final Column<StockTransferHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<StockTransferHistoryTable, Long> id = createColumn("id", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<StockTransferHistoryTable, Long> stockTransferId = createColumn("stockTransferId", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferHistoryTable, Integer> status = createColumn("status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<StockTransferHistoryTable, Date> transactionDate = createColumn("transactionDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferHistoryTable, String> performedBy = createColumn("performedBy", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private StockTransferHistoryTable()
    {
        super("StockTransferHistory", StockTransferHistoryTable::new);
    }
}