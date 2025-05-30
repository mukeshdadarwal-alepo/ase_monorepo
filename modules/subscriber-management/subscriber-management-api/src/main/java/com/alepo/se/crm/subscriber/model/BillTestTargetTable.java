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

import java.util.Date;


/**
 * The table class for the &quot;billTestTarget&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see BillTestTarget
 * @generated
 */
public class BillTestTargetTable extends BaseTable<BillTestTargetTable>
{

    public static final BillTestTargetTable INSTANCE = new BillTestTargetTable();
    public final Column<BillTestTargetTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Long> billTestTargetIndex = createColumn("billTestTargetIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<BillTestTargetTable, String> billTestTargetName = createColumn("billTestTargetName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, String> billTestTargetDescription = createColumn("billTestTargetDescription", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Date> createdDate = createColumn("createdDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, String> createdBy = createColumn("createdBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Date> updatedDate = createColumn("updatedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, String> updatedBy = createColumn("updatedBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, String> customfield1 = createColumn("customfield1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, String> customfield2 = createColumn("customfield2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, String> customfield3 = createColumn("customfield3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, String> customfield4 = createColumn("customfield4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, String> customfield5 = createColumn("customfield5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Long> customNumField1 = createColumn("customNumField1", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Long> customNumField2 = createColumn("customNumField2", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Long> customNumField3 = createColumn("customNumField3", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Long> customNumField4 = createColumn("customNumField4", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Long> customNumField5 = createColumn("customNumField5", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Date> customDate1 = createColumn("customDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Date> customDate2 = createColumn("customDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Date> customDate3 = createColumn("customDate3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Date> customDate4 = createColumn("customDate4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillTestTargetTable, Date> customDate5 = createColumn("customDate5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private BillTestTargetTable()
    {
        super("billTestTarget", BillTestTargetTable::new);
    }
}