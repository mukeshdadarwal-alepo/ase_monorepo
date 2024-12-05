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
 * The table class for the &quot;blogs&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberAccount
 * @generated
 */
public class SubscriberAccountTable extends BaseTable<SubscriberAccountTable>
{

    public static final SubscriberAccountTable INSTANCE = new SubscriberAccountTable();
    public final Column<SubscriberAccountTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, Long> accountIndex = createColumn("BlogIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<SubscriberAccountTable, Long> subscriberIndex = createColumn("CNF1", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, Integer> status = createColumn("CNF2", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, Long> encryptionMethod = createColumn("CNF3", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, Integer> directDebitDays = createColumn("CNF4", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, Long> CNF5 = createColumn("CNF5", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, Date> createDate = createColumn("DF1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, Date> modifiedDate = createColumn("DF2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, Date> DF3 = createColumn("DF3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, Date> DF4 = createColumn("DF4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, Date> DF5 = createColumn("DF5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedAccountHoldersName = createColumn("CF1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedAccountNumber = createColumn("CF2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedBankName = createColumn("CF3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedBranchCode = createColumn("CF4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedBranchAddress = createColumn("CF5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedAccountType = createColumn("CF6", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedCustomField7 = createColumn("CF7", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedCustomField8 = createColumn("CF8", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedCustomField9 = createColumn("CF9", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedCustomField10 = createColumn("CF10", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedCustomField11 = createColumn("CF11", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedCustomField12 = createColumn("CF12", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedCustomField13 = createColumn("CF13", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedCustomField14 = createColumn("CF14", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberAccountTable, String> encryptedCustomField15 = createColumn("CF15", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private SubscriberAccountTable()
    {
        super("blogs", SubscriberAccountTable::new);
    }
}