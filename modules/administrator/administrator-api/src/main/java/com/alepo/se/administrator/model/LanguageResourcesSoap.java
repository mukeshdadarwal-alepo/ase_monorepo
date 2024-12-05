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
package com.alepo.se.administrator.model;

import com.alepo.se.administrator.service.persistence.LanguageResourcesPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class LanguageResourcesSoap implements Serializable
{

    public static LanguageResourcesSoap toSoapModel(LanguageResources model)
    {
        LanguageResourcesSoap soapModel = new LanguageResourcesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setLanguageKey(model.getLanguageKey());
        soapModel.setContent(model.getContent());
        soapModel.setLocale(model.getLocale());
        return soapModel;
    }


    public static LanguageResourcesSoap[] toSoapModels(LanguageResources[] models)
    {
        LanguageResourcesSoap[] soapModels = new LanguageResourcesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static LanguageResourcesSoap[][] toSoapModels(LanguageResources[][] models)
    {
        LanguageResourcesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new LanguageResourcesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new LanguageResourcesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static LanguageResourcesSoap[] toSoapModels(List<LanguageResources> models)
    {
        List<LanguageResourcesSoap> soapModels = new ArrayList<LanguageResourcesSoap>(models.size());
        for (LanguageResources model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new LanguageResourcesSoap[soapModels.size()]);
    }


    public LanguageResourcesSoap()
    {
    }


    public LanguageResourcesPK getPrimaryKey()
    {
        return new LanguageResourcesPK(_languageKey, _locale);
    }


    public void setPrimaryKey(LanguageResourcesPK pk)
    {
        setLanguageKey(pk.languageKey);
        setLocale(pk.locale);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public String getLanguageKey()
    {
        return _languageKey;
    }


    public void setLanguageKey(String languageKey)
    {
        _languageKey = languageKey;
    }


    public String getContent()
    {
        return _content;
    }


    public void setContent(String content)
    {
        _content = content;
    }


    public String getLocale()
    {
        return _locale;
    }


    public void setLocale(String locale)
    {
        _locale = locale;
    }

    private long _companyId;
    private String _languageKey;
    private String _content;
    private String _locale;
}