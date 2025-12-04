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
package com.alepo.se.crm.pc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.RolloverPoliciesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class RolloverPoliciesSoap implements Serializable
{

    public static RolloverPoliciesSoap toSoapModel(RolloverPolicies model)
    {
        RolloverPoliciesSoap soapModel = new RolloverPoliciesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRolloverPolicyIndex(model.getRolloverPolicyIndex());
        soapModel.setRolloverPolicyName(model.getRolloverPolicyName());
        soapModel.setDescription(model.getDescription());
        soapModel.setBankCategory(model.getBankCategory());
        soapModel.setRolloverAmountType(model.getRolloverAmountType());
        soapModel.setRolloverAmount(model.getRolloverAmount());
        soapModel.setCarryForwardRolloverAmountInto(model.getCarryForwardRolloverAmountInto());
        soapModel.setRolloverBank(model.getRolloverBank());
        soapModel.setMaxBankLimit(model.getMaxBankLimit());
        soapModel.setValidFor(model.getValidFor());
        soapModel.setCarryForwardAcrossCycles(model.isCarryForwardAcrossCycles());
        return soapModel;
    }


    public static RolloverPoliciesSoap[] toSoapModels(RolloverPolicies[] models)
    {
        RolloverPoliciesSoap[] soapModels = new RolloverPoliciesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static RolloverPoliciesSoap[][] toSoapModels(RolloverPolicies[][] models)
    {
        RolloverPoliciesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new RolloverPoliciesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new RolloverPoliciesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static RolloverPoliciesSoap[] toSoapModels(List<RolloverPolicies> models)
    {
        List<RolloverPoliciesSoap> soapModels = new ArrayList<RolloverPoliciesSoap>(models.size());
        for (RolloverPolicies model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new RolloverPoliciesSoap[soapModels.size()]);
    }


    public RolloverPoliciesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _rolloverPolicyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setRolloverPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRolloverPolicyIndex()
    {
        return _rolloverPolicyIndex;
    }


    public void setRolloverPolicyIndex(long rolloverPolicyIndex)
    {
        _rolloverPolicyIndex = rolloverPolicyIndex;
    }


    public String getRolloverPolicyName()
    {
        return _rolloverPolicyName;
    }


    public void setRolloverPolicyName(String rolloverPolicyName)
    {
        _rolloverPolicyName = rolloverPolicyName;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public long getBankCategory()
    {
        return _bankCategory;
    }


    public void setBankCategory(long bankCategory)
    {
        _bankCategory = bankCategory;
    }


    public int getRolloverAmountType()
    {
        return _rolloverAmountType;
    }


    public void setRolloverAmountType(int rolloverAmountType)
    {
        _rolloverAmountType = rolloverAmountType;
    }


    public long getRolloverAmount()
    {
        return _rolloverAmount;
    }


    public void setRolloverAmount(long rolloverAmount)
    {
        _rolloverAmount = rolloverAmount;
    }


    public int getCarryForwardRolloverAmountInto()
    {
        return _carryForwardRolloverAmountInto;
    }


    public void setCarryForwardRolloverAmountInto(int carryForwardRolloverAmountInto)
    {
        _carryForwardRolloverAmountInto = carryForwardRolloverAmountInto;
    }


    public long getRolloverBank()
    {
        return _rolloverBank;
    }


    public void setRolloverBank(long rolloverBank)
    {
        _rolloverBank = rolloverBank;
    }


    public long getMaxBankLimit()
    {
        return _maxBankLimit;
    }


    public void setMaxBankLimit(long maxBankLimit)
    {
        _maxBankLimit = maxBankLimit;
    }


    public long getValidFor()
    {
        return _validFor;
    }


    public void setValidFor(long validFor)
    {
        _validFor = validFor;
    }


    public boolean getCarryForwardAcrossCycles()
    {
        return _carryForwardAcrossCycles;
    }


    public boolean isCarryForwardAcrossCycles()
    {
        return _carryForwardAcrossCycles;
    }


    public void setCarryForwardAcrossCycles(boolean carryForwardAcrossCycles)
    {
        _carryForwardAcrossCycles = carryForwardAcrossCycles;
    }

    private long _companyId;
    private long _rolloverPolicyIndex;
    private String _rolloverPolicyName;
    private String _description;
    private long _bankCategory;
    private int _rolloverAmountType;
    private long _rolloverAmount;
    private int _carryForwardRolloverAmountInto;
    private long _rolloverBank;
    private long _maxBankLimit;
    private long _validFor;
    private boolean _carryForwardAcrossCycles;
}