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
 * The table class for the &quot;ttreplydept&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TTReplyDept
 * @generated
 */
public class TTReplyDeptTable extends BaseTable<TTReplyDeptTable>
{

    public static final TTReplyDeptTable INSTANCE = new TTReplyDeptTable();
    public final Column<TTReplyDeptTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TTReplyDeptTable, Long> ttReplyDeptIndex = createColumn("ttReplyDeptIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<TTReplyDeptTable, Long> ttStandardReplyIndex = createColumn("ttStandardReplyIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TTReplyDeptTable, Long> userGroupIndex = createColumn("userGroupIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);


    private TTReplyDeptTable()
    {
        super("ttreplydept", TTReplyDeptTable::new);
    }
}