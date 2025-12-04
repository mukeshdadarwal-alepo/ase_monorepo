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


/**
 * The table class for the &quot;WebPaymentResponseParams&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentResponseParams
 * @generated
 */
public class WebPaymentResponseParamsTable extends BaseTable<WebPaymentResponseParamsTable>
{

    public static final WebPaymentResponseParamsTable INSTANCE = new WebPaymentResponseParamsTable();
    public final Column<WebPaymentResponseParamsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<WebPaymentResponseParamsTable, Long> paymentLogIndex = createColumn("paymentLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<WebPaymentResponseParamsTable, Long> parameterIndex = createColumn("parameterIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<WebPaymentResponseParamsTable, String> parameterName = createColumn("parameterName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<WebPaymentResponseParamsTable, String> parameterValue = createColumn("parameterValue", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private WebPaymentResponseParamsTable()
    {
        super("WebPaymentResponseParams", WebPaymentResponseParamsTable::new);
    }
}