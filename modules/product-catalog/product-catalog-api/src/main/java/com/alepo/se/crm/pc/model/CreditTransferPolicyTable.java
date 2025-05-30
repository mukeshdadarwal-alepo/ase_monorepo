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
 * The table class for the &quot;creditTransferPolicy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferPolicy
 * @generated
 */
public class CreditTransferPolicyTable extends BaseTable<CreditTransferPolicyTable>
{

    public static final CreditTransferPolicyTable INSTANCE = new CreditTransferPolicyTable();
    public final Column<CreditTransferPolicyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, Long> creditTransferPolicyIndex = createColumn("CreditTransferPolicyIndex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<CreditTransferPolicyTable, String> policyName = createColumn("PolicyName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, String> allowedPlanIndex = createColumn("AllowedPlanIndex", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, String> destPlanIndex = createColumn("DestPlanIndex", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, String> allowedTransfer = createColumn("AllowedTransfer", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, String> dataCommissionUnit = createColumn("DataCommissionUnit", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, Double> chargeAmount = createColumn("chargeAmount", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, Double> dataCommission = createColumn("dataCommission", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, Integer> chargeAmountType = createColumn("ChargeAmountType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, Integer> dataCommissionType = createColumn("DataCommissionType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, Date> startDate = createColumn("startDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, Date> endDate = createColumn("endDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<CreditTransferPolicyTable, String> description = createColumn("Description", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private CreditTransferPolicyTable()
    {
        super("creditTransferPolicy", CreditTransferPolicyTable::new);
    }
}