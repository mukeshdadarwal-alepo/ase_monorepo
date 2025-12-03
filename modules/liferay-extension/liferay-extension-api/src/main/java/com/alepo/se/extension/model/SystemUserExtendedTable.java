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

import java.util.Date;


/**
 * The table class for the &quot;SystemUserExtended&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SystemUserExtended
 * @generated
 */
public class SystemUserExtendedTable extends BaseTable<SystemUserExtendedTable>
{

    public static final SystemUserExtendedTable INSTANCE = new SystemUserExtendedTable();
    public final Column<SystemUserExtendedTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Long> userId = createColumn("userId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<SystemUserExtendedTable, Boolean> otpEnabled = createColumn("otpEnabled", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> otpMethod = createColumn("otpMethod", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Boolean> ipBindingOverrideGroup = createColumn("ipBindingOverrideGroup", Boolean.class,
            Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Boolean> otpOverrideGroup = createColumn("otpOverrideGroup", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> ipBindingType = createColumn("ipBindingType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Long> ipBindingFrom = createColumn("ipBindingFrom", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Long> ipBindingTo = createColumn("ipBindingTo", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> staticIps = createColumn("staticIps", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> otp = createColumn("otp", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Date> otpExpirationDate = createColumn("OTPExpirationDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> customField6 = createColumn("CustomField6", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> customField7 = createColumn("CustomField7", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> customField8 = createColumn("CustomField8", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> customField9 = createColumn("CustomField9", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> customField10 = createColumn("CustomField10", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Integer> customNumField1 = createColumn("CustomNumField1", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Integer> customNumField2 = createColumn("CustomNumField2", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Integer> customNumField3 = createColumn("CustomNumField3", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Integer> customNumField4 = createColumn("CustomNumField4", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Integer> customNumField5 = createColumn("CustomNumField5", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Long> affiliateIndex = createColumn("AffiliateIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> pushNotificationToken = createColumn("PushNotificationToken", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> pin = createColumn("Pin", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, Long> mobile = createColumn("Mobile", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> deviceToken = createColumn("DeviceToken", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SystemUserExtendedTable, String> keycloakId = createColumn("keycloakId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private SystemUserExtendedTable()
    {
        super("SystemUserExtended", SystemUserExtendedTable::new);
    }
}