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

import java.util.Date;


/**
 * The table class for the &quot;troubleTicketEscalationRule&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketEscalationRule
 * @generated
 */
public class TroubleTicketEscalationRuleTable extends BaseTable<TroubleTicketEscalationRuleTable>
{

    public static final TroubleTicketEscalationRuleTable INSTANCE = new TroubleTicketEscalationRuleTable();
    public final Column<TroubleTicketEscalationRuleTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Long> troubleTicketEscalationRuleIndex = createColumn("TroubleTicketEscalationRuleIndex",
            Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<TroubleTicketEscalationRuleTable, Long> categoryIndex = createColumn("CategoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Long> subCategoryIndex = createColumn("SubCategoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Integer> escalationTime = createColumn("EscalationTime", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, String> autoAssignTo = createColumn("AutoAssignTo", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Boolean> active = createColumn("Active", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, String> userRoleNames = createColumn("UserRoleNames", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Double> customNumField1 = createColumn("CustomNumField1", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Double> customNumField2 = createColumn("CustomNumField2", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Double> customNumField3 = createColumn("CustomNumField3", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Double> customNumField4 = createColumn("CustomNumField4", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Double> customNumField5 = createColumn("CustomNumField5", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Date> customDate1 = createColumn("customDate1", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Date> customDate2 = createColumn("customDate2", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Date> customDate3 = createColumn("customDate3", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Date> customDate4 = createColumn("customDate4", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Date> customDate5 = createColumn("customDate5", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketEscalationRuleTable, Boolean> assignedTo = createColumn("AssignedTo", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);


    private TroubleTicketEscalationRuleTable()
    {
        super("troubleTicketEscalationRule", TroubleTicketEscalationRuleTable::new);
    }
}