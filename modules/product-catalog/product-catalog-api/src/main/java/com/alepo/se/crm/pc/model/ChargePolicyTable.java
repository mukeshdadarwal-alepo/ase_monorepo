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

import java.util.Date;


/**
 * The table class for the &quot;ChargePolicy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ChargePolicy
 * @generated
 */
public class ChargePolicyTable extends BaseTable<ChargePolicyTable>
{

    public static final ChargePolicyTable INSTANCE = new ChargePolicyTable();
    public final Column<ChargePolicyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Long> chargePolicyIndex = createColumn("chargePolicyIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ChargePolicyTable, Integer> chargeType = createColumn("chargeType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, String> chargePolicyName = createColumn("chargePolicyName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, String> chargePolicyDescription = createColumn("chargePolicyDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Boolean> active = createColumn("active", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Integer> glcode = createColumn("glcode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Double> charge = createColumn("charge", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Integer> taxPolicy = createColumn("taxPolicy", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, String> customField1 = createColumn("customField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, String> customField2 = createColumn("customField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, String> customField3 = createColumn("customField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, String> customField4 = createColumn("customField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, String> customField5 = createColumn("customField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Long> customNumField1 = createColumn("customNumField1", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Long> customNumField2 = createColumn("customNumField2", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Long> customNumField3 = createColumn("customNumField3", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Long> customNumField4 = createColumn("customNumField4", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Long> customNumField5 = createColumn("customNumField5", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Date> customDate1 = createColumn("customDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Date> customDate2 = createColumn("customDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Date> customDate3 = createColumn("customDate3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Date> customDate4 = createColumn("customDate4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ChargePolicyTable, Date> customDate5 = createColumn("customDate5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private ChargePolicyTable()
    {
        super("ChargePolicy", ChargePolicyTable::new);
    }
}