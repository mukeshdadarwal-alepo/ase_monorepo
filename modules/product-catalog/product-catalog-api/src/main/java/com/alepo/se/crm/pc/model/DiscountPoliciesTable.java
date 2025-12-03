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
 * The table class for the &quot;discountpolicies&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see DiscountPolicies
 * @generated
 */
public class DiscountPoliciesTable extends BaseTable<DiscountPoliciesTable>
{

    public static final DiscountPoliciesTable INSTANCE = new DiscountPoliciesTable();
    public final Column<DiscountPoliciesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Long> discountPolicyIndex = createColumn("DiscountPolicyIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<DiscountPoliciesTable, String> discountPolicyName = createColumn("DiscountPolicyName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Boolean> active = createColumn("Active", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Integer> referralCount = createColumn("ReferralCount", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Double> percentDiscount = createColumn("PercentDiscount", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Double> fixedDiscount = createColumn("FixedDiscount", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Integer> minReferralRevenue = createColumn("minReferralRevenue", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Integer> creditGlCode = createColumn("creditGlCode", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, String> promotionOfferId = createColumn("PromotionOfferId", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, String> rule = createColumn("rule", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Boolean> ignoreInvoiceTotal = createColumn("ignoreInvoiceTotal", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Integer> type = createColumn("type", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Integer> noOfRentals = createColumn("NoOfRentals", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, String> offerDetails = createColumn("OfferDetails", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Boolean> prorateFlatDiscount = createColumn("PRORATEFLATDISCOUNT", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Integer> priority = createColumn("priority", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Double> cap = createColumn("cap", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Date> startDate = createColumn("StartDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<DiscountPoliciesTable, Date> endDate = createColumn("EndDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private DiscountPoliciesTable()
    {
        super("discountpolicies", DiscountPoliciesTable::new);
    }
}