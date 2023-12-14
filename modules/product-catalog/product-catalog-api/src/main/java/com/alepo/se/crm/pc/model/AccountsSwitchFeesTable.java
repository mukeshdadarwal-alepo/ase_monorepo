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
 * The table class for the &quot;accountsswitchfees&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see AccountsSwitchFees
 * @generated
 */
public class AccountsSwitchFeesTable extends BaseTable<AccountsSwitchFeesTable>
{

    public static final AccountsSwitchFeesTable INSTANCE = new AccountsSwitchFeesTable();
    public final Column<AccountsSwitchFeesTable, Long> accountsSwitchFeesIndex = createColumn("AccountsSwitchFeesIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<AccountsSwitchFeesTable, Integer> origAccountIndex = createColumn("OrigAccountIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<AccountsSwitchFeesTable, Integer> destAccountIndex = createColumn("DestAccountIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<AccountsSwitchFeesTable, Float> charge = createColumn("Charge", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<AccountsSwitchFeesTable, Boolean> adminImmediate = createColumn("AdminImmediate", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<AccountsSwitchFeesTable, Boolean> adminPeriodEnd = createColumn("AdminPeriodEnd", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<AccountsSwitchFeesTable, Boolean> userImmediate = createColumn("UserImmediate", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<AccountsSwitchFeesTable, Boolean> userPeriodEnd = createColumn("UserPeriodEnd", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<AccountsSwitchFeesTable, Boolean> servicesSetupFee = createColumn("ServicesSetupFee", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<AccountsSwitchFeesTable, Integer> switchGlCode = createColumn("SwitchGLCode", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<AccountsSwitchFeesTable, Boolean> resetCycleCountonSwitch = createColumn("ResetCycleCountonSwitch", Boolean.class,
            Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<AccountsSwitchFeesTable, Boolean> noRefundOnSwitch = createColumn("NoRefundOnSwitch", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<AccountsSwitchFeesTable, Boolean> carryOverBank = createColumn("carryOverBank", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);


    private AccountsSwitchFeesTable()
    {
        super("accountsswitchfees", AccountsSwitchFeesTable::new);
    }
}