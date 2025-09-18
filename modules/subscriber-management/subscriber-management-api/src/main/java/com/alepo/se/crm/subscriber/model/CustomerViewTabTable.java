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
package com.alepo.se.crm.subscriber.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;customerviewtabs&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CustomerViewTab
 * @generated
 */
public class CustomerViewTabTable extends BaseTable<CustomerViewTabTable>
{

    public static final CustomerViewTabTable INSTANCE = new CustomerViewTabTable();
    public final Column<CustomerViewTabTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CustomerViewTabTable, Long> tabIndex = createColumn("tabIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<CustomerViewTabTable, String> tabName = createColumn("tabName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CustomerViewTabTable, String> portletId = createColumn("portletId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CustomerViewTabTable, String> cmd = createColumn("cmd", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CustomerViewTabTable, Boolean> active = createColumn("active", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);


    private CustomerViewTabTable()
    {
        super("customerviewtabs", CustomerViewTabTable::new);
    }
}