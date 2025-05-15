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
 * The table class for the &quot;CashRegisterAudit&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterAudit
 * @generated
 */
public class CashRegisterAuditTable extends BaseTable<CashRegisterAuditTable>
{

    public static final CashRegisterAuditTable INSTANCE = new CashRegisterAuditTable();
    public final Column<CashRegisterAuditTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CashRegisterAuditTable, Long> auditIndex = createColumn("auditIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<CashRegisterAuditTable, String> cashRegisterId = createColumn("cashRegisterId", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CashRegisterAuditTable, String> remarks = createColumn("remarks", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CashRegisterAuditTable, Double> openBalance = createColumn("openBalance", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<CashRegisterAuditTable, Double> closeBalance = createColumn("closeBalance", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<CashRegisterAuditTable, Double> balanceDifference = createColumn("balanceDifference", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CashRegisterAuditTable, String> updatedBy = createColumn("updatedBy", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CashRegisterAuditTable, Date> closeTime = createColumn("closeTime", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<CashRegisterAuditTable, Date> startDate = createColumn("startDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<CashRegisterAuditTable, Integer> status = createColumn("status", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<CashRegisterAuditTable, Boolean> isVerified = createColumn("isVerified", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);


    private CashRegisterAuditTable()
    {
        super("CashRegisterAudit", CashRegisterAuditTable::new);
    }
}