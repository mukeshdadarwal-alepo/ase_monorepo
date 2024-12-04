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
package com.alepo.se.crm.rc.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;subscriptions&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Subscriptions
 * @generated
 */
public class SubscriptionsTable extends BaseTable<SubscriptionsTable>
{

    public static final SubscriptionsTable INSTANCE = new SubscriptionsTable();
    public final Column<SubscriptionsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Long> subscriptionIndex = createColumn("subscriptionIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<SubscriptionsTable, String> msisdn = createColumn("msisdn", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> imsi = createColumn("imsi", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> sip_uri = createColumn("sip_uri", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> user_nai = createColumn("user_nai", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> subscriberId = createColumn("subscriberId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> parentAccountId = createColumn("parentAccountId", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> subscriptionCategory = createColumn("subscriptionCategory", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> subscriptionTokens = createColumn("subscriptionTokens", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> ratingTokens = createColumn("ratingTokens", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> priorityTokens = createColumn("priorityTokens", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> emailAddress = createColumn("emailAddress", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> mobile = createColumn("mobile", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> customField1 = createColumn("customField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> customField2 = createColumn("customField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> customField3 = createColumn("customField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> customField4 = createColumn("customField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> customField5 = createColumn("customField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> customField6 = createColumn("customField6", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> customField7 = createColumn("customField7", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> customField8 = createColumn("customField8", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> customField9 = createColumn("customField9", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, String> customField10 = createColumn("customField10", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> customNumField1 = createColumn("customNumField1", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> customNumField2 = createColumn("customNumField2", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> customNumField3 = createColumn("customNumField3", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> customNumField4 = createColumn("customNumField4", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> customNumField5 = createColumn("customNumField5", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> customNumField6 = createColumn("customNumField6", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> customNumField7 = createColumn("customNumField7", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> customNumField8 = createColumn("customNumField8", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> customNumField9 = createColumn("customNumField9", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> customNumField10 = createColumn("customNumField10", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Date> expiryDate = createColumn("expiryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Date> gracePeriodExpiration = createColumn("gracePeriodExpiration", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Date> startDate = createColumn("startDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> barringStatus = createColumn("barringStatus", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Boolean> upbCharge = createColumn("UPBCharge", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SubscriptionsTable, Integer> subscriptionActive = createColumn("subscriptionActive", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private SubscriptionsTable()
    {
        super("subscriptions", SubscriptionsTable::new);
    }
}