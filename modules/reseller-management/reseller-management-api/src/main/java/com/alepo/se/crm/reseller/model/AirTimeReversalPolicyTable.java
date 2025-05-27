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
package com.alepo.se.crm.reseller.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;airtimereversalpolicy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see AirTimeReversalPolicy
 * @generated
 */
public class AirTimeReversalPolicyTable extends BaseTable<AirTimeReversalPolicyTable>
{

    public static final AirTimeReversalPolicyTable INSTANCE = new AirTimeReversalPolicyTable();
    public final Column<AirTimeReversalPolicyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirTimeReversalPolicyTable, Long> airtimeReversalPolicyIndex = createColumn("airtimereversalpolicyindex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<AirTimeReversalPolicyTable, String> policyName = createColumn("policyname", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AirTimeReversalPolicyTable, String> description = createColumn("description", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirTimeReversalPolicyTable, Long> reversalTimeLimit = createColumn("reversaltimelimit", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirTimeReversalPolicyTable, Integer> reversalTimeUnit = createColumn("reversaltimeunit", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<AirTimeReversalPolicyTable, Long> limitPerDay = createColumn("limitperday", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirTimeReversalPolicyTable, Long> limitPerMonth = createColumn("limitpermonth", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirTimeReversalPolicyTable, Long> affiliateIndex = createColumn("affiliateindex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private AirTimeReversalPolicyTable()
    {
        super("airtimereversalpolicy", AirTimeReversalPolicyTable::new);
    }
}