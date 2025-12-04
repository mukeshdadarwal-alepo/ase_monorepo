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
 * The table class for the &quot;creditTransferLimits&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferLimits
 * @generated
 */
public class CreditTransferLimitsTable extends BaseTable<CreditTransferLimitsTable>
{

    public static final CreditTransferLimitsTable INSTANCE = new CreditTransferLimitsTable();
    public final Column<CreditTransferLimitsTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Long> creditTransferLimitIndex = createColumn("CREDITTRANSFERLIMITINDEX", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<CreditTransferLimitsTable, Long> creditTransferPolicyIndex = createColumn("CREDITTRANSFERPOLICYINDEX", Long.class,
            Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Long> bankTypeIndex = createColumn("BANKTYPEINDEX", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Integer> limitType = createColumn("LIMITTYPE", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Float> minTransactionValue = createColumn("MINIMUMTRANSACTIONVALUE", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Float> maxTransactionValue = createColumn("MAXIMUMTRANSACTIONVALUE", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, String> offerId = createColumn("OFFERID", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, String> customField1 = createColumn("CUSTOMFIELD1", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, String> customField2 = createColumn("CUSTOMFIELD2", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, String> customField3 = createColumn("CUSTOMFIELD3", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, String> customField4 = createColumn("CUSTOMFIELD4", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, String> customField5 = createColumn("CUSTOMFIELD5", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Double> customNumField1 = createColumn("CUSTOMNUMFIELD1", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Double> customNumField2 = createColumn("CUSTOMNUMFIELD2", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Double> customNumField3 = createColumn("CUSTOMNUMFIELD3", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Double> customNumField4 = createColumn("CUSTOMNUMFIELD4", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Double> customNumField5 = createColumn("CUSTOMNUMFIELD5", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Date> customDate1 = createColumn("CUSTOMDATE1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Date> customDate2 = createColumn("CUSTOMDATE2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Date> customDate3 = createColumn("CUSTOMDATE3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Date> customDate4 = createColumn("CUSTOMDATE4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<CreditTransferLimitsTable, Date> customDate5 = createColumn("CUSTOMDATE5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private CreditTransferLimitsTable()
    {
        super("creditTransferLimits", CreditTransferLimitsTable::new);
    }
}