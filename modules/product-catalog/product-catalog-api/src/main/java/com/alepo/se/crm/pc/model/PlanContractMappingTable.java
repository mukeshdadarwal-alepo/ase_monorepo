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
 * The table class for the &quot;planContractMapping&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PlanContractMapping
 * @generated
 */
public class PlanContractMappingTable extends BaseTable<PlanContractMappingTable>
{

    public static final PlanContractMappingTable INSTANCE = new PlanContractMappingTable();
    public final Column<PlanContractMappingTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PlanContractMappingTable, Long> planContractMappingIndex = createColumn("PlanContractMappingIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<PlanContractMappingTable, Long> planIndex = createColumn("PlanIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PlanContractMappingTable, Long> contractIndex = createColumn("ContractIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);


    private PlanContractMappingTable()
    {
        super("planContractMapping", PlanContractMappingTable::new);
    }
}