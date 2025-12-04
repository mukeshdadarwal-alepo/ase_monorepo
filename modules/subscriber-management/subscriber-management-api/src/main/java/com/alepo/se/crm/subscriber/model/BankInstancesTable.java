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
 * The table class for the &quot;bankinstances&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see BankInstances
 * @generated
 */
public class BankInstancesTable extends BaseTable<BankInstancesTable>
{

    public static final BankInstancesTable INSTANCE = new BankInstancesTable();
    public final Column<BankInstancesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Long> bankInstanceIndex = createColumn("bankInstanceIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<BankInstancesTable, Long> subscriptionIndex = createColumn("subscriptionIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Long> bankTypeIndex = createColumn("BankTypeIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, String> crmSystemId = createColumn("crmSystemId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Double> balance = createColumn("balance", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Double> accumulatedUsage = createColumn("accumulatedUsage", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Date> startDate = createColumn("startDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Date> validityDate = createColumn("validityDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, String> associatedServices = createColumn("AssociatedServices", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Double> creditLimit = createColumn("CreditLimit", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Double> creditLine = createColumn("creditLine", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Integer> isUnlimitedBank = createColumn("isUnlimitedBank", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Long> subscriptionIdentifierIndex = createColumn("subscriptionIdentifierIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, String> features = createColumn("features", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Double> previousBalance = createColumn("previousBalance", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Double> recurringBalance = createColumn("recurringBalance", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<BankInstancesTable, Double> reservedUnits = createColumn("reservedUnits", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
	public final Column<BankInstancesTable, Integer> priorityLevel = createColumn("priorityLevel", Integer.class,
			Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<BankInstancesTable, Integer> activationStatus = createColumn("activationStatus", Integer.class,
			Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<BankInstancesTable, Integer> validityDays = createColumn("validityTime", Integer.class,
			Types.INTEGER, Column.FLAG_DEFAULT);
	public final Column<BankInstancesTable, Double> originalBal = createColumn("originalBalance", Double.class,
			Types.DOUBLE, Column.FLAG_DEFAULT);
	public final Column<BankInstancesTable, String> pcOfferName = createColumn("OfferName", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);


    private BankInstancesTable()
    {
        super("bankinstances", BankInstancesTable::new);
    }
}