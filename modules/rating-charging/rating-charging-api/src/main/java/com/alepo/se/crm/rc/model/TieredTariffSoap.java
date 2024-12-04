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
package com.alepo.se.crm.rc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.TieredTariffServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TieredTariffSoap implements Serializable
{

    public static TieredTariffSoap toSoapModel(TieredTariff model)
    {
        TieredTariffSoap soapModel = new TieredTariffSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTieredTariffIndex(model.getTieredTariffIndex());
        soapModel.setTieredTariffPolicyIndex(model.getTieredTariffPolicyIndex());
        soapModel.setTimeOnline(model.getTimeOnline());
        soapModel.setTier(model.getTier());
        soapModel.setTierUnit(model.getTierUnit());
        soapModel.setRatePlanIndex(model.getRatePlanIndex());
        soapModel.setFixedCharge(model.getFixedCharge());
        soapModel.setBankForFixedCharge(model.getBankForFixedCharge());
        return soapModel;
    }


    public static TieredTariffSoap[] toSoapModels(TieredTariff[] models)
    {
        TieredTariffSoap[] soapModels = new TieredTariffSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TieredTariffSoap[][] toSoapModels(TieredTariff[][] models)
    {
        TieredTariffSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TieredTariffSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TieredTariffSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TieredTariffSoap[] toSoapModels(List<TieredTariff> models)
    {
        List<TieredTariffSoap> soapModels = new ArrayList<TieredTariffSoap>(models.size());
        for (TieredTariff model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TieredTariffSoap[soapModels.size()]);
    }


    public TieredTariffSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _tieredTariffIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTieredTariffIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTieredTariffIndex()
    {
        return _tieredTariffIndex;
    }


    public void setTieredTariffIndex(long tieredTariffIndex)
    {
        _tieredTariffIndex = tieredTariffIndex;
    }


    public int getTieredTariffPolicyIndex()
    {
        return _tieredTariffPolicyIndex;
    }


    public void setTieredTariffPolicyIndex(int tieredTariffPolicyIndex)
    {
        _tieredTariffPolicyIndex = tieredTariffPolicyIndex;
    }


    public int getTimeOnline()
    {
        return _timeOnline;
    }


    public void setTimeOnline(int timeOnline)
    {
        _timeOnline = timeOnline;
    }


    public double getTier()
    {
        return _tier;
    }


    public void setTier(double tier)
    {
        _tier = tier;
    }


    public int getTierUnit()
    {
        return _tierUnit;
    }


    public void setTierUnit(int tierUnit)
    {
        _tierUnit = tierUnit;
    }


    public int getRatePlanIndex()
    {
        return _ratePlanIndex;
    }


    public void setRatePlanIndex(int ratePlanIndex)
    {
        _ratePlanIndex = ratePlanIndex;
    }


    public double getFixedCharge()
    {
        return _fixedCharge;
    }


    public void setFixedCharge(double fixedCharge)
    {
        _fixedCharge = fixedCharge;
    }


    public int getBankForFixedCharge()
    {
        return _bankForFixedCharge;
    }


    public void setBankForFixedCharge(int bankForFixedCharge)
    {
        _bankForFixedCharge = bankForFixedCharge;
    }

    private long _companyId;
    private long _tieredTariffIndex;
    private int _tieredTariffPolicyIndex;
    private int _timeOnline;
    private double _tier;
    private int _tierUnit;
    private int _ratePlanIndex;
    private double _fixedCharge;
    private int _bankForFixedCharge;
}