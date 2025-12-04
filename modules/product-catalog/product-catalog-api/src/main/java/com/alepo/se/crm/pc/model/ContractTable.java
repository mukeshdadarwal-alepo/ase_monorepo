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
package com.alepo.se.crm.pc.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;contract&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Contract
 * @generated
 */
public class ContractTable extends BaseTable<ContractTable>
{

    public static final ContractTable INSTANCE = new ContractTable();
    public final Column<ContractTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Long> contractIndex = createColumn("ContractIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<ContractTable, String> name = createColumn("Name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ContractTable, String> description = createColumn("Description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Integer> tenure = createColumn("Tenure", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Date> availableFrom = createColumn("AvailableFrom", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Date> withdrawOn = createColumn("WithdrawOn", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ContractTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ContractTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ContractTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ContractTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ContractTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Double> customNumField1 = createColumn("CustomNumField1", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Double> customNumField2 = createColumn("CustomNumField2", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Double> customNumField3 = createColumn("CustomNumField3", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Double> customNumField4 = createColumn("CustomNumField4", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Double> customNumField5 = createColumn("CustomNumField5", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Long> customNumField6 = createColumn("CustomNumField6", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Long> customNumField7 = createColumn("CustomNumField7", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Long> customNumField8 = createColumn("CustomNumField8", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Long> customNumField9 = createColumn("CustomNumField9", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Long> customNumField10 = createColumn("CustomNumField10", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Date> customDate1 = createColumn("CustomDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Date> customDate2 = createColumn("CustomDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Date> customDate3 = createColumn("CustomDate3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Date> customDate4 = createColumn("CustomDate4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<ContractTable, Date> customDate5 = createColumn("CustomDate5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private ContractTable()
    {
        super("contract", ContractTable::new);
    }
}