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
 * The table class for the &quot;TTSubcategoryDept&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TTSubcategoryDept
 * @generated
 */
public class TTSubcategoryDeptTable extends BaseTable<TTSubcategoryDeptTable>
{

    public static final TTSubcategoryDeptTable INSTANCE = new TTSubcategoryDeptTable();
    public final Column<TTSubcategoryDeptTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TTSubcategoryDeptTable, Long> ttSubcategoryDeptIndex = createColumn("ttSubcategoryDeptIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<TTSubcategoryDeptTable, Long> ttCategoryIndex = createColumn("ttCategoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TTSubcategoryDeptTable, Long> ttSubcategoryIndex = createColumn("ttSubcategoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TTSubcategoryDeptTable, Long> ttUserGroupIndex = createColumn("ttUserGroupIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private TTSubcategoryDeptTable()
    {
        super("TTSubcategoryDept", TTSubcategoryDeptTable::new);
    }
}