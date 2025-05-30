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
 * The table class for the &quot;billingPolicies&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see BillingPolicy
 * @generated
 */
public class BillingPolicyTable extends BaseTable<BillingPolicyTable>
{

    public static final BillingPolicyTable INSTANCE = new BillingPolicyTable();
    public final Column<BillingPolicyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Long> billingPolicyIndex = createColumn("billingPolicyIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<BillingPolicyTable, String> billingPolicyName = createColumn("billingPolicyName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, String> description = createColumn("description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Boolean> isWithdrawn = createColumn("isWithdrawn", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Integer> billingThreshold = createColumn("billingThreshold", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Integer> cycleDuration = createColumn("cycleDuration", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Integer> cyclesBeforeInvoicing = createColumn("cyclesBeforeInvoicing", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Integer> billingAction = createColumn("billingAction", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Long> maxPaymentDebt = createColumn("maxPaymentDebt", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Boolean> isActive = createColumn("isActive", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Integer> cycleDate = createColumn("cycleDate", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Boolean> isBillInAdvance = createColumn("isBillInAdvance", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Boolean> prorateFirstPeriod = createColumn("prorateFirstPeriod", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Boolean> billOnAnniversary = createColumn("billOnAnniversary", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Boolean> isPrepaid = createColumn("isPrepaid", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Integer> taxPolicyIndex = createColumn("taxPolicyIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Boolean> startOnFirstConnect = createColumn("startOnFirstConnect", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Integer> gracePeriodDays = createColumn("gracePeriodDays", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, String> discountPolicyIndexes = createColumn("discountPolicyIndexes", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Integer> maxBalanceThenBill = createColumn("maxBalanceThenBill", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Integer> autoDeleteDays = createColumn("autoDeleteDays", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Integer> newAccountIndex = createColumn("newAccountIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, String> invoiceTemplate = createColumn("invoiceTemplate", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Double> customNumField1 = createColumn("CustomNumField1", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Double> customNumField2 = createColumn("CustomNumField2", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Double> customNumField3 = createColumn("CustomNumField3", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Double> customNumField4 = createColumn("CustomNumField4", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Double> customNumField5 = createColumn("CustomNumField5", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Long> customNumField6 = createColumn("CustomNumField6", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Long> customNumField7 = createColumn("CustomNumField7", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Long> customNumField8 = createColumn("CustomNumField8", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Long> customNumField9 = createColumn("CustomNumField9", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Long> customNumField10 = createColumn("CustomNumField10", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Date> customDate1 = createColumn("customDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Date> customDate2 = createColumn("customDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Date> customDate3 = createColumn("customDate3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Date> customDate4 = createColumn("customDate4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Date> customDate5 = createColumn("customDate5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Long> freezeAccountPolicyIndex = createColumn("FreezeAccountPolicyIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<BillingPolicyTable, Integer> refundRecurringFee = createColumn("RefundRecurringFee", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private BillingPolicyTable()
    {
        super("billingPolicies", BillingPolicyTable::new);
    }
}