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
 * The table class for the &quot;escalationJob&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see EscalationJob
 * @generated
 */
public class EscalationJobTable extends BaseTable<EscalationJobTable>
{

    public static final EscalationJobTable INSTANCE = new EscalationJobTable();
    public final Column<EscalationJobTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<EscalationJobTable, Long> escalationJobIndex = createColumn("EscalationJobIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<EscalationJobTable, Long> troubleTicketIndex = createColumn("TroubleTicketIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<EscalationJobTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<EscalationJobTable, String> createdBy = createColumn("CreatedBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EscalationJobTable, Date> updateDate = createColumn("UpdateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<EscalationJobTable, Date> escalationDate = createColumn("EscalationDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<EscalationJobTable, Long> troubleTicketEscalationRuleIndex = createColumn("TroubleTicketEscalationRuleIndex", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);


    private EscalationJobTable()
    {
        super("escalationJob", EscalationJobTable::new);
    }
}