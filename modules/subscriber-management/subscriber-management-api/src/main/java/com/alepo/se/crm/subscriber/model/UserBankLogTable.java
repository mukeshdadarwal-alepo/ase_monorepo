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
 * The table class for the &quot;userbanklog&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see UserBankLog
 * @generated
 */
public class UserBankLogTable extends BaseTable<UserBankLogTable>
{

    public static final UserBankLogTable INSTANCE = new UserBankLogTable();
    public final Column<UserBankLogTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<UserBankLogTable, Long> userBanklogIndex = createColumn("UserBanklogIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<UserBankLogTable, Date> createDate = createColumn("CreateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<UserBankLogTable, Integer> userIndex = createColumn("UserIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<UserBankLogTable, Integer> type = createColumn("Type", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<UserBankLogTable, Integer> creator = createColumn("Creator", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<UserBankLogTable, String> remark = createColumn("Remark", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<UserBankLogTable, Integer> bankTypeIndex = createColumn("BankTypeIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<UserBankLogTable, Double> transactionValue = createColumn("TransactionValue", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<UserBankLogTable, Double> operationsEventIndex = createColumn("OperationsEventIndex", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);


    private UserBankLogTable()
    {
        super("userbanklog", UserBankLogTable::new);
    }
}