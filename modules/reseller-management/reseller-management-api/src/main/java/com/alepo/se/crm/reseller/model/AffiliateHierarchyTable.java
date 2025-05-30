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
package com.alepo.se.crm.reseller.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;affiliateHierarchy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateHierarchy
 * @generated
 */
public class AffiliateHierarchyTable extends BaseTable<AffiliateHierarchyTable>
{

    public static final AffiliateHierarchyTable INSTANCE = new AffiliateHierarchyTable();
    public final Column<AffiliateHierarchyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliateHierarchyTable, Long> affiliateIndex = createColumn("affiliateIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<AffiliateHierarchyTable, String> affiliateName = createColumn("affiliateName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AffiliateHierarchyTable, Long> parentAffiliateIndex = createColumn("parentAffiliateIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AffiliateHierarchyTable, Long> rootParent = createColumn("rootParent", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliateHierarchyTable, Boolean> isRoot = createColumn("isRoot", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<AffiliateHierarchyTable, Integer> noOfChildAllowed = createColumn("noOfChildAllowed", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<AffiliateHierarchyTable, Integer> level = createColumn("level", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<AffiliateHierarchyTable, String> childHierarchyData = createColumn("childHierarchyData", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private AffiliateHierarchyTable()
    {
        super("affiliateHierarchy", AffiliateHierarchyTable::new);
    }
}