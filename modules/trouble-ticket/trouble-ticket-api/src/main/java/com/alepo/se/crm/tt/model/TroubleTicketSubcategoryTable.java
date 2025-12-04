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
package com.alepo.se.crm.tt.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;troubleTicketsubcategory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketSubcategory
 * @generated
 */
public class TroubleTicketSubcategoryTable extends BaseTable<TroubleTicketSubcategoryTable>
{

    public static final TroubleTicketSubcategoryTable INSTANCE = new TroubleTicketSubcategoryTable();
    public final Column<TroubleTicketSubcategoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketSubcategoryTable, Long> ttSubcategoryIndex = createColumn("ttSubcategoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<TroubleTicketSubcategoryTable, String> ttSubcategoryName = createColumn("ttSubcategoryName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketSubcategoryTable, String> ttSubcategoryDescription = createColumn("ttSubcategoryDescription", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketSubcategoryTable, String> ttSubcategoryPriority = createColumn("ttSubcategoryPriority", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketSubcategoryTable, String> ttSubcategorySeverity = createColumn("ttSubcategorySeverity", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketSubcategoryTable, Integer> estimatedHoursToClose = createColumn("estimatedHoursToClose", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketSubcategoryTable, Long> ttCategoryIndex = createColumn("ttCategoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketSubcategoryTable, String> availableFor = createColumn("availableFor", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketSubcategoryTable, String> additionalDetails = createColumn("additionalDetails", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketSubcategoryTable, Boolean> assignToAffiliate = createColumn("assignToAffiliate", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketSubcategoryTable, String> ttApplicableFor = createColumn("ttApplicableFor", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private TroubleTicketSubcategoryTable()
    {
        super("troubleTicketsubcategory", TroubleTicketSubcategoryTable::new);
    }
}