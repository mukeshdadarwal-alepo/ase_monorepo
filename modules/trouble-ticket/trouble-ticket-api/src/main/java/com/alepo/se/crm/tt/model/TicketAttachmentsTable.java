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
 * The table class for the &quot;ticketAttachments&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TicketAttachments
 * @generated
 */
public class TicketAttachmentsTable extends BaseTable<TicketAttachmentsTable>
{

    public static final TicketAttachmentsTable INSTANCE = new TicketAttachmentsTable();
    public final Column<TicketAttachmentsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TicketAttachmentsTable, Long> attachmentIndex = createColumn("attachmentIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<TicketAttachmentsTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TicketAttachmentsTable, String> contents = createColumn("Contents", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TicketAttachmentsTable, String> contentType = createColumn("ContentType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TicketAttachmentsTable, Long> contentLength = createColumn("ContentLength", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TicketAttachmentsTable, String> filename = createColumn("FileName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TicketAttachmentsTable, Long> ticketIndex = createColumn("ticketIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TicketAttachmentsTable, Date> createdDate = createColumn("CreatedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<TicketAttachmentsTable, String> createdBy = createColumn("createdBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private TicketAttachmentsTable()
    {
        super("ticketAttachments", TicketAttachmentsTable::new);
    }
}