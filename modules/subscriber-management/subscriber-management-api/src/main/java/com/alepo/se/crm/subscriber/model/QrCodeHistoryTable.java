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
 * The table class for the &quot;qrcodehistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see QrCodeHistory
 * @generated
 */
public class QrCodeHistoryTable extends BaseTable<QrCodeHistoryTable>
{

    public static final QrCodeHistoryTable INSTANCE = new QrCodeHistoryTable();
    public final Column<QrCodeHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<QrCodeHistoryTable, Long> qrCodeHistoryIndex = createColumn("QrCodeHistoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<QrCodeHistoryTable, Date> historyDate = createColumn("HistoryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<QrCodeHistoryTable, Long> qrCodeIndex = createColumn("QrCodeIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<QrCodeHistoryTable, Date> generateDate = createColumn("GenerateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<QrCodeHistoryTable, Date> expiryDate = createColumn("ExpiryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<QrCodeHistoryTable, Date> sentTime = createColumn("SentTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<QrCodeHistoryTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<QrCodeHistoryTable, String> qrcodeString = createColumn("QrCodeString", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<QrCodeHistoryTable, Long> subscriberIndex = createColumn("SubscriberIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<QrCodeHistoryTable, String> entity = createColumn("Entity", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<QrCodeHistoryTable, Long> entityIndex = createColumn("EntityIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);


    private QrCodeHistoryTable()
    {
        super("qrcodehistory", QrCodeHistoryTable::new);
    }
}