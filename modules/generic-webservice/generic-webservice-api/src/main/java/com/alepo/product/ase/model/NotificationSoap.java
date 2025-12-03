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
package com.alepo.product.ase.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.product.ase.service.http.NotificationServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class NotificationSoap implements Serializable
{

    public static NotificationSoap toSoapModel(Notification model)
    {
        NotificationSoap soapModel = new NotificationSoap();
        soapModel.setWebserivceIndex(model.getWebserivceIndex());
        return soapModel;
    }


    public static NotificationSoap[] toSoapModels(Notification[] models)
    {
        NotificationSoap[] soapModels = new NotificationSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static NotificationSoap[][] toSoapModels(Notification[][] models)
    {
        NotificationSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new NotificationSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new NotificationSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static NotificationSoap[] toSoapModels(List<Notification> models)
    {
        List<NotificationSoap> soapModels = new ArrayList<NotificationSoap>(models.size());
        for (Notification model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new NotificationSoap[soapModels.size()]);
    }


    public NotificationSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _WebserivceIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setWebserivceIndex(pk);
    }


    public long getWebserivceIndex()
    {
        return _WebserivceIndex;
    }


    public void setWebserivceIndex(long WebserivceIndex)
    {
        _WebserivceIndex = WebserivceIndex;
    }

    private long _WebserivceIndex;
}