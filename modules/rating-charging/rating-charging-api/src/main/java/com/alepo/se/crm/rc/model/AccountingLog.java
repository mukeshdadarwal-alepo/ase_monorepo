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

package com.alepo.se.crm.rc.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The extended model interface for the AccountingLog service. Represents a row in the &quot;accountinglog&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see AccountingLogModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.rc.model.impl.AccountingLogImpl")
@ProviderType
public interface AccountingLog extends AccountingLogModel, PersistedModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>com.alepo.se.crm.rc.model.impl.AccountingLogImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<AccountingLog, String> ALEPO_EDR_ID_ACCESSOR =
		new Accessor<AccountingLog, String>() {

			@Override
			public String get(AccountingLog accountingLog) {
				return accountingLog.getAlepoEdrId();
			}

			@Override
			public Class<String> getAttributeClass() {
				return String.class;
			}

			@Override
			public Class<AccountingLog> getTypeClass() {
				return AccountingLog.class;
			}

		};
	public static final Accessor<AccountingLog, Integer>
		ACCT_TIME_MARK_ACCESSOR = new Accessor<AccountingLog, Integer>() {

			@Override
			public Integer get(AccountingLog accountingLog) {
				return accountingLog.getAcctTimeMark();
			}

			@Override
			public Class<Integer> getAttributeClass() {
				return Integer.class;
			}

			@Override
			public Class<AccountingLog> getTypeClass() {
				return AccountingLog.class;
			}

		};
	public static final Accessor<AccountingLog, Integer>
		AUTHORITATIVE_ACCESSOR = new Accessor<AccountingLog, Integer>() {

			@Override
			public Integer get(AccountingLog accountingLog) {
				return accountingLog.getAuthoritative();
			}

			@Override
			public Class<Integer> getAttributeClass() {
				return Integer.class;
			}

			@Override
			public Class<AccountingLog> getTypeClass() {
				return AccountingLog.class;
			}

		};

}