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
 * {@link com.alepo.se.crm.pc.service.http.PlanServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PlanSoap implements Serializable
{

    public static PlanSoap toSoapModel(Plan model)
    {
        PlanSoap soapModel = new PlanSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPlanIndex(model.getPlanIndex());
        soapModel.setPlanName(model.getPlanName());
        soapModel.setDescription(model.getDescription());
        soapModel.setBillingPolicyIndex(model.getBillingPolicyIndex());
        soapModel.setActive(model.isActive());
        soapModel.setAutoApprove(model.isAutoApprove());
        soapModel.setCustomInfo1(model.getCustomInfo1());
        soapModel.setCustomInfo2(model.getCustomInfo2());
        soapModel.setCustomInfo3(model.getCustomInfo3());
        soapModel.setCustomInfo4(model.getCustomInfo4());
        soapModel.setAllowedRoles(model.getAllowedRoles());
        soapModel.setStartDate(model.getStartDate());
        soapModel.setEndDate(model.getEndDate());
        soapModel.setAvailableOnDays(model.getAvailableOnDays());
        return soapModel;
    }


    public static PlanSoap[] toSoapModels(Plan[] models)
    {
        PlanSoap[] soapModels = new PlanSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PlanSoap[][] toSoapModels(Plan[][] models)
    {
        PlanSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PlanSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PlanSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PlanSoap[] toSoapModels(List<Plan> models)
    {
        List<PlanSoap> soapModels = new ArrayList<PlanSoap>(models.size());
        for (Plan model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PlanSoap[soapModels.size()]);
    }


    public PlanSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _planIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPlanIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPlanIndex()
    {
        return _planIndex;
    }


    public void setPlanIndex(long planIndex)
    {
        _planIndex = planIndex;
    }


    public String getPlanName()
    {
        return _planName;
    }


    public void setPlanName(String planName)
    {
        _planName = planName;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public long getBillingPolicyIndex()
    {
        return _billingPolicyIndex;
    }


    public void setBillingPolicyIndex(long billingPolicyIndex)
    {
        _billingPolicyIndex = billingPolicyIndex;
    }


    public boolean getActive()
    {
        return _active;
    }


    public boolean isActive()
    {
        return _active;
    }


    public void setActive(boolean active)
    {
        _active = active;
    }


    public boolean getAutoApprove()
    {
        return _autoApprove;
    }


    public boolean isAutoApprove()
    {
        return _autoApprove;
    }


    public void setAutoApprove(boolean autoApprove)
    {
        _autoApprove = autoApprove;
    }


    public String getCustomInfo1()
    {
        return _customInfo1;
    }


    public void setCustomInfo1(String customInfo1)
    {
        _customInfo1 = customInfo1;
    }


    public String getCustomInfo2()
    {
        return _customInfo2;
    }


    public void setCustomInfo2(String customInfo2)
    {
        _customInfo2 = customInfo2;
    }


    public String getCustomInfo3()
    {
        return _customInfo3;
    }


    public void setCustomInfo3(String customInfo3)
    {
        _customInfo3 = customInfo3;
    }


    public String getCustomInfo4()
    {
        return _customInfo4;
    }


    public void setCustomInfo4(String customInfo4)
    {
        _customInfo4 = customInfo4;
    }


    public String getAllowedRoles()
    {
        return _allowedRoles;
    }


    public void setAllowedRoles(String allowedRoles)
    {
        _allowedRoles = allowedRoles;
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


    public int getAvailableOnDays()
    {
        return _availableOnDays;
    }


    public void setAvailableOnDays(int availableOnDays)
    {
        _availableOnDays = availableOnDays;
    }

    private long _companyId;
    private long _planIndex;
    private String _planName;
    private String _description;
    private long _billingPolicyIndex;
    private boolean _active;
    private boolean _autoApprove;
    private String _customInfo1;
    private String _customInfo2;
    private String _customInfo3;
    private String _customInfo4;
    private String _allowedRoles;
    private Date _startDate;
    private Date _endDate;
    private int _availableOnDays;
}