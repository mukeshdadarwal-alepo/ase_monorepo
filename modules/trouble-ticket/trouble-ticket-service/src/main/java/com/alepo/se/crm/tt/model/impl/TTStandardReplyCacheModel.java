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
package com.alepo.se.crm.tt.model.impl;

import com.alepo.se.crm.tt.model.TTStandardReply;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TTStandardReply in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TTStandardReplyCacheModel implements CacheModel<TTStandardReply>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TTStandardReplyCacheModel))
        {
            return false;
        }
        TTStandardReplyCacheModel ttStandardReplyCacheModel = (TTStandardReplyCacheModel) object;
        if (ttStandardReplyIndex == ttStandardReplyCacheModel.ttStandardReplyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, ttStandardReplyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", ttStandardReplyIndex=");
        sb.append(ttStandardReplyIndex);
        sb.append(", title=");
        sb.append(title);
        sb.append(", status=");
        sb.append(status);
        sb.append(", forAffiliates=");
        sb.append(forAffiliates);
        sb.append(", replyText=");
        sb.append(replyText);
        sb.append(", visibility=");
        sb.append(visibility);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TTStandardReply toEntityModel()
    {
        TTStandardReplyImpl ttStandardReplyImpl = new TTStandardReplyImpl();
        ttStandardReplyImpl.setCompanyId(companyId);
        ttStandardReplyImpl.setTtStandardReplyIndex(ttStandardReplyIndex);
        if (title == null)
        {
            ttStandardReplyImpl.setTitle("");
        }
        else
        {
            ttStandardReplyImpl.setTitle(title);
        }
        ttStandardReplyImpl.setStatus(status);
        ttStandardReplyImpl.setForAffiliates(forAffiliates);
        if (replyText == null)
        {
            ttStandardReplyImpl.setReplyText("");
        }
        else
        {
            ttStandardReplyImpl.setReplyText(replyText);
        }
        ttStandardReplyImpl.setVisibility(visibility);
        ttStandardReplyImpl.resetOriginalValues();
        return ttStandardReplyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        ttStandardReplyIndex = objectInput.readLong();
        title = objectInput.readUTF();
        status = objectInput.readInt();
        forAffiliates = objectInput.readBoolean();
        replyText = objectInput.readUTF();
        visibility = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(ttStandardReplyIndex);
        if (title == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(title);
        }
        objectOutput.writeInt(status);
        objectOutput.writeBoolean(forAffiliates);
        if (replyText == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(replyText);
        }
        objectOutput.writeInt(visibility);
    }

    public long companyId;
    public long ttStandardReplyIndex;
    public String title;
    public int status;
    public boolean forAffiliates;
    public String replyText;
    public int visibility;
}