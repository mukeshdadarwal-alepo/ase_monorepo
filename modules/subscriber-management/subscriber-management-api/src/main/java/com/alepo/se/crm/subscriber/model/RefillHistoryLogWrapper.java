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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link RefillHistoryLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RefillHistoryLog
 * @generated
 */
public class RefillHistoryLogWrapper extends BaseModelWrapper<RefillHistoryLog> implements ModelWrapper<RefillHistoryLog>, RefillHistoryLog
{

    public RefillHistoryLogWrapper(RefillHistoryLog refillHistoryLog)
    {
        super(refillHistoryLog);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("refillhistoryindex", getRefillhistoryindex());
        attributes.put("pcofferid", getPcofferid());
        attributes.put("offercost", getOffercost());
        attributes.put("eventlogIndex", getEventlogIndex());
        attributes.put("refilldate", getRefilldate());
        attributes.put("userindex", getUserindex());
        attributes.put("userid", getUserid());
        attributes.put("subscriptionidentifier", getSubscriptionidentifier());
        attributes.put("affiliateindex", getAffiliateindex());
        attributes.put("dispatchorderdetailindex", getDispatchorderdetailindex());
        attributes.put("performedby", getPerformedby());
        attributes.put("sources", getSources());
        attributes.put("remark", getRemark());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long refillhistoryindex = (Long) attributes.get("refillhistoryindex");
        if (refillhistoryindex != null)
        {
            setRefillhistoryindex(refillhistoryindex);
        }
        String pcofferid = (String) attributes.get("pcofferid");
        if (pcofferid != null)
        {
            setPcofferid(pcofferid);
        }
        Double offercost = (Double) attributes.get("offercost");
        if (offercost != null)
        {
            setOffercost(offercost);
        }
        Long eventlogIndex = (Long) attributes.get("eventlogIndex");
        if (eventlogIndex != null)
        {
            setEventlogIndex(eventlogIndex);
        }
        Date refilldate = (Date) attributes.get("refilldate");
        if (refilldate != null)
        {
            setRefilldate(refilldate);
        }
        Long userindex = (Long) attributes.get("userindex");
        if (userindex != null)
        {
            setUserindex(userindex);
        }
        String userid = (String) attributes.get("userid");
        if (userid != null)
        {
            setUserid(userid);
        }
        String subscriptionidentifier = (String) attributes.get("subscriptionidentifier");
        if (subscriptionidentifier != null)
        {
            setSubscriptionidentifier(subscriptionidentifier);
        }
        Long affiliateindex = (Long) attributes.get("affiliateindex");
        if (affiliateindex != null)
        {
            setAffiliateindex(affiliateindex);
        }
        Long dispatchorderdetailindex = (Long) attributes.get("dispatchorderdetailindex");
        if (dispatchorderdetailindex != null)
        {
            setDispatchorderdetailindex(dispatchorderdetailindex);
        }
        String performedby = (String) attributes.get("performedby");
        if (performedby != null)
        {
            setPerformedby(performedby);
        }
        String sources = (String) attributes.get("sources");
        if (sources != null)
        {
            setSources(sources);
        }
        String remark = (String) attributes.get("remark");
        if (remark != null)
        {
            setRemark(remark);
        }
    }


    /**
     * Returns the affiliateindex of this refill history log.
     *
     * @return the affiliateindex of this refill history log
     */
    @Override
    public Long getAffiliateindex()
    {
        return model.getAffiliateindex();
    }


    /**
     * Returns the company ID of this refill history log.
     *
     * @return the company ID of this refill history log
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the dispatchorderdetailindex of this refill history log.
     *
     * @return the dispatchorderdetailindex of this refill history log
     */
    @Override
    public Long getDispatchorderdetailindex()
    {
        return model.getDispatchorderdetailindex();
    }


    /**
     * Returns the eventlog index of this refill history log.
     *
     * @return the eventlog index of this refill history log
     */
    @Override
    public Long getEventlogIndex()
    {
        return model.getEventlogIndex();
    }


    /**
     * Returns the offercost of this refill history log.
     *
     * @return the offercost of this refill history log
     */
    @Override
    public Double getOffercost()
    {
        return model.getOffercost();
    }


    /**
     * Returns the pcofferid of this refill history log.
     *
     * @return the pcofferid of this refill history log
     */
    @Override
    public String getPcofferid()
    {
        return model.getPcofferid();
    }


    /**
     * Returns the performedby of this refill history log.
     *
     * @return the performedby of this refill history log
     */
    @Override
    public String getPerformedby()
    {
        return model.getPerformedby();
    }


    /**
     * Returns the primary key of this refill history log.
     *
     * @return the primary key of this refill history log
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the refilldate of this refill history log.
     *
     * @return the refilldate of this refill history log
     */
    @Override
    public Date getRefilldate()
    {
        return model.getRefilldate();
    }


    /**
     * Returns the refillhistoryindex of this refill history log.
     *
     * @return the refillhistoryindex of this refill history log
     */
    @Override
    public long getRefillhistoryindex()
    {
        return model.getRefillhistoryindex();
    }


    /**
     * Returns the remark of this refill history log.
     *
     * @return the remark of this refill history log
     */
    @Override
    public String getRemark()
    {
        return model.getRemark();
    }


    /**
     * Returns the sources of this refill history log.
     *
     * @return the sources of this refill history log
     */
    @Override
    public String getSources()
    {
        return model.getSources();
    }


    /**
     * Returns the subscriptionidentifier of this refill history log.
     *
     * @return the subscriptionidentifier of this refill history log
     */
    @Override
    public String getSubscriptionidentifier()
    {
        return model.getSubscriptionidentifier();
    }


    /**
     * Returns the userid of this refill history log.
     *
     * @return the userid of this refill history log
     */
    @Override
    public String getUserid()
    {
        return model.getUserid();
    }


    /**
     * Returns the userindex of this refill history log.
     *
     * @return the userindex of this refill history log
     */
    @Override
    public Long getUserindex()
    {
        return model.getUserindex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliateindex of this refill history log.
     *
     * @param affiliateindex the affiliateindex of this refill history log
     */
    @Override
    public void setAffiliateindex(Long affiliateindex)
    {
        model.setAffiliateindex(affiliateindex);
    }


    /**
     * Sets the company ID of this refill history log.
     *
     * @param companyId the company ID of this refill history log
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the dispatchorderdetailindex of this refill history log.
     *
     * @param dispatchorderdetailindex the dispatchorderdetailindex of this refill history
     *            log
     */
    @Override
    public void setDispatchorderdetailindex(Long dispatchorderdetailindex)
    {
        model.setDispatchorderdetailindex(dispatchorderdetailindex);
    }


    /**
     * Sets the eventlog index of this refill history log.
     *
     * @param eventlogIndex the eventlog index of this refill history log
     */
    @Override
    public void setEventlogIndex(Long eventlogIndex)
    {
        model.setEventlogIndex(eventlogIndex);
    }


    /**
     * Sets the offercost of this refill history log.
     *
     * @param offercost the offercost of this refill history log
     */
    @Override
    public void setOffercost(Double offercost)
    {
        model.setOffercost(offercost);
    }


    /**
     * Sets the pcofferid of this refill history log.
     *
     * @param pcofferid the pcofferid of this refill history log
     */
    @Override
    public void setPcofferid(String pcofferid)
    {
        model.setPcofferid(pcofferid);
    }


    /**
     * Sets the performedby of this refill history log.
     *
     * @param performedby the performedby of this refill history log
     */
    @Override
    public void setPerformedby(String performedby)
    {
        model.setPerformedby(performedby);
    }


    /**
     * Sets the primary key of this refill history log.
     *
     * @param primaryKey the primary key of this refill history log
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the refilldate of this refill history log.
     *
     * @param refilldate the refilldate of this refill history log
     */
    @Override
    public void setRefilldate(Date refilldate)
    {
        model.setRefilldate(refilldate);
    }


    /**
     * Sets the refillhistoryindex of this refill history log.
     *
     * @param refillhistoryindex the refillhistoryindex of this refill history log
     */
    @Override
    public void setRefillhistoryindex(long refillhistoryindex)
    {
        model.setRefillhistoryindex(refillhistoryindex);
    }


    /**
     * Sets the remark of this refill history log.
     *
     * @param remark the remark of this refill history log
     */
    @Override
    public void setRemark(String remark)
    {
        model.setRemark(remark);
    }


    /**
     * Sets the sources of this refill history log.
     *
     * @param sources the sources of this refill history log
     */
    @Override
    public void setSources(String sources)
    {
        model.setSources(sources);
    }


    /**
     * Sets the subscriptionidentifier of this refill history log.
     *
     * @param subscriptionidentifier the subscriptionidentifier of this refill history log
     */
    @Override
    public void setSubscriptionidentifier(String subscriptionidentifier)
    {
        model.setSubscriptionidentifier(subscriptionidentifier);
    }


    /**
     * Sets the userid of this refill history log.
     *
     * @param userid the userid of this refill history log
     */
    @Override
    public void setUserid(String userid)
    {
        model.setUserid(userid);
    }


    /**
     * Sets the userindex of this refill history log.
     *
     * @param userindex the userindex of this refill history log
     */
    @Override
    public void setUserindex(Long userindex)
    {
        model.setUserindex(userindex);
    }


    @Override
    protected RefillHistoryLogWrapper wrap(RefillHistoryLog refillHistoryLog)
    {
        return new RefillHistoryLogWrapper(refillHistoryLog);
    }
}