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
 * {@link com.alepo.se.crm.pc.service.http.PackageAdvisorLogServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PackageAdvisorLogSoap implements Serializable
{

    public static PackageAdvisorLogSoap toSoapModel(PackageAdvisorLog model)
    {
        PackageAdvisorLogSoap soapModel = new PackageAdvisorLogSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPackageAdvisorLogIndex(model.getPackageAdvisorLogIndex());
        soapModel.setSessionID(model.getSessionID());
        soapModel.setUserID(model.getUserID());
        soapModel.setTotalUsage(model.getTotalUsage());
        soapModel.setInputPlanPeriod(model.getInputPlanPeriod());
        soapModel.setInputBillType(model.getInputBillType());
        soapModel.setTimestamp(model.getTimestamp());
        soapModel.setSuggestedPlanList(model.getSuggestedPlanList());
        return soapModel;
    }


    public static PackageAdvisorLogSoap[] toSoapModels(PackageAdvisorLog[] models)
    {
        PackageAdvisorLogSoap[] soapModels = new PackageAdvisorLogSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PackageAdvisorLogSoap[][] toSoapModels(PackageAdvisorLog[][] models)
    {
        PackageAdvisorLogSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PackageAdvisorLogSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PackageAdvisorLogSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PackageAdvisorLogSoap[] toSoapModels(List<PackageAdvisorLog> models)
    {
        List<PackageAdvisorLogSoap> soapModels = new ArrayList<PackageAdvisorLogSoap>(models.size());
        for (PackageAdvisorLog model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PackageAdvisorLogSoap[soapModels.size()]);
    }


    public PackageAdvisorLogSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _packageAdvisorLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPackageAdvisorLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPackageAdvisorLogIndex()
    {
        return _packageAdvisorLogIndex;
    }


    public void setPackageAdvisorLogIndex(long packageAdvisorLogIndex)
    {
        _packageAdvisorLogIndex = packageAdvisorLogIndex;
    }


    public String getSessionID()
    {
        return _sessionID;
    }


    public void setSessionID(String sessionID)
    {
        _sessionID = sessionID;
    }


    public int getUserID()
    {
        return _userID;
    }


    public void setUserID(int userID)
    {
        _userID = userID;
    }


    public int getTotalUsage()
    {
        return _totalUsage;
    }


    public void setTotalUsage(int totalUsage)
    {
        _totalUsage = totalUsage;
    }


    public String getInputPlanPeriod()
    {
        return _inputPlanPeriod;
    }


    public void setInputPlanPeriod(String inputPlanPeriod)
    {
        _inputPlanPeriod = inputPlanPeriod;
    }


    public String getInputBillType()
    {
        return _inputBillType;
    }


    public void setInputBillType(String inputBillType)
    {
        _inputBillType = inputBillType;
    }


    public Date getTimestamp()
    {
        return _timestamp;
    }


    public void setTimestamp(Date timestamp)
    {
        _timestamp = timestamp;
    }


    public String getSuggestedPlanList()
    {
        return _suggestedPlanList;
    }


    public void setSuggestedPlanList(String suggestedPlanList)
    {
        _suggestedPlanList = suggestedPlanList;
    }

    private long _companyId;
    private long _packageAdvisorLogIndex;
    private String _sessionID;
    private int _userID;
    private int _totalUsage;
    private String _inputPlanPeriod;
    private String _inputBillType;
    private Date _timestamp;
    private String _suggestedPlanList;
}