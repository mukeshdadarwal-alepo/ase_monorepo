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

import com.alepo.se.crm.tt.model.TTStandardReply;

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
 * The persistence utility for the tt standard reply service. This utility wraps
 * <code>com.alepo.se.crm.tt.service.persistence.impl.TTStandardReplyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TTStandardReplyPersistence
 * @generated
 */
public class TTStandardReplyUtil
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
    public static void clearCache(TTStandardReply ttStandardReply)
    {
        getPersistence().clearCache(ttStandardReply);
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
    public static Map<Serializable, TTStandardReply> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TTStandardReply> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TTStandardReply> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TTStandardReply> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TTStandardReply> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TTStandardReply update(TTStandardReply ttStandardReply)
    {
        return getPersistence().update(ttStandardReply);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TTStandardReply update(TTStandardReply ttStandardReply, ServiceContext serviceContext)
    {
        return getPersistence().update(ttStandardReply, serviceContext);
    }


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
    public static TTStandardReply findByTitle(String title, long companyId) throws com.alepo.se.crm.tt.exception.NoSuchTTStandardReplyException
    {
        return getPersistence().findByTitle(title, companyId);
    }


    /**
     * Returns the tt standard reply where title = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param title the title
     * @param companyId the company ID
     * @return the matching tt standard reply, or <code>null</code> if a matching tt
     *         standard reply could not be found
     */
    public static TTStandardReply fetchByTitle(String title, long companyId)
    {
        return getPersistence().fetchByTitle(title, companyId);
    }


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
    public static TTStandardReply fetchByTitle(String title, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByTitle(title, companyId, useFinderCache);
    }


    /**
     * Removes the tt standard reply where title = &#63; and companyId = &#63; from the
     * database.
     *
     * @param title the title
     * @param companyId the company ID
     * @return the tt standard reply that was removed
     */
    public static TTStandardReply removeByTitle(String title, long companyId) throws com.alepo.se.crm.tt.exception.NoSuchTTStandardReplyException
    {
        return getPersistence().removeByTitle(title, companyId);
    }


    /**
     * Returns the number of tt standard replies where title = &#63; and companyId =
     * &#63;.
     *
     * @param title the title
     * @param companyId the company ID
     * @return the number of matching tt standard replies
     */
    public static int countByTitle(String title, long companyId)
    {
        return getPersistence().countByTitle(title, companyId);
    }


    /**
     * Returns all the tt standard replies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tt standard replies
     */
    public static List<TTStandardReply> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<TTStandardReply> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<TTStandardReply> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTStandardReply> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<TTStandardReply> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTStandardReply> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static TTStandardReply findByCompanyId_First(long companyId, OrderByComparator<TTStandardReply> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTTStandardReplyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first tt standard reply in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt standard reply, or <code>null</code> if a matching tt
     *         standard reply could not be found
     */
    public static TTStandardReply fetchByCompanyId_First(long companyId, OrderByComparator<TTStandardReply> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static TTStandardReply findByCompanyId_Last(long companyId, OrderByComparator<TTStandardReply> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTTStandardReplyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last tt standard reply in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt standard reply, or <code>null</code> if a matching tt
     *         standard reply could not be found
     */
    public static TTStandardReply fetchByCompanyId_Last(long companyId, OrderByComparator<TTStandardReply> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static TTStandardReply[] findByCompanyId_PrevAndNext(long ttStandardReplyIndex, long companyId,
            OrderByComparator<TTStandardReply> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTTStandardReplyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(ttStandardReplyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the tt standard replies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of tt standard replies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tt standard replies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the tt standard reply in the entity cache if it is enabled.
     *
     * @param ttStandardReply the tt standard reply
     */
    public static void cacheResult(TTStandardReply ttStandardReply)
    {
        getPersistence().cacheResult(ttStandardReply);
    }


    /**
     * Caches the tt standard replies in the entity cache if it is enabled.
     *
     * @param ttStandardReplies the tt standard replies
     */
    public static void cacheResult(List<TTStandardReply> ttStandardReplies)
    {
        getPersistence().cacheResult(ttStandardReplies);
    }


    /**
     * Creates a new tt standard reply with the primary key. Does not add the tt standard
     * reply to the database.
     *
     * @param ttStandardReplyIndex the primary key for the new tt standard reply
     * @return the new tt standard reply
     */
    public static TTStandardReply create(long ttStandardReplyIndex)
    {
        return getPersistence().create(ttStandardReplyIndex);
    }


    /**
     * Removes the tt standard reply with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply that was removed
     * @throws NoSuchTTStandardReplyException if a tt standard reply with the primary key
     *             could not be found
     */
    public static TTStandardReply remove(long ttStandardReplyIndex) throws com.alepo.se.crm.tt.exception.NoSuchTTStandardReplyException
    {
        return getPersistence().remove(ttStandardReplyIndex);
    }


    public static TTStandardReply updateImpl(TTStandardReply ttStandardReply)
    {
        return getPersistence().updateImpl(ttStandardReply);
    }


    /**
     * Returns the tt standard reply with the primary key or throws a
     * <code>NoSuchTTStandardReplyException</code> if it could not be found.
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply
     * @throws NoSuchTTStandardReplyException if a tt standard reply with the primary key
     *             could not be found
     */
    public static TTStandardReply findByPrimaryKey(long ttStandardReplyIndex) throws com.alepo.se.crm.tt.exception.NoSuchTTStandardReplyException
    {
        return getPersistence().findByPrimaryKey(ttStandardReplyIndex);
    }


    /**
     * Returns the tt standard reply with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply, or <code>null</code> if a tt standard reply with the
     *         primary key could not be found
     */
    public static TTStandardReply fetchByPrimaryKey(long ttStandardReplyIndex)
    {
        return getPersistence().fetchByPrimaryKey(ttStandardReplyIndex);
    }


    /**
     * Returns all the tt standard replies.
     *
     * @return the tt standard replies
     */
    public static List<TTStandardReply> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<TTStandardReply> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<TTStandardReply> findAll(int start, int end, OrderByComparator<TTStandardReply> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<TTStandardReply> findAll(int start, int end, OrderByComparator<TTStandardReply> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the tt standard replies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of tt standard replies.
     *
     * @return the number of tt standard replies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TTStandardReplyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TTStandardReplyPersistence, TTStandardReplyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TTStandardReplyPersistence.class);
        ServiceTracker<TTStandardReplyPersistence, TTStandardReplyPersistence> serviceTracker = new ServiceTracker<TTStandardReplyPersistence, TTStandardReplyPersistence>(
                bundle.getBundleContext(), TTStandardReplyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}