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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;

/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class HelpDocSoap implements Serializable {

	public static HelpDocSoap toSoapModel(HelpDoc model) {
		HelpDocSoap soapModel = new HelpDocSoap();

		soapModel.setHelpDocId(model.getHelpDocId());
		soapModel.setPointer(model.getPointer());
		soapModel.setLink(model.getLink());
		soapModel.setDescription(model.getDescription());
		soapModel.setHelpDocConfigurationId(model.getHelpDocConfigurationId());

		return soapModel;
	}

	public static HelpDocSoap[] toSoapModels(HelpDoc[] models) {
		HelpDocSoap[] soapModels = new HelpDocSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static HelpDocSoap[][] toSoapModels(HelpDoc[][] models) {
		HelpDocSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels = new HelpDocSoap[models.length][models[0].length];
		}
		else {
			soapModels = new HelpDocSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static HelpDocSoap[] toSoapModels(List<HelpDoc> models) {
		List<HelpDocSoap> soapModels = new ArrayList<HelpDocSoap>(
			models.size());

		for (HelpDoc model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(new HelpDocSoap[soapModels.size()]);
	}

	public HelpDocSoap() {
	}

	public long getPrimaryKey() {
		return _helpDocId;
	}

	public void setPrimaryKey(long pk) {
		setHelpDocId(pk);
	}

	public long getHelpDocId() {
		return _helpDocId;
	}

	public void setHelpDocId(long helpDocId) {
		_helpDocId = helpDocId;
	}

	public String getPointer() {
		return _pointer;
	}

	public void setPointer(String pointer) {
		_pointer = pointer;
	}

	public String getLink() {
		return _link;
	}

	public void setLink(String link) {
		_link = link;
	}

	public String getDescription() {
		return _description;
	}

	public void setDescription(String description) {
		_description = description;
	}

	public long getHelpDocConfigurationId() {
		return _helpDocConfigurationId;
	}

	public void setHelpDocConfigurationId(long helpDocConfigurationId) {
		_helpDocConfigurationId = helpDocConfigurationId;
	}

	private long _helpDocId;
	private String _pointer;
	private String _link;
	private String _description;
	private long _helpDocConfigurationId;

}