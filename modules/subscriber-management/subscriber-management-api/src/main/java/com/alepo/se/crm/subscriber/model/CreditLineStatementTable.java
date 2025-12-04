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
 * The table class for the &quot;creditLineStatements&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CreditLineStatement
 * @generated
 */
public class CreditLineStatementTable extends BaseTable<CreditLineStatementTable>
{

    public static final CreditLineStatementTable INSTANCE = new CreditLineStatementTable();
    public final Column<CreditLineStatementTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, Long> statementIndex = createColumn("StatementIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<CreditLineStatementTable, Long> bankInstanceIndex = createColumn("BankInstanceIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, Long> subscriberIndex = createColumn("SubscriberIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, Double> creditLine = createColumn("creditLine", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, String> performedBy = createColumn("performedBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, Date> transactionDate = createColumn("TransactionDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, Date> expiryDate = createColumn("ExpiryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, String> transactionID = createColumn("TransactionId", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, Double> charge = createColumn("Charge", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, Boolean> reset = createColumn("Reset", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, String> resetBy = createColumn("ResetBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, Boolean> feeRecovered = createColumn("feeRecovered", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<CreditLineStatementTable, Double> chargeToRecover = createColumn("ChargeToRecover", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);


    private CreditLineStatementTable()
    {
        super("creditLineStatements", CreditLineStatementTable::new);
    }
}