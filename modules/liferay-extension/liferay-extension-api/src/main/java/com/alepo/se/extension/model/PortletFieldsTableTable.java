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
 * The table class for the &quot;portletfieldstable&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PortletFieldsTable
 * @generated
 */
public class PortletFieldsTableTable extends BaseTable<PortletFieldsTableTable>
{

    public static final PortletFieldsTableTable INSTANCE = new PortletFieldsTableTable();
	public final Column<PortletFieldsTableTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PortletFieldsTableTable, Long> id = createColumn("id", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<PortletFieldsTableTable, String> portletName = createColumn("PortletName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortletFieldsTableTable, String> controllName = createColumn("ControllName", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
    public final Column<PortletFieldsTableTable, String> controllType = createColumn("ControllType", String.class, Types.VARCHAR, 
			Column.FLAG_DEFAULT);
    public final Column<PortletFieldsTableTable, String> controllKey = createColumn("ControllKey", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortletFieldsTableTable, Boolean> mandatory = createColumn("Mandatory", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<PortletFieldsTableTable, Boolean> systemMandatory = createColumn("SystemMandatory", Boolean.class, Types.BOOLEAN, 
			Column.FLAG_DEFAULT);
    public final Column<PortletFieldsTableTable, Boolean> hidden = createColumn("Hidden", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<PortletFieldsTableTable, String> deployedOn = createColumn("DeployedOn", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);


    private PortletFieldsTableTable()
    {
        super("portletfieldstable", PortletFieldsTableTable::new);
    }
}