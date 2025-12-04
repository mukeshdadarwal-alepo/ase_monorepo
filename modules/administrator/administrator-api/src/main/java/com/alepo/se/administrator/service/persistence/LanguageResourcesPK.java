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
package com.alepo.se.administrator.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;

import java.io.Serializable;


/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class LanguageResourcesPK implements Comparable<LanguageResourcesPK>, Serializable
{

    public String languageKey;
    public String locale;


    public LanguageResourcesPK()
    {
    }


    public LanguageResourcesPK(String languageKey, String locale)
    {
        this.languageKey = languageKey;
        this.locale = locale;
    }


    public String getLanguageKey()
    {
        return languageKey;
    }


    public void setLanguageKey(String languageKey)
    {
        this.languageKey = languageKey;
    }


    public String getLocale()
    {
        return locale;
    }


    public void setLocale(String locale)
    {
        this.locale = locale;
    }


    @Override
    public int compareTo(LanguageResourcesPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        value = languageKey.compareTo(pk.languageKey);
        if (value != 0)
        {
            return value;
        }
        value = locale.compareTo(pk.locale);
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
        if (!(object instanceof LanguageResourcesPK))
        {
            return false;
        }
        LanguageResourcesPK pk = (LanguageResourcesPK) object;
        if (languageKey.equals(pk.languageKey) && locale.equals(pk.locale))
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
        hashCode = HashUtil.hash(hashCode, languageKey);
        hashCode = HashUtil.hash(hashCode, locale);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(6);
        sb.append("{");
        sb.append("languageKey=");
        sb.append(languageKey);
        sb.append(", locale=");
        sb.append(locale);
        sb.append("}");
        return sb.toString();
    }
}