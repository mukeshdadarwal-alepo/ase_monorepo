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

package com.alepo.se.crm.archive.model.impl;

import com.alepo.se.crm.archive.model.BankInstancesHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing BankInstancesHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BankInstancesHistoryCacheModel
	implements CacheModel<BankInstancesHistory>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof BankInstancesHistoryCacheModel)) {
			return false;
		}

		BankInstancesHistoryCacheModel bankInstancesHistoryCacheModel =
			(BankInstancesHistoryCacheModel)object;

		if (bankInstanceIndex ==
				bankInstancesHistoryCacheModel.bankInstanceIndex) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, bankInstanceIndex);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(25);

		sb.append("{historyDate=");
		sb.append(historyDate);
		sb.append(", bankInstanceIndex=");
		sb.append(bankInstanceIndex);
		sb.append(", subscriptionIndex=");
		sb.append(subscriptionIndex);
		sb.append(", bankTypeIndex=");
		sb.append(bankTypeIndex);
		sb.append(", crmSystemId=");
		sb.append(crmSystemId);
		sb.append(", balance=");
		sb.append(balance);
		sb.append(", reservedUnits=");
		sb.append(reservedUnits);
		sb.append(", validityDate=");
		sb.append(validityDate);
		sb.append(", associatedServices=");
		sb.append(associatedServices);
		sb.append(", accumulatedUsage=");
		sb.append(accumulatedUsage);
		sb.append(", creditLimit=");
		sb.append(creditLimit);
		sb.append(", isUnlimitedBank=");
		sb.append(isUnlimitedBank);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public BankInstancesHistory toEntityModel() {
		BankInstancesHistoryImpl bankInstancesHistoryImpl =
			new BankInstancesHistoryImpl();

		if (historyDate == Long.MIN_VALUE) {
			bankInstancesHistoryImpl.setHistoryDate(null);
		}
		else {
			bankInstancesHistoryImpl.setHistoryDate(new Date(historyDate));
		}

		bankInstancesHistoryImpl.setBankInstanceIndex(bankInstanceIndex);
		bankInstancesHistoryImpl.setSubscriptionIndex(subscriptionIndex);
		bankInstancesHistoryImpl.setBankTypeIndex(bankTypeIndex);

		if (crmSystemId == null) {
			bankInstancesHistoryImpl.setCrmSystemId("");
		}
		else {
			bankInstancesHistoryImpl.setCrmSystemId(crmSystemId);
		}

		bankInstancesHistoryImpl.setBalance(balance);
		bankInstancesHistoryImpl.setReservedUnits(reservedUnits);

		if (validityDate == Long.MIN_VALUE) {
			bankInstancesHistoryImpl.setValidityDate(null);
		}
		else {
			bankInstancesHistoryImpl.setValidityDate(new Date(validityDate));
		}

		if (associatedServices == null) {
			bankInstancesHistoryImpl.setAssociatedServices("");
		}
		else {
			bankInstancesHistoryImpl.setAssociatedServices(associatedServices);
		}

		bankInstancesHistoryImpl.setAccumulatedUsage(accumulatedUsage);
		bankInstancesHistoryImpl.setCreditLimit(creditLimit);
		bankInstancesHistoryImpl.setIsUnlimitedBank(isUnlimitedBank);

		bankInstancesHistoryImpl.resetOriginalValues();

		return bankInstancesHistoryImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		historyDate = objectInput.readLong();

		bankInstanceIndex = objectInput.readLong();

		subscriptionIndex = objectInput.readLong();

		bankTypeIndex = objectInput.readLong();
		crmSystemId = objectInput.readUTF();

		balance = objectInput.readDouble();

		reservedUnits = objectInput.readDouble();
		validityDate = objectInput.readLong();
		associatedServices = objectInput.readUTF();

		accumulatedUsage = objectInput.readDouble();

		creditLimit = objectInput.readDouble();

		isUnlimitedBank = objectInput.readInt();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(historyDate);

		objectOutput.writeLong(bankInstanceIndex);

		objectOutput.writeLong(subscriptionIndex);

		objectOutput.writeLong(bankTypeIndex);

		if (crmSystemId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(crmSystemId);
		}

		objectOutput.writeDouble(balance);

		objectOutput.writeDouble(reservedUnits);
		objectOutput.writeLong(validityDate);

		if (associatedServices == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(associatedServices);
		}

		objectOutput.writeDouble(accumulatedUsage);

		objectOutput.writeDouble(creditLimit);

		objectOutput.writeInt(isUnlimitedBank);
	}

	public long historyDate;
	public long bankInstanceIndex;
	public long subscriptionIndex;
	public long bankTypeIndex;
	public String crmSystemId;
	public double balance;
	public double reservedUnits;
	public long validityDate;
	public String associatedServices;
	public double accumulatedUsage;
	public double creditLimit;
	public int isUnlimitedBank;

}