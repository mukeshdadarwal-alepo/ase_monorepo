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
 * The table class for the &quot;promotionalpolicy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PromotionalPolicy
 * @generated
 */
public class PromotionalPolicyTable extends BaseTable<PromotionalPolicyTable>
{

    public static final PromotionalPolicyTable INSTANCE = new PromotionalPolicyTable();
    public final Column<PromotionalPolicyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PromotionalPolicyTable, Long> promotionalPolicyIndex = createColumn("PromotionalPolicyIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<PromotionalPolicyTable, String> name = createColumn("Name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PromotionalPolicyTable, String> promotionalRule = createColumn("PromotionalRule", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PromotionalPolicyTable, Integer> action = createColumn("Action", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PromotionalPolicyTable, Integer> actionData = createColumn("ActionData", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PromotionalPolicyTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PromotionalPolicyTable, Integer> promotionalGlCode = createColumn("PromotionalGLCode", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private PromotionalPolicyTable()
    {
        super("promotionalpolicy", PromotionalPolicyTable::new);
    }
}