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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link PublicHolidays}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PublicHolidays
 * @generated
 */
public class PublicHolidaysWrapper extends BaseModelWrapper<PublicHolidays> implements ModelWrapper<PublicHolidays>, PublicHolidays
{

    public PublicHolidaysWrapper(PublicHolidays publicHolidays)
    {
        super(publicHolidays);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("publicHolidayIndex", getPublicHolidayIndex());
        attributes.put("holidayTitle", getHolidayTitle());
        attributes.put("holidayDate", getHolidayDate());
        attributes.put("holidayPolicyIndex", getHolidayPolicyIndex());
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
        Long publicHolidayIndex = (Long) attributes.get("publicHolidayIndex");
        if (publicHolidayIndex != null)
        {
            setPublicHolidayIndex(publicHolidayIndex);
        }
        String holidayTitle = (String) attributes.get("holidayTitle");
        if (holidayTitle != null)
        {
            setHolidayTitle(holidayTitle);
        }
        Date holidayDate = (Date) attributes.get("holidayDate");
        if (holidayDate != null)
        {
            setHolidayDate(holidayDate);
        }
        Integer holidayPolicyIndex = (Integer) attributes.get("holidayPolicyIndex");
        if (holidayPolicyIndex != null)
        {
            setHolidayPolicyIndex(holidayPolicyIndex);
        }
    }


    /**
     * Returns the company ID of this public holidays.
     *
     * @return the company ID of this public holidays
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the holiday date of this public holidays.
     *
     * @return the holiday date of this public holidays
     */
    @Override
    public Date getHolidayDate()
    {
        return model.getHolidayDate();
    }


    /**
     * Returns the holiday policy index of this public holidays.
     *
     * @return the holiday policy index of this public holidays
     */
    @Override
    public int getHolidayPolicyIndex()
    {
        return model.getHolidayPolicyIndex();
    }


    /**
     * Returns the holiday title of this public holidays.
     *
     * @return the holiday title of this public holidays
     */
    @Override
    public String getHolidayTitle()
    {
        return model.getHolidayTitle();
    }


    /**
     * Returns the primary key of this public holidays.
     *
     * @return the primary key of this public holidays
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the public holiday index of this public holidays.
     *
     * @return the public holiday index of this public holidays
     */
    @Override
    public long getPublicHolidayIndex()
    {
        return model.getPublicHolidayIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this public holidays.
     *
     * @param companyId the company ID of this public holidays
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the holiday date of this public holidays.
     *
     * @param holidayDate the holiday date of this public holidays
     */
    @Override
    public void setHolidayDate(Date holidayDate)
    {
        model.setHolidayDate(holidayDate);
    }


    /**
     * Sets the holiday policy index of this public holidays.
     *
     * @param holidayPolicyIndex the holiday policy index of this public holidays
     */
    @Override
    public void setHolidayPolicyIndex(int holidayPolicyIndex)
    {
        model.setHolidayPolicyIndex(holidayPolicyIndex);
    }


    /**
     * Sets the holiday title of this public holidays.
     *
     * @param holidayTitle the holiday title of this public holidays
     */
    @Override
    public void setHolidayTitle(String holidayTitle)
    {
        model.setHolidayTitle(holidayTitle);
    }


    /**
     * Sets the primary key of this public holidays.
     *
     * @param primaryKey the primary key of this public holidays
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the public holiday index of this public holidays.
     *
     * @param publicHolidayIndex the public holiday index of this public holidays
     */
    @Override
    public void setPublicHolidayIndex(long publicHolidayIndex)
    {
        model.setPublicHolidayIndex(publicHolidayIndex);
    }


    @Override
    protected PublicHolidaysWrapper wrap(PublicHolidays publicHolidays)
    {
        return new PublicHolidaysWrapper(publicHolidays);
    }
}