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

import java.util.Date;


/**
 * The table class for the &quot;switchproductconfigeop&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOP
 * @generated
 */
public class SwitchProductConfigEOPTable extends BaseTable<SwitchProductConfigEOPTable>
{

    public static final SwitchProductConfigEOPTable INSTANCE = new SwitchProductConfigEOPTable();
    public final Column<SwitchProductConfigEOPTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPTable, Long> planChangeRequestIndex = createColumn("PlanChangeRequestIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<SwitchProductConfigEOPTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPTable, Long> planIndex = createColumn("PlanIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPTable, Date> effectiveDate = createColumn("EffectiveDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SwitchProductConfigEOPTable, String> operationType = createColumn("OperationType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private SwitchProductConfigEOPTable()
    {
        super("switchproductconfigeop", SwitchProductConfigEOPTable::new);
    }
}