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
 * The table class for the &quot;airtimeTransferHistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeTransferHistory
 * @generated
 */
public class AirtimeTransferHistoryTable extends BaseTable<AirtimeTransferHistoryTable>
{

    public static final AirtimeTransferHistoryTable INSTANCE = new AirtimeTransferHistoryTable();
    public final Column<AirtimeTransferHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Long> historyIndex = createColumn("historyIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<AirtimeTransferHistoryTable, String> transferFrom = createColumn("transferFrom", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> transferTo = createColumn("transferTo", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Long> banktypeIndex = createColumn("banktypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Double> balanceTransferred = createColumn("balanceTransferred", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Date> transactionDate = createColumn("transactionDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> remark = createColumn("remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> comments = createColumn("comments", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> performedBy = createColumn("performedBy", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Double> transferfee = createColumn("transferfee", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Integer> transfertype = createColumn("transfertype", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> senderOldBalance = createColumn("senderOldBalance", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> senderNewBalance = createColumn("senderNewBalance", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> receiverOldBalance = createColumn("receiverOldBalance", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> receiverNewBalance = createColumn("receiverNewBalance", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Date> customDateField1 = createColumn("CustomDateField1", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Date> customDateField2 = createColumn("CustomDateField2", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Date> customDateField3 = createColumn("CustomDateField3", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Date> customDateField4 = createColumn("CustomDateField4", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Date> customDateField5 = createColumn("CustomDateField5", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Long> customNumField1 = createColumn("CustomNumField1", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Long> customNumField2 = createColumn("CustomNumField2", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Long> customNumField3 = createColumn("CustomNumField3", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Long> customNumField4 = createColumn("CustomNumField4", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransferHistoryTable, Long> customNumField5 = createColumn("CustomNumField5", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private AirtimeTransferHistoryTable()
    {
        super("airtimeTransferHistory", AirtimeTransferHistoryTable::new);
    }
}