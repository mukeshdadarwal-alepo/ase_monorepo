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
package com.alepo.se.crm.rc.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;cug&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CUG
 * @generated
 */
public class CUGTable extends BaseTable<CUGTable>
{

    public static final CUGTable INSTANCE = new CUGTable();
    public final Column<CUGTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CUGTable, Long> cugIndex = createColumn("CugIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CUGTable, String> cugId = createColumn("CugId", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
    public final Column<CUGTable, String> ratingIdentifier = createColumn("RatingIdentifier", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CUGTable, Integer> billingGroupId = createColumn("BillingGroupId", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<CUGTable, String> cugDescription = createColumn("CugDescription", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private CUGTable()
    {
        super("cug", CUGTable::new);
    }
}