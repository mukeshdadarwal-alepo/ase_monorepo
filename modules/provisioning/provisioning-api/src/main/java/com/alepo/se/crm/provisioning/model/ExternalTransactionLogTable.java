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
package com.alepo.se.crm.provisioning.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;externaltransactionlog&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ExternalTransactionLog
 * @generated
 */
public class ExternalTransactionLogTable extends BaseTable<ExternalTransactionLogTable>
{

    public static final ExternalTransactionLogTable INSTANCE = new ExternalTransactionLogTable();
    public final Column<ExternalTransactionLogTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ExternalTransactionLogTable, Integer> transactionLogIndex = createColumn("TransactionLogIndex", Integer.class, Types.INTEGER,
            Column.FLAG_PRIMARY);
    public final Column<ExternalTransactionLogTable, Date> transactionTime = createColumn("TransactionTime", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<ExternalTransactionLogTable, String> userId = createColumn("UserId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ExternalTransactionLogTable, Integer> transactionType = createColumn("TransactionType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ExternalTransactionLogTable, String> transactionData = createColumn("TransactionData", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ExternalTransactionLogTable, Integer> externalSystem = createColumn("ExternalSystem", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ExternalTransactionLogTable, Integer> transactionResult = createColumn("TransactionResult", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ExternalTransactionLogTable, Integer> responseCode = createColumn("ResponseCode", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ExternalTransactionLogTable, Integer> requestType = createColumn("RequestType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private ExternalTransactionLogTable()
    {
        super("externaltransactionlog", ExternalTransactionLogTable::new);
    }
}