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
package com.alepo.se.crm.tt.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.tt.service.http.TTStandardReplyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TTStandardReplySoap implements Serializable
{

    public static TTStandardReplySoap toSoapModel(TTStandardReply model)
    {
        TTStandardReplySoap soapModel = new TTStandardReplySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTtStandardReplyIndex(model.getTtStandardReplyIndex());
        soapModel.setTitle(model.getTitle());
        soapModel.setStatus(model.getStatus());
        soapModel.setForAffiliates(model.isForAffiliates());
        soapModel.setReplyText(model.getReplyText());
        soapModel.setVisibility(model.getVisibility());
        return soapModel;
    }


    public static TTStandardReplySoap[] toSoapModels(TTStandardReply[] models)
    {
        TTStandardReplySoap[] soapModels = new TTStandardReplySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TTStandardReplySoap[][] toSoapModels(TTStandardReply[][] models)
    {
        TTStandardReplySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TTStandardReplySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TTStandardReplySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TTStandardReplySoap[] toSoapModels(List<TTStandardReply> models)
    {
        List<TTStandardReplySoap> soapModels = new ArrayList<TTStandardReplySoap>(models.size());
        for (TTStandardReply model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TTStandardReplySoap[soapModels.size()]);
    }


    public TTStandardReplySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _ttStandardReplyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTtStandardReplyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTtStandardReplyIndex()
    {
        return _ttStandardReplyIndex;
    }


    public void setTtStandardReplyIndex(long ttStandardReplyIndex)
    {
        _ttStandardReplyIndex = ttStandardReplyIndex;
    }


    public String getTitle()
    {
        return _title;
    }


    public void setTitle(String title)
    {
        _title = title;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public boolean getForAffiliates()
    {
        return _forAffiliates;
    }


    public boolean isForAffiliates()
    {
        return _forAffiliates;
    }


    public void setForAffiliates(boolean forAffiliates)
    {
        _forAffiliates = forAffiliates;
    }


    public String getReplyText()
    {
        return _replyText;
    }


    public void setReplyText(String replyText)
    {
        _replyText = replyText;
    }


    public int getVisibility()
    {
        return _visibility;
    }


    public void setVisibility(int visibility)
    {
        _visibility = visibility;
    }

    private long _companyId;
    private long _ttStandardReplyIndex;
    private String _title;
    private int _status;
    private boolean _forAffiliates;
    private String _replyText;
    private int _visibility;
}