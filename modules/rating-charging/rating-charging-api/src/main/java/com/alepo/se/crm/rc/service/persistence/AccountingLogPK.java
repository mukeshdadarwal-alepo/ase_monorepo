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

package com.alepo.se.crm.rc.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;

import java.io.Serializable;

/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AccountingLogPK
	implements Comparable<AccountingLogPK>, Serializable {

	public String alepoEdrId;
	public int acctTimeMark;
	public int authoritative;

	public AccountingLogPK() {
	}

	public AccountingLogPK(
		String alepoEdrId, int acctTimeMark, int authoritative) {

		this.alepoEdrId = alepoEdrId;
		this.acctTimeMark = acctTimeMark;
		this.authoritative = authoritative;
	}

	public String getAlepoEdrId() {
		return alepoEdrId;
	}

	public void setAlepoEdrId(String alepoEdrId) {
		this.alepoEdrId = alepoEdrId;
	}

	public int getAcctTimeMark() {
		return acctTimeMark;
	}

	public void setAcctTimeMark(int acctTimeMark) {
		this.acctTimeMark = acctTimeMark;
	}

	public int getAuthoritative() {
		return authoritative;
	}

	public void setAuthoritative(int authoritative) {
		this.authoritative = authoritative;
	}

	@Override
	public int compareTo(AccountingLogPK pk) {
		if (pk == null) {
			return -1;
		}

		int value = 0;

		value = alepoEdrId.compareTo(pk.alepoEdrId);

		if (value != 0) {
			return value;
		}

		if (acctTimeMark < pk.acctTimeMark) {
			value = -1;
		}
		else if (acctTimeMark > pk.acctTimeMark) {
			value = 1;
		}
		else {
			value = 0;
		}

		if (value != 0) {
			return value;
		}

		if (authoritative < pk.authoritative) {
			value = -1;
		}
		else if (authoritative > pk.authoritative) {
			value = 1;
		}
		else {
			value = 0;
		}

		if (value != 0) {
			return value;
		}

		return 0;
	}

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof AccountingLogPK)) {
			return false;
		}

		AccountingLogPK pk = (AccountingLogPK)object;

		if (alepoEdrId.equals(pk.alepoEdrId) &&
			(acctTimeMark == pk.acctTimeMark) &&
			(authoritative == pk.authoritative)) {

			return true;
		}
		else {
			return false;
		}
	}

	@Override
	public int hashCode() {
		int hashCode = 0;

		hashCode = HashUtil.hash(hashCode, alepoEdrId);
		hashCode = HashUtil.hash(hashCode, acctTimeMark);
		hashCode = HashUtil.hash(hashCode, authoritative);

		return hashCode;
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(8);

		sb.append("{");

		sb.append("alepoEdrId=");

		sb.append(alepoEdrId);
		sb.append(", acctTimeMark=");

		sb.append(acctTimeMark);
		sb.append(", authoritative=");

		sb.append(authoritative);

		sb.append("}");

		return sb.toString();
	}

}