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
 * The table class for the &quot;ServiceAllowances&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceAllowance
 * @generated
 */
public class ServiceAllowanceTable extends BaseTable<ServiceAllowanceTable>
{

    public static final ServiceAllowanceTable INSTANCE = new ServiceAllowanceTable();
    public final Column<ServiceAllowanceTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceAllowanceTable, Long> ServiceAllowanceIndex = createColumn("ServiceAllowanceIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ServiceAllowanceTable, Long> serviceOptionIndex = createColumn("serviceOptionIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceAllowanceTable, Long> bankTypeIndex = createColumn("bankTypeIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceAllowanceTable, Boolean> isUnlimited = createColumn("isUnlimited", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ServiceAllowanceTable, Long> creditValue = createColumn("creditValue", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceAllowanceTable, Long> creditLimit = createColumn("creditLimit", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceAllowanceTable, Long> validity = createColumn("validity", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceAllowanceTable, String> rollOverRule = createColumn("rollOverRule", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServiceAllowanceTable, Long> rolloverpoliciesindex = createColumn("rolloverpoliciesindex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private ServiceAllowanceTable()
    {
        super("ServiceAllowances", ServiceAllowanceTable::new);
    }
}