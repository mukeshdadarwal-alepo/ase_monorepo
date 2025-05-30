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
 * The table class for the &quot;customerpasswordpolicy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CustomerPasswordPolicy
 * @generated
 */
public class CustomerPasswordPolicyTable extends BaseTable<CustomerPasswordPolicyTable>
{

    public static final CustomerPasswordPolicyTable INSTANCE = new CustomerPasswordPolicyTable();
    public final Column<CustomerPasswordPolicyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CustomerPasswordPolicyTable, Long> policyIndex = createColumn("policyindex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<CustomerPasswordPolicyTable, String> pattern = createColumn("pattern", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CustomerPasswordPolicyTable, Integer> uniquePasswordCount = createColumn("uniquepasswordcount", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<CustomerPasswordPolicyTable, Integer> validity = createColumn("validity", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<CustomerPasswordPolicyTable, Integer> validityUnit = createColumn("validityunit", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<CustomerPasswordPolicyTable, Boolean> lockout = createColumn("lockout", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<CustomerPasswordPolicyTable, Integer> retryAttempts = createColumn("retryattempts", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<CustomerPasswordPolicyTable, Integer> lockoutDuration = createColumn("lockoutduration", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<CustomerPasswordPolicyTable, Integer> lockoutDurationUnit = createColumn("lockoutdurationunit", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<CustomerPasswordPolicyTable, Boolean> notificationEnabled = createColumn("notificationenabled", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<CustomerPasswordPolicyTable, Integer> notificationPeriod = createColumn("notificationperiod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<CustomerPasswordPolicyTable, Integer> notificationPeriodUnit = createColumn("notificationperiodunit", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);


    private CustomerPasswordPolicyTable()
    {
        super("customerpasswordpolicy", CustomerPasswordPolicyTable::new);
    }
}