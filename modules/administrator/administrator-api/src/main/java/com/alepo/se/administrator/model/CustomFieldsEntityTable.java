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
package com.alepo.se.administrator.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;customFieldsEntity&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CustomFieldsEntity
 * @generated
 */
public class CustomFieldsEntityTable extends BaseTable<CustomFieldsEntityTable>
{

    public static final CustomFieldsEntityTable INSTANCE = new CustomFieldsEntityTable();
    public final Column<CustomFieldsEntityTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<CustomFieldsEntityTable, String> entityName = createColumn("entityName", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
    public final Column<CustomFieldsEntityTable, String> fieldName = createColumn("fieldName", String.class, Types.VARCHAR, Column.FLAG_PRIMARY);
    public final Column<CustomFieldsEntityTable, String> fieldlabel = createColumn("fieldlabel", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CustomFieldsEntityTable, String> fieldvalues = createColumn("fieldvalues", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CustomFieldsEntityTable, Boolean> required = createColumn("required", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<CustomFieldsEntityTable, String> validation = createColumn("validation", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CustomFieldsEntityTable, String> expression = createColumn("expression", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CustomFieldsEntityTable, String> fieldtype = createColumn("fieldtype", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CustomFieldsEntityTable, Boolean> isnumeric = createColumn("isnumeric", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<CustomFieldsEntityTable, Boolean> enabled = createColumn("enabled", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<CustomFieldsEntityTable, Boolean> readonly = createColumn("readonly", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<CustomFieldsEntityTable, Integer> fieldLength = createColumn("fieldLength", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<CustomFieldsEntityTable, Integer> orderNumber = createColumn("OrderNumber", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private CustomFieldsEntityTable()
    {
        super("customFieldsEntity", CustomFieldsEntityTable::new);
    }
}