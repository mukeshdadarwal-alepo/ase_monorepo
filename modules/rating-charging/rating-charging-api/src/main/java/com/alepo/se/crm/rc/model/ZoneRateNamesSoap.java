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
 * {@link com.alepo.se.crm.rc.service.http.ZoneRateNamesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ZoneRateNamesSoap implements Serializable
{

    public static ZoneRateNamesSoap toSoapModel(ZoneRateNames model)
    {
        ZoneRateNamesSoap soapModel = new ZoneRateNamesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setZoneRateID(model.getZoneRateID());
        soapModel.setZoneRateName(model.getZoneRateName());
        soapModel.setZoneRateDescription(model.getZoneRateDescription());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setIsRoute(model.getIsRoute());
        return soapModel;
    }


    public static ZoneRateNamesSoap[] toSoapModels(ZoneRateNames[] models)
    {
        ZoneRateNamesSoap[] soapModels = new ZoneRateNamesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ZoneRateNamesSoap[][] toSoapModels(ZoneRateNames[][] models)
    {
        ZoneRateNamesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ZoneRateNamesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ZoneRateNamesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ZoneRateNamesSoap[] toSoapModels(List<ZoneRateNames> models)
    {
        List<ZoneRateNamesSoap> soapModels = new ArrayList<ZoneRateNamesSoap>(models.size());
        for (ZoneRateNames model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ZoneRateNamesSoap[soapModels.size()]);
    }


    public ZoneRateNamesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _zoneRateID;
    }


    public void setPrimaryKey(long pk)
    {
        setZoneRateID(pk);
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


    public String getZoneRateName()
    {
        return _zoneRateName;
    }


    public void setZoneRateName(String zoneRateName)
    {
        _zoneRateName = zoneRateName;
    }


    public String getZoneRateDescription()
    {
        return _zoneRateDescription;
    }


    public void setZoneRateDescription(String zoneRateDescription)
    {
        _zoneRateDescription = zoneRateDescription;
    }


    public int getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(int affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public int getIsRoute()
    {
        return _isRoute;
    }


    public void setIsRoute(int isRoute)
    {
        _isRoute = isRoute;
    }

    private long _companyId;
    private long _zoneRateID;
    private String _zoneRateName;
    private String _zoneRateDescription;
    private int _affiliateIndex;
    private int _isRoute;
}