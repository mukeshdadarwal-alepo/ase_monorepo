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
package com.alepo.se.extension.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;portletfieldspermission&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PortletFieldsPermission
 * @generated
 */
public class PortletFieldsPermissionTable extends BaseTable<PortletFieldsPermissionTable>
{

    public static final PortletFieldsPermissionTable INSTANCE = new PortletFieldsPermissionTable();
    public final Column<PortletFieldsPermissionTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PortletFieldsPermissionTable, Long> id = createColumn("id", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<PortletFieldsPermissionTable, Long> portletFieldId = createColumn("PortletFieldId", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<PortletFieldsPermissionTable, String> roleName = createColumn("RoleName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortletFieldsPermissionTable, String> permission = createColumn("Permission", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PortletFieldsPermissionTable, String> portletName = createColumn("PortletName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private PortletFieldsPermissionTable()
    {
        super("portletfieldspermission", PortletFieldsPermissionTable::new);
    }
}