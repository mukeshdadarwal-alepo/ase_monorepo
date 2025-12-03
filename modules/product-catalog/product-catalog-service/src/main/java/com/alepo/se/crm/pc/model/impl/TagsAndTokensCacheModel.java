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
package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.crm.pc.model.TagsAndTokens;
import com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TagsAndTokens in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TagsAndTokensCacheModel implements CacheModel<TagsAndTokens>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TagsAndTokensCacheModel))
        {
            return false;
        }
        TagsAndTokensCacheModel tagsAndTokensCacheModel = (TagsAndTokensCacheModel) object;
        if (tagsAndTokensPK.equals(tagsAndTokensCacheModel.tagsAndTokensPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, tagsAndTokensPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(11);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", entity=");
        sb.append(entity);
        sb.append(", entityIndex=");
        sb.append(entityIndex);
        sb.append(", type=");
        sb.append(type);
        sb.append(", tagToken=");
        sb.append(tagToken);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TagsAndTokens toEntityModel()
    {
        TagsAndTokensImpl tagsAndTokensImpl = new TagsAndTokensImpl();
        tagsAndTokensImpl.setCompanyId(companyId);
        if (entity == null)
        {
            tagsAndTokensImpl.setEntity("");
        }
        else
        {
            tagsAndTokensImpl.setEntity(entity);
        }
        tagsAndTokensImpl.setEntityIndex(entityIndex);
        tagsAndTokensImpl.setType(type);
        if (tagToken == null)
        {
            tagsAndTokensImpl.setTagToken("");
        }
        else
        {
            tagsAndTokensImpl.setTagToken(tagToken);
        }
        tagsAndTokensImpl.resetOriginalValues();
        return tagsAndTokensImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        entity = objectInput.readUTF();
        entityIndex = objectInput.readLong();
        type = objectInput.readInt();
        tagToken = objectInput.readUTF();
        tagsAndTokensPK = new TagsAndTokensPK(entity, entityIndex, tagToken);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        if (entity == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(entity);
        }
        objectOutput.writeLong(entityIndex);
        objectOutput.writeInt(type);
        if (tagToken == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(tagToken);
        }
    }

    public long companyId;
    public String entity;
    public long entityIndex;
    public int type;
    public String tagToken;
    public transient TagsAndTokensPK tagsAndTokensPK;
}