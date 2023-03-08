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

package com.alepo.se.crm.billing.model.impl;

import com.alepo.se.crm.billing.model.BillsSections;
import com.alepo.se.crm.billing.service.persistence.BillsSectionsPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/**
 * The cache model class for representing BillsSections in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BillsSectionsCacheModel
	implements CacheModel<BillsSections>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof BillsSectionsCacheModel)) {
			return false;
		}

		BillsSectionsCacheModel billsSectionsCacheModel =
			(BillsSectionsCacheModel)object;

		if (billsSectionsPK.equals(billsSectionsCacheModel.billsSectionsPK)) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, billsSectionsPK);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(21);

		sb.append("{billSectionIndex=");
		sb.append(billSectionIndex);
		sb.append(", billIndex=");
		sb.append(billIndex);
		sb.append(", type=");
		sb.append(type);
		sb.append(", charge=");
		sb.append(charge);
		sb.append(", infoOne=");
		sb.append(infoOne);
		sb.append(", infoTwo=");
		sb.append(infoTwo);
		sb.append(", infoThree=");
		sb.append(infoThree);
		sb.append(", remark=");
		sb.append(remark);
		sb.append(", glCode=");
		sb.append(glCode);
		sb.append(", foreignCurrencyCharge=");
		sb.append(foreignCurrencyCharge);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public BillsSections toEntityModel() {
		BillsSectionsImpl billsSectionsImpl = new BillsSectionsImpl();

		billsSectionsImpl.setBillSectionIndex(billSectionIndex);
		billsSectionsImpl.setBillIndex(billIndex);
		billsSectionsImpl.setType(type);
		billsSectionsImpl.setCharge(charge);
		billsSectionsImpl.setInfoOne(infoOne);
		billsSectionsImpl.setInfoTwo(infoTwo);
		billsSectionsImpl.setInfoThree(infoThree);

		if (remark == null) {
			billsSectionsImpl.setRemark("");
		}
		else {
			billsSectionsImpl.setRemark(remark);
		}

		billsSectionsImpl.setGlCode(glCode);
		billsSectionsImpl.setForeignCurrencyCharge(foreignCurrencyCharge);

		billsSectionsImpl.resetOriginalValues();

		return billsSectionsImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		billSectionIndex = objectInput.readLong();

		billIndex = objectInput.readInt();

		type = objectInput.readInt();

		charge = objectInput.readFloat();

		infoOne = objectInput.readInt();

		infoTwo = objectInput.readInt();

		infoThree = objectInput.readInt();
		remark = objectInput.readUTF();

		glCode = objectInput.readInt();

		foreignCurrencyCharge = objectInput.readFloat();

		billsSectionsPK = new BillsSectionsPK(billSectionIndex, billIndex);
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(billSectionIndex);

		objectOutput.writeInt(billIndex);

		objectOutput.writeInt(type);

		objectOutput.writeFloat(charge);

		objectOutput.writeInt(infoOne);

		objectOutput.writeInt(infoTwo);

		objectOutput.writeInt(infoThree);

		if (remark == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(remark);
		}

		objectOutput.writeInt(glCode);

		objectOutput.writeFloat(foreignCurrencyCharge);
	}

	public long billSectionIndex;
	public int billIndex;
	public int type;
	public float charge;
	public int infoOne;
	public int infoTwo;
	public int infoThree;
	public String remark;
	public int glCode;
	public float foreignCurrencyCharge;
	public transient BillsSectionsPK billsSectionsPK;

}