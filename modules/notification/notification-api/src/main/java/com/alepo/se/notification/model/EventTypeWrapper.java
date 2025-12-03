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
 * This class is a wrapper for {@link EventType}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EventType
 * @generated
 */
public class EventTypeWrapper extends BaseModelWrapper<EventType> implements EventType, ModelWrapper<EventType>
{

    public EventTypeWrapper(EventType eventType)
    {
        super(eventType);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("eventtypeid", getEventtypeid());
        attributes.put("classname", getClassname());
        attributes.put("typename", getTypename());
        attributes.put("htmlcontents", getHtmlcontents());
        attributes.put("fieldconfig", getFieldconfig());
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
        Integer eventtypeid = (Integer) attributes.get("eventtypeid");
        if (eventtypeid != null)
        {
            setEventtypeid(eventtypeid);
        }
        String classname = (String) attributes.get("classname");
        if (classname != null)
        {
            setClassname(classname);
        }
        String typename = (String) attributes.get("typename");
        if (typename != null)
        {
            setTypename(typename);
        }
        String htmlcontents = (String) attributes.get("htmlcontents");
        if (htmlcontents != null)
        {
            setHtmlcontents(htmlcontents);
        }
        String fieldconfig = (String) attributes.get("fieldconfig");
        if (fieldconfig != null)
        {
            setFieldconfig(fieldconfig);
        }
    }


    /**
     * Returns the classname of this event type.
     *
     * @return the classname of this event type
     */
    @Override
    public String getClassname()
    {
        return model.getClassname();
    }


    /**
     * Returns the company ID of this event type.
     *
     * @return the company ID of this event type
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the eventtypeid of this event type.
     *
     * @return the eventtypeid of this event type
     */
    @Override
    public int getEventtypeid()
    {
        return model.getEventtypeid();
    }


    /**
     * Returns the fieldconfig of this event type.
     *
     * @return the fieldconfig of this event type
     */
    @Override
    public String getFieldconfig()
    {
        return model.getFieldconfig();
    }


    /**
     * Returns the htmlcontents of this event type.
     *
     * @return the htmlcontents of this event type
     */
    @Override
    public String getHtmlcontents()
    {
        return model.getHtmlcontents();
    }


    /**
     * Returns the primary key of this event type.
     *
     * @return the primary key of this event type
     */
    @Override
    public int getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the typename of this event type.
     *
     * @return the typename of this event type
     */
    @Override
    public String getTypename()
    {
        return model.getTypename();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the classname of this event type.
     *
     * @param classname the classname of this event type
     */
    @Override
    public void setClassname(String classname)
    {
        model.setClassname(classname);
    }


    /**
     * Sets the company ID of this event type.
     *
     * @param companyId the company ID of this event type
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the eventtypeid of this event type.
     *
     * @param eventtypeid the eventtypeid of this event type
     */
    @Override
    public void setEventtypeid(int eventtypeid)
    {
        model.setEventtypeid(eventtypeid);
    }


    /**
     * Sets the fieldconfig of this event type.
     *
     * @param fieldconfig the fieldconfig of this event type
     */
    @Override
    public void setFieldconfig(String fieldconfig)
    {
        model.setFieldconfig(fieldconfig);
    }


    /**
     * Sets the htmlcontents of this event type.
     *
     * @param htmlcontents the htmlcontents of this event type
     */
    @Override
    public void setHtmlcontents(String htmlcontents)
    {
        model.setHtmlcontents(htmlcontents);
    }


    /**
     * Sets the primary key of this event type.
     *
     * @param primaryKey the primary key of this event type
     */
    @Override
    public void setPrimaryKey(int primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the typename of this event type.
     *
     * @param typename the typename of this event type
     */
    @Override
    public void setTypename(String typename)
    {
        model.setTypename(typename);
    }


    @Override
    protected EventTypeWrapper wrap(EventType eventType)
    {
        return new EventTypeWrapper(eventType);
    }
}