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

package com.alepo.se.crm.inventory.model;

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
public class CustomInventoryQuerySoap implements Serializable {

	public static CustomInventoryQuerySoap toSoapModel(
		CustomInventoryQuery model) {

		CustomInventoryQuerySoap soapModel = new CustomInventoryQuerySoap();

		soapModel.setQueryId(model.getQueryId());

		return soapModel;
	}

	public static CustomInventoryQuerySoap[] toSoapModels(
		CustomInventoryQuery[] models) {

		CustomInventoryQuerySoap[] soapModels =
			new CustomInventoryQuerySoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static CustomInventoryQuerySoap[][] toSoapModels(
		CustomInventoryQuery[][] models) {

		CustomInventoryQuerySoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels =
				new CustomInventoryQuerySoap[models.length][models[0].length];
		}
		else {
			soapModels = new CustomInventoryQuerySoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static CustomInventoryQuerySoap[] toSoapModels(
		List<CustomInventoryQuery> models) {

		List<CustomInventoryQuerySoap> soapModels =
			new ArrayList<CustomInventoryQuerySoap>(models.size());

		for (CustomInventoryQuery model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(
			new CustomInventoryQuerySoap[soapModels.size()]);
	}

	public CustomInventoryQuerySoap() {
	}

	public long getPrimaryKey() {
		return _queryId;
	}

	public void setPrimaryKey(long pk) {
		setQueryId(pk);
	}

	public long getQueryId() {
		return _queryId;
	}

	public void setQueryId(long queryId) {
		_queryId = queryId;
	}

	private long _queryId;

}