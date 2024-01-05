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

package com.alepo.se.crm.archive.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * This class is used by SOAP remote services, specifically {@link com.alepo.se.crm.archive.service.http.BankInstancesHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BankInstancesHistorySoap implements Serializable {

	public static BankInstancesHistorySoap toSoapModel(
		BankInstancesHistory model) {

		BankInstancesHistorySoap soapModel = new BankInstancesHistorySoap();

		soapModel.setHistoryDate(model.getHistoryDate());
		soapModel.setBankInstanceIndex(model.getBankInstanceIndex());
		soapModel.setSubscriptionIndex(model.getSubscriptionIndex());
		soapModel.setBankTypeIndex(model.getBankTypeIndex());
		soapModel.setCrmSystemId(model.getCrmSystemId());
		soapModel.setBalance(model.getBalance());
		soapModel.setReservedUnits(model.getReservedUnits());
		soapModel.setValidityDate(model.getValidityDate());
		soapModel.setAssociatedServices(model.getAssociatedServices());
		soapModel.setAccumulatedUsage(model.getAccumulatedUsage());
		soapModel.setCreditLimit(model.getCreditLimit());
		soapModel.setIsUnlimitedBank(model.getIsUnlimitedBank());

		return soapModel;
	}

	public static BankInstancesHistorySoap[] toSoapModels(
		BankInstancesHistory[] models) {

		BankInstancesHistorySoap[] soapModels =
			new BankInstancesHistorySoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static BankInstancesHistorySoap[][] toSoapModels(
		BankInstancesHistory[][] models) {

		BankInstancesHistorySoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels =
				new BankInstancesHistorySoap[models.length][models[0].length];
		}
		else {
			soapModels = new BankInstancesHistorySoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static BankInstancesHistorySoap[] toSoapModels(
		List<BankInstancesHistory> models) {

		List<BankInstancesHistorySoap> soapModels =
			new ArrayList<BankInstancesHistorySoap>(models.size());

		for (BankInstancesHistory model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(
			new BankInstancesHistorySoap[soapModels.size()]);
	}

	public BankInstancesHistorySoap() {
	}

	public long getPrimaryKey() {
		return _bankInstanceIndex;
	}

	public void setPrimaryKey(long pk) {
		setBankInstanceIndex(pk);
	}

	public Date getHistoryDate() {
		return _historyDate;
	}

	public void setHistoryDate(Date historyDate) {
		_historyDate = historyDate;
	}

	public long getBankInstanceIndex() {
		return _bankInstanceIndex;
	}

	public void setBankInstanceIndex(long bankInstanceIndex) {
		_bankInstanceIndex = bankInstanceIndex;
	}

	public long getSubscriptionIndex() {
		return _subscriptionIndex;
	}

	public void setSubscriptionIndex(long subscriptionIndex) {
		_subscriptionIndex = subscriptionIndex;
	}

	public long getBankTypeIndex() {
		return _bankTypeIndex;
	}

	public void setBankTypeIndex(long bankTypeIndex) {
		_bankTypeIndex = bankTypeIndex;
	}

	public String getCrmSystemId() {
		return _crmSystemId;
	}

	public void setCrmSystemId(String crmSystemId) {
		_crmSystemId = crmSystemId;
	}

	public Double getBalance() {
		return _balance;
	}

	public void setBalance(Double balance) {
		_balance = balance;
	}

	public Double getReservedUnits() {
		return _reservedUnits;
	}

	public void setReservedUnits(Double reservedUnits) {
		_reservedUnits = reservedUnits;
	}

	public Date getValidityDate() {
		return _validityDate;
	}

	public void setValidityDate(Date validityDate) {
		_validityDate = validityDate;
	}

	public String getAssociatedServices() {
		return _associatedServices;
	}

	public void setAssociatedServices(String associatedServices) {
		_associatedServices = associatedServices;
	}

	public Double getAccumulatedUsage() {
		return _accumulatedUsage;
	}

	public void setAccumulatedUsage(Double accumulatedUsage) {
		_accumulatedUsage = accumulatedUsage;
	}

	public Double getCreditLimit() {
		return _creditLimit;
	}

	public void setCreditLimit(Double creditLimit) {
		_creditLimit = creditLimit;
	}

	public int getIsUnlimitedBank() {
		return _isUnlimitedBank;
	}

	public void setIsUnlimitedBank(int isUnlimitedBank) {
		_isUnlimitedBank = isUnlimitedBank;
	}

	private Date _historyDate;
	private long _bankInstanceIndex;
	private long _subscriptionIndex;
	private long _bankTypeIndex;
	private String _crmSystemId;
	private Double _balance;
	private Double _reservedUnits;
	private Date _validityDate;
	private String _associatedServices;
	private Double _accumulatedUsage;
	private Double _creditLimit;
	private int _isUnlimitedBank;

}