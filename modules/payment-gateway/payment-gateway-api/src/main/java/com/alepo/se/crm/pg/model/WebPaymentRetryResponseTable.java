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
package com.alepo.se.crm.pg.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;WebPaymentRetryResponse&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentRetryResponse
 * @generated
 */
public class WebPaymentRetryResponseTable extends BaseTable<WebPaymentRetryResponseTable>
{

    public static final WebPaymentRetryResponseTable INSTANCE = new WebPaymentRetryResponseTable();
    public final Column<WebPaymentRetryResponseTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<WebPaymentRetryResponseTable, Long> responseLogIndex = createColumn("responseLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<WebPaymentRetryResponseTable, Long> paymentLogIndex = createColumn("paymentLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<WebPaymentRetryResponseTable, String> responseString = createColumn("responseString", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<WebPaymentRetryResponseTable, Date> processingDate = createColumn("processingDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);


    private WebPaymentRetryResponseTable()
    {
        super("WebPaymentRetryResponse", WebPaymentRetryResponseTable::new);
    }
}