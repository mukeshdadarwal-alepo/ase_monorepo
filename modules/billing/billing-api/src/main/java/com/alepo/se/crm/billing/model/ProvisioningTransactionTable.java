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
 * The table class for the &quot;provisioningtransactions&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTransaction
 * @generated
 */
public class ProvisioningTransactionTable extends BaseTable<ProvisioningTransactionTable>
{

    public static final ProvisioningTransactionTable INSTANCE = new ProvisioningTransactionTable();
    public final Column<ProvisioningTransactionTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTransactionTable, Long> provisioningTransactionIndex = createColumn("provisioningTransactionIndex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ProvisioningTransactionTable, Date> createDate = createColumn("createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTransactionTable, Long> billIndex = createColumn("billIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTransactionTable, String> operationName = createColumn("OperationName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningTransactionTable, Long> serviceTransactionIndex = createColumn("serviceTransactionIndex", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ProvisioningTransactionTable, Long> subscriberIndex = createColumn("SubscriberIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningTransactionTable, Long> serviceOptionIndex = createColumn("serviceOptionIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningTransactionTable, String> serviceOptionName = createColumn("serviceOptionName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ProvisioningTransactionTable, String> serviceIndex = createColumn("serviceIndex", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private ProvisioningTransactionTable()
    {
        super("provisioningtransactions", ProvisioningTransactionTable::new);
    }
}