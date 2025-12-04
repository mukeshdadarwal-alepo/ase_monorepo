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
 * This class is a wrapper for {@link ServiceStatusHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceStatusHistory
 * @generated
 */
public class ServiceStatusHistoryWrapper extends BaseModelWrapper<ServiceStatusHistory>
        implements
            ModelWrapper<ServiceStatusHistory>,
            ServiceStatusHistory
{

    public ServiceStatusHistoryWrapper(ServiceStatusHistory serviceStatusHistory)
    {
        super(serviceStatusHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("serviceStatusHistoryIndex", getServiceStatusHistoryIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("serviceTransactionIndex", getServiceTransactionIndex());
        attributes.put("oldStatus", getOldStatus());
        attributes.put("newStatus", getNewStatus());
        attributes.put("eventDate", getEventDate());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("customNumField1", getCustomNumField1());
        attributes.put("customNumField2", getCustomNumField2());
        attributes.put("customNumField3", getCustomNumField3());
        attributes.put("customNumField4", getCustomNumField4());
        attributes.put("customNumField5", getCustomNumField5());
        attributes.put("customDate1", getCustomDate1());
        attributes.put("customDate2", getCustomDate2());
        attributes.put("customDate3", getCustomDate3());
        attributes.put("customDate4", getCustomDate4());
        attributes.put("customDate5", getCustomDate5());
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
        Long serviceStatusHistoryIndex = (Long) attributes.get("serviceStatusHistoryIndex");
        if (serviceStatusHistoryIndex != null)
        {
            setServiceStatusHistoryIndex(serviceStatusHistoryIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        Long serviceTransactionIndex = (Long) attributes.get("serviceTransactionIndex");
        if (serviceTransactionIndex != null)
        {
            setServiceTransactionIndex(serviceTransactionIndex);
        }
        Integer oldStatus = (Integer) attributes.get("oldStatus");
        if (oldStatus != null)
        {
            setOldStatus(oldStatus);
        }
        Integer newStatus = (Integer) attributes.get("newStatus");
        if (newStatus != null)
        {
            setNewStatus(newStatus);
        }
        Date eventDate = (Date) attributes.get("eventDate");
        if (eventDate != null)
        {
            setEventDate(eventDate);
        }
        String customField1 = (String) attributes.get("customField1");
        if (customField1 != null)
        {
            setCustomField1(customField1);
        }
        String customField2 = (String) attributes.get("customField2");
        if (customField2 != null)
        {
            setCustomField2(customField2);
        }
        String customField3 = (String) attributes.get("customField3");
        if (customField3 != null)
        {
            setCustomField3(customField3);
        }
        String customField4 = (String) attributes.get("customField4");
        if (customField4 != null)
        {
            setCustomField4(customField4);
        }
        String customField5 = (String) attributes.get("customField5");
        if (customField5 != null)
        {
            setCustomField5(customField5);
        }
        Long customNumField1 = (Long) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Long customNumField2 = (Long) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
        Long customNumField3 = (Long) attributes.get("customNumField3");
        if (customNumField3 != null)
        {
            setCustomNumField3(customNumField3);
        }
        Long customNumField4 = (Long) attributes.get("customNumField4");
        if (customNumField4 != null)
        {
            setCustomNumField4(customNumField4);
        }
        Long customNumField5 = (Long) attributes.get("customNumField5");
        if (customNumField5 != null)
        {
            setCustomNumField5(customNumField5);
        }
        Date customDate1 = (Date) attributes.get("customDate1");
        if (customDate1 != null)
        {
            setCustomDate1(customDate1);
        }
        Date customDate2 = (Date) attributes.get("customDate2");
        if (customDate2 != null)
        {
            setCustomDate2(customDate2);
        }
        Date customDate3 = (Date) attributes.get("customDate3");
        if (customDate3 != null)
        {
            setCustomDate3(customDate3);
        }
        Date customDate4 = (Date) attributes.get("customDate4");
        if (customDate4 != null)
        {
            setCustomDate4(customDate4);
        }
        Date customDate5 = (Date) attributes.get("customDate5");
        if (customDate5 != null)
        {
            setCustomDate5(customDate5);
        }
    }


    /**
     * Returns the company ID of this service status history.
     *
     * @return the company ID of this service status history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom date1 of this service status history.
     *
     * @return the custom date1 of this service status history
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this service status history.
     *
     * @return the custom date2 of this service status history
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this service status history.
     *
     * @return the custom date3 of this service status history
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this service status history.
     *
     * @return the custom date4 of this service status history
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this service status history.
     *
     * @return the custom date5 of this service status history
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the custom field1 of this service status history.
     *
     * @return the custom field1 of this service status history
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this service status history.
     *
     * @return the custom field2 of this service status history
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this service status history.
     *
     * @return the custom field3 of this service status history
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this service status history.
     *
     * @return the custom field4 of this service status history
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this service status history.
     *
     * @return the custom field5 of this service status history
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this service status history.
     *
     * @return the custom num field1 of this service status history
     */
    @Override
    public long getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this service status history.
     *
     * @return the custom num field2 of this service status history
     */
    @Override
    public long getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this service status history.
     *
     * @return the custom num field3 of this service status history
     */
    @Override
    public long getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this service status history.
     *
     * @return the custom num field4 of this service status history
     */
    @Override
    public long getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this service status history.
     *
     * @return the custom num field5 of this service status history
     */
    @Override
    public long getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the event date of this service status history.
     *
     * @return the event date of this service status history
     */
    @Override
    public Date getEventDate()
    {
        return model.getEventDate();
    }


    /**
     * Returns the new status of this service status history.
     *
     * @return the new status of this service status history
     */
    @Override
    public int getNewStatus()
    {
        return model.getNewStatus();
    }


    /**
     * Returns the old status of this service status history.
     *
     * @return the old status of this service status history
     */
    @Override
    public int getOldStatus()
    {
        return model.getOldStatus();
    }


    /**
     * Returns the primary key of this service status history.
     *
     * @return the primary key of this service status history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the service status history index of this service status history.
     *
     * @return the service status history index of this service status history
     */
    @Override
    public long getServiceStatusHistoryIndex()
    {
        return model.getServiceStatusHistoryIndex();
    }


    /**
     * Returns the service transaction index of this service status history.
     *
     * @return the service transaction index of this service status history
     */
    @Override
    public long getServiceTransactionIndex()
    {
        return model.getServiceTransactionIndex();
    }


    /**
     * Returns the subscriber index of this service status history.
     *
     * @return the subscriber index of this service status history
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this service status history.
     *
     * @param companyId the company ID of this service status history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom date1 of this service status history.
     *
     * @param customDate1 the custom date1 of this service status history
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this service status history.
     *
     * @param customDate2 the custom date2 of this service status history
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this service status history.
     *
     * @param customDate3 the custom date3 of this service status history
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this service status history.
     *
     * @param customDate4 the custom date4 of this service status history
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this service status history.
     *
     * @param customDate5 the custom date5 of this service status history
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the custom field1 of this service status history.
     *
     * @param customField1 the custom field1 of this service status history
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this service status history.
     *
     * @param customField2 the custom field2 of this service status history
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this service status history.
     *
     * @param customField3 the custom field3 of this service status history
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this service status history.
     *
     * @param customField4 the custom field4 of this service status history
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this service status history.
     *
     * @param customField5 the custom field5 of this service status history
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this service status history.
     *
     * @param customNumField1 the custom num field1 of this service status history
     */
    @Override
    public void setCustomNumField1(long customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this service status history.
     *
     * @param customNumField2 the custom num field2 of this service status history
     */
    @Override
    public void setCustomNumField2(long customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this service status history.
     *
     * @param customNumField3 the custom num field3 of this service status history
     */
    @Override
    public void setCustomNumField3(long customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this service status history.
     *
     * @param customNumField4 the custom num field4 of this service status history
     */
    @Override
    public void setCustomNumField4(long customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this service status history.
     *
     * @param customNumField5 the custom num field5 of this service status history
     */
    @Override
    public void setCustomNumField5(long customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the event date of this service status history.
     *
     * @param eventDate the event date of this service status history
     */
    @Override
    public void setEventDate(Date eventDate)
    {
        model.setEventDate(eventDate);
    }


    /**
     * Sets the new status of this service status history.
     *
     * @param newStatus the new status of this service status history
     */
    @Override
    public void setNewStatus(int newStatus)
    {
        model.setNewStatus(newStatus);
    }


    /**
     * Sets the old status of this service status history.
     *
     * @param oldStatus the old status of this service status history
     */
    @Override
    public void setOldStatus(int oldStatus)
    {
        model.setOldStatus(oldStatus);
    }


    /**
     * Sets the primary key of this service status history.
     *
     * @param primaryKey the primary key of this service status history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the service status history index of this service status history.
     *
     * @param serviceStatusHistoryIndex the service status history index of this service
     *            status history
     */
    @Override
    public void setServiceStatusHistoryIndex(long serviceStatusHistoryIndex)
    {
        model.setServiceStatusHistoryIndex(serviceStatusHistoryIndex);
    }


    /**
     * Sets the service transaction index of this service status history.
     *
     * @param serviceTransactionIndex the service transaction index of this service status
     *            history
     */
    @Override
    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        model.setServiceTransactionIndex(serviceTransactionIndex);
    }


    /**
     * Sets the subscriber index of this service status history.
     *
     * @param subscriberIndex the subscriber index of this service status history
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    @Override
    protected ServiceStatusHistoryWrapper wrap(ServiceStatusHistory serviceStatusHistory)
    {
        return new ServiceStatusHistoryWrapper(serviceStatusHistory);
    }
}