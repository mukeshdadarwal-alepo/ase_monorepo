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

package com.alepo.se.administrator.model.impl;

import com.alepo.se.administrator.model.HelpDoc;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/**
 * The cache model class for representing HelpDoc in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class HelpDocCacheModel implements CacheModel<HelpDoc>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof HelpDocCacheModel)) {
			return false;
		}

		HelpDocCacheModel helpDocCacheModel = (HelpDocCacheModel)object;

		if (helpDocId == helpDocCacheModel.helpDocId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, helpDocId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(11);

		sb.append("{helpDocId=");
		sb.append(helpDocId);
		sb.append(", pointer=");
		sb.append(pointer);
		sb.append(", link=");
		sb.append(link);
		sb.append(", description=");
		sb.append(description);
		sb.append(", helpDocConfigurationId=");
		sb.append(helpDocConfigurationId);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public HelpDoc toEntityModel() {
		HelpDocImpl helpDocImpl = new HelpDocImpl();

		helpDocImpl.setHelpDocId(helpDocId);

		if (pointer == null) {
			helpDocImpl.setPointer("");
		}
		else {
			helpDocImpl.setPointer(pointer);
		}

		if (link == null) {
			helpDocImpl.setLink("");
		}
		else {
			helpDocImpl.setLink(link);
		}

		if (description == null) {
			helpDocImpl.setDescription("");
		}
		else {
			helpDocImpl.setDescription(description);
		}

		helpDocImpl.setHelpDocConfigurationId(helpDocConfigurationId);

		helpDocImpl.resetOriginalValues();

		return helpDocImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		helpDocId = objectInput.readLong();
		pointer = objectInput.readUTF();
		link = objectInput.readUTF();
		description = objectInput.readUTF();

		helpDocConfigurationId = objectInput.readLong();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(helpDocId);

		if (pointer == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(pointer);
		}

		if (link == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(link);
		}

		if (description == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(description);
		}

		objectOutput.writeLong(helpDocConfigurationId);
	}

	public long helpDocId;
	public String pointer;
	public String link;
	public String description;
	public long helpDocConfigurationId;

}