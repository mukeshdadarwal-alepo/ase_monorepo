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
 * The table class for the &quot;qrcode&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see QrCode
 * @generated
 */
public class QrCodeTable extends BaseTable<QrCodeTable>
{

    public static final QrCodeTable INSTANCE = new QrCodeTable();
    public final Column<QrCodeTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<QrCodeTable, Long> qrCodeIndex = createColumn("QrCodeIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<QrCodeTable, Date> generateDate = createColumn("GenerateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<QrCodeTable, Date> expiryDate = createColumn("ExpiryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<QrCodeTable, Date> sentTime = createColumn("SentTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<QrCodeTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<QrCodeTable, String> qrcodeString = createColumn("QrCodeString", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<QrCodeTable, Long> subscriberIndex = createColumn("SubscriberIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<QrCodeTable, String> entity = createColumn("Entity", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<QrCodeTable, Long> entityIndex = createColumn("EntityIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);


    private QrCodeTable()
    {
        super("qrcode", QrCodeTable::new);
    }
}