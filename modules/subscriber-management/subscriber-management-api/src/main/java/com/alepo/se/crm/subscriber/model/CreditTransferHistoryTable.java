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
 * The table class for the &quot;creditTransferHistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferHistory
 * @generated
 */
public class CreditTransferHistoryTable extends BaseTable<CreditTransferHistoryTable>
{

    public static final CreditTransferHistoryTable INSTANCE = new CreditTransferHistoryTable();
    public final Column<CreditTransferHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CreditTransferHistoryTable, Long> historyIndex = createColumn("historyIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<CreditTransferHistoryTable, Long> sourceSubscriberIndex = createColumn("sourceSubscriberIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferHistoryTable, Long> destSubscriberIndex = createColumn("destSubscriberIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferHistoryTable, Double> transferFee = createColumn("transferFee", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferHistoryTable, Double> dataAllowance = createColumn("dataAllowance", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferHistoryTable, Long> bankTypeIndex = createColumn("bankTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferHistoryTable, Double> balanceTransferred = createColumn("balanceTransferred", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferHistoryTable, Date> transactionDate = createColumn("transactionDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferHistoryTable, String> remark = createColumn("remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CreditTransferHistoryTable, String> comments = createColumn("comments", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CreditTransferHistoryTable, String> gifterSubscriptionIdentifier = createColumn("gifterSubscriptionIdentifier", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CreditTransferHistoryTable, String> gifteeSubscriptionIdentifier = createColumn("gifteeSubscriptionIdentifier", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);


    private CreditTransferHistoryTable()
    {
        super("creditTransferHistory", CreditTransferHistoryTable::new);
    }
}