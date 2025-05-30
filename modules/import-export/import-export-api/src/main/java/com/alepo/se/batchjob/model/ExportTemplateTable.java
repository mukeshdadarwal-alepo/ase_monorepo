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
 * The table class for the &quot;exporttemplate&quot; database table.
 *
 * @author Jitendra Jaware
 * @see ExportTemplate
 * @generated
 */
public class ExportTemplateTable extends BaseTable<ExportTemplateTable>
{

    public static final ExportTemplateTable INSTANCE = new ExportTemplateTable();
    public final Column<ExportTemplateTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ExportTemplateTable, Long> templateIndex = createColumn("templateIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ExportTemplateTable, String> templateName = createColumn("templateName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ExportTemplateTable, String> templateDescription = createColumn("templateDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ExportTemplateTable, String> createdBy = createColumn("createdBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ExportTemplateTable, String> lastUpdatedBy = createColumn("lastUpdatedBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ExportTemplateTable, Date> lastUpdatedOn = createColumn("lastUpdatedOn", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ExportTemplateTable, String> tplTables = createColumn("tplTables", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ExportTemplateTable, String> selectedFields = createColumn("selectedFields", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<ExportTemplateTable, String> whereClause = createColumn("whereClause", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ExportTemplateTable, Integer> outputFormat = createColumn("outputFormat", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ExportTemplateTable, Integer> queryType = createColumn("queryType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ExportTemplateTable, String> queryId = createColumn("queryId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private ExportTemplateTable()
    {
        super("exporttemplate", ExportTemplateTable::new);
    }
}