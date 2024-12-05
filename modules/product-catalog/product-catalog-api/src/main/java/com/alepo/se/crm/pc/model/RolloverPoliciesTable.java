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
 * The table class for the &quot;rolloverpolicies&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see RolloverPolicies
 * @generated
 */
public class RolloverPoliciesTable extends BaseTable<RolloverPoliciesTable>
{

    public static final RolloverPoliciesTable INSTANCE = new RolloverPoliciesTable();
    public final Column<RolloverPoliciesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RolloverPoliciesTable, Long> rolloverPolicyIndex = createColumn("rolloverpolicyindex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<RolloverPoliciesTable, String> rolloverPolicyName = createColumn("rolloverpolicyname", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<RolloverPoliciesTable, String> description = createColumn("description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RolloverPoliciesTable, Long> bankCategory = createColumn("bankcategory", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RolloverPoliciesTable, Integer> rolloverAmountType = createColumn("rolloveramounttype", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RolloverPoliciesTable, Long> rolloverAmount = createColumn("rolloveramount", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RolloverPoliciesTable, Integer> carryForwardRolloverAmountInto = createColumn("carryforwardrolloveramountinto", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<RolloverPoliciesTable, Long> rolloverBank = createColumn("rolloverbank", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RolloverPoliciesTable, Long> maxBankLimit = createColumn("maxbanklimit", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RolloverPoliciesTable, Long> validFor = createColumn("validfor", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RolloverPoliciesTable, Boolean> carryForwardAcrossCycles = createColumn("carryforwardacrosscycles", Boolean.class,
            Types.BOOLEAN, Column.FLAG_DEFAULT);


    private RolloverPoliciesTable()
    {
        super("rolloverpolicies", RolloverPoliciesTable::new);
    }
}