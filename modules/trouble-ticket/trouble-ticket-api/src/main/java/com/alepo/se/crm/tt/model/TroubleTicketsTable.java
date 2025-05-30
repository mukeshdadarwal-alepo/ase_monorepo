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
 * The table class for the &quot;troubletickets&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTickets
 * @generated
 */
public class TroubleTicketsTable extends BaseTable<TroubleTicketsTable>
{

    public static final TroubleTicketsTable INSTANCE = new TroubleTicketsTable();
    public final Column<TroubleTicketsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Long> troubleTicketIndex = createColumn("TroubleTicketIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<TroubleTicketsTable, String> troubleTicketType = createColumn("troubleTicketType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> problemDescription = createColumn("ProblemDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> resoultionDescription = createColumn("ResoultionDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> severity = createColumn("severity", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> raisedFor = createColumn("raisedFor", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Date> lastStatusUpdateTime = createColumn("LastStatusUpdateTime", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Date> lastModify = createColumn("LastModify", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> createdBy = createColumn("createdBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Long> ttCategoryIndex = createColumn("ttCategoryIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> ticketOwner = createColumn("ticketOwner", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Integer> priority = createColumn("Priority", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> synopsis = createColumn("Synopsis", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Long> subscriberIndex = createColumn("userIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Long> affiliateIndex = createColumn("affiliateIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Long> mobile = createColumn("mobile", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Integer> masterTicketId = createColumn("MasterTicketId", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Boolean> isMbr = createColumn("IsMbr", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Integer> hierarchyType = createColumn("hierarchyType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Long> ttSubCategoryIndex = createColumn("ttSubCategoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Long> assignedAffiliateIndex = createColumn("assignedAffiliateIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Long> userGroupIndex = createColumn("userGroupIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> internalComments = createColumn("internalComments", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> externalComments = createColumn("externalComments", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> lastUpdatedFromIP = createColumn("lastUpdatedFromIP", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Date> ticketDueDate = createColumn("ticketDueDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, Date> ttCloseDate = createColumn("ttCloseDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> additionalDetails = createColumn("additionalDetails", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField6 = createColumn("CustomField6", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField7 = createColumn("CustomField7", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField8 = createColumn("CustomField8", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField9 = createColumn("CustomField9", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField10 = createColumn("CustomField10", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField11 = createColumn("CustomField11", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField12 = createColumn("CustomField12", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField13 = createColumn("CustomField13", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField14 = createColumn("CustomField14", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField15 = createColumn("CustomField15", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField16 = createColumn("CustomField16", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField17 = createColumn("CustomField17", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField18 = createColumn("CustomField18", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField19 = createColumn("CustomField19", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsTable, String> customField20 = createColumn("CustomField20", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private TroubleTicketsTable()
    {
        super("troubletickets", TroubleTicketsTable::new);
    }
}