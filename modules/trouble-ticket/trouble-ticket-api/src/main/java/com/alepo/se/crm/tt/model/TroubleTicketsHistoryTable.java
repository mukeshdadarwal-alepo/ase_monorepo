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
 * The table class for the &quot;troubleticketshistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketsHistory
 * @generated
 */
public class TroubleTicketsHistoryTable extends BaseTable<TroubleTicketsHistoryTable>
{

    public static final TroubleTicketsHistoryTable INSTANCE = new TroubleTicketsHistoryTable();
    public final Column<TroubleTicketsHistoryTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Long> troubleTicketIndex = createColumn("TroubleTicketIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<TroubleTicketsHistoryTable, String> troubleTicketType = createColumn("troubleTicketType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Date> historyDate = createColumn("HistoryDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> updatedBy = createColumn("operator", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> problemDescription = createColumn("ProblemDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> resoultionDescription = createColumn("ResoultionDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> severity = createColumn("severity", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> raisedFor = createColumn("raisedFor", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Date> lastStatusUpdateTime = createColumn("LastStatusUpdateTime", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> createdBy = createColumn("createdBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Long> ttCategoryIndex = createColumn("ttCategoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Long> ttSubCategoryIndex = createColumn("ttSubCategoryIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> ticketOwner = createColumn("ticketOwner", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Integer> priority = createColumn("Priority", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> synopsis = createColumn("Synopsis", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Long> subscriberIndex = createColumn("userIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Long> affiliateIndex = createColumn("affiliateIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Long> mobile = createColumn("mobile", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Integer> masterTicketId = createColumn("MasterTicketId", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Long> assignedAffiliateIndex = createColumn("assignedAffiliateIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Long> userGroupIndex = createColumn("userGroupIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> internalComments = createColumn("internalComments", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> externalComments = createColumn("externalComments", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> lastUpdatedFromIP = createColumn("lastUpdatedFromIP", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Date> ticketDueDate = createColumn("ticketDueDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Date> ttCloseDate = createColumn("ttCloseDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, Date> lastModify = createColumn("LastModify", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> additionalDetails = createColumn("additionalDetails", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField6 = createColumn("CustomField6", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField7 = createColumn("CustomField7", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField8 = createColumn("CustomField8", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField9 = createColumn("CustomField9", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField10 = createColumn("CustomField10", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField11 = createColumn("CustomField11", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField12 = createColumn("CustomField12", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField13 = createColumn("CustomField13", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField14 = createColumn("CustomField14", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField15 = createColumn("CustomField15", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField16 = createColumn("CustomField16", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField17 = createColumn("CustomField17", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField18 = createColumn("CustomField18", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField19 = createColumn("CustomField19", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<TroubleTicketsHistoryTable, String> customField20 = createColumn("CustomField20", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private TroubleTicketsHistoryTable()
    {
        super("troubleticketshistory", TroubleTicketsHistoryTable::new);
    }
}