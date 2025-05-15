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
 * The table class for the &quot;serviceOptionsFees&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsFees
 * @generated
 */
public class ServiceOptionsFeesTable extends BaseTable<ServiceOptionsFeesTable>
{

    public static final ServiceOptionsFeesTable INSTANCE = new ServiceOptionsFeesTable();
    public final Column<ServiceOptionsFeesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsFeesTable, Long> serviceOptionFeeIndex = createColumn("ServiceOptionFeeIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ServiceOptionsFeesTable, Long> serviceOptionIndex = createColumn("ServiceOptionIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsFeesTable, Long> feeTypeIndex = createColumn("FeeTypeIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsFeesTable, Boolean> feeType = createColumn("FeeType", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsFeesTable, Double> feeAmount = createColumn("FeeAmount", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsFeesTable, String> referenceColumn = createColumn("ReferenceColumn", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsFeesTable, Double> feeMultiplier = createColumn("FeeMultiplier", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsFeesTable, Integer> feeCategory = createColumn("FeeCategory", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private ServiceOptionsFeesTable()
    {
        super("serviceOptionsFees", ServiceOptionsFeesTable::new);
    }
}