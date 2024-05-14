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

import com.alepo.se.config.management.exception.NoSuchLogPathException;
import com.alepo.se.config.management.model.LogPath;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the log path service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LogPathUtil
 * @generated
 */
@ProviderType
public interface LogPathPersistence extends BasePersistence<LogPath>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link LogPathUtil}
     * to access the log path persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Caches the log path in the entity cache if it is enabled.
     *
     * @param logPath the log path
     */
    public void cacheResult(LogPath logPath);


    /**
     * Caches the log paths in the entity cache if it is enabled.
     *
     * @param logPaths the log paths
     */
    public void cacheResult(java.util.List<LogPath> logPaths);


    /**
     * Creates a new log path with the primary key. Does not add the log path to the
     * database.
     *
     * @param recId the primary key for the new log path
     * @return the new log path
     */
    public LogPath create(long recId);


    /**
     * Removes the log path with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param recId the primary key of the log path
     * @return the log path that was removed
     * @throws NoSuchLogPathException if a log path with the primary key could not be
     *             found
     */
    public LogPath remove(long recId) throws NoSuchLogPathException;


    public LogPath updateImpl(LogPath logPath);


    /**
     * Returns the log path with the primary key or throws a
     * <code>NoSuchLogPathException</code> if it could not be found.
     *
     * @param recId the primary key of the log path
     * @return the log path
     * @throws NoSuchLogPathException if a log path with the primary key could not be
     *             found
     */
    public LogPath findByPrimaryKey(long recId) throws NoSuchLogPathException;


    /**
     * Returns the log path with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param recId the primary key of the log path
     * @return the log path, or <code>null</code> if a log path with the primary key could
     *         not be found
     */
    public LogPath fetchByPrimaryKey(long recId);


    /**
     * Returns all the log paths.
     *
     * @return the log paths
     */
    public java.util.List<LogPath> findAll();


    /**
     * Returns a range of all the log paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @return the range of log paths
     */
    public java.util.List<LogPath> findAll(int start, int end);


    /**
     * Returns an ordered range of all the log paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of log paths
     */
    public java.util.List<LogPath> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<LogPath> orderByComparator);


    /**
     * Returns an ordered range of all the log paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of log paths
     */
    public java.util.List<LogPath> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<LogPath> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the log paths from the database.
     */
    public void removeAll();


    /**
     * Returns the number of log paths.
     *
     * @return the number of log paths
     */
    public int countAll();
}