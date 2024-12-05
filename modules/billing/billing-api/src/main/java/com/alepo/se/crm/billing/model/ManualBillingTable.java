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
package com.alepo.se.crm.billing.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;manualbilling&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ManualBilling
 * @generated
 */
public class ManualBillingTable extends BaseTable<ManualBillingTable>
{

    public static final ManualBillingTable INSTANCE = new ManualBillingTable();
    public final Column<ManualBillingTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ManualBillingTable, Long> manualBillingIndex = createColumn("ManualBillingIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ManualBillingTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ManualBillingTable, Integer> type = createColumn("Type", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ManualBillingTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ManualBillingTable, Long> creator = createColumn("Creator", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ManualBillingTable, Float> charge = createColumn("Charge", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<ManualBillingTable, String> remark = createColumn("Remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ManualBillingTable, Integer> chargeGlCode = createColumn("ChargeGLCode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ManualBillingTable, Integer> chargePolicyIndex = createColumn("ChargePolicyIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ManualBillingTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ManualBillingTable, String> info1 = createColumn("Info1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ManualBillingTable, String> info2 = createColumn("Info2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private ManualBillingTable()
    {
        super("manualbilling", ManualBillingTable::new);
    }
}