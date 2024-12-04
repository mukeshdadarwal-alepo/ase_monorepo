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
 * The table class for the &quot;messageattributes&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see MessageAttributes
 * @generated
 */
public class MessageAttributesTable extends BaseTable<MessageAttributesTable>
{

    public static final MessageAttributesTable INSTANCE = new MessageAttributesTable();
    public final Column<MessageAttributesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<MessageAttributesTable, Long> messageAttributeIndex = createColumn("messageAttributeIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<MessageAttributesTable, String> applicationInterface = createColumn("applicationInterface", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<MessageAttributesTable, String> attributeName = createColumn("attributeName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<MessageAttributesTable, String> attributeCode = createColumn("attributeCode", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<MessageAttributesTable, String> attributeType = createColumn("attributeType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<MessageAttributesTable, String> vendorId = createColumn("vendorId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<MessageAttributesTable, Long> parentAttributeId = createColumn("parentAttributeId", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<MessageAttributesTable, Boolean> isParent = createColumn("isParent", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<MessageAttributesTable, Integer> formId = createColumn("formId", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<MessageAttributesTable, Integer> valueInputControl = createColumn("valueInputControl", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private MessageAttributesTable()
    {
        super("messageattributes", MessageAttributesTable::new);
    }
}