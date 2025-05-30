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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.CreditTransferPolicyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CreditTransferPolicySoap implements Serializable
{

    public static CreditTransferPolicySoap toSoapModel(CreditTransferPolicy model)
    {
        CreditTransferPolicySoap soapModel = new CreditTransferPolicySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setCreditTransferPolicyIndex(model.getCreditTransferPolicyIndex());
        soapModel.setPolicyName(model.getPolicyName());
        soapModel.setAllowedPlanIndex(model.getAllowedPlanIndex());
        soapModel.setDestPlanIndex(model.getDestPlanIndex());
        soapModel.setAllowedTransfer(model.getAllowedTransfer());
        soapModel.setDataCommissionUnit(model.getDataCommissionUnit());
        soapModel.setChargeAmount(model.getChargeAmount());
        soapModel.setDataCommission(model.getDataCommission());
        soapModel.setChargeAmountType(model.getChargeAmountType());
        soapModel.setDataCommissionType(model.getDataCommissionType());
        soapModel.setStartDate(model.getStartDate());
        soapModel.setEndDate(model.getEndDate());
        soapModel.setDescription(model.getDescription());
        return soapModel;
    }


    public static CreditTransferPolicySoap[] toSoapModels(CreditTransferPolicy[] models)
    {
        CreditTransferPolicySoap[] soapModels = new CreditTransferPolicySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CreditTransferPolicySoap[][] toSoapModels(CreditTransferPolicy[][] models)
    {
        CreditTransferPolicySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CreditTransferPolicySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CreditTransferPolicySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CreditTransferPolicySoap[] toSoapModels(List<CreditTransferPolicy> models)
    {
        List<CreditTransferPolicySoap> soapModels = new ArrayList<CreditTransferPolicySoap>(models.size());
        for (CreditTransferPolicy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CreditTransferPolicySoap[soapModels.size()]);
    }


    public CreditTransferPolicySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _creditTransferPolicyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setCreditTransferPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getCreditTransferPolicyIndex()
    {
        return _creditTransferPolicyIndex;
    }


    public void setCreditTransferPolicyIndex(long creditTransferPolicyIndex)
    {
        _creditTransferPolicyIndex = creditTransferPolicyIndex;
    }


    public String getPolicyName()
    {
        return _policyName;
    }


    public void setPolicyName(String policyName)
    {
        _policyName = policyName;
    }


    public String getAllowedPlanIndex()
    {
        return _allowedPlanIndex;
    }


    public void setAllowedPlanIndex(String allowedPlanIndex)
    {
        _allowedPlanIndex = allowedPlanIndex;
    }


    public String getDestPlanIndex()
    {
        return _destPlanIndex;
    }


    public void setDestPlanIndex(String destPlanIndex)
    {
        _destPlanIndex = destPlanIndex;
    }


    public String getAllowedTransfer()
    {
        return _allowedTransfer;
    }


    public void setAllowedTransfer(String allowedTransfer)
    {
        _allowedTransfer = allowedTransfer;
    }


    public String getDataCommissionUnit()
    {
        return _dataCommissionUnit;
    }


    public void setDataCommissionUnit(String dataCommissionUnit)
    {
        _dataCommissionUnit = dataCommissionUnit;
    }


    public double getChargeAmount()
    {
        return _chargeAmount;
    }


    public void setChargeAmount(double chargeAmount)
    {
        _chargeAmount = chargeAmount;
    }


    public double getDataCommission()
    {
        return _dataCommission;
    }


    public void setDataCommission(double dataCommission)
    {
        _dataCommission = dataCommission;
    }


    public Integer getChargeAmountType()
    {
        return _chargeAmountType;
    }


    public void setChargeAmountType(Integer chargeAmountType)
    {
        _chargeAmountType = chargeAmountType;
    }


    public Integer getDataCommissionType()
    {
        return _dataCommissionType;
    }


    public void setDataCommissionType(Integer dataCommissionType)
    {
        _dataCommissionType = dataCommissionType;
    }


    public Date getStartDate()
    {
        return _startDate;
    }


    public void setStartDate(Date startDate)
    {
        _startDate = startDate;
    }


    public Date getEndDate()
    {
        return _endDate;
    }


    public void setEndDate(Date endDate)
    {
        _endDate = endDate;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }

    private long _companyId;
    private long _creditTransferPolicyIndex;
    private String _policyName;
    private String _allowedPlanIndex;
    private String _destPlanIndex;
    private String _allowedTransfer;
    private String _dataCommissionUnit;
    private double _chargeAmount;
    private double _dataCommission;
    private Integer _chargeAmountType;
    private Integer _dataCommissionType;
    private Date _startDate;
    private Date _endDate;
    private String _description;
}