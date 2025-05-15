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
package com.alepo.se.crm.pc.model;

import com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.TagsAndTokensServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TagsAndTokensSoap implements Serializable
{

    public static TagsAndTokensSoap toSoapModel(TagsAndTokens model)
    {
        TagsAndTokensSoap soapModel = new TagsAndTokensSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setEntity(model.getEntity());
        soapModel.setEntityIndex(model.getEntityIndex());
        soapModel.setType(model.getType());
        soapModel.setTagToken(model.getTagToken());
        return soapModel;
    }


    public static TagsAndTokensSoap[] toSoapModels(TagsAndTokens[] models)
    {
        TagsAndTokensSoap[] soapModels = new TagsAndTokensSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TagsAndTokensSoap[][] toSoapModels(TagsAndTokens[][] models)
    {
        TagsAndTokensSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TagsAndTokensSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TagsAndTokensSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TagsAndTokensSoap[] toSoapModels(List<TagsAndTokens> models)
    {
        List<TagsAndTokensSoap> soapModels = new ArrayList<TagsAndTokensSoap>(models.size());
        for (TagsAndTokens model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TagsAndTokensSoap[soapModels.size()]);
    }


    public TagsAndTokensSoap()
    {
    }


    public TagsAndTokensPK getPrimaryKey()
    {
        return new TagsAndTokensPK(_entity, _entityIndex, _tagToken);
    }


    public void setPrimaryKey(TagsAndTokensPK pk)
    {
        setEntity(pk.entity);
        setEntityIndex(pk.entityIndex);
        setTagToken(pk.tagToken);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public String getEntity()
    {
        return _entity;
    }


    public void setEntity(String entity)
    {
        _entity = entity;
    }


    public long getEntityIndex()
    {
        return _entityIndex;
    }


    public void setEntityIndex(long entityIndex)
    {
        _entityIndex = entityIndex;
    }


    public int getType()
    {
        return _type;
    }


    public void setType(int type)
    {
        _type = type;
    }


    public String getTagToken()
    {
        return _tagToken;
    }


    public void setTagToken(String tagToken)
    {
        _tagToken = tagToken;
    }

    private long _companyId;
    private String _entity;
    private long _entityIndex;
    private int _type;
    private String _tagToken;
}