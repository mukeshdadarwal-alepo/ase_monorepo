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
package com.alepo.se.extension.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;announcement&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Announcement
 * @generated
 */
public class AnnouncementTable extends BaseTable<AnnouncementTable>
{

    public static final AnnouncementTable INSTANCE = new AnnouncementTable();
    public final Column<AnnouncementTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AnnouncementTable, Long> announcementId = createColumn("AnnouncementId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<AnnouncementTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AnnouncementTable, Date> modifyDate = createColumn("ModifyDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AnnouncementTable, Date> displayStartDate = createColumn("DisplayStartDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AnnouncementTable, Date> displayExpirationDate = createColumn("DisplayExpirationDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AnnouncementTable, String> liferayRoleId = createColumn("LiferayRoleId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AnnouncementTable, String> creatorId = createColumn("CreatorId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AnnouncementTable, String> content = createColumn("Content", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AnnouncementTable, String> category = createColumn("Category", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AnnouncementTable, String> priority = createColumn("Priority", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AnnouncementTable, Boolean> isDeleted = createColumn("IsDeleted", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);


    private AnnouncementTable()
    {
        super("announcement", AnnouncementTable::new);
    }
}