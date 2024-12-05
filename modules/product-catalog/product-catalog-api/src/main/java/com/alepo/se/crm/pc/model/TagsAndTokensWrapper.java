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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link TagsAndTokens}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TagsAndTokens
 * @generated
 */
public class TagsAndTokensWrapper extends BaseModelWrapper<TagsAndTokens> implements ModelWrapper<TagsAndTokens>, TagsAndTokens
{

    public TagsAndTokensWrapper(TagsAndTokens tagsAndTokens)
    {
        super(tagsAndTokens);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("entity", getEntity());
        attributes.put("entityIndex", getEntityIndex());
        attributes.put("type", getType());
        attributes.put("tagToken", getTagToken());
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
        String entity = (String) attributes.get("entity");
        if (entity != null)
        {
            setEntity(entity);
        }
        Long entityIndex = (Long) attributes.get("entityIndex");
        if (entityIndex != null)
        {
            setEntityIndex(entityIndex);
        }
        Integer type = (Integer) attributes.get("type");
        if (type != null)
        {
            setType(type);
        }
        String tagToken = (String) attributes.get("tagToken");
        if (tagToken != null)
        {
            setTagToken(tagToken);
        }
    }


    /**
     * Returns the company ID of this tags and tokens.
     *
     * @return the company ID of this tags and tokens
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the entity of this tags and tokens.
     *
     * @return the entity of this tags and tokens
     */
    @Override
    public String getEntity()
    {
        return model.getEntity();
    }


    /**
     * Returns the entity index of this tags and tokens.
     *
     * @return the entity index of this tags and tokens
     */
    @Override
    public long getEntityIndex()
    {
        return model.getEntityIndex();
    }


    /**
     * Returns the primary key of this tags and tokens.
     *
     * @return the primary key of this tags and tokens
     */
    @Override
    public com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the tag token of this tags and tokens.
     *
     * @return the tag token of this tags and tokens
     */
    @Override
    public String getTagToken()
    {
        return model.getTagToken();
    }


    /**
     * Returns the type of this tags and tokens.
     *
     * @return the type of this tags and tokens
     */
    @Override
    public int getType()
    {
        return model.getType();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this tags and tokens.
     *
     * @param companyId the company ID of this tags and tokens
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the entity of this tags and tokens.
     *
     * @param entity the entity of this tags and tokens
     */
    @Override
    public void setEntity(String entity)
    {
        model.setEntity(entity);
    }


    /**
     * Sets the entity index of this tags and tokens.
     *
     * @param entityIndex the entity index of this tags and tokens
     */
    @Override
    public void setEntityIndex(long entityIndex)
    {
        model.setEntityIndex(entityIndex);
    }


    /**
     * Sets the primary key of this tags and tokens.
     *
     * @param primaryKey the primary key of this tags and tokens
     */
    @Override
    public void setPrimaryKey(com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the tag token of this tags and tokens.
     *
     * @param tagToken the tag token of this tags and tokens
     */
    @Override
    public void setTagToken(String tagToken)
    {
        model.setTagToken(tagToken);
    }


    /**
     * Sets the type of this tags and tokens.
     *
     * @param type the type of this tags and tokens
     */
    @Override
    public void setType(int type)
    {
        model.setType(type);
    }


    @Override
    protected TagsAndTokensWrapper wrap(TagsAndTokens tagsAndTokens)
    {
        return new TagsAndTokensWrapper(tagsAndTokens);
    }
}