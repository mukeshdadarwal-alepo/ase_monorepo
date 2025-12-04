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
 * The table class for the &quot;businessrules&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see BusinessRule
 * @generated
 */
public class BusinessRuleTable extends BaseTable<BusinessRuleTable>
{

    public static final BusinessRuleTable INSTANCE = new BusinessRuleTable();
    public final Column<BusinessRuleTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BusinessRuleTable, Long> businessRuleIndex = createColumn("BusinessRuleIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<BusinessRuleTable, String> ruleId = createColumn("RuleId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BusinessRuleTable, String> ruleName = createColumn("RuleName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BusinessRuleTable, String> ruleDescription = createColumn("RuleDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<BusinessRuleTable, String> ruleCategory = createColumn("RuleCategory", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BusinessRuleTable, String> attributeName = createColumn("AttributeName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BusinessRuleTable, String> operator = createColumn("Operator", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BusinessRuleTable, String> value = createColumn("Value", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BusinessRuleTable, String> valueType = createColumn("ValueType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BusinessRuleTable, String> ruleStatus = createColumn("RuleStatus", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BusinessRuleTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BusinessRuleTable, Date> modifiedDate = createColumn("ModifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);

    private BusinessRuleTable()
    {
        super("businessrules", BusinessRuleTable::new);
    }
}