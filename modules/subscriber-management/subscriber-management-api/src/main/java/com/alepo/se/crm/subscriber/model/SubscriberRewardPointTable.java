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
 * The table class for the &quot;subscriberRewardPoints&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPoint
 * @generated
 */
public class SubscriberRewardPointTable extends BaseTable<SubscriberRewardPointTable>
{

    public static final SubscriberRewardPointTable INSTANCE = new SubscriberRewardPointTable();
    public final Column<SubscriberRewardPointTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberRewardPointTable, Long> rewardPointIndex = createColumn("rewardPointIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<SubscriberRewardPointTable, Long> subscriberIndex = createColumn("userIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberRewardPointTable, Date> earnedDate = createColumn("earnedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberRewardPointTable, Date> expiryDate = createColumn("expiryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<SubscriberRewardPointTable, Long> rewardPoint = createColumn("rewardPoint", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberRewardPointTable, Boolean> expired = createColumn("expired", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);


    private SubscriberRewardPointTable()
    {
        super("subscriberRewardPoints", SubscriberRewardPointTable::new);
    }
}