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
 * The table class for the &quot;ParameterMapping&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ParameterMapping
 * @generated
 */
public class ParameterMappingTable extends BaseTable<ParameterMappingTable>
{

    public static final ParameterMappingTable INSTANCE = new ParameterMappingTable();
    public final Column<ParameterMappingTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ParameterMappingTable, Long> parameterMappingIndex = createColumn("parameterMappingIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ParameterMappingTable, Long> provisioningTargetIndex = createColumn("provisioningTargetIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ParameterMappingTable, Long> serviceParameterIndex = createColumn("serviceParameterIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ParameterMappingTable, Long> targetParameterIndex = createColumn("targetParameterIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private ParameterMappingTable()
    {
        super("ParameterMapping", ParameterMappingTable::new);
    }
}