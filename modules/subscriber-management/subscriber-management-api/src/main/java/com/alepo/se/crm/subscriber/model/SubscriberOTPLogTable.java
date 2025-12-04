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
 * The table class for the &quot;SubscriberOTPLog&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberOTPLog
 * @generated
 */
public class SubscriberOTPLogTable extends BaseTable<SubscriberOTPLogTable>
{

    public static final SubscriberOTPLogTable INSTANCE = new SubscriberOTPLogTable();
    public final Column<SubscriberOTPLogTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberOTPLogTable, Long> logIndex = createColumn("logIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<SubscriberOTPLogTable, Long> subscriberIndex = createColumn("subscriberIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberOTPLogTable, String> emailOrMobile = createColumn("emailOrMobile", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberOTPLogTable, Date> eventDate = createColumn("eventDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberOTPLogTable, Date> expiryDate = createColumn("expiryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberOTPLogTable, Integer> resendAttempts = createColumn("resendAttempts", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberOTPLogTable, Integer> invalidAttempts = createColumn("invalidAttempts", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private SubscriberOTPLogTable()
    {
        super("SubscriberOTPLog", SubscriberOTPLogTable::new);
    }
}