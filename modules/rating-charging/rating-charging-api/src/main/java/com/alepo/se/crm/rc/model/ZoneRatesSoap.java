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

import com.alepo.se.crm.rc.service.persistence.ZoneRatesPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.ZoneRatesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ZoneRatesSoap implements Serializable
{

    public static ZoneRatesSoap toSoapModel(ZoneRates model)
    {
        ZoneRatesSoap soapModel = new ZoneRatesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setZoneRateID(model.getZoneRateID());
        soapModel.setNumberPrefix(model.getNumberPrefix());
        soapModel.setConnectFee(model.getConnectFee());
        soapModel.setFirstUnitSec(model.getFirstUnitSec());
        soapModel.setNextUnitSec(model.getNextUnitSec());
        soapModel.setPerMinFeeFirstUnit(model.getPerMinFeeFirstUnit());
        soapModel.setPerMinFeeNextUnit(model.getPerMinFeeNextUnit());
        soapModel.setCountryCode(model.getCountryCode());
        soapModel.setArea(model.getArea());
        soapModel.setRouteHints(model.getRouteHints());
        soapModel.setBlockNumberPrefix(model.isBlockNumberPrefix());
        soapModel.setTimeBillingMetaGroupIndex(model.getTimeBillingMetaGroupIndex());
        soapModel.setDestinationBanks(model.getDestinationBanks());
        return soapModel;
    }


    public static ZoneRatesSoap[] toSoapModels(ZoneRates[] models)
    {
        ZoneRatesSoap[] soapModels = new ZoneRatesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ZoneRatesSoap[][] toSoapModels(ZoneRates[][] models)
    {
        ZoneRatesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ZoneRatesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ZoneRatesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ZoneRatesSoap[] toSoapModels(List<ZoneRates> models)
    {
        List<ZoneRatesSoap> soapModels = new ArrayList<ZoneRatesSoap>(models.size());
        for (ZoneRates model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ZoneRatesSoap[soapModels.size()]);
    }


    public ZoneRatesSoap()
    {
    }


    public ZoneRatesPK getPrimaryKey()
    {
        return new ZoneRatesPK(_zoneRateID, _numberPrefix);
    }


    public void setPrimaryKey(ZoneRatesPK pk)
    {
        setZoneRateID(pk.zoneRateID);
        setNumberPrefix(pk.numberPrefix);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getZoneRateID()
    {
        return _zoneRateID;
    }


    public void setZoneRateID(long zoneRateID)
    {
        _zoneRateID = zoneRateID;
    }


    public String getNumberPrefix()
    {
        return _numberPrefix;
    }


    public void setNumberPrefix(String numberPrefix)
    {
        _numberPrefix = numberPrefix;
    }


    public float getConnectFee()
    {
        return _connectFee;
    }


    public void setConnectFee(float connectFee)
    {
        _connectFee = connectFee;
    }


    public int getFirstUnitSec()
    {
        return _firstUnitSec;
    }


    public void setFirstUnitSec(int firstUnitSec)
    {
        _firstUnitSec = firstUnitSec;
    }


    public int getNextUnitSec()
    {
        return _nextUnitSec;
    }


    public void setNextUnitSec(int nextUnitSec)
    {
        _nextUnitSec = nextUnitSec;
    }


    public float getPerMinFeeFirstUnit()
    {
        return _perMinFeeFirstUnit;
    }


    public void setPerMinFeeFirstUnit(float perMinFeeFirstUnit)
    {
        _perMinFeeFirstUnit = perMinFeeFirstUnit;
    }


    public float getPerMinFeeNextUnit()
    {
        return _perMinFeeNextUnit;
    }


    public void setPerMinFeeNextUnit(float perMinFeeNextUnit)
    {
        _perMinFeeNextUnit = perMinFeeNextUnit;
    }


    public String getCountryCode()
    {
        return _countryCode;
    }


    public void setCountryCode(String countryCode)
    {
        _countryCode = countryCode;
    }


    public String getArea()
    {
        return _area;
    }


    public void setArea(String area)
    {
        _area = area;
    }


    public String getRouteHints()
    {
        return _routeHints;
    }


    public void setRouteHints(String routeHints)
    {
        _routeHints = routeHints;
    }


    public boolean getBlockNumberPrefix()
    {
        return _blockNumberPrefix;
    }


    public boolean isBlockNumberPrefix()
    {
        return _blockNumberPrefix;
    }


    public void setBlockNumberPrefix(boolean blockNumberPrefix)
    {
        _blockNumberPrefix = blockNumberPrefix;
    }


    public int getTimeBillingMetaGroupIndex()
    {
        return _timeBillingMetaGroupIndex;
    }


    public void setTimeBillingMetaGroupIndex(int timeBillingMetaGroupIndex)
    {
        _timeBillingMetaGroupIndex = timeBillingMetaGroupIndex;
    }


    public String getDestinationBanks()
    {
        return _destinationBanks;
    }


    public void setDestinationBanks(String destinationBanks)
    {
        _destinationBanks = destinationBanks;
    }

    private long _companyId;
    private long _zoneRateID;
    private String _numberPrefix;
    private float _connectFee;
    private int _firstUnitSec;
    private int _nextUnitSec;
    private float _perMinFeeFirstUnit;
    private float _perMinFeeNextUnit;
    private String _countryCode;
    private String _area;
    private String _routeHints;
    private boolean _blockNumberPrefix;
    private int _timeBillingMetaGroupIndex;
    private String _destinationBanks;
}