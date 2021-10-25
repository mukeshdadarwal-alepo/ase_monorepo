/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.administrator.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

/**
 * The table class for the &quot;helpdocconfiguration&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see HelpDocConfiguration
 * @generated
 */
public class HelpDocConfigurationTable
	extends BaseTable<HelpDocConfigurationTable> {

	public static final HelpDocConfigurationTable INSTANCE =
		new HelpDocConfigurationTable();

	public final Column<HelpDocConfigurationTable, Long>
		helpDocConfigurationId = createColumn(
			"helpdocconfigurationid", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<HelpDocConfigurationTable, String> pagename =
		createColumn(
			"pagename", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HelpDocConfigurationTable, String> url = createColumn(
		"url", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HelpDocConfigurationTable, String> suffix =
		createColumn(
			"suffix", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HelpDocConfigurationTable, String> urlparameters =
		createColumn(
			"urlparameters", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private HelpDocConfigurationTable() {
		super("helpdocconfiguration", HelpDocConfigurationTable::new);
	}

}