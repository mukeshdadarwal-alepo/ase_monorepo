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

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningScriptException;
import com.alepo.se.crm.provisioning.model.ProvisioningScript;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the provisioning script service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningScriptUtil
 * @generated
 */
@ProviderType
public interface ProvisioningScriptPersistence extends BasePersistence<ProvisioningScript>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ProvisioningScriptUtil} to access the provisioning script persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the provisioning script where scriptName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchProvisioningScriptException</code> if it could not be found.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the matching provisioning script
     * @throws NoSuchProvisioningScriptException if a matching provisioning script could
     *             not be found
     */
    public ProvisioningScript findByScriptName(String scriptName, long companyId) throws NoSuchProvisioningScriptException;


    /**
     * Returns the provisioning script where scriptName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the matching provisioning script, or <code>null</code> if a matching
     *         provisioning script could not be found
     */
    public ProvisioningScript fetchByScriptName(String scriptName, long companyId);


    /**
     * Returns the provisioning script where scriptName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning script, or <code>null</code> if a matching
     *         provisioning script could not be found
     */
    public ProvisioningScript fetchByScriptName(String scriptName, long companyId, boolean useFinderCache);


    /**
     * Removes the provisioning script where scriptName = &#63; and companyId = &#63; from
     * the database.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the provisioning script that was removed
     */
    public ProvisioningScript removeByScriptName(String scriptName, long companyId) throws NoSuchProvisioningScriptException;


    /**
     * Returns the number of provisioning scripts where scriptName = &#63; and companyId =
     * &#63;.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the number of matching provisioning scripts
     */
    public int countByScriptName(String scriptName, long companyId);


    /**
     * Returns all the provisioning scripts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning scripts
     */
    public java.util.List<ProvisioningScript> findByCompanyId(long companyId);


    /**
     * Returns a range of all the provisioning scripts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @return the range of matching provisioning scripts
     */
    public java.util.List<ProvisioningScript> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the provisioning scripts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning scripts
     */
    public java.util.List<ProvisioningScript> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScript> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning scripts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning scripts
     */
    public java.util.List<ProvisioningScript> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScript> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first provisioning script in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning script
     * @throws NoSuchProvisioningScriptException if a matching provisioning script could
     *             not be found
     */
    public ProvisioningScript findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScript> orderByComparator) throws NoSuchProvisioningScriptException;


    /**
     * Returns the first provisioning script in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning script, or <code>null</code> if a matching
     *         provisioning script could not be found
     */
    public ProvisioningScript fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScript> orderByComparator);


    /**
     * Returns the last provisioning script in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning script
     * @throws NoSuchProvisioningScriptException if a matching provisioning script could
     *             not be found
     */
    public ProvisioningScript findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScript> orderByComparator) throws NoSuchProvisioningScriptException;


    /**
     * Returns the last provisioning script in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning script, or <code>null</code> if a matching
     *         provisioning script could not be found
     */
    public ProvisioningScript fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScript> orderByComparator);


    /**
     * Returns the provisioning scripts before and after the current provisioning script
     * in the ordered set where companyId = &#63;.
     *
     * @param scriptIndex the primary key of the current provisioning script
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning script
     * @throws NoSuchProvisioningScriptException if a provisioning script with the primary
     *             key could not be found
     */
    public ProvisioningScript[] findByCompanyId_PrevAndNext(long scriptIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScript> orderByComparator) throws NoSuchProvisioningScriptException;


    /**
     * Removes all the provisioning scripts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of provisioning scripts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning scripts
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the provisioning script in the entity cache if it is enabled.
     *
     * @param provisioningScript the provisioning script
     */
    public void cacheResult(ProvisioningScript provisioningScript);


    /**
     * Caches the provisioning scripts in the entity cache if it is enabled.
     *
     * @param provisioningScripts the provisioning scripts
     */
    public void cacheResult(java.util.List<ProvisioningScript> provisioningScripts);


    /**
     * Creates a new provisioning script with the primary key. Does not add the
     * provisioning script to the database.
     *
     * @param scriptIndex the primary key for the new provisioning script
     * @return the new provisioning script
     */
    public ProvisioningScript create(long scriptIndex);


    /**
     * Removes the provisioning script with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param scriptIndex the primary key of the provisioning script
     * @return the provisioning script that was removed
     * @throws NoSuchProvisioningScriptException if a provisioning script with the primary
     *             key could not be found
     */
    public ProvisioningScript remove(long scriptIndex) throws NoSuchProvisioningScriptException;


    public ProvisioningScript updateImpl(ProvisioningScript provisioningScript);


    /**
     * Returns the provisioning script with the primary key or throws a
     * <code>NoSuchProvisioningScriptException</code> if it could not be found.
     *
     * @param scriptIndex the primary key of the provisioning script
     * @return the provisioning script
     * @throws NoSuchProvisioningScriptException if a provisioning script with the primary
     *             key could not be found
     */
    public ProvisioningScript findByPrimaryKey(long scriptIndex) throws NoSuchProvisioningScriptException;


    /**
     * Returns the provisioning script with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param scriptIndex the primary key of the provisioning script
     * @return the provisioning script, or <code>null</code> if a provisioning script with
     *         the primary key could not be found
     */
    public ProvisioningScript fetchByPrimaryKey(long scriptIndex);


    /**
     * Returns all the provisioning scripts.
     *
     * @return the provisioning scripts
     */
    public java.util.List<ProvisioningScript> findAll();


    /**
     * Returns a range of all the provisioning scripts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @return the range of provisioning scripts
     */
    public java.util.List<ProvisioningScript> findAll(int start, int end);


    /**
     * Returns an ordered range of all the provisioning scripts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning scripts
     */
    public java.util.List<ProvisioningScript> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScript> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning scripts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning scripts
     */
    public java.util.List<ProvisioningScript> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScript> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the provisioning scripts from the database.
     */
    public void removeAll();


    /**
     * Returns the number of provisioning scripts.
     *
     * @return the number of provisioning scripts
     */
    public int countAll();
}