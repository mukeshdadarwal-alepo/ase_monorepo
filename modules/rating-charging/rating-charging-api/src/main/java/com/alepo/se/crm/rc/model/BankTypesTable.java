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


/**
 * The table class for the &quot;banktypes&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see BankTypes
 * @generated
 */
public class BankTypesTable extends BaseTable<BankTypesTable>
{

    public static final BankTypesTable INSTANCE = new BankTypesTable();
    public final Column<BankTypesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BankTypesTable, Long> bankTypeIndex = createColumn("bankTypeIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<BankTypesTable, String> bankName = createColumn("bankName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BankTypesTable, String> bankDescription = createColumn("bankDescription", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BankTypesTable, Integer> bankCategory = createColumn("bankCategory", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BankTypesTable, String> serviceUnitType = createColumn("ServiceUnitType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BankTypesTable, Integer> isActive = createColumn("isActive", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BankTypesTable, Boolean> isSharedBank = createColumn("isSharedBank", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<BankTypesTable, String> creditLimitTokenLabel = createColumn("creditLimitTokenLabel", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<BankTypesTable, String> usageMonitorKey = createColumn("usageMonitorKey", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BankTypesTable, Integer> glCodeForOverageUsage = createColumn("GLCodeForOverageUsage", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BankTypesTable, Integer> isExternalBank = createColumn("IsExternalBank", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private BankTypesTable()
    {
        super("banktypes", BankTypesTable::new);
    }
}