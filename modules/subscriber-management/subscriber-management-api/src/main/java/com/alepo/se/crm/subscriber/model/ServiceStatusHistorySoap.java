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
 * {@link com.alepo.se.crm.subscriber.service.http.ServiceStatusHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ServiceStatusHistorySoap implements Serializable
{

    public static ServiceStatusHistorySoap toSoapModel(ServiceStatusHistory model)
    {
        ServiceStatusHistorySoap soapModel = new ServiceStatusHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setServiceStatusHistoryIndex(model.getServiceStatusHistoryIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setServiceTransactionIndex(model.getServiceTransactionIndex());
        soapModel.setOldStatus(model.getOldStatus());
        soapModel.setNewStatus(model.getNewStatus());
        soapModel.setEventDate(model.getEventDate());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setCustomNumField1(model.getCustomNumField1());
        soapModel.setCustomNumField2(model.getCustomNumField2());
        soapModel.setCustomNumField3(model.getCustomNumField3());
        soapModel.setCustomNumField4(model.getCustomNumField4());
        soapModel.setCustomNumField5(model.getCustomNumField5());
        soapModel.setCustomDate1(model.getCustomDate1());
        soapModel.setCustomDate2(model.getCustomDate2());
        soapModel.setCustomDate3(model.getCustomDate3());
        soapModel.setCustomDate4(model.getCustomDate4());
        soapModel.setCustomDate5(model.getCustomDate5());
        return soapModel;
    }


    public static ServiceStatusHistorySoap[] toSoapModels(ServiceStatusHistory[] models)
    {
        ServiceStatusHistorySoap[] soapModels = new ServiceStatusHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ServiceStatusHistorySoap[][] toSoapModels(ServiceStatusHistory[][] models)
    {
        ServiceStatusHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ServiceStatusHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ServiceStatusHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ServiceStatusHistorySoap[] toSoapModels(List<ServiceStatusHistory> models)
    {
        List<ServiceStatusHistorySoap> soapModels = new ArrayList<ServiceStatusHistorySoap>(models.size());
        for (ServiceStatusHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ServiceStatusHistorySoap[soapModels.size()]);
    }


    public ServiceStatusHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _serviceStatusHistoryIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setServiceStatusHistoryIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getServiceStatusHistoryIndex()
    {
        return _serviceStatusHistoryIndex;
    }


    public void setServiceStatusHistoryIndex(long serviceStatusHistoryIndex)
    {
        _serviceStatusHistoryIndex = serviceStatusHistoryIndex;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public long getServiceTransactionIndex()
    {
        return _serviceTransactionIndex;
    }


    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        _serviceTransactionIndex = serviceTransactionIndex;
    }


    public int getOldStatus()
    {
        return _oldStatus;
    }


    public void setOldStatus(int oldStatus)
    {
        _oldStatus = oldStatus;
    }


    public int getNewStatus()
    {
        return _newStatus;
    }


    public void setNewStatus(int newStatus)
    {
        _newStatus = newStatus;
    }


    public Date getEventDate()
    {
        return _eventDate;
    }


    public void setEventDate(Date eventDate)
    {
        _eventDate = eventDate;
    }


    public String getCustomField1()
    {
        return _customField1;
    }


    public void setCustomField1(String customField1)
    {
        _customField1 = customField1;
    }


    public String getCustomField2()
    {
        return _customField2;
    }


    public void setCustomField2(String customField2)
    {
        _customField2 = customField2;
    }


    public String getCustomField3()
    {
        return _customField3;
    }


    public void setCustomField3(String customField3)
    {
        _customField3 = customField3;
    }


    public String getCustomField4()
    {
        return _customField4;
    }


    public void setCustomField4(String customField4)
    {
        _customField4 = customField4;
    }


    public String getCustomField5()
    {
        return _customField5;
    }


    public void setCustomField5(String customField5)
    {
        _customField5 = customField5;
    }


    public long getCustomNumField1()
    {
        return _customNumField1;
    }


    public void setCustomNumField1(long customNumField1)
    {
        _customNumField1 = customNumField1;
    }


    public long getCustomNumField2()
    {
        return _customNumField2;
    }


    public void setCustomNumField2(long customNumField2)
    {
        _customNumField2 = customNumField2;
    }


    public long getCustomNumField3()
    {
        return _customNumField3;
    }


    public void setCustomNumField3(long customNumField3)
    {
        _customNumField3 = customNumField3;
    }


    public long getCustomNumField4()
    {
        return _customNumField4;
    }


    public void setCustomNumField4(long customNumField4)
    {
        _customNumField4 = customNumField4;
    }


    public long getCustomNumField5()
    {
        return _customNumField5;
    }


    public void setCustomNumField5(long customNumField5)
    {
        _customNumField5 = customNumField5;
    }


    public Date getCustomDate1()
    {
        return _customDate1;
    }


    public void setCustomDate1(Date customDate1)
    {
        _customDate1 = customDate1;
    }


    public Date getCustomDate2()
    {
        return _customDate2;
    }


    public void setCustomDate2(Date customDate2)
    {
        _customDate2 = customDate2;
    }


    public Date getCustomDate3()
    {
        return _customDate3;
    }


    public void setCustomDate3(Date customDate3)
    {
        _customDate3 = customDate3;
    }


    public Date getCustomDate4()
    {
        return _customDate4;
    }


    public void setCustomDate4(Date customDate4)
    {
        _customDate4 = customDate4;
    }


    public Date getCustomDate5()
    {
        return _customDate5;
    }


    public void setCustomDate5(Date customDate5)
    {
        _customDate5 = customDate5;
    }

    private long _companyId;
    private long _serviceStatusHistoryIndex;
    private long _subscriberIndex;
    private long _serviceTransactionIndex;
    private int _oldStatus;
    private int _newStatus;
    private Date _eventDate;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private long _customNumField1;
    private long _customNumField2;
    private long _customNumField3;
    private long _customNumField4;
    private long _customNumField5;
    private Date _customDate1;
    private Date _customDate2;
    private Date _customDate3;
    private Date _customDate4;
    private Date _customDate5;
}