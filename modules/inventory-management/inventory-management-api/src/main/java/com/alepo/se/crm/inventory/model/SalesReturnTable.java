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
 * The table class for the &quot;SalesReturn&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SalesReturn
 * @generated
 */
public class SalesReturnTable extends BaseTable<SalesReturnTable>
{

    public static final SalesReturnTable INSTANCE = new SalesReturnTable();
    public final Column<SalesReturnTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SalesReturnTable, Long> returnIndex = createColumn("returnIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<SalesReturnTable, Long> dispatchOrderIndex = createColumn("DispatchOrderIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<SalesReturnTable, Double> refundTotal = createColumn("RefundTotal", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<SalesReturnTable, Date> dateOfReturn = createColumn("DateOfReturn", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SalesReturnTable, Long> performedBy = createColumn("PerformedBy", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SalesReturnTable, String> downloadFilePath = createColumn("downloadFilePath", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private SalesReturnTable()
    {
        super("SalesReturn", SalesReturnTable::new);
    }
}