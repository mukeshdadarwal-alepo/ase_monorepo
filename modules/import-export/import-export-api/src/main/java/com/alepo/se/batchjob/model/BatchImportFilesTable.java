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


/**
 * The table class for the &quot;batchimportfiles&quot; database table.
 *
 * @author Jitendra Jaware
 * @see BatchImportFiles
 * @generated
 */
public class BatchImportFilesTable extends BaseTable<BatchImportFilesTable>
{

    public static final BatchImportFilesTable INSTANCE = new BatchImportFilesTable();
    public final Column<BatchImportFilesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<BatchImportFilesTable, Long> batchImportLogIndex = createColumn("BatchImportLogIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<BatchImportFilesTable, String> importFileContents = createColumn("ImportFileContents", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);


    private BatchImportFilesTable()
    {
        super("batchimportfiles", BatchImportFilesTable::new);
    }
}