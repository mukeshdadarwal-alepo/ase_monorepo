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
 * The table class for the &quot;SalesReturnDetail&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SalesReturnDetail
 * @generated
 */
public class SalesReturnDetailTable extends BaseTable<SalesReturnDetailTable>
{

    public static final SalesReturnDetailTable INSTANCE = new SalesReturnDetailTable();
    public final Column<SalesReturnDetailTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SalesReturnDetailTable, Long> returnDetailIndex = createColumn("returnDetailIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<SalesReturnDetailTable, Long> returnIndex = createColumn("returnIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SalesReturnDetailTable, Long> dispatchOrderItemIndex = createColumn("DispatchOrderItemIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<SalesReturnDetailTable, String> reason = createColumn("Reason", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SalesReturnDetailTable, String> remark = createColumn("Remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SalesReturnDetailTable, Double> refund = createColumn("Refund", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);


    private SalesReturnDetailTable()
    {
        super("SalesReturnDetail", SalesReturnDetailTable::new);
    }
}