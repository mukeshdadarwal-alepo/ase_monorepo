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
 * {@link com.alepo.se.crm.pc.service.http.LocationPlanMappingServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class LocationPlanMappingSoap implements Serializable
{

    public static LocationPlanMappingSoap toSoapModel(LocationPlanMapping model)
    {
        LocationPlanMappingSoap soapModel = new LocationPlanMappingSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setLocationPlanMappingIndex(model.getLocationPlanMappingIndex());
        soapModel.setLocationIndex(model.getLocationIndex());
        soapModel.setPlanIndex(model.getPlanIndex());
        return soapModel;
    }


    public static LocationPlanMappingSoap[] toSoapModels(LocationPlanMapping[] models)
    {
        LocationPlanMappingSoap[] soapModels = new LocationPlanMappingSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static LocationPlanMappingSoap[][] toSoapModels(LocationPlanMapping[][] models)
    {
        LocationPlanMappingSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new LocationPlanMappingSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new LocationPlanMappingSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static LocationPlanMappingSoap[] toSoapModels(List<LocationPlanMapping> models)
    {
        List<LocationPlanMappingSoap> soapModels = new ArrayList<LocationPlanMappingSoap>(models.size());
        for (LocationPlanMapping model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new LocationPlanMappingSoap[soapModels.size()]);
    }


    public LocationPlanMappingSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _locationPlanMappingIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setLocationPlanMappingIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getLocationPlanMappingIndex()
    {
        return _locationPlanMappingIndex;
    }


    public void setLocationPlanMappingIndex(long locationPlanMappingIndex)
    {
        _locationPlanMappingIndex = locationPlanMappingIndex;
    }


    public long getLocationIndex()
    {
        return _locationIndex;
    }


    public void setLocationIndex(long locationIndex)
    {
        _locationIndex = locationIndex;
    }


    public long getPlanIndex()
    {
        return _planIndex;
    }


    public void setPlanIndex(long planIndex)
    {
        _planIndex = planIndex;
    }

    private long _companyId;
    private long _locationPlanMappingIndex;
    private long _locationIndex;
    private long _planIndex;
}