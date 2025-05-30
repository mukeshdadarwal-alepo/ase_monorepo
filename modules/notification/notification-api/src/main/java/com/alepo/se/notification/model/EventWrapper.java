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
package com.alepo.se.notification.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link Event}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Event
 * @generated
 */
public class EventWrapper extends BaseModelWrapper<Event> implements Event, ModelWrapper<Event>
{

    public EventWrapper(Event event)
    {
        super(event);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("eventIndex", getEventIndex());
        attributes.put("companyId", getCompanyId());
        attributes.put("eventname", getEventname());
        attributes.put("eventtype", getEventtype());
        attributes.put("subject", getSubject());
        attributes.put("contents", getContents());
        attributes.put("sentfrom", getSentfrom());
        attributes.put("beforesc", getBeforesc());
        attributes.put("aftersc", getAftersc());
        attributes.put("custom1", getCustom1());
        attributes.put("custom2", getCustom2());
        attributes.put("custom3", getCustom3());
        attributes.put("custom4", getCustom4());
        attributes.put("isUpdatableByCustomer", isIsUpdatableByCustomer());
        attributes.put("displayName", getDisplayName());
        attributes.put("eventCategory", getEventCategory());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long eventIndex = (Long) attributes.get("eventIndex");
        if (eventIndex != null)
        {
            setEventIndex(eventIndex);
        }
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        String eventname = (String) attributes.get("eventname");
        if (eventname != null)
        {
            setEventname(eventname);
        }
        Integer eventtype = (Integer) attributes.get("eventtype");
        if (eventtype != null)
        {
            setEventtype(eventtype);
        }
        String subject = (String) attributes.get("subject");
        if (subject != null)
        {
            setSubject(subject);
        }
        String contents = (String) attributes.get("contents");
        if (contents != null)
        {
            setContents(contents);
        }
        String sentfrom = (String) attributes.get("sentfrom");
        if (sentfrom != null)
        {
            setSentfrom(sentfrom);
        }
        String beforesc = (String) attributes.get("beforesc");
        if (beforesc != null)
        {
            setBeforesc(beforesc);
        }
        String aftersc = (String) attributes.get("aftersc");
        if (aftersc != null)
        {
            setAftersc(aftersc);
        }
        String custom1 = (String) attributes.get("custom1");
        if (custom1 != null)
        {
            setCustom1(custom1);
        }
        String custom2 = (String) attributes.get("custom2");
        if (custom2 != null)
        {
            setCustom2(custom2);
        }
        String custom3 = (String) attributes.get("custom3");
        if (custom3 != null)
        {
            setCustom3(custom3);
        }
        String custom4 = (String) attributes.get("custom4");
        if (custom4 != null)
        {
            setCustom4(custom4);
        }
        Boolean isUpdatableByCustomer = (Boolean) attributes.get("isUpdatableByCustomer");
        if (isUpdatableByCustomer != null)
        {
            setIsUpdatableByCustomer(isUpdatableByCustomer);
        }
        String displayName = (String) attributes.get("displayName");
        if (displayName != null)
        {
            setDisplayName(displayName);
        }
        Integer eventCategory = (Integer) attributes.get("eventCategory");
        if (eventCategory != null)
        {
            setEventCategory(eventCategory);
        }
    }


    /**
     * Returns the aftersc of this event.
     *
     * @return the aftersc of this event
     */
    @Override
    public String getAftersc()
    {
        return model.getAftersc();
    }


    /**
     * Returns the beforesc of this event.
     *
     * @return the beforesc of this event
     */
    @Override
    public String getBeforesc()
    {
        return model.getBeforesc();
    }


    /**
     * Returns the company ID of this event.
     *
     * @return the company ID of this event
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the contents of this event.
     *
     * @return the contents of this event
     */
    @Override
    public String getContents()
    {
        return model.getContents();
    }


    /**
     * Returns the custom1 of this event.
     *
     * @return the custom1 of this event
     */
    @Override
    public String getCustom1()
    {
        return model.getCustom1();
    }


    /**
     * Returns the custom2 of this event.
     *
     * @return the custom2 of this event
     */
    @Override
    public String getCustom2()
    {
        return model.getCustom2();
    }


    /**
     * Returns the custom3 of this event.
     *
     * @return the custom3 of this event
     */
    @Override
    public String getCustom3()
    {
        return model.getCustom3();
    }


    /**
     * Returns the custom4 of this event.
     *
     * @return the custom4 of this event
     */
    @Override
    public String getCustom4()
    {
        return model.getCustom4();
    }


    /**
     * Returns the display name of this event.
     *
     * @return the display name of this event
     */
    @Override
    public String getDisplayName()
    {
        return model.getDisplayName();
    }


    /**
     * Returns the event category of this event.
     *
     * @return the event category of this event
     */
    @Override
    public int getEventCategory()
    {
        return model.getEventCategory();
    }


    /**
     * Returns the event index of this event.
     *
     * @return the event index of this event
     */
    @Override
    public long getEventIndex()
    {
        return model.getEventIndex();
    }


    /**
     * Returns the eventname of this event.
     *
     * @return the eventname of this event
     */
    @Override
    public String getEventname()
    {
        return model.getEventname();
    }


    /**
     * Returns the eventtype of this event.
     *
     * @return the eventtype of this event
     */
    @Override
    public int getEventtype()
    {
        return model.getEventtype();
    }


    /**
     * Returns the is updatable by customer of this event.
     *
     * @return the is updatable by customer of this event
     */
    @Override
    public boolean getIsUpdatableByCustomer()
    {
        return model.getIsUpdatableByCustomer();
    }


    /**
     * Returns the primary key of this event.
     *
     * @return the primary key of this event
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the sentfrom of this event.
     *
     * @return the sentfrom of this event
     */
    @Override
    public String getSentfrom()
    {
        return model.getSentfrom();
    }


    /**
     * Returns the subject of this event.
     *
     * @return the subject of this event
     */
    @Override
    public String getSubject()
    {
        return model.getSubject();
    }


    /**
     * Returns <code>true</code> if this event is is updatable by customer.
     *
     * @return <code>true</code> if this event is is updatable by customer;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsUpdatableByCustomer()
    {
        return model.isIsUpdatableByCustomer();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the aftersc of this event.
     *
     * @param aftersc the aftersc of this event
     */
    @Override
    public void setAftersc(String aftersc)
    {
        model.setAftersc(aftersc);
    }


    /**
     * Sets the beforesc of this event.
     *
     * @param beforesc the beforesc of this event
     */
    @Override
    public void setBeforesc(String beforesc)
    {
        model.setBeforesc(beforesc);
    }


    /**
     * Sets the company ID of this event.
     *
     * @param companyId the company ID of this event
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the contents of this event.
     *
     * @param contents the contents of this event
     */
    @Override
    public void setContents(String contents)
    {
        model.setContents(contents);
    }


    /**
     * Sets the custom1 of this event.
     *
     * @param custom1 the custom1 of this event
     */
    @Override
    public void setCustom1(String custom1)
    {
        model.setCustom1(custom1);
    }


    /**
     * Sets the custom2 of this event.
     *
     * @param custom2 the custom2 of this event
     */
    @Override
    public void setCustom2(String custom2)
    {
        model.setCustom2(custom2);
    }


    /**
     * Sets the custom3 of this event.
     *
     * @param custom3 the custom3 of this event
     */
    @Override
    public void setCustom3(String custom3)
    {
        model.setCustom3(custom3);
    }


    /**
     * Sets the custom4 of this event.
     *
     * @param custom4 the custom4 of this event
     */
    @Override
    public void setCustom4(String custom4)
    {
        model.setCustom4(custom4);
    }


    /**
     * Sets the display name of this event.
     *
     * @param displayName the display name of this event
     */
    @Override
    public void setDisplayName(String displayName)
    {
        model.setDisplayName(displayName);
    }


    /**
     * Sets the event category of this event.
     *
     * @param eventCategory the event category of this event
     */
    @Override
    public void setEventCategory(int eventCategory)
    {
        model.setEventCategory(eventCategory);
    }


    /**
     * Sets the event index of this event.
     *
     * @param eventIndex the event index of this event
     */
    @Override
    public void setEventIndex(long eventIndex)
    {
        model.setEventIndex(eventIndex);
    }


    /**
     * Sets the eventname of this event.
     *
     * @param eventname the eventname of this event
     */
    @Override
    public void setEventname(String eventname)
    {
        model.setEventname(eventname);
    }


    /**
     * Sets the eventtype of this event.
     *
     * @param eventtype the eventtype of this event
     */
    @Override
    public void setEventtype(int eventtype)
    {
        model.setEventtype(eventtype);
    }


    /**
     * Sets whether this event is is updatable by customer.
     *
     * @param isUpdatableByCustomer the is updatable by customer of this event
     */
    @Override
    public void setIsUpdatableByCustomer(boolean isUpdatableByCustomer)
    {
        model.setIsUpdatableByCustomer(isUpdatableByCustomer);
    }


    /**
     * Sets the primary key of this event.
     *
     * @param primaryKey the primary key of this event
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the sentfrom of this event.
     *
     * @param sentfrom the sentfrom of this event
     */
    @Override
    public void setSentfrom(String sentfrom)
    {
        model.setSentfrom(sentfrom);
    }


    /**
     * Sets the subject of this event.
     *
     * @param subject the subject of this event
     */
    @Override
    public void setSubject(String subject)
    {
        model.setSubject(subject);
    }


    @Override
    protected EventWrapper wrap(Event event)
    {
        return new EventWrapper(event);
    }
}