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
package com.alepo.se.crm.pc.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;

import java.io.Serializable;


/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TagsAndTokensPK implements Comparable<TagsAndTokensPK>, Serializable
{

    public String entity;
    public long entityIndex;
    public String tagToken;


    public TagsAndTokensPK()
    {
    }


    public TagsAndTokensPK(String entity, long entityIndex, String tagToken)
    {
        this.entity = entity;
        this.entityIndex = entityIndex;
        this.tagToken = tagToken;
    }


    public String getEntity()
    {
        return entity;
    }


    public void setEntity(String entity)
    {
        this.entity = entity;
    }


    public long getEntityIndex()
    {
        return entityIndex;
    }


    public void setEntityIndex(long entityIndex)
    {
        this.entityIndex = entityIndex;
    }


    public String getTagToken()
    {
        return tagToken;
    }


    public void setTagToken(String tagToken)
    {
        this.tagToken = tagToken;
    }


    @Override
    public int compareTo(TagsAndTokensPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        value = entity.compareTo(pk.entity);
        if (value != 0)
        {
            return value;
        }
        if (entityIndex < pk.entityIndex)
        {
            value = -1;
        }
        else if (entityIndex > pk.entityIndex)
        {
            value = 1;
        }
        else
        {
            value = 0;
        }
        if (value != 0)
        {
            return value;
        }
        value = tagToken.compareTo(pk.tagToken);
        if (value != 0)
        {
            return value;
        }
        return 0;
    }


    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TagsAndTokensPK))
        {
            return false;
        }
        TagsAndTokensPK pk = (TagsAndTokensPK) object;
        if (entity.equals(pk.entity) && (entityIndex == pk.entityIndex) && tagToken.equals(pk.tagToken))
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    @Override
    public int hashCode()
    {
        int hashCode = 0;
        hashCode = HashUtil.hash(hashCode, entity);
        hashCode = HashUtil.hash(hashCode, entityIndex);
        hashCode = HashUtil.hash(hashCode, tagToken);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(8);
        sb.append("{");
        sb.append("entity=");
        sb.append(entity);
        sb.append(", entityIndex=");
        sb.append(entityIndex);
        sb.append(", tagToken=");
        sb.append(tagToken);
        sb.append("}");
        return sb.toString();
    }
}