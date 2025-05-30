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
 * The table class for the &quot;rolemapping&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see RoleMapping
 * @generated
 */
public class RoleMappingTable extends BaseTable<RoleMappingTable>
{

    public static final RoleMappingTable INSTANCE = new RoleMappingTable();
    public final Column<RoleMappingTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RoleMappingTable, Long> mappingIndex = createColumn("mappingIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<RoleMappingTable, String> parentRole = createColumn("parentRole", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RoleMappingTable, String> childRole = createColumn("childRole", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RoleMappingTable, Boolean> otpEnabled = createColumn("otpEnabled", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<RoleMappingTable, String> otpMethod = createColumn("otpMethod", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RoleMappingTable, String> ipBindingType = createColumn("ipBindingType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RoleMappingTable, Long> ipBindingFrom = createColumn("ipBindingFrom", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RoleMappingTable, Long> ipBindingTo = createColumn("ipBindingTo", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RoleMappingTable, String> staticIps = createColumn("staticIps", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private RoleMappingTable()
    {
        super("rolemapping", RoleMappingTable::new);
    }
}