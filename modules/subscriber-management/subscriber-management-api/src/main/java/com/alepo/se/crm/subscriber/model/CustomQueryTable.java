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


/**
 * The table class for the &quot;QustomQuery&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CustomQuery
 * @generated
 */
public class CustomQueryTable extends BaseTable<CustomQueryTable>
{

    public static final CustomQueryTable INSTANCE = new CustomQueryTable();
    public final Column<CustomQueryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CustomQueryTable, Long> queryId = createColumn("queryId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);


    private CustomQueryTable()
    {
        super("QustomQuery", CustomQueryTable::new);
    }
}