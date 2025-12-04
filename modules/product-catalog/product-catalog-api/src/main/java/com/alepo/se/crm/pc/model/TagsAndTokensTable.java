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
package com.alepo.se.crm.pc.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;tagsandtokens&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TagsAndTokens
 * @generated
 */
public class TagsAndTokensTable extends BaseTable<TagsAndTokensTable>
{

    public static final TagsAndTokensTable INSTANCE = new TagsAndTokensTable();
    public final Column<TagsAndTokensTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TagsAndTokensTable, String> entity = createColumn("entity", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
    public final Column<TagsAndTokensTable, Long> entityIndex = createColumn("entityindex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<TagsAndTokensTable, Integer> type = createColumn("type", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TagsAndTokensTable, String> tagToken = createColumn("tag_token", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);


    private TagsAndTokensTable()
    {
        super("tagsandtokens", TagsAndTokensTable::new);
    }
}