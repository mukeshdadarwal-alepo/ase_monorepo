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
 * The table class for the &quot;paymentallocation&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentAllocation
 * @generated
 */
public class PaymentAllocationTable extends BaseTable<PaymentAllocationTable>
{

    public static final PaymentAllocationTable INSTANCE = new PaymentAllocationTable();
    public final Column<PaymentAllocationTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Long> paymentAllocationIndex = createColumn("PaymentAllocationIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<PaymentAllocationTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Long> paymentIndex = createColumn("PaymentIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Long> billIndex = createColumn("BillIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Long> debitPaymentIndex = createColumn("debitPaymentIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Double> allocatedAmount = createColumn("AllocatedAmount", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Date> billDueDate = createColumn("BillDueDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Date> paymentDate = createColumn("paymentDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Integer> discrepancyAdjusted = createColumn("DiscrepancyAdjusted", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Integer> adjustedGlCode = createColumn("AdjustedGLCode", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Double> customNumField1 = createColumn("CustomNumField1", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Double> customNumField2 = createColumn("CustomNumField2", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Double> customNumField3 = createColumn("CustomNumField3", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Double> customNumField4 = createColumn("CustomNumField4", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Double> customNumField5 = createColumn("CustomNumField5", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Date> customDate1 = createColumn("customDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Date> customDate2 = createColumn("customDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Date> customDate3 = createColumn("customDate3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Date> customDate4 = createColumn("customDate4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PaymentAllocationTable, Date> customDate5 = createColumn("customDate5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private PaymentAllocationTable()
    {
        super("paymentallocation", PaymentAllocationTable::new);
    }
}