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

import java.util.Date;


/**
 * The table class for the &quot;entitylocks&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see EntityLocks
 * @generated
 */
public class EntityLocksTable extends BaseTable<EntityLocksTable>
{

    public static final EntityLocksTable INSTANCE = new EntityLocksTable();
    public final Column<EntityLocksTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<EntityLocksTable, Long> lockIndex = createColumn("lockIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<EntityLocksTable, String> entity = createColumn("entity", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EntityLocksTable, Long> lockID = createColumn("lockID", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<EntityLocksTable, Date> lockTime = createColumn("lockTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<EntityLocksTable, String> lockedBy = createColumn("lockedBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EntityLocksTable, String> lockMode = createColumn("lockMode", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<EntityLocksTable, Date> unlockTime = createColumn("unlockTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private EntityLocksTable()
    {
        super("entitylocks", EntityLocksTable::new);
    }
}