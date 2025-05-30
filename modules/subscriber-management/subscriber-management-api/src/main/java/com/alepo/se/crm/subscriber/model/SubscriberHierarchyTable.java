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
 * The table class for the &quot;userhierarchy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHierarchy
 * @generated
 */
public class SubscriberHierarchyTable extends BaseTable<SubscriberHierarchyTable>
{

    public static final SubscriberHierarchyTable INSTANCE = new SubscriberHierarchyTable();
    public final Column<SubscriberHierarchyTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberHierarchyTable, Long> subscriberIndex = createColumn("subscriberindex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<SubscriberHierarchyTable, String> subscriberId = createColumn("subscriberid", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHierarchyTable, String> subscriberName = createColumn("subscribername", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHierarchyTable, Long> parentSubscriberIndex = createColumn("parentsubscriberindex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<SubscriberHierarchyTable, Long> rootUserIndex = createColumn("rootuserindex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<SubscriberHierarchyTable, Integer> isRoot = createColumn("isroot", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberHierarchyTable, Integer> isParent = createColumn("isparent", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<SubscriberHierarchyTable, Integer> level = createColumn("level", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private SubscriberHierarchyTable()
    {
        super("userhierarchy", SubscriberHierarchyTable::new);
    }
}