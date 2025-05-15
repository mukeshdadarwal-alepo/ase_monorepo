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
package com.alepo.se.crm.archive.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;usershistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHistory
 * @generated
 */
public class SubscriberHistoryTable extends BaseTable<SubscriberHistoryTable>
{

    public static final SubscriberHistoryTable INSTANCE = new SubscriberHistoryTable();
    public final Column<SubscriberHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> historyDate = createColumn("HistoryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Long> userIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<SubscriberHistoryTable, String> userId = createColumn("UserId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> password = createColumn("Password", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> startDate = createColumn("StartDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> expiryDate = createColumn("ExpiryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> suspendDate = createColumn("SuspendDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Boolean> userActive = createColumn("UserActive", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> referralDiscountProcessed = createColumn("ReferralDiscountProcessed", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> billingPolicyIndex = createColumn("BillingPolicyIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Float> userPaymentBalance = createColumn("UserPaymentBalance", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Boolean> lockout = createColumn("Lockout", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> lockoutTime = createColumn("LockoutTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> lockoutCount = createColumn("LockoutCount", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> gracePeriodExpiration = createColumn("GracePeriodExpiration", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> gracePeriodDays = createColumn("GracePeriodDays", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> referralCount = createColumn("ReferralCount", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> referredByUserIndex = createColumn("ReferredByUserIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> billingCycle = createColumn("BillingCycle", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> planIndex = createColumn("PlanIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> depositPaid = createColumn("DepositPaid", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> oldPlanIndex = createColumn("OldPlanIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> passwordEncryptionMethod = createColumn("PasswordEncryptionMethod", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> usertokens = createColumn("Usertokens", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Boolean> enableSelfCare = createColumn("enableSelfCare", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Boolean> forceChangePassword = createColumn("forceChangePassword", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> suspensionEndDate = createColumn("SuspensionEndDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> hotLineStatus = createColumn("HotLineStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> barringStatus = createColumn("BarringStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> balanceTriggerThresholdsDn = createColumn("BalanceTriggerThresholdsDn", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> customNumField1 = createColumn("CustomNumField1", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> customNumField2 = createColumn("CustomNumField2", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> customNumField3 = createColumn("CustomNumField3", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> customNumField4 = createColumn("CustomNumField4", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> customNumField5 = createColumn("CustomNumField5", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> lastModify = createColumn("LastModify", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> lastLoginTime = createColumn("LastLoginTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> firstLogon = createColumn("FirstLogon", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> customField6 = createColumn("CustomField6", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> customField7 = createColumn("CustomField7", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> customField8 = createColumn("CustomField8", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> customField9 = createColumn("CustomField9", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> customField10 = createColumn("CustomField10", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> customDate1 = createColumn("CustomDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> customDate2 = createColumn("CustomDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> ratingTokens = createColumn("RatingTokens", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> discountPolicyIndex = createColumn("DiscountPolicyIndex", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> accountStatus = createColumn("AccountStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> accountStatusDate = createColumn("AccountStatusDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> firstActivationDate = createColumn("FirstActivationDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> location = createColumn("Location", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Double> prorateCoefficient = createColumn("ProrateCoefficient", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> paymentType = createColumn("PaymentType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Long> maxDebt = createColumn("MaxDebt", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> lockOutReason = createColumn("LockOutReason", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Long> contractIndex = createColumn("ContractIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> purchaseContractDate = createColumn("PurchaseContractDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Long> dunningActionStatus = createColumn("DunningActionStatus", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> pin = createColumn("pin", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> deviceToken = createColumn("deviceToken", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> pushNotificationToken = createColumn("PushNotificationToken", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Boolean> itemizedBill = createColumn("itemizedBill", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Long> mauticId = createColumn("MauticId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> referralBonusNotification = createColumn("ReferralBonusNotification", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, String> AutoTopAssociatedServiceOption = createColumn("AutoTopAssociatedServiceOption", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> AutoTopup = createColumn("AutoTopup", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> frequencyPeriod = createColumn("FrequencyPeriod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Integer> frequency = createColumn("Frequency", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Date> nextUpcomingTopupDate = createColumn("NextUpcomingTopupDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHistoryTable, Boolean> isAffiliate = createColumn("isAffiliate", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);


    private SubscriberHistoryTable()
    {
        super("usershistory", SubscriberHistoryTable::new);
    }
}