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
 * The table class for the &quot;recurringgifttransfer&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see RecurringGiftTransfer
 * @generated
 */
public class RecurringGiftTransferTable extends BaseTable<RecurringGiftTransferTable>
{

    public static final RecurringGiftTransferTable INSTANCE = new RecurringGiftTransferTable();
    public final Column<RecurringGiftTransferTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, Long> recurringGiftTransferIndex = createColumn("recurringGiftTransferIndex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<RecurringGiftTransferTable, String> gifterSubscriptionIdentifier = createColumn("GifterSubscriptionIdentifier", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, Long> gifterSubscriberIndex = createColumn("gifterSubscriberIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, String> gifteeSubscriptionIdentifier = createColumn("gifteeSubscriptionIdentifier", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, Long> gifteeSubscriberIndex = createColumn("gifteeSubscriberIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, Long> bankTypeIndex = createColumn("bankTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, Long> amountToTransfer = createColumn("amountToTransfer", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, String> unit = createColumn("unit", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, Date> transactionDate = createColumn("transactionDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, String> Custominfo1 = createColumn("Custominfo1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, String> Custominfo2 = createColumn("Custominfo2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, String> accType = createColumn("accType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RecurringGiftTransferTable, String> comments = createColumn("comments", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private RecurringGiftTransferTable()
    {
        super("recurringgifttransfer", RecurringGiftTransferTable::new);
    }
}