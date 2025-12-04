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


/**
 * The table class for the &quot;subscriberrewardpointhistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointHistory
 * @generated
 */
public class SubscriberRewardPointHistoryTable extends BaseTable<SubscriberRewardPointHistoryTable>
{

    public static final SubscriberRewardPointHistoryTable INSTANCE = new SubscriberRewardPointHistoryTable();
    public final Column<SubscriberRewardPointHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberRewardPointHistoryTable, Long> rewardPointHistoryIndex = createColumn("rewardpointhistoryindex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<SubscriberRewardPointHistoryTable, Long> userIndex = createColumn("userindex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberRewardPointHistoryTable, Long> serviceOptionIndex = createColumn("serviceoptionindex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberRewardPointHistoryTable, String> pcOfferName = createColumn("pcoffername", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberRewardPointHistoryTable, String> operationCode = createColumn("operationcode", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberRewardPointHistoryTable, Long> rewardPoints = createColumn("rewardpoints", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private SubscriberRewardPointHistoryTable()
    {
        super("subscriberrewardpointhistory", SubscriberRewardPointHistoryTable::new);
    }
}