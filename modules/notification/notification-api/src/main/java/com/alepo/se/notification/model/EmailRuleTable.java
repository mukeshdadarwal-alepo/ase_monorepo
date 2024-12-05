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
 * The table class for the &quot;emailrule&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see EmailRule
 * @generated
 */
public class EmailRuleTable extends BaseTable<EmailRuleTable>
{

    public static final EmailRuleTable INSTANCE = new EmailRuleTable();
    public final Column<EmailRuleTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, Long> ruleIndex = createColumn("ruleIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<EmailRuleTable, String> ruleName = createColumn("ruleName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, String> run = createColumn("run", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, String> runSchedule = createColumn("runSchedule", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, String> runScheduleDescription = createColumn("runScheduleDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, String> emailEventName = createColumn("emailEventName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, String> smsEventName = createColumn("smsEventName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, String> deliveryReports = createColumn("deliveryReports", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, String> sendDeliveryReportTo = createColumn("sendDeliveryReportTo", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, String> successfulEmails = createColumn("successfulEmails", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, String> toSqlStatement = createColumn("toSqlStatement", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, Long> templateIndex = createColumn("templateIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, Integer> isDisabled = createColumn("isDisabled", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<EmailRuleTable, Date> startDate = createColumn("startDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private EmailRuleTable()
    {
        super("emailrule", EmailRuleTable::new);
    }
}