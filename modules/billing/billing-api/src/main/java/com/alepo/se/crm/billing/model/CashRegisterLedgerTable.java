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
 * The table class for the &quot;CashRegisterLedger&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterLedger
 * @generated
 */
public class CashRegisterLedgerTable extends BaseTable<CashRegisterLedgerTable>
{

    public static final CashRegisterLedgerTable INSTANCE = new CashRegisterLedgerTable();
    public final Column<CashRegisterLedgerTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, Long> ledgerIndex = createColumn("ledgerIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<CashRegisterLedgerTable, Long> cashRegisterIndex = createColumn("cashRegisterIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, Double> cashTendered = createColumn("cashTendered", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, Double> transactionValue = createColumn("transactionValue", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, Double> changeReturned = createColumn("changeReturned", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, Double> balance = createColumn("balance", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, String> transactionType = createColumn("transactionType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, String> transactionBy = createColumn("transactionBy", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, Date> transactionDate = createColumn("transactionDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, String> remarks = createColumn("remarks", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, String> subscriberId = createColumn("subscriberId", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, Integer> paymentMethod = createColumn("paymentMethod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, String> operation = createColumn("operation", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, Integer> reference = createColumn("reference", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, String> adjustmentType = createColumn("adjustmentType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CashRegisterLedgerTable, String> number = createColumn("number", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private CashRegisterLedgerTable()
    {
        super("CashRegisterLedger", CashRegisterLedgerTable::new);
    }
}