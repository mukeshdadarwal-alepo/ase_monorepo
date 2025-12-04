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
 * The table class for the &quot;WebPaymentLogs&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentLogs
 * @generated
 */
public class WebPaymentLogsTable extends BaseTable<WebPaymentLogsTable>
{

    public static final WebPaymentLogsTable INSTANCE = new WebPaymentLogsTable();
    public final Column<WebPaymentLogsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, Long> paymentLogIndex = createColumn("paymentLogIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<WebPaymentLogsTable, Long> version = createColumn("version", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, Long> gatewayIndex = createColumn("gatewayIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, Long> userIndex = createColumn("userIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, Double> amount = createColumn("amount", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, Integer> retryCount = createColumn("retryCount", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, Integer> paymentStatus = createColumn("paymentStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, Date> paymentDate = createColumn("paymentDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, Date> lastProcessingDate = createColumn("lastProcessingDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, String> txn_ref = createColumn("txn_ref", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, String> paymentGatewayCode = createColumn("paymentGatewayCode", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, String> paymentGatewayMessage = createColumn("paymentGatewayMessage", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, String> postAmountStatusCode = createColumn("postAmountStatusCode", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, String> postAmountMessage = createColumn("postAmountMessage", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, String> failureReason = createColumn("failureReason", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, String> userIpAddress = createColumn("userIpAddress", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, Float> transactionFee = createColumn("Transactionfee", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<WebPaymentLogsTable, String> invoiceNumber = createColumn("InvoiceNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private WebPaymentLogsTable()
    {
        super("WebPaymentLogs", WebPaymentLogsTable::new);
    }
}