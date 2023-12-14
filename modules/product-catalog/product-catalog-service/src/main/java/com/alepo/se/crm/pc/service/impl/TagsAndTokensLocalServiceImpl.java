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
package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException;
import com.alepo.se.crm.pc.model.TagsAndTokens;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.TagsAndTokensLocalServiceBaseImpl;
import com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the tags and tokens local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.TagsAndTokensLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TagsAndTokensLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.TagsAndTokens", service = AopService.class)
public class TagsAndTokensLocalServiceImpl extends TagsAndTokensLocalServiceBaseImpl
{

    /*
     * Deletes the tags.
     * 
     * @see com.alepo.product.ase.service.TagsAndTokensLocalService#deleteTags(java.lang.
     * Class,long)
     */
    public void deleteTags(Class<?> enitity, long entityIndex) throws SystemException
    {
        List<TagsAndTokens> tags = getTagsAndTokens(entityIndex, enitity);
        if (tags.size() > 0)
        {
            for (TagsAndTokens tag : tags)
            {
                super.deleteTagsAndTokens(tag);
            }
        }
    }


    /*
     * Returns the tags.
     * 
     * @see com.alepo.product.ase.service.TagsAndTokensLocalService#getTag(long,java.lang
     * .Class)
     */
    public String getTag(long entityIndex, Class<?> entity) throws SystemException
    {
        String tags = "";
        List<TagsAndTokens> list = getTagsAndTokens(entityIndex, entity);
        List<String> listTag = new ArrayList<String>();
        for (TagsAndTokens tagAndToken : list)
        {
            tags = tagAndToken.getTagToken();
            listTag.add(tags);
        }
        return StringUtils.join(listTag.toArray(), ",");
    }


    /*
     * Returns the tags and tokens.
     * 
     * @see com.alepo.product.ase.service.TagsAndTokensLocalService#getTagsAndTokens(long
     * ,java.lang.Class)
     */
    @SuppressWarnings("unchecked")
    public List<TagsAndTokens> getTagsAndTokens(long entityIndex, Class<?> entity) throws SystemException
    {
        DynamicQuery queryToFatchTags = TagsAndTokensLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("primaryKey.entityIndex").eq(entityIndex))
                .add(PropertyFactoryUtil.forName("primaryKey.entity").eq(entity.getName())).add(PropertyFactoryUtil.forName("type").eq(0));
        return (List) TagsAndTokensLocalServiceUtil.dynamicQuery(queryToFatchTags);
    }


    /**
     * Returns the tags and tokens based on plan index
     * 
     * @throws NoSuchTagsAndTokensException
     */
    public List<TagsAndTokens> getTagsAndTokensListByPlan(long planIndex) throws SystemException, NoSuchTagsAndTokensException
    {
        return (List<TagsAndTokens>) this.tagsAndTokensPersistence.findByTagsAndTokensByPlan(planIndex);
    }


    /*
     * Adds the tags and tokens.
     * 
     * @see com.alepo.product.ase.service.TagsAndTokensLocalService#addTagsAndTokens(
     * long, java.lang.Class, java.lang.String)
     */
    public void addTagsAndTokens(long entityIndex, Class<?> entity, String tags) throws SystemException
    {
        if (!StringUtils.isEmpty(tags))
        {
            String[] tags1 = tags.split(",");
            for (String tag : tags1)
            {
                TagsAndTokensPK tagsAndTokensPK = new TagsAndTokensPK();
                TagsAndTokens tagAndTokens = TagsAndTokensLocalServiceUtil.createTagsAndTokens(tagsAndTokensPK);
                tagAndTokens.setEntityIndex(entityIndex);
                tagAndTokens.setEntity(entity.getName());
                tagAndTokens.setType(0);
                tagAndTokens.setTagToken(tag);
                TagsAndTokensLocalServiceUtil.addTagsAndTokens(tagAndTokens);
            }
        }
    }


    public List<String> getServiceTagsAndTokensListByPlan(String planName) throws SystemException
    {
        //
        List<String> tokenList = new ArrayList<>();
        //
        String sqlRoleQuery = SqlQueriesUtil.getInstance().getQuery("PLANS.SERVICETOKENS");
        Map<String, Object> filterClause = new HashMap<>();
        filterClause.put("planName", planName);
        tokenList = (List) CustomQueryLocalServiceUtil.queryResultSet(sqlRoleQuery, null, null, filterClause);
        return tokenList;
    }
}