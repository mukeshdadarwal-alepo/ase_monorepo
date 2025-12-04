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
 * The table class for the &quot;ServiceParameters&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceParameters
 * @generated
 */
public class ServiceParametersTable extends BaseTable<ServiceParametersTable>
{

    public static final ServiceParametersTable INSTANCE = new ServiceParametersTable();
    public final Column<ServiceParametersTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, Long> serviceParameterIndex = createColumn("serviceParameterIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ServiceParametersTable, Integer> serviceIndex = createColumn("serviceIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, Integer> serviceOptionIndex = createColumn("serviceOptionIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, Integer> eventType = createColumn("eventType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> parameterName = createColumn("parameterName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> accessMode = createColumn("accessMode", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> value = createColumn("defaultValue", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, Integer> inventoryTypeIndex = createColumn("inventoryTypeIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> actionLink = createColumn("actionLink", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> subscriptionColumn = createColumn("subscriptionColumn", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> serviceTransactionColumn = createColumn("serviceTransactionColumn", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, Integer> valueInputControl = createColumn("valueInputControl", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> mapstoUsersColumn = createColumn("mapstoUsersColumn", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, Integer> displayOrder = createColumn("displayOrder", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, Integer> displayType = createColumn("displayType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> validation = createColumn("validation", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> externalProcessor = createColumn("externalProcessor", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> storeValueIn = createColumn("storeValueIn", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> regex = createColumn("regex", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, Boolean> serviceIdentifier = createColumn("isServiceIdentifier", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<ServiceParametersTable, String> packageName = createColumn("packageName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private ServiceParametersTable()
    {
        super("ServiceParameters", ServiceParametersTable::new);
    }
}