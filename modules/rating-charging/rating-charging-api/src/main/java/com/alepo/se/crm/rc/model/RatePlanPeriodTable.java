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
 * The table class for the &quot;rateplanperiod&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanPeriod
 * @generated
 */
public class RatePlanPeriodTable extends BaseTable<RatePlanPeriodTable>
{

    public static final RatePlanPeriodTable INSTANCE = new RatePlanPeriodTable();
    public final Column<RatePlanPeriodTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> ratePlanIndex = createColumn("RatePlanIndex", Integer.class, Types.INTEGER,
            Column.FLAG_PRIMARY);
    public final Column<RatePlanPeriodTable, Integer> daysInWeek = createColumn("DaysInWeek", Integer.class, Types.INTEGER, Column.FLAG_PRIMARY);
    public final Column<RatePlanPeriodTable, Integer> startTime = createColumn("StartTime", Integer.class, Types.INTEGER, Column.FLAG_PRIMARY);
    public final Column<RatePlanPeriodTable, Integer> holidayPolicyIndex = createColumn("HolidayPolicyIndex", Integer.class, Types.INTEGER,
            Column.FLAG_PRIMARY);
    public final Column<RatePlanPeriodTable, Float> minuteRatio = createColumn("MinuteRatio", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> timeDeduct = createColumn("TimeDeduct", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Float> transferRatio = createColumn("TransferRatio", Float.class, Types.FLOAT, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> transferDeduct = createColumn("TransferDeduct", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> maxSessLength = createColumn("MaxSessLength", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> zoneRateID = createColumn("ZoneRateID", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> usageSectionCode = createColumn("UsageSectionCode", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Boolean> checkForCredit = createColumn("CheckForCredit", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, String> minuteRatioQuery = createColumn("MinuteRatioQuery", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, String> transferRatioQuery = createColumn("TransferRatioQuery", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Long> policyIndex = createColumn("PolicyIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, String> bankDeduction = createColumn("bankDeduction", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> endTime = createColumn("EndTime", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, String> banksToDeduct = createColumn("BankstoDeduct", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> rateDisplayUnit = createColumn("RateDisplayUnit", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Double> rate = createColumn("Rate", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, String> rateQuery = createColumn("RateQuery", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> ratespecifiedas = createColumn("RateSpecifiedAS", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> pulseUnit = createColumn("PulseUnit", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> enablePulseRating = createColumn("EnablePulseRating", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<RatePlanPeriodTable, Integer> ratePlanPeriodIndex = createColumn("RatePlanPeriodIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private RatePlanPeriodTable()
    {
        super("rateplanperiod", RatePlanPeriodTable::new);
    }
}