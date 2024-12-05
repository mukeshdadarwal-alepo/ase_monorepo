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
 * The table class for the &quot;airtimereversals&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeReversals
 * @generated
 */
public class AirtimeReversalsTable extends BaseTable<AirtimeReversalsTable>
{

    public static final AirtimeReversalsTable INSTANCE = new AirtimeReversalsTable();
    public final Column<AirtimeReversalsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, Long> airtimeReversalIndex = createColumn("AIRTIMEREVERSALINDEX", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<AirtimeReversalsTable, Long> salesOrderIndex = createColumn("SALESORDERINDEX", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, Long> dispatchOrderDetailIndex = createColumn("DISPATCHORDERDETAILINDEX", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, Long> affiliateIndex = createColumn("AFFILIATEINDEX", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, Long> systemUserIndex = createColumn("SYSTEMUSERINDEX", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, String> serialNumber = createColumn("SERIALNUMBER", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, Date> transactionDate = createColumn("TRANSACTIONDATE", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, String> comments = createColumn("COMMENTS", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, Long> debitedFrom = createColumn("DebitedFrom", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, Long> creditedTo = createColumn("CreditedTo", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, Integer> glCode = createColumn("glCode", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, String> remark = createColumn("remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AirtimeReversalsTable, String> rewardPoints = createColumn("rewardPoints", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private AirtimeReversalsTable()
    {
        super("airtimereversals", AirtimeReversalsTable::new);
    }
}