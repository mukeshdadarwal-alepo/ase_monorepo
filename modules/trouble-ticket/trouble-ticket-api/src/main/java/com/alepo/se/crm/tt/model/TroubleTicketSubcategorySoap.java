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
package com.alepo.se.crm.tt.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.tt.service.http.TroubleTicketSubcategoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TroubleTicketSubcategorySoap implements Serializable
{

    public static TroubleTicketSubcategorySoap toSoapModel(TroubleTicketSubcategory model)
    {
        TroubleTicketSubcategorySoap soapModel = new TroubleTicketSubcategorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTtSubcategoryIndex(model.getTtSubcategoryIndex());
        soapModel.setTtSubcategoryName(model.getTtSubcategoryName());
        soapModel.setTtSubcategoryDescription(model.getTtSubcategoryDescription());
        soapModel.setTtSubcategoryPriority(model.getTtSubcategoryPriority());
        soapModel.setTtSubcategorySeverity(model.getTtSubcategorySeverity());
        soapModel.setEstimatedHoursToClose(model.getEstimatedHoursToClose());
        soapModel.setTtCategoryIndex(model.getTtCategoryIndex());
        soapModel.setAvailableFor(model.getAvailableFor());
        soapModel.setAdditionalDetails(model.getAdditionalDetails());
        soapModel.setAssignToAffiliate(model.isAssignToAffiliate());
        soapModel.setTtApplicableFor(model.getTtApplicableFor());
        return soapModel;
    }


    public static TroubleTicketSubcategorySoap[] toSoapModels(TroubleTicketSubcategory[] models)
    {
        TroubleTicketSubcategorySoap[] soapModels = new TroubleTicketSubcategorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TroubleTicketSubcategorySoap[][] toSoapModels(TroubleTicketSubcategory[][] models)
    {
        TroubleTicketSubcategorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TroubleTicketSubcategorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TroubleTicketSubcategorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TroubleTicketSubcategorySoap[] toSoapModels(List<TroubleTicketSubcategory> models)
    {
        List<TroubleTicketSubcategorySoap> soapModels = new ArrayList<TroubleTicketSubcategorySoap>(models.size());
        for (TroubleTicketSubcategory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TroubleTicketSubcategorySoap[soapModels.size()]);
    }


    public TroubleTicketSubcategorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _ttSubcategoryIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTtSubcategoryIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTtSubcategoryIndex()
    {
        return _ttSubcategoryIndex;
    }


    public void setTtSubcategoryIndex(long ttSubcategoryIndex)
    {
        _ttSubcategoryIndex = ttSubcategoryIndex;
    }


    public String getTtSubcategoryName()
    {
        return _ttSubcategoryName;
    }


    public void setTtSubcategoryName(String ttSubcategoryName)
    {
        _ttSubcategoryName = ttSubcategoryName;
    }


    public String getTtSubcategoryDescription()
    {
        return _ttSubcategoryDescription;
    }


    public void setTtSubcategoryDescription(String ttSubcategoryDescription)
    {
        _ttSubcategoryDescription = ttSubcategoryDescription;
    }


    public String getTtSubcategoryPriority()
    {
        return _ttSubcategoryPriority;
    }


    public void setTtSubcategoryPriority(String ttSubcategoryPriority)
    {
        _ttSubcategoryPriority = ttSubcategoryPriority;
    }


    public String getTtSubcategorySeverity()
    {
        return _ttSubcategorySeverity;
    }


    public void setTtSubcategorySeverity(String ttSubcategorySeverity)
    {
        _ttSubcategorySeverity = ttSubcategorySeverity;
    }


    public int getEstimatedHoursToClose()
    {
        return _estimatedHoursToClose;
    }


    public void setEstimatedHoursToClose(int estimatedHoursToClose)
    {
        _estimatedHoursToClose = estimatedHoursToClose;
    }


    public long getTtCategoryIndex()
    {
        return _ttCategoryIndex;
    }


    public void setTtCategoryIndex(long ttCategoryIndex)
    {
        _ttCategoryIndex = ttCategoryIndex;
    }


    public String getAvailableFor()
    {
        return _availableFor;
    }


    public void setAvailableFor(String availableFor)
    {
        _availableFor = availableFor;
    }


    public String getAdditionalDetails()
    {
        return _additionalDetails;
    }


    public void setAdditionalDetails(String additionalDetails)
    {
        _additionalDetails = additionalDetails;
    }


    public boolean getAssignToAffiliate()
    {
        return _assignToAffiliate;
    }


    public boolean isAssignToAffiliate()
    {
        return _assignToAffiliate;
    }


    public void setAssignToAffiliate(boolean assignToAffiliate)
    {
        _assignToAffiliate = assignToAffiliate;
    }


    public String getTtApplicableFor()
    {
        return _ttApplicableFor;
    }


    public void setTtApplicableFor(String ttApplicableFor)
    {
        _ttApplicableFor = ttApplicableFor;
    }

    private long _companyId;
    private long _ttSubcategoryIndex;
    private String _ttSubcategoryName;
    private String _ttSubcategoryDescription;
    private String _ttSubcategoryPriority;
    private String _ttSubcategorySeverity;
    private int _estimatedHoursToClose;
    private long _ttCategoryIndex;
    private String _availableFor;
    private String _additionalDetails;
    private boolean _assignToAffiliate;
    private String _ttApplicableFor;
}