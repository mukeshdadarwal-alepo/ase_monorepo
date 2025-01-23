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

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException;
import com.alepo.se.crm.provisioning.model.ProvisioningLogs;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Date;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the provisioning logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningLogsUtil
 * @generated
 */
@ProviderType
public interface ProvisioningLogsPersistence extends BasePersistence<ProvisioningLogs>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ProvisioningLogsUtil} to access the provisioning logs persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public ProvisioningLogs findByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId)
            throws NoSuchProvisioningLogsException;


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found. Uses the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId);


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found, optionally using the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId,
            boolean useFinderCache);


    /**
     * Removes the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; from the database.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    public ProvisioningLogs removeByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId)
            throws NoSuchProvisioningLogsException;


    /**
     * Returns the number of provisioning logses where provisioningTransactionId = &#63;
     * and userIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public int countByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId);


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public ProvisioningLogs findByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId) throws NoSuchProvisioningLogsException;


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId);


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId, boolean useFinderCache);


    /**
     * Removes the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; from the database.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    public ProvisioningLogs removeByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId) throws NoSuchProvisioningLogsException;


    /**
     * Returns the number of provisioning logses where provisioningTransactionId = &#63;
     * and userIndex = &#63; and dateOfProvisioning = &#63; and companyId = &#63;.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public int countByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex, Date dateOfProvisioning,
            long companyId);


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; or throws a <code>NoSuchProvisioningLogsException</code> if it could not be
     * found.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public ProvisioningLogs findByProvisioningTransactionId(String provisioningTransactionId, long companyId) throws NoSuchProvisioningLogsException;


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByProvisioningTransactionId(String provisioningTransactionId, long companyId);


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByProvisioningTransactionId(String provisioningTransactionId, long companyId, boolean useFinderCache);


    /**
     * Removes the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; from the database.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    public ProvisioningLogs removeByProvisioningTransactionId(String provisioningTransactionId, long companyId)
            throws NoSuchProvisioningLogsException;


    /**
     * Returns the number of provisioning logses where provisioningTransactionId = &#63;
     * and companyId = &#63;.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public int countByProvisioningTransactionId(String provisioningTransactionId, long companyId);


    /**
     * Returns all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching provisioning logses
     */
    public java.util.List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId);


    /**
     * Returns a range of all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @return the range of matching provisioning logses
     */
    public java.util.List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId,
            int start, int end);


    /**
     * Returns an ordered range of all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning logses
     */
    public java.util.List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning logses
     */
    public java.util.List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public ProvisioningLogs findByUserIndexAndTransactionIndex_First(long userIndex, long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator) throws NoSuchProvisioningLogsException;


    /**
     * Returns the first provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByUserIndexAndTransactionIndex_First(long userIndex, long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator);


    /**
     * Returns the last provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public ProvisioningLogs findByUserIndexAndTransactionIndex_Last(long userIndex, long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator) throws NoSuchProvisioningLogsException;


    /**
     * Returns the last provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByUserIndexAndTransactionIndex_Last(long userIndex, long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator);


    /**
     * Returns the provisioning logses before and after the current provisioning logs in
     * the ordered set where userIndex = &#63; and serviceTransactionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param provisioningLogIndex the primary key of the current provisioning logs
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning logs
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    public ProvisioningLogs[] findByUserIndexAndTransactionIndex_PrevAndNext(long provisioningLogIndex, long userIndex, long serviceTransactionIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator)
            throws NoSuchProvisioningLogsException;


    /**
     * Removes all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     */
    public void removeByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId);


    /**
     * Returns the number of provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public int countByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId);


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public ProvisioningLogs findByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId)
            throws NoSuchProvisioningLogsException;


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId);


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId,
            boolean useFinderCache);


    /**
     * Removes the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; from the database.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    public ProvisioningLogs removeByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId)
            throws NoSuchProvisioningLogsException;


    /**
     * Returns the number of provisioning logses where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63;.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public int countByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId);


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; or throws a <code>NoSuchProvisioningLogsException</code> if it could not be
     * found.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public ProvisioningLogs findByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId) throws NoSuchProvisioningLogsException;


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId);


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    public ProvisioningLogs removeByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId) throws NoSuchProvisioningLogsException;


    /**
     * Returns the number of provisioning logses where provisioningLogIndex = &#63; and
     * companyId = &#63;.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public int countByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId);


    /**
     * Returns all the provisioning logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning logses
     */
    public java.util.List<ProvisioningLogs> findByCompanyId(long companyId);


    /**
     * Returns a range of all the provisioning logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @return the range of matching provisioning logses
     */
    public java.util.List<ProvisioningLogs> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the provisioning logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning logses
     */
    public java.util.List<ProvisioningLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning logses
     */
    public java.util.List<ProvisioningLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public ProvisioningLogs findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator) throws NoSuchProvisioningLogsException;


    /**
     * Returns the first provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator);


    /**
     * Returns the last provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public ProvisioningLogs findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator)
            throws NoSuchProvisioningLogsException;


    /**
     * Returns the last provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public ProvisioningLogs fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator);


    /**
     * Returns the provisioning logses before and after the current provisioning logs in
     * the ordered set where companyId = &#63;.
     *
     * @param provisioningLogIndex the primary key of the current provisioning logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning logs
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    public ProvisioningLogs[] findByCompanyId_PrevAndNext(long provisioningLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator) throws NoSuchProvisioningLogsException;


    /**
     * Removes all the provisioning logses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of provisioning logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the provisioning logs in the entity cache if it is enabled.
     *
     * @param provisioningLogs the provisioning logs
     */
    public void cacheResult(ProvisioningLogs provisioningLogs);


    /**
     * Caches the provisioning logses in the entity cache if it is enabled.
     *
     * @param provisioningLogses the provisioning logses
     */
    public void cacheResult(java.util.List<ProvisioningLogs> provisioningLogses);


    /**
     * Creates a new provisioning logs with the primary key. Does not add the provisioning
     * logs to the database.
     *
     * @param provisioningLogIndex the primary key for the new provisioning logs
     * @return the new provisioning logs
     */
    public ProvisioningLogs create(long provisioningLogIndex);


    /**
     * Removes the provisioning logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs that was removed
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    public ProvisioningLogs remove(long provisioningLogIndex) throws NoSuchProvisioningLogsException;


    public ProvisioningLogs updateImpl(ProvisioningLogs provisioningLogs);


    /**
     * Returns the provisioning logs with the primary key or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    public ProvisioningLogs findByPrimaryKey(long provisioningLogIndex) throws NoSuchProvisioningLogsException;


    /**
     * Returns the provisioning logs with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs, or <code>null</code> if a provisioning logs with the
     *         primary key could not be found
     */
    public ProvisioningLogs fetchByPrimaryKey(long provisioningLogIndex);


    /**
     * Returns all the provisioning logses.
     *
     * @return the provisioning logses
     */
    public java.util.List<ProvisioningLogs> findAll();


    /**
     * Returns a range of all the provisioning logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @return the range of provisioning logses
     */
    public java.util.List<ProvisioningLogs> findAll(int start, int end);


    /**
     * Returns an ordered range of all the provisioning logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning logses
     */
    public java.util.List<ProvisioningLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning logses
     */
    public java.util.List<ProvisioningLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningLogs> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the provisioning logses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of provisioning logses.
     *
     * @return the number of provisioning logses
     */
    public int countAll();
}