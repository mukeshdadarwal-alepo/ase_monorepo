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

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the provisioning targets service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetsUtil
 * @generated
 */
@ProviderType
public interface ProvisioningTargetsPersistence extends BasePersistence<ProvisioningTargets>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ProvisioningTargetsUtil} to access the provisioning targets persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the provisioning targets where provisioningTargetName = &#63; and companyId
     * = &#63; or throws a <code>NoSuchProvisioningTargetsException</code> if it could not
     * be found.
     *
     * @param provisioningTargetName the provisioning target name
     * @param companyId the company ID
     * @return the matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public ProvisioningTargets findByprovisioningTargetName(String provisioningTargetName, long companyId) throws NoSuchProvisioningTargetsException;


    /**
     * Returns the provisioning targets where provisioningTargetName = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param provisioningTargetName the provisioning target name
     * @param companyId the company ID
     * @return the matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public ProvisioningTargets fetchByprovisioningTargetName(String provisioningTargetName, long companyId);


    /**
     * Returns the provisioning targets where provisioningTargetName = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param provisioningTargetName the provisioning target name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public ProvisioningTargets fetchByprovisioningTargetName(String provisioningTargetName, long companyId, boolean useFinderCache);


    /**
     * Removes the provisioning targets where provisioningTargetName = &#63; and companyId
     * = &#63; from the database.
     *
     * @param provisioningTargetName the provisioning target name
     * @param companyId the company ID
     * @return the provisioning targets that was removed
     */
    public ProvisioningTargets removeByprovisioningTargetName(String provisioningTargetName, long companyId)
            throws NoSuchProvisioningTargetsException;


    /**
     * Returns the number of provisioning targetses where provisioningTargetName = &#63;
     * and companyId = &#63;.
     *
     * @param provisioningTargetName the provisioning target name
     * @param companyId the company ID
     * @return the number of matching provisioning targetses
     */
    public int countByprovisioningTargetName(String provisioningTargetName, long companyId);


    /**
     * Returns all the provisioning targetses where active = &#63; and companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @return the matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByStatus(boolean active, long companyId);


    /**
     * Returns a range of all the provisioning targetses where active = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByStatus(boolean active, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the provisioning targetses where active = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByStatus(boolean active, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning targetses where active = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByStatus(boolean active, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first provisioning targets in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public ProvisioningTargets findByStatus_First(boolean active, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator) throws NoSuchProvisioningTargetsException;


    /**
     * Returns the first provisioning targets in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public ProvisioningTargets fetchByStatus_First(boolean active, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator);


    /**
     * Returns the last provisioning targets in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public ProvisioningTargets findByStatus_Last(boolean active, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator) throws NoSuchProvisioningTargetsException;


    /**
     * Returns the last provisioning targets in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public ProvisioningTargets fetchByStatus_Last(boolean active, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator);


    /**
     * Returns the provisioning targetses before and after the current provisioning
     * targets in the ordered set where active = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the primary key of the current provisioning targets
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    public ProvisioningTargets[] findByStatus_PrevAndNext(long provisioningTargetIndex, boolean active, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator) throws NoSuchProvisioningTargetsException;


    /**
     * Removes all the provisioning targetses where active = &#63; and companyId = &#63;
     * from the database.
     *
     * @param active the active
     * @param companyId the company ID
     */
    public void removeByStatus(boolean active, long companyId);


    /**
     * Returns the number of provisioning targetses where active = &#63; and companyId =
     * &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @return the number of matching provisioning targetses
     */
    public int countByStatus(boolean active, long companyId);


    /**
     * Returns all the provisioning targetses where async = &#63; and companyId = &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @return the matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByIsAsync(boolean async, long companyId);


    /**
     * Returns a range of all the provisioning targetses where async = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param async the async
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByIsAsync(boolean async, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the provisioning targetses where async = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param async the async
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByIsAsync(boolean async, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning targetses where async = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param async the async
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByIsAsync(boolean async, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first provisioning targets in the ordered set where async = &#63; and
     * companyId = &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public ProvisioningTargets findByIsAsync_First(boolean async, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator) throws NoSuchProvisioningTargetsException;


    /**
     * Returns the first provisioning targets in the ordered set where async = &#63; and
     * companyId = &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public ProvisioningTargets fetchByIsAsync_First(boolean async, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator);


    /**
     * Returns the last provisioning targets in the ordered set where async = &#63; and
     * companyId = &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public ProvisioningTargets findByIsAsync_Last(boolean async, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator) throws NoSuchProvisioningTargetsException;


    /**
     * Returns the last provisioning targets in the ordered set where async = &#63; and
     * companyId = &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public ProvisioningTargets fetchByIsAsync_Last(boolean async, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator);


    /**
     * Returns the provisioning targetses before and after the current provisioning
     * targets in the ordered set where async = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the primary key of the current provisioning targets
     * @param async the async
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    public ProvisioningTargets[] findByIsAsync_PrevAndNext(long provisioningTargetIndex, boolean async, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator) throws NoSuchProvisioningTargetsException;


    /**
     * Removes all the provisioning targetses where async = &#63; and companyId = &#63;
     * from the database.
     *
     * @param async the async
     * @param companyId the company ID
     */
    public void removeByIsAsync(boolean async, long companyId);


    /**
     * Returns the number of provisioning targetses where async = &#63; and companyId =
     * &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @return the number of matching provisioning targetses
     */
    public int countByIsAsync(boolean async, long companyId);


    /**
     * Returns all the provisioning targetses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByCompanyId(long companyId);


    /**
     * Returns a range of all the provisioning targetses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the provisioning targetses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning targetses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first provisioning targets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public ProvisioningTargets findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator) throws NoSuchProvisioningTargetsException;


    /**
     * Returns the first provisioning targets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public ProvisioningTargets fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator);


    /**
     * Returns the last provisioning targets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public ProvisioningTargets findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator) throws NoSuchProvisioningTargetsException;


    /**
     * Returns the last provisioning targets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public ProvisioningTargets fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator);


    /**
     * Returns the provisioning targetses before and after the current provisioning
     * targets in the ordered set where companyId = &#63;.
     *
     * @param provisioningTargetIndex the primary key of the current provisioning targets
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    public ProvisioningTargets[] findByCompanyId_PrevAndNext(long provisioningTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator) throws NoSuchProvisioningTargetsException;


    /**
     * Removes all the provisioning targetses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of provisioning targetses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning targetses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the provisioning targets in the entity cache if it is enabled.
     *
     * @param provisioningTargets the provisioning targets
     */
    public void cacheResult(ProvisioningTargets provisioningTargets);


    /**
     * Caches the provisioning targetses in the entity cache if it is enabled.
     *
     * @param provisioningTargetses the provisioning targetses
     */
    public void cacheResult(java.util.List<ProvisioningTargets> provisioningTargetses);


    /**
     * Creates a new provisioning targets with the primary key. Does not add the
     * provisioning targets to the database.
     *
     * @param provisioningTargetIndex the primary key for the new provisioning targets
     * @return the new provisioning targets
     */
    public ProvisioningTargets create(long provisioningTargetIndex);


    /**
     * Removes the provisioning targets with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets that was removed
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    public ProvisioningTargets remove(long provisioningTargetIndex) throws NoSuchProvisioningTargetsException;


    public ProvisioningTargets updateImpl(ProvisioningTargets provisioningTargets);


    /**
     * Returns the provisioning targets with the primary key or throws a
     * <code>NoSuchProvisioningTargetsException</code> if it could not be found.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    public ProvisioningTargets findByPrimaryKey(long provisioningTargetIndex) throws NoSuchProvisioningTargetsException;


    /**
     * Returns the provisioning targets with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets, or <code>null</code> if a provisioning targets
     *         with the primary key could not be found
     */
    public ProvisioningTargets fetchByPrimaryKey(long provisioningTargetIndex);


    /**
     * Returns all the provisioning targetses.
     *
     * @return the provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findAll();


    /**
     * Returns a range of all the provisioning targetses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findAll(int start, int end);


    /**
     * Returns an ordered range of all the provisioning targetses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning targetses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning targetses
     */
    public java.util.List<ProvisioningTargets> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargets> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the provisioning targetses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of provisioning targetses.
     *
     * @return the number of provisioning targetses
     */
    public int countAll();
}