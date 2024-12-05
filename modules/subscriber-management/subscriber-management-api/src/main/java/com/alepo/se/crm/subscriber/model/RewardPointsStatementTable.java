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
 * The table class for the &quot;rewardPointsStatement&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointsStatement
 * @generated
 */
public class RewardPointsStatementTable extends BaseTable<RewardPointsStatementTable>
{

    public static final RewardPointsStatementTable INSTANCE = new RewardPointsStatementTable();
    public final Column<RewardPointsStatementTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RewardPointsStatementTable, Long> historyIndex = createColumn("historyIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<RewardPointsStatementTable, Long> subscriberIndex = createColumn("subscriberIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<RewardPointsStatementTable, Long> transactionValue = createColumn("transactionValue", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<RewardPointsStatementTable, String> transactionType = createColumn("transactionType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<RewardPointsStatementTable, Long> operationsEventIndex = createColumn("operationsEventIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<RewardPointsStatementTable, String> offerName = createColumn("offerName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RewardPointsStatementTable, Date> transactionDate = createColumn("transactionDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<RewardPointsStatementTable, Date> expiryDate = createColumn("expiryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<RewardPointsStatementTable, String> performedBy = createColumn("performedBy", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<RewardPointsStatementTable, String> comments = createColumn("comments", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RewardPointsStatementTable, Long> paymentNumber = createColumn("PaymentNumber", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private RewardPointsStatementTable()
    {
        super("rewardPointsStatement", RewardPointsStatementTable::new);
    }
}