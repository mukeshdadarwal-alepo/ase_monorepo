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
package com.alepo.se.administrator.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;pipelineprocessors&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PipelineProcessors
 * @generated
 */
public class PipelineProcessorsTable extends BaseTable<PipelineProcessorsTable>
{

    public static final PipelineProcessorsTable INSTANCE = new PipelineProcessorsTable();
    public final Column<PipelineProcessorsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PipelineProcessorsTable, Long> processorIndex = createColumn("processorIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<PipelineProcessorsTable, Long> operationIndex = createColumn("operationIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PipelineProcessorsTable, String> processorType = createColumn("processorType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PipelineProcessorsTable, String> processorData = createColumn("processorData", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PipelineProcessorsTable, String> processorArguments = createColumn("processorArguments", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PipelineProcessorsTable, Long> parentProcessorIndex = createColumn("parentProcessorIndex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<PipelineProcessorsTable, Boolean> returnExecution = createColumn("returnExecution", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);


    private PipelineProcessorsTable()
    {
        super("pipelineprocessors", PipelineProcessorsTable::new);
    }
}