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
 * The table class for the &quot;billingstatistics&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see BillingStatistics
 * @generated
 */
public class BillingStatisticsTable extends BaseTable<BillingStatisticsTable>
{

    public static final BillingStatisticsTable INSTANCE = new BillingStatisticsTable();
    public final Column<BillingStatisticsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillingStatisticsTable, Long> billingStatisticsIndex = createColumn("billingstatisticsindex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<BillingStatisticsTable, Date> actionDate = createColumn("actiondate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillingStatisticsTable, Date> startTime = createColumn("starttime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillingStatisticsTable, Date> endTime = createColumn("endtime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillingStatisticsTable, String> status = createColumn("status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillingStatisticsTable, Long> totalNoOfUsersPicked = createColumn("totalnoofuserspicked", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<BillingStatisticsTable, Long> totalNoOfUsersProcessed = createColumn("totalnoofusersprocessed", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<BillingStatisticsTable, Long> noOfUsersBilledSuccessfully = createColumn("noofusersbilledsuccessfully", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillingStatisticsTable, Long> noOfUsersFailed = createColumn("noofusersfailed", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<BillingStatisticsTable, Long> noOfInvoices = createColumn("noofinvoices", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillingStatisticsTable, Long> duration = createColumn("duration", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);


    private BillingStatisticsTable()
    {
        super("billingstatistics", BillingStatisticsTable::new);
    }
}