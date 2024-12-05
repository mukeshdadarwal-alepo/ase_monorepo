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
package com.alepo.se.crm.tt.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;ttappliedescalationrule&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see AppliedEscalationRule
 * @generated
 */
public class AppliedEscalationRuleTable extends BaseTable<AppliedEscalationRuleTable>
{

    public static final AppliedEscalationRuleTable INSTANCE = new AppliedEscalationRuleTable();
    public final Column<AppliedEscalationRuleTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AppliedEscalationRuleTable, Long> appliedEscalationRuleIndex = createColumn("AppliedEscalationRuleIndex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<AppliedEscalationRuleTable, Long> troubleTicketIndex = createColumn("TroubleTicketIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AppliedEscalationRuleTable, Long> escalationRuleIndex = createColumn("EscalationRuleIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private AppliedEscalationRuleTable()
    {
        super("ttappliedescalationrule", AppliedEscalationRuleTable::new);
    }
}