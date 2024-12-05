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
package com.alepo.se.crm.subscriber.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.RefillHistoryLogServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class RefillHistoryLogSoap implements Serializable
{

    public static RefillHistoryLogSoap toSoapModel(RefillHistoryLog model)
    {
        RefillHistoryLogSoap soapModel = new RefillHistoryLogSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRefillhistoryindex(model.getRefillhistoryindex());
        soapModel.setPcofferid(model.getPcofferid());
        soapModel.setOffercost(model.getOffercost());
        soapModel.setEventlogIndex(model.getEventlogIndex());
        soapModel.setRefilldate(model.getRefilldate());
        soapModel.setUserindex(model.getUserindex());
        soapModel.setUserid(model.getUserid());
        soapModel.setSubscriptionidentifier(model.getSubscriptionidentifier());
        soapModel.setAffiliateindex(model.getAffiliateindex());
        soapModel.setDispatchorderdetailindex(model.getDispatchorderdetailindex());
        soapModel.setPerformedby(model.getPerformedby());
        soapModel.setSources(model.getSources());
        soapModel.setRemark(model.getRemark());
        return soapModel;
    }


    public static RefillHistoryLogSoap[] toSoapModels(RefillHistoryLog[] models)
    {
        RefillHistoryLogSoap[] soapModels = new RefillHistoryLogSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static RefillHistoryLogSoap[][] toSoapModels(RefillHistoryLog[][] models)
    {
        RefillHistoryLogSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new RefillHistoryLogSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new RefillHistoryLogSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static RefillHistoryLogSoap[] toSoapModels(List<RefillHistoryLog> models)
    {
        List<RefillHistoryLogSoap> soapModels = new ArrayList<RefillHistoryLogSoap>(models.size());
        for (RefillHistoryLog model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new RefillHistoryLogSoap[soapModels.size()]);
    }


    public RefillHistoryLogSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _refillhistoryindex;
    }


    public void setPrimaryKey(long pk)
    {
        setRefillhistoryindex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRefillhistoryindex()
    {
        return _refillhistoryindex;
    }


    public void setRefillhistoryindex(long refillhistoryindex)
    {
        _refillhistoryindex = refillhistoryindex;
    }


    public String getPcofferid()
    {
        return _pcofferid;
    }


    public void setPcofferid(String pcofferid)
    {
        _pcofferid = pcofferid;
    }


    public Double getOffercost()
    {
        return _offercost;
    }


    public void setOffercost(Double offercost)
    {
        _offercost = offercost;
    }


    public Long getEventlogIndex()
    {
        return _eventlogIndex;
    }


    public void setEventlogIndex(Long eventlogIndex)
    {
        _eventlogIndex = eventlogIndex;
    }


    public Date getRefilldate()
    {
        return _refilldate;
    }


    public void setRefilldate(Date refilldate)
    {
        _refilldate = refilldate;
    }


    public Long getUserindex()
    {
        return _userindex;
    }


    public void setUserindex(Long userindex)
    {
        _userindex = userindex;
    }


    public String getUserid()
    {
        return _userid;
    }


    public void setUserid(String userid)
    {
        _userid = userid;
    }


    public String getSubscriptionidentifier()
    {
        return _subscriptionidentifier;
    }


    public void setSubscriptionidentifier(String subscriptionidentifier)
    {
        _subscriptionidentifier = subscriptionidentifier;
    }


    public Long getAffiliateindex()
    {
        return _affiliateindex;
    }


    public void setAffiliateindex(Long affiliateindex)
    {
        _affiliateindex = affiliateindex;
    }


    public Long getDispatchorderdetailindex()
    {
        return _dispatchorderdetailindex;
    }


    public void setDispatchorderdetailindex(Long dispatchorderdetailindex)
    {
        _dispatchorderdetailindex = dispatchorderdetailindex;
    }


    public String getPerformedby()
    {
        return _performedby;
    }


    public void setPerformedby(String performedby)
    {
        _performedby = performedby;
    }


    public String getSources()
    {
        return _sources;
    }


    public void setSources(String sources)
    {
        _sources = sources;
    }


    public String getRemark()
    {
        return _remark;
    }


    public void setRemark(String remark)
    {
        _remark = remark;
    }

    private long _companyId;
    private long _refillhistoryindex;
    private String _pcofferid;
    private Double _offercost;
    private Long _eventlogIndex;
    private Date _refilldate;
    private Long _userindex;
    private String _userid;
    private String _subscriptionidentifier;
    private Long _affiliateindex;
    private Long _dispatchorderdetailindex;
    private String _performedby;
    private String _sources;
    private String _remark;
}