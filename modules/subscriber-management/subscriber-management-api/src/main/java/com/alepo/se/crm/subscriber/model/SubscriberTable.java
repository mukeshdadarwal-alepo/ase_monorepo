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
 * The table class for the &quot;users&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Subscriber
 * @generated
 */
public class SubscriberTable extends BaseTable<SubscriberTable>
{

    public static final SubscriberTable INSTANCE = new SubscriberTable();
    public final Column<SubscriberTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Long> subscriberIndex = createColumn("UserIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<SubscriberTable, String> subscriberId = createColumn("UserId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> location = createColumn("Location", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> encryptedPassword = createColumn("Password", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> expiryDate = createColumn("ExpiryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> startDate = createColumn("StartDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> suspendDate = createColumn("SuspendDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Boolean> userActive = createColumn("UserActive", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Long> billingPolicyIndex = createColumn("BillingPolicyIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Double> userPaymentBalance = createColumn("UserPaymentBalance", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Boolean> lockout = createColumn("Lockout", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> lockoutTime = createColumn("LockoutTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> lockoutCount = createColumn("LockoutCount", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> gracePeriodExpiration = createColumn("GracePeriodExpiration", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> gracePeriodDays = createColumn("GracePeriodDays", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> referralCount = createColumn("ReferralCount", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> referredByUserIndex = createColumn("ReferredByUserIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> billingCycle = createColumn("BillingCycle", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Long> PIndex = createColumn("PlanIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Double> depositPaid = createColumn("DepositPaid", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Long> oldPlanIndex = createColumn("OldPlanIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> passwordEncryptionMethod = createColumn("PasswordEncryptionMethod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Boolean> enableSelfCare = createColumn("enableSelfCare", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Boolean> forceChangePassword = createColumn("forceChangePassword", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Boolean> itemizedBill = createColumn("itemizedBill", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> barringStatus = createColumn("BarringStatus", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> suspensionEnd = createColumn("SuspensionEndDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> usertokens = createColumn("Usertokens", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> hotLineStatus = createColumn("HotLineStatus", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> dunningActionStatus = createColumn("DunningActionStatus", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> balanceTriggerThresholdsDn = createColumn("BalanceTriggerThresholdsDn", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> customField6 = createColumn("CustomField6", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> customField7 = createColumn("CustomField7", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> customField8 = createColumn("CustomField8", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> customField9 = createColumn("CustomField9", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> customField10 = createColumn("CustomField10", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Double> customNumField1 = createColumn("CustomNumField1", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Double> customNumField2 = createColumn("CustomNumField2", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Double> customNumField3 = createColumn("CustomNumField3", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Double> customNumField4 = createColumn("CustomNumField4", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Double> customNumField5 = createColumn("CustomNumField5", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> lastModify = createColumn("LastModify", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> firstLogon = createColumn("FirstLogon", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> lastLoginTime = createColumn("LastLoginTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> ratingTokens = createColumn("RatingTokens", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> discountPolicyIndex = createColumn("DiscountPolicyIndex", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> accountStatus = createColumn("AccountStatus", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> accountStatusDate = createColumn("AccountStatusDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> firstActivationDate = createColumn("FirstActivationDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Double> prorateCoefficient = createColumn("ProrateCoefficient", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Long> maxDebt = createColumn("MaxDebt", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> paymentType = createColumn("PaymentType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> lockOutReason = createColumn("LockOutReason", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Long> contractIndex = createColumn("ContractIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> purchaseContractDate = createColumn("PurchaseContractDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> pin = createColumn("pin", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> deviceToken = createColumn("deviceToken", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> pushNotificationToken = createColumn("PushNotificationToken", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Long> mauticId = createColumn("MauticId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> referralBonusNotification = createColumn("ReferralBonusNotification", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> AutoTopup = createColumn("AutoTopup", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, String> AutoTopAssociatedServiceOption = createColumn("AutoTopAssociatedServiceOption", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> frequencyPeriod = createColumn("FrequencyPeriod", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> frequency = createColumn("Frequency", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> nextUpcomingTopupDate = createColumn("NextUpcomingTopupDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Boolean> isAffiliate = createColumn("isAffiliate", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> CustomDate1 = createColumn("CustomDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Date> CustomDate2 = createColumn("CustomDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberTable, Integer> referralDiscountProcessed = createColumn("ReferralDiscountProcessed", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private SubscriberTable()
    {
        super("users", SubscriberTable::new);
    }
}