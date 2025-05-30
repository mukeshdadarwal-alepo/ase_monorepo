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
 * The table class for the &quot;refillhistoryallowance&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see RefillHistoryAllowance
 * @generated
 */
public class RefillHistoryAllowanceTable extends BaseTable<RefillHistoryAllowanceTable>
{

    public static final RefillHistoryAllowanceTable INSTANCE = new RefillHistoryAllowanceTable();
    public final Column<RefillHistoryAllowanceTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryAllowanceTable, Long> refillhistoryallowanceindex = createColumn("refillhistoryallowanceindex", Long.class,
            Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<RefillHistoryAllowanceTable, Long> refillhistoryindex = createColumn("refillhistoryindex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<RefillHistoryAllowanceTable, String> allowances = createColumn("allowances", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<RefillHistoryAllowanceTable, Date> validity = createColumn("validity", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<RefillHistoryAllowanceTable, Long> banktypeindex = createColumn("banktypeindex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private RefillHistoryAllowanceTable()
    {
        super("refillhistoryallowance", RefillHistoryAllowanceTable::new);
    }
}