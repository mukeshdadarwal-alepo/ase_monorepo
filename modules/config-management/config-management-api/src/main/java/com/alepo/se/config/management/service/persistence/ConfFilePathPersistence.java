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
package com.alepo.se.config.management.service.persistence;

import com.alepo.se.config.management.exception.NoSuchConfFilePathException;
import com.alepo.se.config.management.model.ConfFilePath;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the conf file path service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfFilePathUtil
 * @generated
 */
@ProviderType
public interface ConfFilePathPersistence extends BasePersistence<ConfFilePath>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ConfFilePathUtil} to access the conf file path persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the conf file paths where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching conf file paths
     */
    public java.util.List<ConfFilePath> findByCompanyId(long companyId);


    /**
     * Returns a range of all the conf file paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @return the range of matching conf file paths
     */
    public java.util.List<ConfFilePath> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the conf file paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching conf file paths
     */
    public java.util.List<ConfFilePath> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfFilePath> orderByComparator);


    /**
     * Returns an ordered range of all the conf file paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching conf file paths
     */
    public java.util.List<ConfFilePath> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfFilePath> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first conf file path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf file path
     * @throws NoSuchConfFilePathException if a matching conf file path could not be found
     */
    public ConfFilePath findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfFilePath> orderByComparator)
            throws NoSuchConfFilePathException;


    /**
     * Returns the first conf file path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf file path, or <code>null</code> if a matching conf
     *         file path could not be found
     */
    public ConfFilePath fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfFilePath> orderByComparator);


    /**
     * Returns the last conf file path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf file path
     * @throws NoSuchConfFilePathException if a matching conf file path could not be found
     */
    public ConfFilePath findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfFilePath> orderByComparator)
            throws NoSuchConfFilePathException;


    /**
     * Returns the last conf file path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf file path, or <code>null</code> if a matching conf
     *         file path could not be found
     */
    public ConfFilePath fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfFilePath> orderByComparator);


    /**
     * Returns the conf file paths before and after the current conf file path in the
     * ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current conf file path
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next conf file path
     * @throws NoSuchConfFilePathException if a conf file path with the primary key could
     *             not be found
     */
    public ConfFilePath[] findByCompanyId_PrevAndNext(long recId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ConfFilePath> orderByComparator) throws NoSuchConfFilePathException;


    /**
     * Removes all the conf file paths where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of conf file paths where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching conf file paths
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the conf file path in the entity cache if it is enabled.
     *
     * @param confFilePath the conf file path
     */
    public void cacheResult(ConfFilePath confFilePath);


    /**
     * Caches the conf file paths in the entity cache if it is enabled.
     *
     * @param confFilePaths the conf file paths
     */
    public void cacheResult(java.util.List<ConfFilePath> confFilePaths);


    /**
     * Creates a new conf file path with the primary key. Does not add the conf file path
     * to the database.
     *
     * @param recId the primary key for the new conf file path
     * @return the new conf file path
     */
    public ConfFilePath create(long recId);


    /**
     * Removes the conf file path with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param recId the primary key of the conf file path
     * @return the conf file path that was removed
     * @throws NoSuchConfFilePathException if a conf file path with the primary key could
     *             not be found
     */
    public ConfFilePath remove(long recId) throws NoSuchConfFilePathException;


    public ConfFilePath updateImpl(ConfFilePath confFilePath);


    /**
     * Returns the conf file path with the primary key or throws a
     * <code>NoSuchConfFilePathException</code> if it could not be found.
     *
     * @param recId the primary key of the conf file path
     * @return the conf file path
     * @throws NoSuchConfFilePathException if a conf file path with the primary key could
     *             not be found
     */
    public ConfFilePath findByPrimaryKey(long recId) throws NoSuchConfFilePathException;


    /**
     * Returns the conf file path with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param recId the primary key of the conf file path
     * @return the conf file path, or <code>null</code> if a conf file path with the
     *         primary key could not be found
     */
    public ConfFilePath fetchByPrimaryKey(long recId);


    /**
     * Returns all the conf file paths.
     *
     * @return the conf file paths
     */
    public java.util.List<ConfFilePath> findAll();


    /**
     * Returns a range of all the conf file paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @return the range of conf file paths
     */
    public java.util.List<ConfFilePath> findAll(int start, int end);


    /**
     * Returns an ordered range of all the conf file paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of conf file paths
     */
    public java.util.List<ConfFilePath> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ConfFilePath> orderByComparator);


    /**
     * Returns an ordered range of all the conf file paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of conf file paths
     */
    public java.util.List<ConfFilePath> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ConfFilePath> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the conf file paths from the database.
     */
    public void removeAll();


    /**
     * Returns the number of conf file paths.
     *
     * @return the number of conf file paths
     */
    public int countAll();
}