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
package com.alepo.se.crm.inventory.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;stockTransferPolicy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicy
 * @generated
 */
public class StockTransferPolicyTable extends BaseTable<StockTransferPolicyTable>
{

    public static final StockTransferPolicyTable INSTANCE = new StockTransferPolicyTable();
    public final Column<StockTransferPolicyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyTable, Long> policyIndex = createColumn("policyIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<StockTransferPolicyTable, Long> affiliateIndex = createColumn("affiliateIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyTable, String> description = createColumn("description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyTable, String> tags = createColumn("tags", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyTable, String> stockTransferPolicyName = createColumn("stockTransferPolicyname", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyTable, Boolean> allowOutsideHierarchy = createColumn("allowOutsideHierarchy", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyTable, Boolean> allowExternalToInternalTransfers = createColumn("allowExternalToInternalTransfers",
            Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<StockTransferPolicyTable, Boolean> allowTransfersUpwardsInHierarchy = createColumn("allowTransfersUpwardsInHierarchy",
            Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);


    private StockTransferPolicyTable()
    {
        super("stockTransferPolicy", StockTransferPolicyTable::new);
    }
}