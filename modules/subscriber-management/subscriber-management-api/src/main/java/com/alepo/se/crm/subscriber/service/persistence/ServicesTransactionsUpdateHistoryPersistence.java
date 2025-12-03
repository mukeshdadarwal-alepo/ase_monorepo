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

import com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsUpdateHistoryException;
import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the services transactions update history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsUpdateHistoryUtil
 * @generated
 */
@ProviderType
public interface ServicesTransactionsUpdateHistoryPersistence extends BasePersistence<ServicesTransactionsUpdateHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ServicesTransactionsUpdateHistoryUtil} to access the services transactions update
     * history persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to
     * regenerate this interface.
     */
    /**
     * Caches the services transactions update history in the entity cache if it is
     * enabled.
     *
     * @param servicesTransactionsUpdateHistory the services transactions update history
     */
    public void cacheResult(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory);


    /**
     * Caches the services transactions update histories in the entity cache if it is
     * enabled.
     *
     * @param servicesTransactionsUpdateHistories the services transactions update
     *            histories
     */
    public void cacheResult(java.util.List<ServicesTransactionsUpdateHistory> servicesTransactionsUpdateHistories);


    /**
     * Creates a new services transactions update history with the primary key. Does not
     * add the services transactions update history to the database.
     *
     * @param historyIndex the primary key for the new services transactions update
     *            history
     * @return the new services transactions update history
     */
    public ServicesTransactionsUpdateHistory create(long historyIndex);


    /**
     * Removes the services transactions update history with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history that was removed
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a services transactions
     *             update history with the primary key could not be found
     */
    public ServicesTransactionsUpdateHistory remove(long historyIndex) throws NoSuchServicesTransactionsUpdateHistoryException;


    public ServicesTransactionsUpdateHistory updateImpl(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory);


    /**
     * Returns the services transactions update history with the primary key or throws a
     * <code>NoSuchServicesTransactionsUpdateHistoryException</code> if it could not be
     * found.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a services transactions
     *             update history with the primary key could not be found
     */
    public ServicesTransactionsUpdateHistory findByPrimaryKey(long historyIndex) throws NoSuchServicesTransactionsUpdateHistoryException;


    /**
     * Returns the services transactions update history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history, or <code>null</code> if a
     *         services transactions update history with the primary key could not be
     *         found
     */
    public ServicesTransactionsUpdateHistory fetchByPrimaryKey(long historyIndex);


    /**
     * Returns all the services transactions update histories.
     *
     * @return the services transactions update histories
     */
    public java.util.List<ServicesTransactionsUpdateHistory> findAll();


    /**
     * Returns a range of all the services transactions update histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @return the range of services transactions update histories
     */
    public java.util.List<ServicesTransactionsUpdateHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the services transactions update histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of services transactions update histories
     */
    public java.util.List<ServicesTransactionsUpdateHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator);


    /**
     * Returns an ordered range of all the services transactions update histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of services transactions update histories
     */
    public java.util.List<ServicesTransactionsUpdateHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the services transactions update histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of services transactions update histories.
     *
     * @return the number of services transactions update histories
     */
    public int countAll();
}