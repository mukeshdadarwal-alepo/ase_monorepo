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
package com.alepo.se.administrator.model.impl;

import com.alepo.se.administrator.model.LanguageResources;
import com.alepo.se.administrator.service.persistence.LanguageResourcesPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing LanguageResources in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class LanguageResourcesCacheModel implements CacheModel<LanguageResources>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof LanguageResourcesCacheModel))
        {
            return false;
        }
        LanguageResourcesCacheModel languageResourcesCacheModel = (LanguageResourcesCacheModel) object;
        if (languageResourcesPK.equals(languageResourcesCacheModel.languageResourcesPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, languageResourcesPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", languageKey=");
        sb.append(languageKey);
        sb.append(", content=");
        sb.append(content);
        sb.append(", locale=");
        sb.append(locale);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public LanguageResources toEntityModel()
    {
        LanguageResourcesImpl languageResourcesImpl = new LanguageResourcesImpl();
        languageResourcesImpl.setCompanyId(companyId);
        if (languageKey == null)
        {
            languageResourcesImpl.setLanguageKey("");
        }
        else
        {
            languageResourcesImpl.setLanguageKey(languageKey);
        }
        if (content == null)
        {
            languageResourcesImpl.setContent("");
        }
        else
        {
            languageResourcesImpl.setContent(content);
        }
        if (locale == null)
        {
            languageResourcesImpl.setLocale("");
        }
        else
        {
            languageResourcesImpl.setLocale(locale);
        }
        languageResourcesImpl.resetOriginalValues();
        return languageResourcesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        languageKey = objectInput.readUTF();
        content = objectInput.readUTF();
        locale = objectInput.readUTF();
        languageResourcesPK = new LanguageResourcesPK(languageKey, locale);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        if (languageKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(languageKey);
        }
        if (content == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(content);
        }
        if (locale == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(locale);
        }
    }

    public long companyId;
    public String languageKey;
    public String content;
    public String locale;
    public transient LanguageResourcesPK languageResourcesPK;
}