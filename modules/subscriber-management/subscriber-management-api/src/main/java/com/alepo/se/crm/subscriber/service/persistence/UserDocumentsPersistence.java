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

import com.alepo.se.crm.subscriber.exception.NoSuchUserDocumentsException;
import com.alepo.se.crm.subscriber.model.UserDocuments;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the user documents service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserDocumentsUtil
 * @generated
 */
@ProviderType
public interface UserDocumentsPersistence extends BasePersistence<UserDocuments>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * UserDocumentsUtil} to access the user documents persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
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
    public UserDocuments findBySubscriberDocument(long subscriberIndex, String document, long companyId) throws NoSuchUserDocumentsException;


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
    public UserDocuments fetchBySubscriberDocument(long subscriberIndex, String document, long companyId);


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
    public UserDocuments fetchBySubscriberDocument(long subscriberIndex, String document, long companyId, boolean useFinderCache);


    /**
     * Removes the user documents where subscriberIndex = &#63; and document = &#63; and
     * companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @return the user documents that was removed
     */
    public UserDocuments removeBySubscriberDocument(long subscriberIndex, String document, long companyId) throws NoSuchUserDocumentsException;


    /**
     * Returns the number of user documentses where subscriberIndex = &#63; and document =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @return the number of matching user documentses
     */
    public int countBySubscriberDocument(long subscriberIndex, String document, long companyId);


    /**
     * Returns all the user documentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user documentses
     */
    public java.util.List<UserDocuments> findByCompanyId(long companyId);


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
    public java.util.List<UserDocuments> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<UserDocuments> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserDocuments> orderByComparator);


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
    public java.util.List<UserDocuments> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserDocuments> orderByComparator, boolean useFinderCache);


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
    public UserDocuments findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserDocuments> orderByComparator)
            throws NoSuchUserDocumentsException;


    /**
     * Returns the first user documents in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user documents, or <code>null</code> if a matching user
     *         documents could not be found
     */
    public UserDocuments fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserDocuments> orderByComparator);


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
    public UserDocuments findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserDocuments> orderByComparator)
            throws NoSuchUserDocumentsException;


    /**
     * Returns the last user documents in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user documents, or <code>null</code> if a matching user
     *         documents could not be found
     */
    public UserDocuments fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserDocuments> orderByComparator);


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
    public UserDocuments[] findByCompanyId_PrevAndNext(long documentIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserDocuments> orderByComparator) throws NoSuchUserDocumentsException;


    /**
     * Removes all the user documentses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of user documentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user documentses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the user documents in the entity cache if it is enabled.
     *
     * @param userDocuments the user documents
     */
    public void cacheResult(UserDocuments userDocuments);


    /**
     * Caches the user documentses in the entity cache if it is enabled.
     *
     * @param userDocumentses the user documentses
     */
    public void cacheResult(java.util.List<UserDocuments> userDocumentses);


    /**
     * Creates a new user documents with the primary key. Does not add the user documents
     * to the database.
     *
     * @param documentIndex the primary key for the new user documents
     * @return the new user documents
     */
    public UserDocuments create(long documentIndex);


    /**
     * Removes the user documents with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents that was removed
     * @throws NoSuchUserDocumentsException if a user documents with the primary key could
     *             not be found
     */
    public UserDocuments remove(long documentIndex) throws NoSuchUserDocumentsException;


    public UserDocuments updateImpl(UserDocuments userDocuments);


    /**
     * Returns the user documents with the primary key or throws a
     * <code>NoSuchUserDocumentsException</code> if it could not be found.
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents
     * @throws NoSuchUserDocumentsException if a user documents with the primary key could
     *             not be found
     */
    public UserDocuments findByPrimaryKey(long documentIndex) throws NoSuchUserDocumentsException;


    /**
     * Returns the user documents with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents, or <code>null</code> if a user documents with the
     *         primary key could not be found
     */
    public UserDocuments fetchByPrimaryKey(long documentIndex);


    /**
     * Returns all the user documentses.
     *
     * @return the user documentses
     */
    public java.util.List<UserDocuments> findAll();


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
    public java.util.List<UserDocuments> findAll(int start, int end);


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
    public java.util.List<UserDocuments> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserDocuments> orderByComparator);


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
    public java.util.List<UserDocuments> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserDocuments> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the user documentses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of user documentses.
     *
     * @return the number of user documentses
     */
    public int countAll();
}