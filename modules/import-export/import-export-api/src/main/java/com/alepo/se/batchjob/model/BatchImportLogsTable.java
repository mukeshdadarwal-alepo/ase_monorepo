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
package com.alepo.se.batchjob.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;batchimportlogs&quot; database table.
 *
 * @author Jitendra Jaware
 * @see BatchImportLogs
 * @generated
 */
public class BatchImportLogsTable extends BaseTable<BatchImportLogsTable>
{

    public static final BatchImportLogsTable INSTANCE = new BatchImportLogsTable();
    public final Column<BatchImportLogsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BatchImportLogsTable, Long> batchImportLogIndex = createColumn("BatchImportLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<BatchImportLogsTable, String> identifier = createColumn("Identifier", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BatchImportLogsTable, Integer> numOfThreads = createColumn("NumberOfThreads", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<BatchImportLogsTable, Integer> status = createColumn("Status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<BatchImportLogsTable, String> importInfo = createColumn("ImportInfo", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BatchImportLogsTable, Date> importDate = createColumn("ImportDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<BatchImportLogsTable, String> importedBy = createColumn("ImportedBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<BatchImportLogsTable, String> importFileName = createColumn("ImportFileName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private BatchImportLogsTable()
    {
        super("batchimportlogs", BatchImportLogsTable::new);
    }
}