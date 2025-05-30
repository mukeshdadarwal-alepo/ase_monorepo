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
 * The table class for the &quot;promotionalOffer&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PromotionalOffer
 * @generated
 */
public class PromotionalOfferTable extends BaseTable<PromotionalOfferTable>
{

    public static final PromotionalOfferTable INSTANCE = new PromotionalOfferTable();
    public final Column<PromotionalOfferTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PromotionalOfferTable, Long> promotionalOfferIndex = createColumn("PromotionalOfferIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<PromotionalOfferTable, String> promotionalOfferName = createColumn("PromotionalOfferName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PromotionalOfferTable, String> offerDescription = createColumn("OfferDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PromotionalOfferTable, Date> offerStartDate = createColumn("OfferStartDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<PromotionalOfferTable, Date> offerEndDate = createColumn("OfferEndDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<PromotionalOfferTable, String> sqlQuery = createColumn("SqlQuery", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PromotionalOfferTable, String> imageName = createColumn("ImageName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PromotionalOfferTable, Integer> priority = createColumn("Priority", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PromotionalOfferTable, String> products = createColumn("Products", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PromotionalOfferTable, Integer> promotionType = createColumn("PromotionType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);


    private PromotionalOfferTable()
    {
        super("promotionalOffer", PromotionalOfferTable::new);
    }
}