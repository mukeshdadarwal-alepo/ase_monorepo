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
package com.alepo.se.crm.provisioning.service.persistence;

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningRetryLogsException;
import com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the provisioning retry logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningRetryLogsUtil
 * @generated
 */
@ProviderType
public interface ProvisioningRetryLogsPersistence extends BasePersistence<ProvisioningRetryLogs>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ProvisioningRetryLogsUtil} to access the provisioning retry logs persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */

    /**
     * Returns all the provisioning retry logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning retry logses
     */
    public java.util.List<ProvisioningRetryLogs> findByCompanyId(long companyId);


    /**
     * Returns a range of all the provisioning retry logses where companyId = &#63;.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @return the range of matching provisioning retry logses
     */
    public java.util.List<ProvisioningRetryLogs> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the provisioning retry logses where companyId =
     * &#63;.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning retry logses
     */
    public java.util.List<ProvisioningRetryLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningRetryLogs> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning retry logses where companyId =
     * &#63;.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning retry logses
     */
    public java.util.List<ProvisioningRetryLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningRetryLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a matching provisioning retry logs
     *             could not be found
     */
    public ProvisioningRetryLogs findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningRetryLogs> orderByComparator) throws NoSuchProvisioningRetryLogsException;


    /**
     * Returns the first provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning retry logs, or <code>null</code> if a
     *         matching provisioning retry logs could not be found
     */
    public ProvisioningRetryLogs fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningRetryLogs> orderByComparator);


    /**
     * Returns the last provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a matching provisioning retry logs
     *             could not be found
     */
    public ProvisioningRetryLogs findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningRetryLogs> orderByComparator) throws NoSuchProvisioningRetryLogsException;


    /**
     * Returns the last provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning retry logs, or <code>null</code> if a
     *         matching provisioning retry logs could not be found
     */
    public ProvisioningRetryLogs fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningRetryLogs> orderByComparator);


    /**
     * Returns the provisioning retry logses before and after the current provisioning
     * retry logs in the ordered set where companyId = &#63;.
     *
     * @param provisioningRetryLogIndex the primary key of the current provisioning retry
     *            logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a provisioning retry logs with the
     *             primary key could not be found
     */
    public ProvisioningRetryLogs[] findByCompanyId_PrevAndNext(long provisioningRetryLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningRetryLogs> orderByComparator) throws NoSuchProvisioningRetryLogsException;


    /**
     * Removes all the provisioning retry logses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of provisioning retry logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning retry logses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the provisioning retry logs in the entity cache if it is enabled.
     *
     * @param provisioningRetryLogs the provisioning retry logs
     */
    public void cacheResult(ProvisioningRetryLogs provisioningRetryLogs);


    /**
     * Caches the provisioning retry logses in the entity cache if it is enabled.
     *
     * @param provisioningRetryLogses the provisioning retry logses
     */
    public void cacheResult(java.util.List<ProvisioningRetryLogs> provisioningRetryLogses);


    /**
     * Creates a new provisioning retry logs with the primary key. Does not add the
     * provisioning retry logs to the database.
     *
     * @param provisioningRetryLogIndex the primary key for the new provisioning retry
     *            logs
     * @return the new provisioning retry logs
     */
    public ProvisioningRetryLogs create(long provisioningRetryLogIndex);


    /**
     * Removes the provisioning retry logs with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param provisioningRetryLogIndex the primary key of the provisioning retry logs
     * @return the provisioning retry logs that was removed
     * @throws NoSuchProvisioningRetryLogsException if a provisioning retry logs with the
     *             primary key could not be found
     */
    public ProvisioningRetryLogs remove(long provisioningRetryLogIndex) throws NoSuchProvisioningRetryLogsException;


    public ProvisioningRetryLogs updateImpl(ProvisioningRetryLogs provisioningRetryLogs);


    /**
     * Returns the provisioning retry logs with the primary key or throws a
     * <code>NoSuchProvisioningRetryLogsException</code> if it could not be found.
     *
     * @param provisioningRetryLogIndex the primary key of the provisioning retry logs
     * @return the provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a provisioning retry logs with the
     *             primary key could not be found
     */
    public ProvisioningRetryLogs findByPrimaryKey(long provisioningRetryLogIndex) throws NoSuchProvisioningRetryLogsException;


    /**
     * Returns the provisioning retry logs with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param provisioningRetryLogIndex the primary key of the provisioning retry logs
     * @return the provisioning retry logs, or <code>null</code> if a provisioning retry
     *         logs with the primary key could not be found
     */
    public ProvisioningRetryLogs fetchByPrimaryKey(long provisioningRetryLogIndex);


    /**
     * Returns all the provisioning retry logses.
     *
     * @return the provisioning retry logses
     */
    public java.util.List<ProvisioningRetryLogs> findAll();


    /**
     * Returns a range of all the provisioning retry logses.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @return the range of provisioning retry logses
     */
    public java.util.List<ProvisioningRetryLogs> findAll(int start, int end);


    /**
     * Returns an ordered range of all the provisioning retry logses.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning retry logses
     */
    public java.util.List<ProvisioningRetryLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningRetryLogs> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning retry logses.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning retry logses
     */
    public java.util.List<ProvisioningRetryLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningRetryLogs> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the provisioning retry logses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of provisioning retry logses.
     *
     * @return the number of provisioning retry logses
     */
    public int countAll();
}