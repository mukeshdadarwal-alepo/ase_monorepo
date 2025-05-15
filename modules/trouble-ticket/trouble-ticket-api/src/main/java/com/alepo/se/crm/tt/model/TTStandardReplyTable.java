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
 * The table class for the &quot;ttstandardreply&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TTStandardReply
 * @generated
 */
public class TTStandardReplyTable extends BaseTable<TTStandardReplyTable>
{

    public static final TTStandardReplyTable INSTANCE = new TTStandardReplyTable();
    public final Column<TTStandardReplyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TTStandardReplyTable, Long> ttStandardReplyIndex = createColumn("ttStandardReplyIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<TTStandardReplyTable, String> title = createColumn("title", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TTStandardReplyTable, Integer> status = createColumn("status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TTStandardReplyTable, Boolean> forAffiliates = createColumn("ForAffiliates", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<TTStandardReplyTable, String> replyText = createColumn("replyText", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TTStandardReplyTable, Integer> visibility = createColumn("visibility", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private TTStandardReplyTable()
    {
        super("ttstandardreply", TTStandardReplyTable::new);
    }
}