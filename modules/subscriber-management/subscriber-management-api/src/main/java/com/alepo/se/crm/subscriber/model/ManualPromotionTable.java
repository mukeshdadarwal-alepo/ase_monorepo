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
 * The table class for the &quot;manualPromotion&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see ManualPromotion
 * @generated
 */
public class ManualPromotionTable extends BaseTable<ManualPromotionTable>
{

    public static final ManualPromotionTable INSTANCE = new ManualPromotionTable();
    public final Column<ManualPromotionTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ManualPromotionTable, Long> manualPromotionIndex = createColumn("ManualPromotionIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<ManualPromotionTable, Integer> userIndex = createColumn("UserIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ManualPromotionTable, Integer> promotionalOfferIndex = createColumn("PromotionalOfferIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<ManualPromotionTable, Integer> offerGivenBy = createColumn("OfferGivenBy", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ManualPromotionTable, Date> offerGivenDate = createColumn("OfferGivenDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private ManualPromotionTable()
    {
        super("manualPromotion", ManualPromotionTable::new);
    }
}