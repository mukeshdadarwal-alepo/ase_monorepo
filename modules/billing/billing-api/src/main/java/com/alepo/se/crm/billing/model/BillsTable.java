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
 * The table class for the &quot;bills&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Bills
 * @generated
 */
public class BillsTable extends BaseTable<BillsTable>
{

    public static final BillsTable INSTANCE = new BillsTable();
    public final Column<BillsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Long> billIndex = createColumn("BillIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<BillsTable, Integer> billType = createColumn("BillType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Integer> paymentNumber = createColumn("PaymentNumber", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Date> billStartDate = createColumn("BillStartDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Date> billEndDate = createColumn("BillEndDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Boolean> emailed = createColumn("Emailed", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Boolean> charged = createColumn("Charged", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Boolean> emailedSessions = createColumn("EmailedSessions", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Boolean> exported1 = createColumn("Exported1", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Boolean> exported2 = createColumn("Exported2", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Double> paymentBalance = createColumn("PaymentBalance", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Double> total = createColumn("Total", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Double> subTotal = createColumn("SubTotal", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Integer> exported3 = createColumn("Exported3", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Date> dueDate = createColumn("DueDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillsTable, String> invoicePath = createColumn("InvoicePath", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsTable, String> preferredCurrency = createColumn("PreferredCurrency", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Float> totalForeignCurrencyCharge = createColumn("TotalForeignCurrencyCharge", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<BillsTable, Float> toForeignCurrencyExchRate = createColumn("ToForeignCurrencyExchRate", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<BillsTable, Float> fromForeignCurrencyExchRate = createColumn("FromForeignCurrencyExchRate", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<BillsTable, Double> foreignCurrencyTotal = createColumn("ForeignCurrencyTotal", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BillsTable, Double> foreignCurrencySubTotal = createColumn("ForeignCurrencySubTotal", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BillsTable, Double> unpaidAmount = createColumn("UnpaidAmount", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Date> payBydate = createColumn("PayBydate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Boolean> sendForAllocation = createColumn("SendForAllocation", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Integer> referenceBillIndex = createColumn("ReferenceBillIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BillsTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Date> lastUpdateDate = createColumn("LastUpdateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillsTable, String> externalRefNo = createColumn("ExternalRefNo", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Date> usagePeriodStartDate = createColumn("UsagePeriodStartDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<BillsTable, Date> usagePeriodEndDate = createColumn("UsagePeriodEndDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Integer> srcAcctIndex = createColumn("SrcAcctIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Integer> descAcctIndex = createColumn("descAcctIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillsTable, Integer> billingFunctionalCode = createColumn("BillingFunctionalCode", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BillsTable, Integer> billTestTargetIndex = createColumn("BillTestTargetIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private BillsTable()
    {
        super("bills", BillsTable::new);
    }
}