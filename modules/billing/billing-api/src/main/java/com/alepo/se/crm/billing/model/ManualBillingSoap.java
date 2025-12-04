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
 * {@link com.alepo.se.crm.billing.service.http.ManualBillingServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ManualBillingSoap implements Serializable
{

    public static ManualBillingSoap toSoapModel(ManualBilling model)
    {
        ManualBillingSoap soapModel = new ManualBillingSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setManualBillingIndex(model.getManualBillingIndex());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setType(model.getType());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setCreator(model.getCreator());
        soapModel.setCharge(model.getCharge());
        soapModel.setRemark(model.getRemark());
        soapModel.setChargeGlCode(model.getChargeGlCode());
        soapModel.setChargePolicyIndex(model.getChargePolicyIndex());
        soapModel.setStatus(model.getStatus());
        soapModel.setInfo1(model.getInfo1());
        soapModel.setInfo2(model.getInfo2());
        return soapModel;
    }


    public static ManualBillingSoap[] toSoapModels(ManualBilling[] models)
    {
        ManualBillingSoap[] soapModels = new ManualBillingSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ManualBillingSoap[][] toSoapModels(ManualBilling[][] models)
    {
        ManualBillingSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ManualBillingSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ManualBillingSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ManualBillingSoap[] toSoapModels(List<ManualBilling> models)
    {
        List<ManualBillingSoap> soapModels = new ArrayList<ManualBillingSoap>(models.size());
        for (ManualBilling model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ManualBillingSoap[soapModels.size()]);
    }


    public ManualBillingSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _manualBillingIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setManualBillingIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getManualBillingIndex()
    {
        return _manualBillingIndex;
    }


    public void setManualBillingIndex(long manualBillingIndex)
    {
        _manualBillingIndex = manualBillingIndex;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public int getType()
    {
        return _type;
    }


    public void setType(int type)
    {
        _type = type;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public long getCreator()
    {
        return _creator;
    }


    public void setCreator(long creator)
    {
        _creator = creator;
    }


    public float getCharge()
    {
        return _charge;
    }


    public void setCharge(float charge)
    {
        _charge = charge;
    }


    public String getRemark()
    {
        return _remark;
    }


    public void setRemark(String remark)
    {
        _remark = remark;
    }


    public int getChargeGlCode()
    {
        return _chargeGlCode;
    }


    public void setChargeGlCode(int chargeGlCode)
    {
        _chargeGlCode = chargeGlCode;
    }


    public int getChargePolicyIndex()
    {
        return _chargePolicyIndex;
    }


    public void setChargePolicyIndex(int chargePolicyIndex)
    {
        _chargePolicyIndex = chargePolicyIndex;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public String getInfo1()
    {
        return _info1;
    }


    public void setInfo1(String info1)
    {
        _info1 = info1;
    }


    public String getInfo2()
    {
        return _info2;
    }


    public void setInfo2(String info2)
    {
        _info2 = info2;
    }

    private long _companyId;
    private long _manualBillingIndex;
    private Date _createDate;
    private int _type;
    private long _userIndex;
    private long _creator;
    private float _charge;
    private String _remark;
    private int _chargeGlCode;
    private int _chargePolicyIndex;
    private int _status;
    private String _info1;
    private String _info2;
}