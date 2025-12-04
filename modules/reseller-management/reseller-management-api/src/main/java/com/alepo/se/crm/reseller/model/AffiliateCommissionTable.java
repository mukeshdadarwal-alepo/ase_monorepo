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
package com.alepo.se.crm.reseller.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;AffiliateCommission&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateCommission
 * @generated
 */
public class AffiliateCommissionTable extends BaseTable<AffiliateCommissionTable>
{

    public static final AffiliateCommissionTable INSTANCE = new AffiliateCommissionTable();
    public final Column<AffiliateCommissionTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliateCommissionTable, Long> affiliateCommissionIndex = createColumn("AffiliateCommissionIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<AffiliateCommissionTable, Integer> affiliateUserIndex = createColumn("AffiliateUserIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<AffiliateCommissionTable, Integer> billIndex = createColumn("BillIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<AffiliateCommissionTable, Integer> userIndex = createColumn("UserIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<AffiliateCommissionTable, Float> commissionAmount = createColumn("CommissionAmount", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<AffiliateCommissionTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AffiliateCommissionTable, Integer> commissionPer = createColumn("CommissionPer", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<AffiliateCommissionTable, Integer> locationId = createColumn("locationId", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private AffiliateCommissionTable()
    {
        super("AffiliateCommission", AffiliateCommissionTable::new);
    }
}