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
package com.alepo.se.crm.reseller.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;affiliates&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Affiliates
 * @generated
 */
public class AffiliatesTable extends BaseTable<AffiliatesTable>
{

    public static final AffiliatesTable INSTANCE = new AffiliatesTable();
    public final Column<AffiliatesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Long> affiliateIndex = createColumn("affiliateIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<AffiliatesTable, String> affiliateName = createColumn("affiliateName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> address = createColumn("address", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> city = createColumn("city", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> phone = createColumn("phone", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Float> affiliateCommission = createColumn("affiliateCommission", Float.class, Types.FLOAT,
            Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Long> userIndex = createColumn("userIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Integer> partnerType = createColumn("PartnerType", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> partnerSubType = createColumn("PartnerSubType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> zip = createColumn("Zip", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> state = createColumn("State", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Long> country = createColumn("Country", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> email = createColumn("Email", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> customField1 = createColumn("customField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> customField2 = createColumn("customField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> customField3 = createColumn("customField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> customField4 = createColumn("customField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> customField5 = createColumn("customField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Long> customNumField1 = createColumn("customNumField1", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Long> customNumField2 = createColumn("customNumField2", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Long> customNumField3 = createColumn("customNumField3", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Long> customNumField4 = createColumn("customNumField4", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Long> customNumField5 = createColumn("customNumField5", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Date> customDate1 = createColumn("customDate1", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Date> customDate2 = createColumn("customDate2", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Date> customDate3 = createColumn("customDate3", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Date> customDate4 = createColumn("customDate4", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Date> customDate5 = createColumn("customDate5", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Long> policyIndex = createColumn("policyIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Integer> accountStatus = createColumn("accountStatus", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, String> serviceIdentifier = createColumn("ServiceIdentifier", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Long> airtimeReversalPolicyIndex = createColumn("airtimereversalpolicyindex", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Double> userPaymentBalance = createColumn("UserPaymentBalance", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Double> creditLimit = createColumn("CreditLimit", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Date> creationDate = createColumn("CreationDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Date> lastUpdateDate = createColumn("LastUpdateDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
    public final Column<AffiliatesTable, Long> assignTicketOnEscalationTo = createColumn("AssignTicketOnEscalationTo", Long.class, Types.BIGINT,
            Column.FLAG_DEFAULT);


    private AffiliatesTable()
    {
        super("affiliates", AffiliatesTable::new);
    }
}