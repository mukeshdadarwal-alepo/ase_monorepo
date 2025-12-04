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

import java.util.Date;


/**
 * The table class for the &quot;planbusinessrulemappings&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PlanBusinessRuleMapping
 * @generated
 */
public class PlanBusinessRuleMappingTable extends BaseTable<PlanBusinessRuleMappingTable>
{

    public static final PlanBusinessRuleMappingTable INSTANCE = new PlanBusinessRuleMappingTable();
    public final Column<PlanBusinessRuleMappingTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PlanBusinessRuleMappingTable, Long> planRuleMappingIndex = createColumn("PlanRuleMappingIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<PlanBusinessRuleMappingTable, Long> planIndex = createColumn("PlanIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PlanBusinessRuleMappingTable, Long> businessRuleIndex = createColumn("BusinessRuleIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<PlanBusinessRuleMappingTable, String> ruleCombinationLogic = createColumn("RuleCombinationLogic", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PlanBusinessRuleMappingTable, Integer> priority = createColumn("Priority", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PlanBusinessRuleMappingTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);

    private PlanBusinessRuleMappingTable()
    {
        super("planbusinessrulemappings", PlanBusinessRuleMappingTable::new);
    }
}