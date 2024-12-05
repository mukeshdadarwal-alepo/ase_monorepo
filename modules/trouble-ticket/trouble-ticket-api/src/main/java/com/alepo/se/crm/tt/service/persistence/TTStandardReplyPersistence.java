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
package com.alepo.se.crm.tt.service.persistence;

import com.alepo.se.crm.tt.exception.NoSuchTTStandardReplyException;
import com.alepo.se.crm.tt.model.TTStandardReply;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the tt standard reply service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TTStandardReplyUtil
 * @generated
 */
@ProviderType
public interface TTStandardReplyPersistence extends BasePersistence<TTStandardReply>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TTStandardReplyUtil} to access the tt standard reply persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the tt standard reply where title = &#63; and companyId = &#63; or throws a
     * <code>NoSuchTTStandardReplyException</code> if it could not be found.
     *
     * @param title the title
     * @param companyId the company ID
     * @return the matching tt standard reply
     * @throws NoSuchTTStandardReplyException if a matching tt standard reply could not be
     *             found
     */
    public TTStandardReply findByTitle(String title, long companyId) throws NoSuchTTStandardReplyException;


    /**
     * Returns the tt standard reply where title = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param title the title
     * @param companyId the company ID
     * @return the matching tt standard reply, or <code>null</code> if a matching tt
     *         standard reply could not be found
     */
    public TTStandardReply fetchByTitle(String title, long companyId);


    /**
     * Returns the tt standard reply where title = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param title the title
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching tt standard reply, or <code>null</code> if a matching tt
     *         standard reply could not be found
     */
    public TTStandardReply fetchByTitle(String title, long companyId, boolean useFinderCache);


    /**
     * Removes the tt standard reply where title = &#63; and companyId = &#63; from the
     * database.
     *
     * @param title the title
     * @param companyId the company ID
     * @return the tt standard reply that was removed
     */
    public TTStandardReply removeByTitle(String title, long companyId) throws NoSuchTTStandardReplyException;


    /**
     * Returns the number of tt standard replies where title = &#63; and companyId =
     * &#63;.
     *
     * @param title the title
     * @param companyId the company ID
     * @return the number of matching tt standard replies
     */
    public int countByTitle(String title, long companyId);


    /**
     * Returns all the tt standard replies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tt standard replies
     */
    public java.util.List<TTStandardReply> findByCompanyId(long companyId);


    /**
     * Returns a range of all the tt standard replies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @return the range of matching tt standard replies
     */
    public java.util.List<TTStandardReply> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the tt standard replies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt standard replies
     */
    public java.util.List<TTStandardReply> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTStandardReply> orderByComparator);


    /**
     * Returns an ordered range of all the tt standard replies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt standard replies
     */
    public java.util.List<TTStandardReply> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTStandardReply> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first tt standard reply in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt standard reply
     * @throws NoSuchTTStandardReplyException if a matching tt standard reply could not be
     *             found
     */
    public TTStandardReply findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TTStandardReply> orderByComparator)
            throws NoSuchTTStandardReplyException;


    /**
     * Returns the first tt standard reply in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt standard reply, or <code>null</code> if a matching tt
     *         standard reply could not be found
     */
    public TTStandardReply fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTStandardReply> orderByComparator);


    /**
     * Returns the last tt standard reply in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt standard reply
     * @throws NoSuchTTStandardReplyException if a matching tt standard reply could not be
     *             found
     */
    public TTStandardReply findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TTStandardReply> orderByComparator)
            throws NoSuchTTStandardReplyException;


    /**
     * Returns the last tt standard reply in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt standard reply, or <code>null</code> if a matching tt
     *         standard reply could not be found
     */
    public TTStandardReply fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TTStandardReply> orderByComparator);


    /**
     * Returns the tt standard replies before and after the current tt standard reply in
     * the ordered set where companyId = &#63;.
     *
     * @param ttStandardReplyIndex the primary key of the current tt standard reply
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt standard reply
     * @throws NoSuchTTStandardReplyException if a tt standard reply with the primary key
     *             could not be found
     */
    public TTStandardReply[] findByCompanyId_PrevAndNext(long ttStandardReplyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTStandardReply> orderByComparator) throws NoSuchTTStandardReplyException;


    /**
     * Removes all the tt standard replies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of tt standard replies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tt standard replies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the tt standard reply in the entity cache if it is enabled.
     *
     * @param ttStandardReply the tt standard reply
     */
    public void cacheResult(TTStandardReply ttStandardReply);


    /**
     * Caches the tt standard replies in the entity cache if it is enabled.
     *
     * @param ttStandardReplies the tt standard replies
     */
    public void cacheResult(java.util.List<TTStandardReply> ttStandardReplies);


    /**
     * Creates a new tt standard reply with the primary key. Does not add the tt standard
     * reply to the database.
     *
     * @param ttStandardReplyIndex the primary key for the new tt standard reply
     * @return the new tt standard reply
     */
    public TTStandardReply create(long ttStandardReplyIndex);


    /**
     * Removes the tt standard reply with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply that was removed
     * @throws NoSuchTTStandardReplyException if a tt standard reply with the primary key
     *             could not be found
     */
    public TTStandardReply remove(long ttStandardReplyIndex) throws NoSuchTTStandardReplyException;


    public TTStandardReply updateImpl(TTStandardReply ttStandardReply);


    /**
     * Returns the tt standard reply with the primary key or throws a
     * <code>NoSuchTTStandardReplyException</code> if it could not be found.
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply
     * @throws NoSuchTTStandardReplyException if a tt standard reply with the primary key
     *             could not be found
     */
    public TTStandardReply findByPrimaryKey(long ttStandardReplyIndex) throws NoSuchTTStandardReplyException;


    /**
     * Returns the tt standard reply with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply, or <code>null</code> if a tt standard reply with the
     *         primary key could not be found
     */
    public TTStandardReply fetchByPrimaryKey(long ttStandardReplyIndex);


    /**
     * Returns all the tt standard replies.
     *
     * @return the tt standard replies
     */
    public java.util.List<TTStandardReply> findAll();


    /**
     * Returns a range of all the tt standard replies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @return the range of tt standard replies
     */
    public java.util.List<TTStandardReply> findAll(int start, int end);


    /**
     * Returns an ordered range of all the tt standard replies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tt standard replies
     */
    public java.util.List<TTStandardReply> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTStandardReply> orderByComparator);


    /**
     * Returns an ordered range of all the tt standard replies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tt standard replies
     */
    public java.util.List<TTStandardReply> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTStandardReply> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the tt standard replies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of tt standard replies.
     *
     * @return the number of tt standard replies
     */
    public int countAll();
}