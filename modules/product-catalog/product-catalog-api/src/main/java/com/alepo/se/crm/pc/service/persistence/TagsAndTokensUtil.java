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

import com.alepo.se.crm.pc.model.TagsAndTokens;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the tags and tokens service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.TagsAndTokensPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TagsAndTokensPersistence
 * @generated
 */
public class TagsAndTokensUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(TagsAndTokens tagsAndTokens)
    {
        getPersistence().clearCache(tagsAndTokens);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, TagsAndTokens> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TagsAndTokens> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TagsAndTokens> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TagsAndTokens> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TagsAndTokens> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TagsAndTokens update(TagsAndTokens tagsAndTokens)
    {
        return getPersistence().update(tagsAndTokens);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TagsAndTokens update(TagsAndTokens tagsAndTokens, ServiceContext serviceContext)
    {
        return getPersistence().update(tagsAndTokens, serviceContext);
    }


    /**
     * Returns all the tags and tokenses where entityIndex = &#63; and companyId = &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @return the matching tags and tokenses
     */
    public static List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId)
    {
        return getPersistence().findByTagsAndTokensByPlan(entityIndex, companyId);
    }


    /**
     * Returns a range of all the tags and tokenses where entityIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @return the range of matching tags and tokenses
     */
    public static List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId, int start, int end)
    {
        return getPersistence().findByTagsAndTokensByPlan(entityIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the tags and tokenses where entityIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tags and tokenses
     */
    public static List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId, int start, int end,
            OrderByComparator<TagsAndTokens> orderByComparator)
    {
        return getPersistence().findByTagsAndTokensByPlan(entityIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tags and tokenses where entityIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tags and tokenses
     */
    public static List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId, int start, int end,
            OrderByComparator<TagsAndTokens> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByTagsAndTokensByPlan(entityIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first tags and tokens in the ordered set where entityIndex = &#63; and
     * companyId = &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tags and tokens
     * @throws NoSuchTagsAndTokensException if a matching tags and tokens could not be
     *             found
     */
    public static TagsAndTokens findByTagsAndTokensByPlan_First(long entityIndex, long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException
    {
        return getPersistence().findByTagsAndTokensByPlan_First(entityIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first tags and tokens in the ordered set where entityIndex = &#63; and
     * companyId = &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tags and tokens, or <code>null</code> if a matching tags
     *         and tokens could not be found
     */
    public static TagsAndTokens fetchByTagsAndTokensByPlan_First(long entityIndex, long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        return getPersistence().fetchByTagsAndTokensByPlan_First(entityIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last tags and tokens in the ordered set where entityIndex = &#63; and
     * companyId = &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tags and tokens
     * @throws NoSuchTagsAndTokensException if a matching tags and tokens could not be
     *             found
     */
    public static TagsAndTokens findByTagsAndTokensByPlan_Last(long entityIndex, long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException
    {
        return getPersistence().findByTagsAndTokensByPlan_Last(entityIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last tags and tokens in the ordered set where entityIndex = &#63; and
     * companyId = &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tags and tokens, or <code>null</code> if a matching tags
     *         and tokens could not be found
     */
    public static TagsAndTokens fetchByTagsAndTokensByPlan_Last(long entityIndex, long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        return getPersistence().fetchByTagsAndTokensByPlan_Last(entityIndex, companyId, orderByComparator);
    }


    /**
     * Returns the tags and tokenses before and after the current tags and tokens in the
     * ordered set where entityIndex = &#63; and companyId = &#63;.
     *
     * @param tagsAndTokensPK the primary key of the current tags and tokens
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tags and tokens
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    public static TagsAndTokens[] findByTagsAndTokensByPlan_PrevAndNext(TagsAndTokensPK tagsAndTokensPK, long entityIndex, long companyId,
            OrderByComparator<TagsAndTokens> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException
    {
        return getPersistence().findByTagsAndTokensByPlan_PrevAndNext(tagsAndTokensPK, entityIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the tags and tokenses where entityIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     */
    public static void removeByTagsAndTokensByPlan(long entityIndex, long companyId)
    {
        getPersistence().removeByTagsAndTokensByPlan(entityIndex, companyId);
    }


    /**
     * Returns the number of tags and tokenses where entityIndex = &#63; and companyId =
     * &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @return the number of matching tags and tokenses
     */
    public static int countByTagsAndTokensByPlan(long entityIndex, long companyId)
    {
        return getPersistence().countByTagsAndTokensByPlan(entityIndex, companyId);
    }


    /**
     * Returns all the tags and tokenses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tags and tokenses
     */
    public static List<TagsAndTokens> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the tags and tokenses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @return the range of matching tags and tokenses
     */
    public static List<TagsAndTokens> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the tags and tokenses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tags and tokenses
     */
    public static List<TagsAndTokens> findByCompanyId(long companyId, int start, int end, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tags and tokenses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tags and tokenses
     */
    public static List<TagsAndTokens> findByCompanyId(long companyId, int start, int end, OrderByComparator<TagsAndTokens> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first tags and tokens in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tags and tokens
     * @throws NoSuchTagsAndTokensException if a matching tags and tokens could not be
     *             found
     */
    public static TagsAndTokens findByCompanyId_First(long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first tags and tokens in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tags and tokens, or <code>null</code> if a matching tags
     *         and tokens could not be found
     */
    public static TagsAndTokens fetchByCompanyId_First(long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last tags and tokens in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tags and tokens
     * @throws NoSuchTagsAndTokensException if a matching tags and tokens could not be
     *             found
     */
    public static TagsAndTokens findByCompanyId_Last(long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last tags and tokens in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tags and tokens, or <code>null</code> if a matching tags
     *         and tokens could not be found
     */
    public static TagsAndTokens fetchByCompanyId_Last(long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the tags and tokenses before and after the current tags and tokens in the
     * ordered set where companyId = &#63;.
     *
     * @param tagsAndTokensPK the primary key of the current tags and tokens
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tags and tokens
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    public static TagsAndTokens[] findByCompanyId_PrevAndNext(TagsAndTokensPK tagsAndTokensPK, long companyId,
            OrderByComparator<TagsAndTokens> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException
    {
        return getPersistence().findByCompanyId_PrevAndNext(tagsAndTokensPK, companyId, orderByComparator);
    }


    /**
     * Removes all the tags and tokenses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of tags and tokenses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tags and tokenses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Returns the tags and tokens where entity = &#63; and entityIndex = &#63; and
     * tagToken = &#63; and companyId = &#63; or throws a
     * <code>NoSuchTagsAndTokensException</code> if it could not be found.
     *
     * @param entity the entity
     * @param entityIndex the entity index
     * @param tagToken the tag token
     * @param companyId the company ID
     * @return the matching tags and tokens
     * @throws NoSuchTagsAndTokensException if a matching tags and tokens could not be
     *             found
     */
    public static TagsAndTokens findByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException
    {
        return getPersistence().findByEntityAndEntityIndexAndTagName(entity, entityIndex, tagToken, companyId);
    }


    /**
     * Returns the tags and tokens where entity = &#63; and entityIndex = &#63; and
     * tagToken = &#63; and companyId = &#63; or returns <code>null</code> if it could not
     * be found. Uses the finder cache.
     *
     * @param entity the entity
     * @param entityIndex the entity index
     * @param tagToken the tag token
     * @param companyId the company ID
     * @return the matching tags and tokens, or <code>null</code> if a matching tags and
     *         tokens could not be found
     */
    public static TagsAndTokens fetchByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId)
    {
        return getPersistence().fetchByEntityAndEntityIndexAndTagName(entity, entityIndex, tagToken, companyId);
    }


    /**
     * Returns the tags and tokens where entity = &#63; and entityIndex = &#63; and
     * tagToken = &#63; and companyId = &#63; or returns <code>null</code> if it could not
     * be found, optionally using the finder cache.
     *
     * @param entity the entity
     * @param entityIndex the entity index
     * @param tagToken the tag token
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching tags and tokens, or <code>null</code> if a matching tags and
     *         tokens could not be found
     */
    public static TagsAndTokens fetchByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByEntityAndEntityIndexAndTagName(entity, entityIndex, tagToken, companyId, useFinderCache);
    }


    /**
     * Removes the tags and tokens where entity = &#63; and entityIndex = &#63; and
     * tagToken = &#63; and companyId = &#63; from the database.
     *
     * @param entity the entity
     * @param entityIndex the entity index
     * @param tagToken the tag token
     * @param companyId the company ID
     * @return the tags and tokens that was removed
     */
    public static TagsAndTokens removeByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException
    {
        return getPersistence().removeByEntityAndEntityIndexAndTagName(entity, entityIndex, tagToken, companyId);
    }


    /**
     * Returns the number of tags and tokenses where entity = &#63; and entityIndex =
     * &#63; and tagToken = &#63; and companyId = &#63;.
     *
     * @param entity the entity
     * @param entityIndex the entity index
     * @param tagToken the tag token
     * @param companyId the company ID
     * @return the number of matching tags and tokenses
     */
    public static int countByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId)
    {
        return getPersistence().countByEntityAndEntityIndexAndTagName(entity, entityIndex, tagToken, companyId);
    }


    /**
     * Caches the tags and tokens in the entity cache if it is enabled.
     *
     * @param tagsAndTokens the tags and tokens
     */
    public static void cacheResult(TagsAndTokens tagsAndTokens)
    {
        getPersistence().cacheResult(tagsAndTokens);
    }


    /**
     * Caches the tags and tokenses in the entity cache if it is enabled.
     *
     * @param tagsAndTokenses the tags and tokenses
     */
    public static void cacheResult(List<TagsAndTokens> tagsAndTokenses)
    {
        getPersistence().cacheResult(tagsAndTokenses);
    }


    /**
     * Creates a new tags and tokens with the primary key. Does not add the tags and
     * tokens to the database.
     *
     * @param tagsAndTokensPK the primary key for the new tags and tokens
     * @return the new tags and tokens
     */
    public static TagsAndTokens create(TagsAndTokensPK tagsAndTokensPK)
    {
        return getPersistence().create(tagsAndTokensPK);
    }


    /**
     * Removes the tags and tokens with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param tagsAndTokensPK the primary key of the tags and tokens
     * @return the tags and tokens that was removed
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    public static TagsAndTokens remove(TagsAndTokensPK tagsAndTokensPK) throws com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException
    {
        return getPersistence().remove(tagsAndTokensPK);
    }


    public static TagsAndTokens updateImpl(TagsAndTokens tagsAndTokens)
    {
        return getPersistence().updateImpl(tagsAndTokens);
    }


    /**
     * Returns the tags and tokens with the primary key or throws a
     * <code>NoSuchTagsAndTokensException</code> if it could not be found.
     *
     * @param tagsAndTokensPK the primary key of the tags and tokens
     * @return the tags and tokens
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    public static TagsAndTokens findByPrimaryKey(TagsAndTokensPK tagsAndTokensPK) throws com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException
    {
        return getPersistence().findByPrimaryKey(tagsAndTokensPK);
    }


    /**
     * Returns the tags and tokens with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param tagsAndTokensPK the primary key of the tags and tokens
     * @return the tags and tokens, or <code>null</code> if a tags and tokens with the
     *         primary key could not be found
     */
    public static TagsAndTokens fetchByPrimaryKey(TagsAndTokensPK tagsAndTokensPK)
    {
        return getPersistence().fetchByPrimaryKey(tagsAndTokensPK);
    }


    /**
     * Returns all the tags and tokenses.
     *
     * @return the tags and tokenses
     */
    public static List<TagsAndTokens> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the tags and tokenses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @return the range of tags and tokenses
     */
    public static List<TagsAndTokens> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the tags and tokenses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tags and tokenses
     */
    public static List<TagsAndTokens> findAll(int start, int end, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tags and tokenses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tags and tokenses
     */
    public static List<TagsAndTokens> findAll(int start, int end, OrderByComparator<TagsAndTokens> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the tags and tokenses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of tags and tokenses.
     *
     * @return the number of tags and tokenses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static TagsAndTokensPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TagsAndTokensPersistence, TagsAndTokensPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TagsAndTokensPersistence.class);
        ServiceTracker<TagsAndTokensPersistence, TagsAndTokensPersistence> serviceTracker = new ServiceTracker<TagsAndTokensPersistence, TagsAndTokensPersistence>(
                bundle.getBundleContext(), TagsAndTokensPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}