/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.subscriber.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.BankInstancesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BankInstancesSoap implements Serializable
{

	public static BankInstancesSoap toSoapModel(BankInstances model) {
		BankInstancesSoap soapModel = new BankInstancesSoap();
		soapModel.setCompanyId(model.getCompanyId());
		soapModel.setBankInstanceIndex(model.getBankInstanceIndex());
		soapModel.setSubscriptionIndex(model.getSubscriptionIndex());
		soapModel.setBankTypeIndex(model.getBankTypeIndex());
		soapModel.setCrmSystemId(model.getCrmSystemId());
		soapModel.setBalance(model.getBalance());
		soapModel.setAccumulatedUsage(model.getAccumulatedUsage());
		soapModel.setStartDate(model.getStartDate());
		soapModel.setValidityDate(model.getValidityDate());
		soapModel.setAssociatedServices(model.getAssociatedServices());
		soapModel.setCreditLimit(model.getCreditLimit());
		soapModel.setCreditLine(model.getCreditLine());
		soapModel.setIsUnlimitedBank(model.getIsUnlimitedBank());
		soapModel.setSubscriptionIdentifierIndex(model.getSubscriptionIdentifierIndex());
		soapModel.setFeatures(model.getFeatures());
		soapModel.setPreviousBalance(model.getPreviousBalance());
		soapModel.setRecurringBalance(model.getRecurringBalance());
		soapModel.setReservedUnits(model.getReservedUnits());
		soapModel.setPriorityLevel(model.getPriorityLevel());
		soapModel.setActivationStatus(model.getActivationStatus());
		soapModel.setValidityDays(model.getValidityDays());
		soapModel.setOriginalBal(model.getOriginalBal());
		soapModel.setPcOfferName(model.getPcOfferName());
		return soapModel;
	}


    public static BankInstancesSoap[] toSoapModels(BankInstances[] models)
    {
        BankInstancesSoap[] soapModels = new BankInstancesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BankInstancesSoap[][] toSoapModels(BankInstances[][] models)
    {
        BankInstancesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BankInstancesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BankInstancesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BankInstancesSoap[] toSoapModels(List<BankInstances> models)
    {
        List<BankInstancesSoap> soapModels = new ArrayList<BankInstancesSoap>(models.size());
        for (BankInstances model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BankInstancesSoap[soapModels.size()]);
    }


    public BankInstancesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _bankInstanceIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setBankInstanceIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getBankInstanceIndex()
    {
        return _bankInstanceIndex;
    }


    public void setBankInstanceIndex(long bankInstanceIndex)
    {
        _bankInstanceIndex = bankInstanceIndex;
    }


    public long getSubscriptionIndex()
    {
        return _subscriptionIndex;
    }


    public void setSubscriptionIndex(long subscriptionIndex)
    {
        _subscriptionIndex = subscriptionIndex;
    }


    public long getBankTypeIndex()
    {
        return _bankTypeIndex;
    }


    public void setBankTypeIndex(long bankTypeIndex)
    {
        _bankTypeIndex = bankTypeIndex;
    }


    public String getCrmSystemId()
    {
        return _crmSystemId;
    }


    public void setCrmSystemId(String crmSystemId)
    {
        _crmSystemId = crmSystemId;
    }


    public Double getBalance()
    {
        return _balance;
    }


    public void setBalance(Double balance)
    {
        _balance = balance;
    }


    public double getAccumulatedUsage()
    {
        return _accumulatedUsage;
    }


    public void setAccumulatedUsage(double accumulatedUsage)
    {
        _accumulatedUsage = accumulatedUsage;
    }


    public Date getStartDate()
    {
        return _startDate;
    }


    public void setStartDate(Date startDate)
    {
        _startDate = startDate;
    }


    public Date getValidityDate()
    {
        return _validityDate;
    }


    public void setValidityDate(Date validityDate)
    {
        _validityDate = validityDate;
    }


    public String getAssociatedServices()
    {
        return _associatedServices;
    }


    public void setAssociatedServices(String associatedServices)
    {
        _associatedServices = associatedServices;
    }


    public Double getCreditLimit()
    {
        return _creditLimit;
    }


    public void setCreditLimit(Double creditLimit)
    {
        _creditLimit = creditLimit;
    }


    public Double getCreditLine()
    {
        return _creditLine;
    }


    public void setCreditLine(Double creditLine)
    {
        _creditLine = creditLine;
    }


    public int getIsUnlimitedBank()
    {
        return _isUnlimitedBank;
    }


    public void setIsUnlimitedBank(int isUnlimitedBank)
    {
        _isUnlimitedBank = isUnlimitedBank;
    }


    public long getSubscriptionIdentifierIndex()
    {
        return _subscriptionIdentifierIndex;
    }


    public void setSubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
    {
        _subscriptionIdentifierIndex = subscriptionIdentifierIndex;
    }


    public String getFeatures()
    {
        return _features;
    }


    public void setFeatures(String features)
    {
        _features = features;
    }


    public Double getPreviousBalance()
    {
        return _previousBalance;
    }


    public void setPreviousBalance(Double previousBalance)
    {
        _previousBalance = previousBalance;
    }


    public Double getRecurringBalance()
    {
        return _recurringBalance;
    }


    public void setRecurringBalance(Double recurringBalance)
    {
        _recurringBalance = recurringBalance;
    }


    public Double getReservedUnits()
    {
        return _reservedUnits;
    }

	public void setReservedUnits(Double reservedUnits) {
		_reservedUnits = reservedUnits;
	}

	public int getPriorityLevel() {
		return _priorityLevel;
	}

	public void setPriorityLevel(int priorityLevel) {
		_priorityLevel = priorityLevel;
	}

	public int getActivationStatus() {
		return _activationStatus;
	}

	public void setActivationStatus(int activationStatus) {
		_activationStatus = activationStatus;
	}

	public int getValidityDays() {
		return _validityDays;
	}

	public void setValidityDays(int validityDays) {
		_validityDays = validityDays;
	}

	public Double getOriginalBal() {
		return _originalBal;
	}

	public void setOriginalBal(Double originalBal) {
		_originalBal = originalBal;
	}

	public String getPcOfferName() {
		return _pcOfferName;
	}

	public void setPcOfferName(String pcOfferName) {
		_pcOfferName = pcOfferName;
	}

	private long _companyId;
	private long _bankInstanceIndex;
	private long _subscriptionIndex;
	private long _bankTypeIndex;
	private String _crmSystemId;
	private Double _balance;
	private double _accumulatedUsage;
	private Date _startDate;
	private Date _validityDate;
	private String _associatedServices;
	private Double _creditLimit;
	private Double _creditLine;
	private int _isUnlimitedBank;
	private long _subscriptionIdentifierIndex;
	private String _features;
	private Double _previousBalance;
	private Double _recurringBalance;
	private Double _reservedUnits;
	private int _priorityLevel;
	private int _activationStatus;
	private int _validityDays;
	private Double _originalBal;
	private String _pcOfferName;
}