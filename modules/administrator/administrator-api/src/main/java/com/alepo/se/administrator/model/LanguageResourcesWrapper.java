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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link LanguageResources}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LanguageResources
 * @generated
 */
public class LanguageResourcesWrapper extends BaseModelWrapper<LanguageResources> implements LanguageResources, ModelWrapper<LanguageResources>
{

    public LanguageResourcesWrapper(LanguageResources languageResources)
    {
        super(languageResources);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("languageKey", getLanguageKey());
        attributes.put("content", getContent());
        attributes.put("locale", getLocale());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        String languageKey = (String) attributes.get("languageKey");
        if (languageKey != null)
        {
            setLanguageKey(languageKey);
        }
        String content = (String) attributes.get("content");
        if (content != null)
        {
            setContent(content);
        }
        String locale = (String) attributes.get("locale");
        if (locale != null)
        {
            setLocale(locale);
        }
    }


    /**
     * Returns the company ID of this language resources.
     *
     * @return the company ID of this language resources
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the content of this language resources.
     *
     * @return the content of this language resources
     */
    @Override
    public String getContent()
    {
        return model.getContent();
    }


    /**
     * Returns the language key of this language resources.
     *
     * @return the language key of this language resources
     */
    @Override
    public String getLanguageKey()
    {
        return model.getLanguageKey();
    }


    /**
     * Returns the locale of this language resources.
     *
     * @return the locale of this language resources
     */
    @Override
    public String getLocale()
    {
        return model.getLocale();
    }


    /**
     * Returns the primary key of this language resources.
     *
     * @return the primary key of this language resources
     */
    @Override
    public com.alepo.se.administrator.service.persistence.LanguageResourcesPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this language resources.
     *
     * @param companyId the company ID of this language resources
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the content of this language resources.
     *
     * @param content the content of this language resources
     */
    @Override
    public void setContent(String content)
    {
        model.setContent(content);
    }


    /**
     * Sets the language key of this language resources.
     *
     * @param languageKey the language key of this language resources
     */
    @Override
    public void setLanguageKey(String languageKey)
    {
        model.setLanguageKey(languageKey);
    }


    /**
     * Sets the locale of this language resources.
     *
     * @param locale the locale of this language resources
     */
    @Override
    public void setLocale(String locale)
    {
        model.setLocale(locale);
    }


    /**
     * Sets the primary key of this language resources.
     *
     * @param primaryKey the primary key of this language resources
     */
    @Override
    public void setPrimaryKey(com.alepo.se.administrator.service.persistence.LanguageResourcesPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected LanguageResourcesWrapper wrap(LanguageResources languageResources)
    {
        return new LanguageResourcesWrapper(languageResources);
    }
}