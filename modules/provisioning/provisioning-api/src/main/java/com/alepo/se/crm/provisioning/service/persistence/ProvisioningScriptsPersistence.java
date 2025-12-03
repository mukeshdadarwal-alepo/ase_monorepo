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

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningScriptsException;
import com.alepo.se.crm.provisioning.model.ProvisioningScripts;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the provisioning scripts service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningScriptsUtil
 * @generated
 */
@ProviderType
public interface ProvisioningScriptsPersistence extends BasePersistence<ProvisioningScripts>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ProvisioningScriptsUtil} to access the provisioning scripts persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Returns the provisioning scripts where scriptName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchProvisioningScriptsException</code> if it could not be found.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the matching provisioning scripts
     * @throws NoSuchProvisioningScriptsException if a matching provisioning scripts could
     *             not be found
     */
    public ProvisioningScripts findByScriptName(String scriptName, long companyId) throws NoSuchProvisioningScriptsException;


    /**
     * Returns the provisioning scripts where scriptName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the matching provisioning scripts, or <code>null</code> if a matching
     *         provisioning scripts could not be found
     */
    public ProvisioningScripts fetchByScriptName(String scriptName, long companyId);


    /**
     * Returns the provisioning scripts where scriptName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning scripts, or <code>null</code> if a matching
     *         provisioning scripts could not be found
     */
    public ProvisioningScripts fetchByScriptName(String scriptName, long companyId, boolean useFinderCache);


    /**
     * Removes the provisioning scripts where scriptName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the provisioning scripts that was removed
     */
    public ProvisioningScripts removeByScriptName(String scriptName, long companyId) throws NoSuchProvisioningScriptsException;


    /**
     * Returns the number of provisioning scriptses where scriptName = &#63; and companyId
     * = &#63;.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the number of matching provisioning scriptses
     */
    public int countByScriptName(String scriptName, long companyId);


    /**
     * Returns all the provisioning scriptses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning scriptses
     */
    public java.util.List<ProvisioningScripts> findByCompanyId(long companyId);


    /**
     * Returns a range of all the provisioning scriptses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @return the range of matching provisioning scriptses
     */
    public java.util.List<ProvisioningScripts> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the provisioning scriptses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning scriptses
     */
    public java.util.List<ProvisioningScripts> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScripts> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning scriptses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning scriptses
     */
    public java.util.List<ProvisioningScripts> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScripts> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first provisioning scripts in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning scripts
     * @throws NoSuchProvisioningScriptsException if a matching provisioning scripts could
     *             not be found
     */
    public ProvisioningScripts findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScripts> orderByComparator) throws NoSuchProvisioningScriptsException;


    /**
     * Returns the first provisioning scripts in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning scripts, or <code>null</code> if a matching
     *         provisioning scripts could not be found
     */
    public ProvisioningScripts fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScripts> orderByComparator);


    /**
     * Returns the last provisioning scripts in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning scripts
     * @throws NoSuchProvisioningScriptsException if a matching provisioning scripts could
     *             not be found
     */
    public ProvisioningScripts findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScripts> orderByComparator) throws NoSuchProvisioningScriptsException;


    /**
     * Returns the last provisioning scripts in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning scripts, or <code>null</code> if a matching
     *         provisioning scripts could not be found
     */
    public ProvisioningScripts fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScripts> orderByComparator);


    /**
     * Returns the provisioning scriptses before and after the current provisioning
     * scripts in the ordered set where companyId = &#63;.
     *
     * @param scriptIndex the primary key of the current provisioning scripts
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning scripts
     * @throws NoSuchProvisioningScriptsException if a provisioning scripts with the
     *             primary key could not be found
     */
    public ProvisioningScripts[] findByCompanyId_PrevAndNext(long scriptIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScripts> orderByComparator) throws NoSuchProvisioningScriptsException;


    /**
     * Removes all the provisioning scriptses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of provisioning scriptses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning scriptses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the provisioning scripts in the entity cache if it is enabled.
     *
     * @param provisioningScripts the provisioning scripts
     */
    public void cacheResult(ProvisioningScripts provisioningScripts);


    /**
     * Caches the provisioning scriptses in the entity cache if it is enabled.
     *
     * @param provisioningScriptses the provisioning scriptses
     */
    public void cacheResult(java.util.List<ProvisioningScripts> provisioningScriptses);


    /**
     * Creates a new provisioning scripts with the primary key. Does not add the
     * provisioning scripts to the database.
     *
     * @param scriptIndex the primary key for the new provisioning scripts
     * @return the new provisioning scripts
     */
    public ProvisioningScripts create(long scriptIndex);


    /**
     * Removes the provisioning scripts with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param scriptIndex the primary key of the provisioning scripts
     * @return the provisioning scripts that was removed
     * @throws NoSuchProvisioningScriptsException if a provisioning scripts with the
     *             primary key could not be found
     */
    public ProvisioningScripts remove(long scriptIndex) throws NoSuchProvisioningScriptsException;


    public ProvisioningScripts updateImpl(ProvisioningScripts provisioningScripts);


    /**
     * Returns the provisioning scripts with the primary key or throws a
     * <code>NoSuchProvisioningScriptsException</code> if it could not be found.
     *
     * @param scriptIndex the primary key of the provisioning scripts
     * @return the provisioning scripts
     * @throws NoSuchProvisioningScriptsException if a provisioning scripts with the
     *             primary key could not be found
     */
    public ProvisioningScripts findByPrimaryKey(long scriptIndex) throws NoSuchProvisioningScriptsException;


    /**
     * Returns the provisioning scripts with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param scriptIndex the primary key of the provisioning scripts
     * @return the provisioning scripts, or <code>null</code> if a provisioning scripts
     *         with the primary key could not be found
     */
    public ProvisioningScripts fetchByPrimaryKey(long scriptIndex);


    /**
     * Returns all the provisioning scriptses.
     *
     * @return the provisioning scriptses
     */
    public java.util.List<ProvisioningScripts> findAll();


    /**
     * Returns a range of all the provisioning scriptses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @return the range of provisioning scriptses
     */
    public java.util.List<ProvisioningScripts> findAll(int start, int end);


    /**
     * Returns an ordered range of all the provisioning scriptses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning scriptses
     */
    public java.util.List<ProvisioningScripts> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScripts> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning scriptses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning scriptses
     */
    public java.util.List<ProvisioningScripts> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningScripts> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the provisioning scriptses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of provisioning scriptses.
     *
     * @return the number of provisioning scriptses
     */
    public int countAll();
}