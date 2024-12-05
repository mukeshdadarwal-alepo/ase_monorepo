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
package com.alepo.se.crm.billing.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.billing.service.http.InstalmentChargeServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class InstalmentChargeSoap implements Serializable
{

    public static InstalmentChargeSoap toSoapModel(InstalmentCharge model)
    {
        InstalmentChargeSoap soapModel = new InstalmentChargeSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setInstalmentChargeIndex(model.getInstalmentChargeIndex());
        soapModel.setServiceOptionIndex(model.getServiceOptionIndex());
        soapModel.setServiceIndex(model.getServiceIndex());
        soapModel.setBilled(model.getBilled());
        soapModel.setCharge(model.getCharge());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setChargeDate(model.getChargeDate());
        soapModel.setBillDate(model.getBillDate());
        soapModel.setProductIndex(model.getProductIndex());
        soapModel.setChargeType(model.getChargeType());
        soapModel.setInstalmentNumber(model.getInstalmentNumber());
        soapModel.setBillIndex(model.getBillIndex());
        return soapModel;
    }


    public static InstalmentChargeSoap[] toSoapModels(InstalmentCharge[] models)
    {
        InstalmentChargeSoap[] soapModels = new InstalmentChargeSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static InstalmentChargeSoap[][] toSoapModels(InstalmentCharge[][] models)
    {
        InstalmentChargeSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new InstalmentChargeSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new InstalmentChargeSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static InstalmentChargeSoap[] toSoapModels(List<InstalmentCharge> models)
    {
        List<InstalmentChargeSoap> soapModels = new ArrayList<InstalmentChargeSoap>(models.size());
        for (InstalmentCharge model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new InstalmentChargeSoap[soapModels.size()]);
    }


    public InstalmentChargeSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _instalmentChargeIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setInstalmentChargeIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getInstalmentChargeIndex()
    {
        return _instalmentChargeIndex;
    }


    public void setInstalmentChargeIndex(long instalmentChargeIndex)
    {
        _instalmentChargeIndex = instalmentChargeIndex;
    }


    public Long getServiceOptionIndex()
    {
        return _serviceOptionIndex;
    }


    public void setServiceOptionIndex(Long serviceOptionIndex)
    {
        _serviceOptionIndex = serviceOptionIndex;
    }


    public Long getServiceIndex()
    {
        return _serviceIndex;
    }


    public void setServiceIndex(Long serviceIndex)
    {
        _serviceIndex = serviceIndex;
    }


    public int getBilled()
    {
        return _billed;
    }


    public void setBilled(int billed)
    {
        _billed = billed;
    }


    public double getCharge()
    {
        return _charge;
    }


    public void setCharge(double charge)
    {
        _charge = charge;
    }


    public Long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(Long userIndex)
    {
        _userIndex = userIndex;
    }


    public Date getChargeDate()
    {
        return _chargeDate;
    }


    public void setChargeDate(Date chargeDate)
    {
        _chargeDate = chargeDate;
    }


    public Date getBillDate()
    {
        return _billDate;
    }


    public void setBillDate(Date billDate)
    {
        _billDate = billDate;
    }


    public Long getProductIndex()
    {
        return _productIndex;
    }


    public void setProductIndex(Long productIndex)
    {
        _productIndex = productIndex;
    }


    public int getChargeType()
    {
        return _chargeType;
    }


    public void setChargeType(int chargeType)
    {
        _chargeType = chargeType;
    }


    public int getInstalmentNumber()
    {
        return _instalmentNumber;
    }


    public void setInstalmentNumber(int instalmentNumber)
    {
        _instalmentNumber = instalmentNumber;
    }


    public long getBillIndex()
    {
        return _billIndex;
    }


    public void setBillIndex(long billIndex)
    {
        _billIndex = billIndex;
    }

    private long _companyId;
    private long _instalmentChargeIndex;
    private Long _serviceOptionIndex;
    private Long _serviceIndex;
    private int _billed;
    private double _charge;
    private Long _userIndex;
    private Date _chargeDate;
    private Date _billDate;
    private Long _productIndex;
    private int _chargeType;
    private int _instalmentNumber;
    private long _billIndex;
}