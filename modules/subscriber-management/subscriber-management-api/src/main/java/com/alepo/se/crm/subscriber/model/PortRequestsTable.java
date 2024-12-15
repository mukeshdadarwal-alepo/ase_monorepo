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
 * The table class for the &quot;portrequests&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PortRequests
 * @generated
 */
public class PortRequestsTable extends BaseTable<PortRequestsTable>
{

    public static final PortRequestsTable INSTANCE = new PortRequestsTable();
    public final Column<PortRequestsTable, Long> portRequestId = createColumn("PortRequestId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<PortRequestsTable, String> transactionId = createColumn("TransactionId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> portDirection = createColumn("PortDirection", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Integer> portStatus = createColumn("PortStatus", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Date> requestedPortDate = createColumn("RequestedPortDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Date> lastModifiedDate = createColumn("LastModifiedDate", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> numbertoPort = createColumn("NumbertoPort", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> customerFirstname = createColumn("CustomerFirstname", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> customerLastname = createColumn("CustomerLastname", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> subscriberId = createColumn("SubscriberId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> currentProviderId = createColumn("CurrentProviderId", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> currentProviderName = createColumn("CurrentProviderName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> accountNumber = createColumn("AccountNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> email = createColumn("Email", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> contactNumber = createColumn("ContactNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> validationPIN = createColumn("ValidationPIN", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> addressLine1 = createColumn("AddressLine1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> addressLine2 = createColumn("AddressLine2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> city = createColumn("City", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> state = createColumn("State", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> postalCode = createColumn("PostalCode", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Long> country = createColumn("Country", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> deviceId = createColumn("DeviceId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> cancelDependencies = createColumn("CancelDependencies", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> preferredWindow = createColumn("PreferredWindow", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> dealerName = createColumn("DealerName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> dealerContact = createColumn("DealerContact", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> dealerContactNo = createColumn("DealerContactNo", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> rejectionReason = createColumn("RejectionReason", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> customField1 = createColumn("CustomField1", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> customField2 = createColumn("CustomField2", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> customField3 = createColumn("CustomField3", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> customField4 = createColumn("CustomField4", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, String> customField5 = createColumn("CustomField5", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Double> customNumField1 = createColumn("CustomNumField1", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Double> customNumField2 = createColumn("CustomNumField2", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Double> customNumField3 = createColumn("CustomNumField3", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Double> customNumField4 = createColumn("CustomNumField4", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Double> customNumField5 = createColumn("CustomNumField5", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Date> customDateField1 = createColumn("CustomDateField1", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Date> customDateField2 = createColumn("CustomDateField2", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Date> customDateField3 = createColumn("CustomDateField3", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Date> customDateField4 = createColumn("CustomDateField4", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);
    public final Column<PortRequestsTable, Date> customDateField5 = createColumn("CustomDateField5", Date.class, Types.TIMESTAMP,
            Column.FLAG_DEFAULT);


    private PortRequestsTable()
    {
        super("portrequests", PortRequestsTable::new);
    }
}