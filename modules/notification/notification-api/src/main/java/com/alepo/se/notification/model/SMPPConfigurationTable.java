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
package com.alepo.se.notification.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;smppconfigurations&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SMPPConfiguration
 * @generated
 */
public class SMPPConfigurationTable extends BaseTable<SMPPConfigurationTable>
{

    public static final SMPPConfigurationTable INSTANCE = new SMPPConfigurationTable();
    public final Column<SMPPConfigurationTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, Integer> recId = createColumn("recid", Integer.class, Types.INTEGER, Column.FLAG_PRIMARY);
    public final Column<SMPPConfigurationTable, String> host = createColumn("host", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> port = createColumn("port", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> systemtype = createColumn("systemtype", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> typeofnumberbind = createColumn("typeofnumberbind", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> planindicatorbind = createColumn("planindicatorbind", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> servicetype = createColumn("servicetype", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> typeofnumberdest = createColumn("typeofnumberdest", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> planindicatordest = createColumn("planindicatordest", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> esmclass = createColumn("esmclass", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> typeofnumbersource = createColumn("typeofnumbersource", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> planindicatorsource = createColumn("planindicatorsource", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> sourceaddress = createColumn("sourceaddress", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> systemid = createColumn("systemid", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SMPPConfigurationTable, String> password = createColumn("password_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private SMPPConfigurationTable()
    {
        super("smppconfigurations", SMPPConfigurationTable::new);
    }
}