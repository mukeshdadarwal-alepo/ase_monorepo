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
 * The table class for the &quot;userPromotion&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see UserPromotion
 * @generated
 */
public class UserPromotionTable extends BaseTable<UserPromotionTable>
{

    public static final UserPromotionTable INSTANCE = new UserPromotionTable();
    public final Column<UserPromotionTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<UserPromotionTable, Long> userPromotionIndex = createColumn("UserPromotionIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<UserPromotionTable, Integer> userIndex = createColumn("UserIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<UserPromotionTable, Date> promotionOfferedDate = createColumn("PromotionOfferedDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<UserPromotionTable, Integer> promotionalOfferIndex = createColumn("PromotionalOfferIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<UserPromotionTable, Integer> priority = createColumn("Priority", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<UserPromotionTable, Integer> purchased = createColumn("Purchased", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private UserPromotionTable()
    {
        super("userPromotion", UserPromotionTable::new);
    }
}