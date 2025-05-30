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
 * The table class for the &quot;services&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Services
 * @generated
 */
public class ServicesTable extends BaseTable<ServicesTable>
{

    public static final ServicesTable INSTANCE = new ServicesTable();
    public final Column<ServicesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServicesTable, Long> serviceIndex = createColumn("ServiceIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ServicesTable, String> serviceName = createColumn("ServiceName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTable, Integer> serviceType = createColumn("ServiceType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ServicesTable, String> onAddCommand = createColumn("OnAddCommand", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTable, String> onUpdateCommand = createColumn("OnUpdateCommand", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTable, String> onRemoveCommand = createColumn("OnRemoveCommand", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTable, String> subscriptionType = createColumn("subscriptionType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServicesTable, String> serviceDisplayName = createColumn("ServiceDisplayName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private ServicesTable()
    {
        super("services", ServicesTable::new);
    }
}