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
 * The table class for the &quot;serviceoptions&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptions
 * @generated
 */
public class ServiceOptionsTable extends BaseTable<ServiceOptionsTable>
{

    public static final ServiceOptionsTable INSTANCE = new ServiceOptionsTable();
    public final Column<ServiceOptionsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Long> serviceOptionIndex = createColumn("ServiceOptionIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ServiceOptionsTable, Integer> serviceIndex = createColumn("ServiceIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Boolean> active = createColumn("Active", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Boolean> autoRenew = createColumn("AutoRenew", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Integer> purchaseOption = createColumn("PurchaseOption", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Integer> purchaseCount = createColumn("PurchaseCount", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Integer> recurringFeeCycle = createColumn("RecurringFeeCycle", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, String> serviceOptionName = createColumn("ServiceOptionName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, String> serviceOptionDisplayName = createColumn("ServiceOptionDisplayName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, String> providesTokens = createColumn("ProvidesTokens", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, String> requiredTokens = createColumn("RequiredTokens", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, String> disallowedTokens = createColumn("DisallowedTokens", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Integer> validityDays = createColumn("validityDays", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Integer> validityHours = createColumn("validityHours", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Integer> expiresAfterCycles = createColumn("expiresAfterCycles", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Boolean> perpetual = createColumn("perpetual", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, String> ratingTokens = createColumn("ratingTokens", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Integer> reactivationAfterDays = createColumn("ReactivationAfterDays", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Date> startDate = createColumn("startDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Date> endDate = createColumn("endDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Boolean> cancelAllowed = createColumn("cancelAllowed", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Integer> cancelAllowedAfterDays = createColumn("cancelAllowedAfterDays", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Boolean> blockAllowed = createColumn("BlockAllowed", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Long> rewardPoint = createColumn("rewardPoint", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Integer> setupFeeInstalmentPeriod = createColumn("SetupFeeInstalmentPeriod", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Integer> taxPolicyIndex = createColumn("TaxPolicyIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, String> currency = createColumn("currency", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Boolean> updateAllowed = createColumn("updateAllowed", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Boolean> driveAccountValidity = createColumn("driveAccountValidity", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Boolean> autoTopUp = createColumn("autoTopUp", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Long> rewardPointsOnRenewal = createColumn("rewardPointsOnRenewal", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Boolean> isPlanLevelTaxApplied = createColumn("ISPLANLEVELTAXAPPLIED", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Boolean> isPlanLevelDiscountApplied = createColumn("ISPLANLEVELDISCOUNTAPPLIED", Boolean.class,
            Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, String> discountPolicyIndexes = createColumn("DISCOUNTPOLICYINDEXES", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ServiceOptionsTable, Integer> commitmentPeriod = createColumn("CommitmentPeriod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private ServiceOptionsTable()
    {
        super("serviceoptions", ServiceOptionsTable::new);
    }
}