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
 * The table class for the &quot;financialTransactions&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see FinancialTransactions
 * @generated
 */
public class FinancialTransactionsTable extends BaseTable<FinancialTransactionsTable>
{

    public static final FinancialTransactionsTable INSTANCE = new FinancialTransactionsTable();
    public final Column<FinancialTransactionsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Long> financialTransactionIndex = createColumn("financialTransactionIndex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<FinancialTransactionsTable, Date> createDate = createColumn("createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Long> subscriberIndex = createColumn("userIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Long> operationEventIndex = createColumn("operationEventIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Double> balance = createColumn("balance", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Double> totalInPreferredCurrency = createColumn("totalinpreferredcurrency", Double.class,
            Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Long> transType = createColumn("transType", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Long> reference = createColumn("reference", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Double> total = createColumn("total", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, String> remark = createColumn("remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, String> performedBy = createColumn("performedBy", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, String> customInfo1 = createColumn("customInfo1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, String> customInfo2 = createColumn("customInfo2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, String> customInfo3 = createColumn("customInfo3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, String> customInfo4 = createColumn("customInfo4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, String> customInfo5 = createColumn("customInfo5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Long> customNumField1 = createColumn("customNumField1", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Long> customNumField2 = createColumn("customNumField2", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Long> customNumField3 = createColumn("customNumField3", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Long> customNumField4 = createColumn("customNumField4", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Long> customNumField5 = createColumn("customNumField5", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Date> customDate1 = createColumn("customDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Date> customDate2 = createColumn("customDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Date> customDate3 = createColumn("customDate3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Date> customDate4 = createColumn("customDate4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Date> customDate5 = createColumn("customDate5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<FinancialTransactionsTable, Date> lastUpdateDate = createColumn("LastUpdateDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);


    private FinancialTransactionsTable()
    {
        super("financialTransactions", FinancialTransactionsTable::new);
    }
}