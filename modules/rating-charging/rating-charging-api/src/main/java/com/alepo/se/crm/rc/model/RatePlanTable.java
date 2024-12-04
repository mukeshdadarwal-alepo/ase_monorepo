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


/**
 * The table class for the &quot;rateplan&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see RatePlan
 * @generated
 */
public class RatePlanTable extends BaseTable<RatePlanTable>
{

    public static final RatePlanTable INSTANCE = new RatePlanTable();
    public final Column<RatePlanTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Long> ratePlanIndex = createColumn("RatePlanIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<RatePlanTable, String> name = createColumn("Name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> ratingGroupIdentifier = createColumn("RatingGroupIdentifier", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> serviceIdentifier = createColumn("ServiceIdentifier", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, String> serviceUnitType = createColumn("ServiceUnitType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Double> quota = createColumn("Quota", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> quotaUnit = createColumn("QuotaUnit", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Double> quotaThreshold = createColumn("QuotaThreshold", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> quotaThresholdUnit = createColumn("QuotaThresholdUnit", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> ratingMethod = createColumn("RatingMethod", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> isActive = createColumn("IsActive", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> balanceexpiryaction = createColumn("Balanceexpiryaction", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> redirectAddressType = createColumn("RedirectAddressType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, String> redirectAddress = createColumn("RedirectAddress", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, String> restrictionFilterRule = createColumn("RestrictionFilterRule", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, String> restrictionFilterID = createColumn("RestrictionFilterID", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> affiliateIndex = createColumn("AffiliateIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Boolean> chargeChild = createColumn("ChargeChild", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Boolean> chargeParent = createColumn("ChargeParent", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> timeQuota = createColumn("TimeQuota", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> timeQuotaThreshold = createColumn("TimeQuotaThreshold", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> volumeQuotaThreshold = createColumn("VolumeQuotaThreshold", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> volumeQuota = createColumn("VolumeQuota", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<RatePlanTable, Integer> isPcrf = createColumn("IsPcrf", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private RatePlanTable()
    {
        super("rateplan", RatePlanTable::new);
    }
}