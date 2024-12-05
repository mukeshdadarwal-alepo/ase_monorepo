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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.model.UserDocuments;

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
 * The persistence utility for the user documents service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.UserDocumentsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserDocumentsPersistence
 * @generated
 */
public class UserDocumentsUtil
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
    public static void clearCache(UserDocuments userDocuments)
    {
        getPersistence().clearCache(userDocuments);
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
    public static Map<Serializable, UserDocuments> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<UserDocuments> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<UserDocuments> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<UserDocuments> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<UserDocuments> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static UserDocuments update(UserDocuments userDocuments)
    {
        return getPersistence().update(userDocuments);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static UserDocuments update(UserDocuments userDocuments, ServiceContext serviceContext)
    {
        return getPersistence().update(userDocuments, serviceContext);
    }


    /**
     * Returns the user documents where subscriberIndex = &#63; and document = &#63; and
     * companyId = &#63; or throws a <code>NoSuchUserDocumentsException</code> if it could
     * not be found.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @return the matching user documents
     * @throws NoSuchUserDocumentsException if a matching user documents could not be
     *             found
     */
    public static UserDocuments findBySubscriberDocument(long subscriberIndex, String document, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchUserDocumentsException
    {
        return getPersistence().findBySubscriberDocument(subscriberIndex, document, companyId);
    }


    /**
     * Returns the user documents where subscriberIndex = &#63; and document = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @return the matching user documents, or <code>null</code> if a matching user
     *         documents could not be found
     */
    public static UserDocuments fetchBySubscriberDocument(long subscriberIndex, String document, long companyId)
    {
        return getPersistence().fetchBySubscriberDocument(subscriberIndex, document, companyId);
    }


    /**
     * Returns the user documents where subscriberIndex = &#63; and document = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching user documents, or <code>null</code> if a matching user
     *         documents could not be found
     */
    public static UserDocuments fetchBySubscriberDocument(long subscriberIndex, String document, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberDocument(subscriberIndex, document, companyId, useFinderCache);
    }


    /**
     * Removes the user documents where subscriberIndex = &#63; and document = &#63; and
     * companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @return the user documents that was removed
     */
    public static UserDocuments removeBySubscriberDocument(long subscriberIndex, String document, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchUserDocumentsException
    {
        return getPersistence().removeBySubscriberDocument(subscriberIndex, document, companyId);
    }


    /**
     * Returns the number of user documentses where subscriberIndex = &#63; and document =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @return the number of matching user documentses
     */
    public static int countBySubscriberDocument(long subscriberIndex, String document, long companyId)
    {
        return getPersistence().countBySubscriberDocument(subscriberIndex, document, companyId);
    }


    /**
     * Returns all the user documentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user documentses
     */
    public static List<UserDocuments> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the user documentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @return the range of matching user documentses
     */
    public static List<UserDocuments> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the user documentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching user documentses
     */
    public static List<UserDocuments> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserDocuments> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the user documentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching user documentses
     */
    public static List<UserDocuments> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserDocuments> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first user documents in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user documents
     * @throws NoSuchUserDocumentsException if a matching user documents could not be
     *             found
     */
    public static UserDocuments findByCompanyId_First(long companyId, OrderByComparator<UserDocuments> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchUserDocumentsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first user documents in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user documents, or <code>null</code> if a matching user
     *         documents could not be found
     */
    public static UserDocuments fetchByCompanyId_First(long companyId, OrderByComparator<UserDocuments> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last user documents in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user documents
     * @throws NoSuchUserDocumentsException if a matching user documents could not be
     *             found
     */
    public static UserDocuments findByCompanyId_Last(long companyId, OrderByComparator<UserDocuments> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchUserDocumentsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last user documents in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user documents, or <code>null</code> if a matching user
     *         documents could not be found
     */
    public static UserDocuments fetchByCompanyId_Last(long companyId, OrderByComparator<UserDocuments> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the user documentses before and after the current user documents in the
     * ordered set where companyId = &#63;.
     *
     * @param documentIndex the primary key of the current user documents
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next user documents
     * @throws NoSuchUserDocumentsException if a user documents with the primary key could
     *             not be found
     */
    public static UserDocuments[] findByCompanyId_PrevAndNext(long documentIndex, long companyId, OrderByComparator<UserDocuments> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchUserDocumentsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(documentIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the user documentses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of user documentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user documentses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the user documents in the entity cache if it is enabled.
     *
     * @param userDocuments the user documents
     */
    public static void cacheResult(UserDocuments userDocuments)
    {
        getPersistence().cacheResult(userDocuments);
    }


    /**
     * Caches the user documentses in the entity cache if it is enabled.
     *
     * @param userDocumentses the user documentses
     */
    public static void cacheResult(List<UserDocuments> userDocumentses)
    {
        getPersistence().cacheResult(userDocumentses);
    }


    /**
     * Creates a new user documents with the primary key. Does not add the user documents
     * to the database.
     *
     * @param documentIndex the primary key for the new user documents
     * @return the new user documents
     */
    public static UserDocuments create(long documentIndex)
    {
        return getPersistence().create(documentIndex);
    }


    /**
     * Removes the user documents with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents that was removed
     * @throws NoSuchUserDocumentsException if a user documents with the primary key could
     *             not be found
     */
    public static UserDocuments remove(long documentIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchUserDocumentsException
    {
        return getPersistence().remove(documentIndex);
    }


    public static UserDocuments updateImpl(UserDocuments userDocuments)
    {
        return getPersistence().updateImpl(userDocuments);
    }


    /**
     * Returns the user documents with the primary key or throws a
     * <code>NoSuchUserDocumentsException</code> if it could not be found.
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents
     * @throws NoSuchUserDocumentsException if a user documents with the primary key could
     *             not be found
     */
    public static UserDocuments findByPrimaryKey(long documentIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchUserDocumentsException
    {
        return getPersistence().findByPrimaryKey(documentIndex);
    }


    /**
     * Returns the user documents with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents, or <code>null</code> if a user documents with the
     *         primary key could not be found
     */
    public static UserDocuments fetchByPrimaryKey(long documentIndex)
    {
        return getPersistence().fetchByPrimaryKey(documentIndex);
    }


    /**
     * Returns all the user documentses.
     *
     * @return the user documentses
     */
    public static List<UserDocuments> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the user documentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @return the range of user documentses
     */
    public static List<UserDocuments> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the user documentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of user documentses
     */
    public static List<UserDocuments> findAll(int start, int end, OrderByComparator<UserDocuments> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the user documentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of user documentses
     */
    public static List<UserDocuments> findAll(int start, int end, OrderByComparator<UserDocuments> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the user documentses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of user documentses.
     *
     * @return the number of user documentses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static UserDocumentsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<UserDocumentsPersistence, UserDocumentsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(UserDocumentsPersistence.class);
        ServiceTracker<UserDocumentsPersistence, UserDocumentsPersistence> serviceTracker = new ServiceTracker<UserDocumentsPersistence, UserDocumentsPersistence>(
                bundle.getBundleContext(), UserDocumentsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}