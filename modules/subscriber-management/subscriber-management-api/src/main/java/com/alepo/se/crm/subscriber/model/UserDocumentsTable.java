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
 * The table class for the &quot;userdocuments&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see UserDocuments
 * @generated
 */
public class UserDocumentsTable extends BaseTable<UserDocumentsTable>
{

    public static final UserDocumentsTable INSTANCE = new UserDocumentsTable();
    public final Column<UserDocumentsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, Long> documentIndex = createColumn("DocumentIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<UserDocumentsTable, String> document = createColumn("Document", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, String> documentType = createColumn("DocumentType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, String> verifiedBy = createColumn("VerifiedBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, String> filePath = createColumn("FilePath", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, String> contentType = createColumn("ContentType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, Long> contentLength = createColumn("ContentLength", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, String> verificationStatus = createColumn("VerificationStatus", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, String> filename = createColumn("FileName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, Long> subscriberIndex = createColumn("SubscriberIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, Date> createdDate = createColumn("CreatedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, Date> lastModifiedDate = createColumn("LastModifiedDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, Long> createdBy = createColumn("createdBy", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, Long> lastUpdatedBy = createColumn("lastUpdatedBy", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<UserDocumentsTable, Boolean> isAffiliateDocument = createColumn("isAffiliateDocument", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);


    private UserDocumentsTable()
    {
        super("userdocuments", UserDocumentsTable::new);
    }
}