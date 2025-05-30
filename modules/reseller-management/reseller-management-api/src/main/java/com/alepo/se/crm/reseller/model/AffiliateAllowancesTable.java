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
 * The table class for the &quot;affiliateAllowances&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateAllowances
 * @generated
 */
public class AffiliateAllowancesTable extends BaseTable<AffiliateAllowancesTable>
{

    public static final AffiliateAllowancesTable INSTANCE = new AffiliateAllowancesTable();
    public final Column<AffiliateAllowancesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, Long> bankInstanceIndex = createColumn("bankInstanceIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<AffiliateAllowancesTable, Long> affiliateIndex = createColumn("affiliateIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, Long> bankTypeIndex = createColumn("bankTypeIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, Double> balance = createColumn("balance", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, Date> startDate = createColumn("startDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, Date> validityDate = createColumn("validityDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, Double> creditLimit = createColumn("creditLimit", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, Boolean> isUnlimitedBank = createColumn("isUnlimitedBank", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, String> customInfo1 = createColumn("customInfo1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, String> customInfo2 = createColumn("customInfo2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, String> customInfo3 = createColumn("customInfo3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, String> customInfo4 = createColumn("customInfo4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, Long> customNumField1 = createColumn("customNumField1", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AffiliateAllowancesTable, Long> customNumField2 = createColumn("customNumField2", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private AffiliateAllowancesTable()
    {
        super("affiliateAllowances", AffiliateAllowancesTable::new);
    }
}