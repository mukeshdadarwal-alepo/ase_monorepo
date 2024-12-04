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

import java.util.Date;


/**
 * The table class for the &quot;plpmembers&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PLPMembers
 * @generated
 */
public class PLPMembersTable extends BaseTable<PLPMembersTable>
{

    public static final PLPMembersTable INSTANCE = new PLPMembersTable();
    public final Column<PLPMembersTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PLPMembersTable, Long> subscriptionIndex = createColumn("SubscriptionIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<PLPMembersTable, String> plpMember = createColumn("plpMember", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PLPMembersTable, Date> plpMemberExpiry = createColumn("ExpiryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PLPMembersTable, Long> serviceTransactionIndex = createColumn("ServiceTransactionIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);


    private PLPMembersTable()
    {
        super("plpmembers", PLPMembersTable::new);
    }
}