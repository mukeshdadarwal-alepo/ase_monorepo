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

import com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException;
import com.alepo.se.crm.pc.model.TagsAndTokens;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the tags and tokens service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TagsAndTokensUtil
 * @generated
 */
@ProviderType
public interface TagsAndTokensPersistence extends BasePersistence<TagsAndTokens>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TagsAndTokensUtil} to access the tags and tokens persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the tags and tokenses where entityIndex = &#63; and companyId = &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @return the matching tags and tokenses
     */
    public java.util.List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId);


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
    public java.util.List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId, int start, int end);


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
    public java.util.List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator);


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
    public java.util.List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator, boolean useFinderCache);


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
    public TagsAndTokens findByTagsAndTokensByPlan_First(long entityIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator) throws NoSuchTagsAndTokensException;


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
    public TagsAndTokens fetchByTagsAndTokensByPlan_First(long entityIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator);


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
    public TagsAndTokens findByTagsAndTokensByPlan_Last(long entityIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator) throws NoSuchTagsAndTokensException;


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
    public TagsAndTokens fetchByTagsAndTokensByPlan_Last(long entityIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator);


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
    public TagsAndTokens[] findByTagsAndTokensByPlan_PrevAndNext(TagsAndTokensPK tagsAndTokensPK, long entityIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator) throws NoSuchTagsAndTokensException;


    /**
     * Removes all the tags and tokenses where entityIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     */
    public void removeByTagsAndTokensByPlan(long entityIndex, long companyId);


    /**
     * Returns the number of tags and tokenses where entityIndex = &#63; and companyId =
     * &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @return the number of matching tags and tokenses
     */
    public int countByTagsAndTokensByPlan(long entityIndex, long companyId);


    /**
     * Returns all the tags and tokenses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tags and tokenses
     */
    public java.util.List<TagsAndTokens> findByCompanyId(long companyId);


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
    public java.util.List<TagsAndTokens> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<TagsAndTokens> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator);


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
    public java.util.List<TagsAndTokens> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator, boolean useFinderCache);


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
    public TagsAndTokens findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator)
            throws NoSuchTagsAndTokensException;


    /**
     * Returns the first tags and tokens in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tags and tokens, or <code>null</code> if a matching tags
     *         and tokens could not be found
     */
    public TagsAndTokens fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator);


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
    public TagsAndTokens findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator)
            throws NoSuchTagsAndTokensException;


    /**
     * Returns the last tags and tokens in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tags and tokens, or <code>null</code> if a matching tags
     *         and tokens could not be found
     */
    public TagsAndTokens fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator);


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
    public TagsAndTokens[] findByCompanyId_PrevAndNext(TagsAndTokensPK tagsAndTokensPK, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator) throws NoSuchTagsAndTokensException;


    /**
     * Removes all the tags and tokenses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of tags and tokenses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tags and tokenses
     */
    public int countByCompanyId(long companyId);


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
    public TagsAndTokens findByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId)
            throws NoSuchTagsAndTokensException;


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
    public TagsAndTokens fetchByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId);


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
    public TagsAndTokens fetchByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId,
            boolean useFinderCache);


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
    public TagsAndTokens removeByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId)
            throws NoSuchTagsAndTokensException;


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
    public int countByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId);


    /**
     * Caches the tags and tokens in the entity cache if it is enabled.
     *
     * @param tagsAndTokens the tags and tokens
     */
    public void cacheResult(TagsAndTokens tagsAndTokens);


    /**
     * Caches the tags and tokenses in the entity cache if it is enabled.
     *
     * @param tagsAndTokenses the tags and tokenses
     */
    public void cacheResult(java.util.List<TagsAndTokens> tagsAndTokenses);


    /**
     * Creates a new tags and tokens with the primary key. Does not add the tags and
     * tokens to the database.
     *
     * @param tagsAndTokensPK the primary key for the new tags and tokens
     * @return the new tags and tokens
     */
    public TagsAndTokens create(TagsAndTokensPK tagsAndTokensPK);


    /**
     * Removes the tags and tokens with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param tagsAndTokensPK the primary key of the tags and tokens
     * @return the tags and tokens that was removed
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    public TagsAndTokens remove(TagsAndTokensPK tagsAndTokensPK) throws NoSuchTagsAndTokensException;


    public TagsAndTokens updateImpl(TagsAndTokens tagsAndTokens);


    /**
     * Returns the tags and tokens with the primary key or throws a
     * <code>NoSuchTagsAndTokensException</code> if it could not be found.
     *
     * @param tagsAndTokensPK the primary key of the tags and tokens
     * @return the tags and tokens
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    public TagsAndTokens findByPrimaryKey(TagsAndTokensPK tagsAndTokensPK) throws NoSuchTagsAndTokensException;


    /**
     * Returns the tags and tokens with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param tagsAndTokensPK the primary key of the tags and tokens
     * @return the tags and tokens, or <code>null</code> if a tags and tokens with the
     *         primary key could not be found
     */
    public TagsAndTokens fetchByPrimaryKey(TagsAndTokensPK tagsAndTokensPK);


    /**
     * Returns all the tags and tokenses.
     *
     * @return the tags and tokenses
     */
    public java.util.List<TagsAndTokens> findAll();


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
    public java.util.List<TagsAndTokens> findAll(int start, int end);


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
    public java.util.List<TagsAndTokens> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator);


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
    public java.util.List<TagsAndTokens> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TagsAndTokens> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the tags and tokenses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of tags and tokenses.
     *
     * @return the number of tags and tokenses
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}