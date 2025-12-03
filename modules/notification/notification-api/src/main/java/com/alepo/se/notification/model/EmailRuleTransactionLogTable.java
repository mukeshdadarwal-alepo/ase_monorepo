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
package com.alepo.se.notification.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;emailRuleTransactionLog&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleTransactionLog
 * @generated
 */
public class EmailRuleTransactionLogTable extends BaseTable<EmailRuleTransactionLogTable>
{

    public static final EmailRuleTransactionLogTable INSTANCE = new EmailRuleTransactionLogTable();
    public final Column<EmailRuleTransactionLogTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTransactionLogTable, Long> emailRuleTransactionLogIndex = createColumn("emailRuleTransactionLogIndex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<EmailRuleTransactionLogTable, Long> emailRuleLogIndex = createColumn("emailRuleLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<EmailRuleTransactionLogTable, String> userIndex = createColumn("userIndex", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTransactionLogTable, String> emailEvent = createColumn("emailEvent", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<EmailRuleTransactionLogTable, String> smsEvent = createColumn("smsEvent", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTransactionLogTable, String> failureReason = createColumn("failureReason", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private EmailRuleTransactionLogTable()
    {
        super("emailRuleTransactionLog", EmailRuleTransactionLogTable::new);
    }
}