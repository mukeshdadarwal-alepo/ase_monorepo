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
 * The table class for the &quot;StockTransferItems&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferItems
 * @generated
 */
public class StockTransferItemsTable extends BaseTable<StockTransferItemsTable>
{

    public static final StockTransferItemsTable INSTANCE = new StockTransferItemsTable();
    public final Column<StockTransferItemsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<StockTransferItemsTable, Long> transferItemIndex = createColumn("TransferItemIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<StockTransferItemsTable, Long> itemIndex = createColumn("ItemIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<StockTransferItemsTable, Long> noteIndex = createColumn("NoteIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);


    private StockTransferItemsTable()
    {
        super("StockTransferItems", StockTransferItemsTable::new);
    }
}