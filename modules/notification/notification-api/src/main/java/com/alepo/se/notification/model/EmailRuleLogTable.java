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

import java.util.Date;


/**
 * The table class for the &quot;emailRuleLog&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleLog
 * @generated
 */
public class EmailRuleLogTable extends BaseTable<EmailRuleLogTable>
{

    public static final EmailRuleLogTable INSTANCE = new EmailRuleLogTable();
    public final Column<EmailRuleLogTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<EmailRuleLogTable, Long> emailRuleLogIndex = createColumn("emailRuleLogIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<EmailRuleLogTable, Date> executionTime = createColumn("executionTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<EmailRuleLogTable, String> ruleName = createColumn("ruleName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private EmailRuleLogTable()
    {
        super("emailRuleLog", EmailRuleLogTable::new);
    }
}