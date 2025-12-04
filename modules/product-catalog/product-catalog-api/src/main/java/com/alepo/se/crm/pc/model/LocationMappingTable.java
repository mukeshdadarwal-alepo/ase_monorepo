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


/**
 * The table class for the &quot;locationMapping&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see LocationMapping
 * @generated
 */
public class LocationMappingTable extends BaseTable<LocationMappingTable>
{

    public static final LocationMappingTable INSTANCE = new LocationMappingTable();
    public final Column<LocationMappingTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, Long> locationMappingIndex = createColumn("LocationMappingIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<LocationMappingTable, String> portalId = createColumn("PortalId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, Integer> startIP = createColumn("StartIP", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, Integer> endIP = createColumn("EndIP", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, Long> affiliateIndex = createColumn("AffiliateIndex", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, String> identificationmethod = createColumn("IdentificationMethod", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, Long> commision = createColumn("commision", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, String> SSID = createColumn("SSID", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, String> macAddress = createColumn("MacAddress", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, String> locationName = createColumn("locationName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, String> locationId = createColumn("locationId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, String> locationDescription = createColumn("locationDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, String> accessControllerMAC = createColumn("AccessControllerMAC", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<LocationMappingTable, Integer> nasIndex = createColumn("NASIndex", Integer.class, Types.INTEGER, Column.FLAG_DEFAULT);


    private LocationMappingTable()
    {
        super("locationMapping", LocationMappingTable::new);
    }
}