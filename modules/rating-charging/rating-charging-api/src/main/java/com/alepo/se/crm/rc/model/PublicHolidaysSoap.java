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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.PublicHolidaysServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PublicHolidaysSoap implements Serializable
{

    public static PublicHolidaysSoap toSoapModel(PublicHolidays model)
    {
        PublicHolidaysSoap soapModel = new PublicHolidaysSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPublicHolidayIndex(model.getPublicHolidayIndex());
        soapModel.setHolidayTitle(model.getHolidayTitle());
        soapModel.setHolidayDate(model.getHolidayDate());
        soapModel.setHolidayPolicyIndex(model.getHolidayPolicyIndex());
        return soapModel;
    }


    public static PublicHolidaysSoap[] toSoapModels(PublicHolidays[] models)
    {
        PublicHolidaysSoap[] soapModels = new PublicHolidaysSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PublicHolidaysSoap[][] toSoapModels(PublicHolidays[][] models)
    {
        PublicHolidaysSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PublicHolidaysSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PublicHolidaysSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PublicHolidaysSoap[] toSoapModels(List<PublicHolidays> models)
    {
        List<PublicHolidaysSoap> soapModels = new ArrayList<PublicHolidaysSoap>(models.size());
        for (PublicHolidays model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PublicHolidaysSoap[soapModels.size()]);
    }


    public PublicHolidaysSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _publicHolidayIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPublicHolidayIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPublicHolidayIndex()
    {
        return _publicHolidayIndex;
    }


    public void setPublicHolidayIndex(long publicHolidayIndex)
    {
        _publicHolidayIndex = publicHolidayIndex;
    }


    public String getHolidayTitle()
    {
        return _holidayTitle;
    }


    public void setHolidayTitle(String holidayTitle)
    {
        _holidayTitle = holidayTitle;
    }


    public Date getHolidayDate()
    {
        return _holidayDate;
    }


    public void setHolidayDate(Date holidayDate)
    {
        _holidayDate = holidayDate;
    }


    public int getHolidayPolicyIndex()
    {
        return _holidayPolicyIndex;
    }


    public void setHolidayPolicyIndex(int holidayPolicyIndex)
    {
        _holidayPolicyIndex = holidayPolicyIndex;
    }

    private long _companyId;
    private long _publicHolidayIndex;
    private String _holidayTitle;
    private Date _holidayDate;
    private int _holidayPolicyIndex;
}