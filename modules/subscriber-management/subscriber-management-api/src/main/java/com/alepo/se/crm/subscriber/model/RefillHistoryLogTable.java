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
package com.alepo.se.crm.subscriber.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;refillhistorylog&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see RefillHistoryLog
 * @generated
 */
public class RefillHistoryLogTable extends BaseTable<RefillHistoryLogTable>
{

    public static final RefillHistoryLogTable INSTANCE = new RefillHistoryLogTable();
    public final Column<RefillHistoryLogTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, Long> refillhistoryindex = createColumn("refillhistoryindex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<RefillHistoryLogTable, String> pcofferid = createColumn("pcofferid", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, Double> offercost = createColumn("offercost", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, Long> eventlogIndex = createColumn("eventlogIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, Date> refilldate = createColumn("refilldate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, Long> userindex = createColumn("userindex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, String> userid = createColumn("userid", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, String> subscriptionidentifier = createColumn("subscriptionidentifier", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, Long> affiliateindex = createColumn("affiliateindex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, Long> dispatchorderdetailindex = createColumn("dispatchorderdetailindex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, String> performedby = createColumn("performedby", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, String> sources = createColumn("sources", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryLogTable, String> remark = createColumn("remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private RefillHistoryLogTable()
    {
        super("refillhistorylog", RefillHistoryLogTable::new);
    }
}