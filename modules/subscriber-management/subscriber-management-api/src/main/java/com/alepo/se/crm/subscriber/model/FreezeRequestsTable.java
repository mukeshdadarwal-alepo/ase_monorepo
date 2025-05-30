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
 * The table class for the &quot;freezeRequests&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see FreezeRequests
 * @generated
 */
public class FreezeRequestsTable extends BaseTable<FreezeRequestsTable>
{

    public static final FreezeRequestsTable INSTANCE = new FreezeRequestsTable();
    public final Column<FreezeRequestsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<FreezeRequestsTable, Long> freezeRequestIndex = createColumn("FreezeRequestIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<FreezeRequestsTable, Long> subscriberIndex = createColumn("SubscriberIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<FreezeRequestsTable, Date> freezeRequestDate = createColumn("FreezeRequestDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<FreezeRequestsTable, Date> startFreezeDate = createColumn("StartFreezeDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<FreezeRequestsTable, Date> endFreezeDate = createColumn("EndFreezeDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<FreezeRequestsTable, Date> unFreezeRequestDate = createColumn("UnFreezeRequestDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<FreezeRequestsTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<FreezeRequestsTable, Double> processingFee = createColumn("ProcessingFee", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<FreezeRequestsTable, String> operationComments = createColumn("operationComments", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<FreezeRequestsTable, String> unFreezeComments = createColumn("unFreezeComments", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<FreezeRequestsTable, String> responseCode = createColumn("ResponseCode", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<FreezeRequestsTable, String> responseMessage = createColumn("ResponseMessage", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private FreezeRequestsTable()
    {
        super("freezeRequests", FreezeRequestsTable::new);
    }
}