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
 * The table class for the &quot;tickethierarchy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TicketHierarchy
 * @generated
 */
public class TicketHierarchyTable extends BaseTable<TicketHierarchyTable>
{

    public static final TicketHierarchyTable INSTANCE = new TicketHierarchyTable();
    public final Column<TicketHierarchyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TicketHierarchyTable, Long> ticketIndex = createColumn("ticketIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<TicketHierarchyTable, Long> parentTicketIndex = createColumn("parentTicketIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TicketHierarchyTable, Long> rootTicketIndex = createColumn("rootTicketIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TicketHierarchyTable, Integer> isRoot = createColumn("isRoot", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TicketHierarchyTable, Integer> isParent = createColumn("isParent", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TicketHierarchyTable, Integer> level = createColumn("level", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private TicketHierarchyTable()
    {
        super("tickethierarchy", TicketHierarchyTable::new);
    }
}