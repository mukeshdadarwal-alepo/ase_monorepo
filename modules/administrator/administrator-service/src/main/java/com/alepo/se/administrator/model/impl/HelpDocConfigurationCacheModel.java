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

import com.alepo.se.administrator.model.HelpDocConfiguration;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/**
 * The cache model class for representing HelpDocConfiguration in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class HelpDocConfigurationCacheModel
	implements CacheModel<HelpDocConfiguration>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof HelpDocConfigurationCacheModel)) {
			return false;
		}

		HelpDocConfigurationCacheModel helpDocConfigurationCacheModel =
			(HelpDocConfigurationCacheModel)object;

		if (helpDocConfigurationId ==
				helpDocConfigurationCacheModel.helpDocConfigurationId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, helpDocConfigurationId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(11);

		sb.append("{helpDocConfigurationId=");
		sb.append(helpDocConfigurationId);
		sb.append(", pagename=");
		sb.append(pagename);
		sb.append(", url=");
		sb.append(url);
		sb.append(", suffix=");
		sb.append(suffix);
		sb.append(", urlparameters=");
		sb.append(urlparameters);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public HelpDocConfiguration toEntityModel() {
		HelpDocConfigurationImpl helpDocConfigurationImpl =
			new HelpDocConfigurationImpl();

		helpDocConfigurationImpl.setHelpDocConfigurationId(
			helpDocConfigurationId);

		if (pagename == null) {
			helpDocConfigurationImpl.setPagename("");
		}
		else {
			helpDocConfigurationImpl.setPagename(pagename);
		}

		if (url == null) {
			helpDocConfigurationImpl.setUrl("");
		}
		else {
			helpDocConfigurationImpl.setUrl(url);
		}

		if (suffix == null) {
			helpDocConfigurationImpl.setSuffix("");
		}
		else {
			helpDocConfigurationImpl.setSuffix(suffix);
		}

		if (urlparameters == null) {
			helpDocConfigurationImpl.setUrlparameters("");
		}
		else {
			helpDocConfigurationImpl.setUrlparameters(urlparameters);
		}

		helpDocConfigurationImpl.resetOriginalValues();

		return helpDocConfigurationImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		helpDocConfigurationId = objectInput.readLong();
		pagename = objectInput.readUTF();
		url = objectInput.readUTF();
		suffix = objectInput.readUTF();
		urlparameters = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(helpDocConfigurationId);

		if (pagename == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(pagename);
		}

		if (url == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(url);
		}

		if (suffix == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(suffix);
		}

		if (urlparameters == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(urlparameters);
		}
	}

	public long helpDocConfigurationId;
	public String pagename;
	public String url;
	public String suffix;
	public String urlparameters;

}