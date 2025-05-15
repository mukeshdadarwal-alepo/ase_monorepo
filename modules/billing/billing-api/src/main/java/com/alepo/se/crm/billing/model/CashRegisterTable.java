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
package com.alepo.se.crm.billing.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;cashRegister&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CashRegister
 * @generated
 */
public class CashRegisterTable extends BaseTable<CashRegisterTable>
{

    public static final CashRegisterTable INSTANCE = new CashRegisterTable();
    public final Column<CashRegisterTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CashRegisterTable, Long> cashRegisterIndex = createColumn("cashRegisterIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<CashRegisterTable, String> cashRegisterId = createColumn("cashRegisterId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CashRegisterTable, String> description = createColumn("description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CashRegisterTable, Double> currentBalance = createColumn("currentBalance", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<CashRegisterTable, Long> affiliateIndex = createColumn("affiliateIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CashRegisterTable, String> assignedTo = createColumn("assignedTo", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CashRegisterTable, String> updatedBy = createColumn("updatedBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CashRegisterTable, Date> updatedDate = createColumn("updatedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<CashRegisterTable, Date> clockInOutTime = createColumn("clockInOutTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<CashRegisterTable, Integer> status = createColumn("status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private CashRegisterTable()
    {
        super("cashRegister", CashRegisterTable::new);
    }
}