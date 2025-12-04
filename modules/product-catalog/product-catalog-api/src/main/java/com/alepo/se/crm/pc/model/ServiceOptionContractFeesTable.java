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
 * The table class for the &quot;serviceOptionContractFees&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionContractFees
 * @generated
 */
public class ServiceOptionContractFeesTable extends BaseTable<ServiceOptionContractFeesTable>
{

    public static final ServiceOptionContractFeesTable INSTANCE = new ServiceOptionContractFeesTable();
    public final Column<ServiceOptionContractFeesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionContractFeesTable, Long> serviceOptionContractFeeIndex = createColumn("ServiceOptionContractFeeIndex",
            Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ServiceOptionContractFeesTable, Long> serviceOptionIndex = createColumn("ServiceOptionIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionContractFeesTable, Long> contractIndex = createColumn("ContractIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionContractFeesTable, Long> feeTypeIndex = createColumn("FeeTypeIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionContractFeesTable, Double> feeAmount = createColumn("FeeAmount", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);


    private ServiceOptionContractFeesTable()
    {
        super("serviceOptionContractFees", ServiceOptionContractFeesTable::new);
    }
}