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

import java.util.Date;


/**
 * The table class for the &quot;DispatchOrder&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see DispatchOrder
 * @generated
 */
public class DispatchOrderTable extends BaseTable<DispatchOrderTable>
{

    public static final DispatchOrderTable INSTANCE = new DispatchOrderTable();
    public final Column<DispatchOrderTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Long> dispatchOrderIndex = createColumn("DispatchOrderIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<DispatchOrderTable, Date> DispatchDate = createColumn("DispatchDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Long> salesOrderIndex = createColumn("SalesOrderIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, String> customerName = createColumn("customerName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, String> customerMobile = createColumn("customerMobile", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Long> affiliateIndex = createColumn("AffiliateIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Long> SystemUserIndex = createColumn("SystemUserIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Double> taxTotal = createColumn("TaxTotal", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Double> discountTotal = createColumn("DiscountTotal", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Double> costTotal = createColumn("CostTotal", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Double> totalPayable = createColumn("TotalPayable", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Integer> paymentMethod = createColumn("paymentMethod", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, String> downloadFilePath = createColumn("downloadFilePath", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, String> remark = createColumn("remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Integer> glCode = createColumn("glCode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Long> debitedFrom = createColumn("debitedFrom", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, Long> creditedTo = createColumn("creditedTo", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, String> rewardPoints = createColumn("rewardPoints", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<DispatchOrderTable, String> paymentMethodsDetails = createColumn("paymentMethodsDetails", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private DispatchOrderTable()
    {
        super("DispatchOrder", DispatchOrderTable::new);
    }
}