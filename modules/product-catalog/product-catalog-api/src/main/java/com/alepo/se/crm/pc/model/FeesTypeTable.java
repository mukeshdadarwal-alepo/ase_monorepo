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
 * The table class for the &quot;feesType&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see FeesType
 * @generated
 */
public class FeesTypeTable extends BaseTable<FeesTypeTable>
{

    public static final FeesTypeTable INSTANCE = new FeesTypeTable();
    public final Column<FeesTypeTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<FeesTypeTable, Long> feeTypeIndex = createColumn("FeeTypeIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<FeesTypeTable, String> name = createColumn("Name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<FeesTypeTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<FeesTypeTable, Integer> glCode = createColumn("GLCode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<FeesTypeTable, Integer> feeCategory = createColumn("FeeCategory", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private FeesTypeTable()
    {
        super("feesType", FeesTypeTable::new);
    }
}