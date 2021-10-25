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
 * The table class for the &quot;helpdoc&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see HelpDoc
 * @generated
 */
public class HelpDocTable extends BaseTable<HelpDocTable> {

	public static final HelpDocTable INSTANCE = new HelpDocTable();

	public final Column<HelpDocTable, Long> helpDocId = createColumn(
		"helpdocid", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<HelpDocTable, String> pointer = createColumn(
		"pointer", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HelpDocTable, String> link = createColumn(
		"link", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HelpDocTable, String> description = createColumn(
		"description", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HelpDocTable, Long> helpDocConfigurationId =
		createColumn(
			"helpdocconfigurationid", Long.class, Types.BIGINT,
			Column.FLAG_DEFAULT);

	private HelpDocTable() {
		super("helpdoc", HelpDocTable::new);
	}

}