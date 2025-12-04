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
package com.alepo.se.crm.billing.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;payments&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Payments
 * @generated
 */
public class PaymentsTable extends BaseTable<PaymentsTable>
{

    public static final PaymentsTable INSTANCE = new PaymentsTable();
    public final Column<PaymentsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Long> paymentNumber = createColumn("PaymentNumber", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<PaymentsTable, Integer> paymentMethod = createColumn("PaymentMethod", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Double> amount = createColumn("Amount", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> remark = createColumn("Remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Integer> exported1 = createColumn("Exported1", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> prepayCardId = createColumn("PrepayCardId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentId = createColumn("PaymentId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentReceiver = createColumn("PaymentReceiver", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentCurrency = createColumn("PaymentCurrency", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Float> paymentAmount = createColumn("PaymentAmount", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Float> paymentCurrencyRate = createColumn("PaymentCurrencyRate", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentInfo1 = createColumn("PaymentInfo1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentInfo2 = createColumn("PaymentInfo2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentInfo3 = createColumn("PaymentInfo3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentInfo4 = createColumn("PaymentInfo4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentInfo5 = createColumn("PaymentInfo5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentInfo6 = createColumn("PaymentInfo6", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentInfo7 = createColumn("PaymentInfo7", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentInfo8 = createColumn("PaymentInfo8", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentInfo9 = createColumn("PaymentInfo9", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, String> paymentInfo10 = createColumn("PaymentInfo10", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Date> customDate1 = createColumn("customDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Date> customDate2 = createColumn("customDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Double> transactionFee = createColumn("Transactionfee", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Double> unAllocatedAmount = createColumn("UnAllocatedAmount", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<PaymentsTable, Long> reversalPaymentNumber = createColumn("ReversalPaymentNumber", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private PaymentsTable()
    {
        super("payments", PaymentsTable::new);
    }
}