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
public class HelpDocConfigurationSoap implements Serializable {

	public static HelpDocConfigurationSoap toSoapModel(
		HelpDocConfiguration model) {

		HelpDocConfigurationSoap soapModel = new HelpDocConfigurationSoap();

		soapModel.setHelpDocConfigurationId(model.getHelpDocConfigurationId());
		soapModel.setPagename(model.getPagename());
		soapModel.setUrl(model.getUrl());
		soapModel.setSuffix(model.getSuffix());
		soapModel.setUrlparameters(model.getUrlparameters());

		return soapModel;
	}

	public static HelpDocConfigurationSoap[] toSoapModels(
		HelpDocConfiguration[] models) {

		HelpDocConfigurationSoap[] soapModels =
			new HelpDocConfigurationSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static HelpDocConfigurationSoap[][] toSoapModels(
		HelpDocConfiguration[][] models) {

		HelpDocConfigurationSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels =
				new HelpDocConfigurationSoap[models.length][models[0].length];
		}
		else {
			soapModels = new HelpDocConfigurationSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static HelpDocConfigurationSoap[] toSoapModels(
		List<HelpDocConfiguration> models) {

		List<HelpDocConfigurationSoap> soapModels =
			new ArrayList<HelpDocConfigurationSoap>(models.size());

		for (HelpDocConfiguration model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(
			new HelpDocConfigurationSoap[soapModels.size()]);
	}

	public HelpDocConfigurationSoap() {
	}

	public long getPrimaryKey() {
		return _helpDocConfigurationId;
	}

	public void setPrimaryKey(long pk) {
		setHelpDocConfigurationId(pk);
	}

	public long getHelpDocConfigurationId() {
		return _helpDocConfigurationId;
	}

	public void setHelpDocConfigurationId(long helpDocConfigurationId) {
		_helpDocConfigurationId = helpDocConfigurationId;
	}

	public String getPagename() {
		return _pagename;
	}

	public void setPagename(String pagename) {
		_pagename = pagename;
	}

	public String getUrl() {
		return _url;
	}

	public void setUrl(String url) {
		_url = url;
	}

	public String getSuffix() {
		return _suffix;
	}

	public void setSuffix(String suffix) {
		_suffix = suffix;
	}

	public String getUrlparameters() {
		return _urlparameters;
	}

	public void setUrlparameters(String urlparameters) {
		_urlparameters = urlparameters;
	}

	private long _helpDocConfigurationId;
	private String _pagename;
	private String _url;
	private String _suffix;
	private String _urlparameters;

}