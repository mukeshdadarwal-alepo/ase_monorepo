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
 * {@link com.alepo.se.crm.billing.service.http.BillingStatisticsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BillingStatisticsSoap implements Serializable
{

    public static BillingStatisticsSoap toSoapModel(BillingStatistics model)
    {
        BillingStatisticsSoap soapModel = new BillingStatisticsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setBillingStatisticsIndex(model.getBillingStatisticsIndex());
        soapModel.setActionDate(model.getActionDate());
        soapModel.setStartTime(model.getStartTime());
        soapModel.setEndTime(model.getEndTime());
        soapModel.setStatus(model.getStatus());
        soapModel.setTotalNoOfUsersPicked(model.getTotalNoOfUsersPicked());
        soapModel.setTotalNoOfUsersProcessed(model.getTotalNoOfUsersProcessed());
        soapModel.setNoOfUsersBilledSuccessfully(model.getNoOfUsersBilledSuccessfully());
        soapModel.setNoOfUsersFailed(model.getNoOfUsersFailed());
        soapModel.setNoOfInvoices(model.getNoOfInvoices());
        soapModel.setDuration(model.getDuration());
        return soapModel;
    }


    public static BillingStatisticsSoap[] toSoapModels(BillingStatistics[] models)
    {
        BillingStatisticsSoap[] soapModels = new BillingStatisticsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BillingStatisticsSoap[][] toSoapModels(BillingStatistics[][] models)
    {
        BillingStatisticsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BillingStatisticsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BillingStatisticsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BillingStatisticsSoap[] toSoapModels(List<BillingStatistics> models)
    {
        List<BillingStatisticsSoap> soapModels = new ArrayList<BillingStatisticsSoap>(models.size());
        for (BillingStatistics model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BillingStatisticsSoap[soapModels.size()]);
    }


    public BillingStatisticsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _billingStatisticsIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setBillingStatisticsIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getBillingStatisticsIndex()
    {
        return _billingStatisticsIndex;
    }


    public void setBillingStatisticsIndex(long billingStatisticsIndex)
    {
        _billingStatisticsIndex = billingStatisticsIndex;
    }


    public Date getActionDate()
    {
        return _actionDate;
    }


    public void setActionDate(Date actionDate)
    {
        _actionDate = actionDate;
    }


    public Date getStartTime()
    {
        return _startTime;
    }


    public void setStartTime(Date startTime)
    {
        _startTime = startTime;
    }


    public Date getEndTime()
    {
        return _endTime;
    }


    public void setEndTime(Date endTime)
    {
        _endTime = endTime;
    }


    public String getStatus()
    {
        return _status;
    }


    public void setStatus(String status)
    {
        _status = status;
    }


    public long getTotalNoOfUsersPicked()
    {
        return _totalNoOfUsersPicked;
    }


    public void setTotalNoOfUsersPicked(long totalNoOfUsersPicked)
    {
        _totalNoOfUsersPicked = totalNoOfUsersPicked;
    }


    public long getTotalNoOfUsersProcessed()
    {
        return _totalNoOfUsersProcessed;
    }


    public void setTotalNoOfUsersProcessed(long totalNoOfUsersProcessed)
    {
        _totalNoOfUsersProcessed = totalNoOfUsersProcessed;
    }


    public long getNoOfUsersBilledSuccessfully()
    {
        return _noOfUsersBilledSuccessfully;
    }


    public void setNoOfUsersBilledSuccessfully(long noOfUsersBilledSuccessfully)
    {
        _noOfUsersBilledSuccessfully = noOfUsersBilledSuccessfully;
    }


    public long getNoOfUsersFailed()
    {
        return _noOfUsersFailed;
    }


    public void setNoOfUsersFailed(long noOfUsersFailed)
    {
        _noOfUsersFailed = noOfUsersFailed;
    }


    public long getNoOfInvoices()
    {
        return _noOfInvoices;
    }


    public void setNoOfInvoices(long noOfInvoices)
    {
        _noOfInvoices = noOfInvoices;
    }


    public long getDuration()
    {
        return _duration;
    }


    public void setDuration(long duration)
    {
        _duration = duration;
    }

    private long _companyId;
    private long _billingStatisticsIndex;
    private Date _actionDate;
    private Date _startTime;
    private Date _endTime;
    private String _status;
    private long _totalNoOfUsersPicked;
    private long _totalNoOfUsersProcessed;
    private long _noOfUsersBilledSuccessfully;
    private long _noOfUsersFailed;
    private long _noOfInvoices;
    private long _duration;
}