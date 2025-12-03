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
package com.alepo.se.crm.inventory.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;airtimeTransaction&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeTransaction
 * @generated
 */
public class AirtimeTransactionTable extends BaseTable<AirtimeTransactionTable>
{

    public static final AirtimeTransactionTable INSTANCE = new AirtimeTransactionTable();
    public final Column<AirtimeTransactionTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Long> airtimeTransactionIndex = createColumn("airtimeTransactionIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<AirtimeTransactionTable, Long> historyIndex = createColumn("historyIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Long> afiliateIndex = createColumn("afiliateIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Integer> banktypeIndex = createColumn("banktypeIndex", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, String> senderMobile = createColumn("senderMobile", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, String> receiverMobile = createColumn("receiverMobile", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Double> quantity = createColumn("quantity", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Double> calculatedTax = createColumn("calculatedTax", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Double> tax = createColumn("tax", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Double> discount = createColumn("discount", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Integer> discounttype = createColumn("discounttype", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Double> calculatedDiscount = createColumn("calculatedDiscount", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Double> cost = createColumn("cost", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Double> total = createColumn("total", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Double> taxExclusiveAmount = createColumn("taxExclusiveAmount", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Date> customDateField1 = createColumn("CustomDateField1", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Date> customDateField2 = createColumn("CustomDateField2", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Date> customDateField3 = createColumn("CustomDateField3", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Date> customDateField4 = createColumn("CustomDateField4", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Date> customDateField5 = createColumn("CustomDateField5", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Long> customNumField1 = createColumn("CustomNumField1", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Long> customNumField2 = createColumn("CustomNumField2", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Long> customNumField3 = createColumn("CustomNumField3", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Long> customNumField4 = createColumn("CustomNumField4", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Long> customNumField5 = createColumn("CustomNumField5", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AirtimeTransactionTable, Long> taxTypeIndex = createColumn("taxTypeIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);


    private AirtimeTransactionTable()
    {
        super("airtimeTransaction", AirtimeTransactionTable::new);
    }
}