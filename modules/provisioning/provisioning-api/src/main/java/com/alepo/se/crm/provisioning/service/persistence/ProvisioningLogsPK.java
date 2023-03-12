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

package com.alepo.se.crm.provisioning.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;

import java.io.Serializable;

/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ProvisioningLogsPK
	implements Comparable<ProvisioningLogsPK>, Serializable {

	public long provisioningLogIndex;
	public long dateOfProvisioning;

	public ProvisioningLogsPK() {
	}

	public ProvisioningLogsPK(
		long provisioningLogIndex, long dateOfProvisioning) {

		this.provisioningLogIndex = provisioningLogIndex;
		this.dateOfProvisioning = dateOfProvisioning;
	}

	public long getProvisioningLogIndex() {
		return provisioningLogIndex;
	}

	public void setProvisioningLogIndex(long provisioningLogIndex) {
		this.provisioningLogIndex = provisioningLogIndex;
	}

	public long getDateOfProvisioning() {
		return dateOfProvisioning;
	}

	public void setDateOfProvisioning(long dateOfProvisioning) {
		this.dateOfProvisioning = dateOfProvisioning;
	}

	@Override
	public int compareTo(ProvisioningLogsPK pk) {
		if (pk == null) {
			return -1;
		}

		int value = 0;

		if (provisioningLogIndex < pk.provisioningLogIndex) {
			value = -1;
		}
		else if (provisioningLogIndex > pk.provisioningLogIndex) {
			value = 1;
		}
		else {
			value = 0;
		}

		if (value != 0) {
			return value;
		}

		if (dateOfProvisioning < pk.dateOfProvisioning) {
			value = -1;
		}
		else if (dateOfProvisioning > pk.dateOfProvisioning) {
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

		if (!(object instanceof ProvisioningLogsPK)) {
			return false;
		}

		ProvisioningLogsPK pk = (ProvisioningLogsPK)object;

		if ((provisioningLogIndex == pk.provisioningLogIndex) &&
			(dateOfProvisioning == pk.dateOfProvisioning)) {

			return true;
		}
		else {
			return false;
		}
	}

	@Override
	public int hashCode() {
		int hashCode = 0;

		hashCode = HashUtil.hash(hashCode, provisioningLogIndex);
		hashCode = HashUtil.hash(hashCode, dateOfProvisioning);

		return hashCode;
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(6);

		sb.append("{");

		sb.append("provisioningLogIndex=");

		sb.append(provisioningLogIndex);
		sb.append(", dateOfProvisioning=");

		sb.append(dateOfProvisioning);

		sb.append("}");

		return sb.toString();
	}

}