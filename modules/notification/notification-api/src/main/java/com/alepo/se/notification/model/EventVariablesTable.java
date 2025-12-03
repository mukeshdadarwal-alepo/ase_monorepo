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
 * The table class for the &quot;eventvariables&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see EventVariables
 * @generated
 */
public class EventVariablesTable extends BaseTable<EventVariablesTable>
{

    public static final EventVariablesTable INSTANCE = new EventVariablesTable();
    public final Column<EventVariablesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<EventVariablesTable, String> variableName = createColumn("variableName", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
    public final Column<EventVariablesTable, String> executeScript = createColumn("executeScript", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private EventVariablesTable()
    {
        super("eventvariables", EventVariablesTable::new);
    }
}