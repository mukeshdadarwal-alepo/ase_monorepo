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

import com.alepo.se.config.management.exception.NoSuchConfigurationsException;
import com.alepo.se.config.management.model.Configurations;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the configurations service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfigurationsUtil
 * @generated
 */
@ProviderType
public interface ConfigurationsPersistence extends BasePersistence<Configurations>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ConfigurationsUtil} to access the configurations persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching configurationses
     */
    public java.util.List<Configurations> findByCompanyId(long companyId);


    /**
     * Returns a range of all the configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of configurationses
     * @param end the upper bound of the range of configurationses (not inclusive)
     * @return the range of matching configurationses
     */
    public java.util.List<Configurations> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of configurationses
     * @param end the upper bound of the range of configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching configurationses
     */
    public java.util.List<Configurations> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Configurations> orderByComparator);


    /**
     * Returns an ordered range of all the configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of configurationses
     * @param end the upper bound of the range of configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching configurationses
     */
    public java.util.List<Configurations> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Configurations> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching configurations
     * @throws NoSuchConfigurationsException if a matching configurations could not be
     *             found
     */
    public Configurations findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Configurations> orderByComparator)
            throws NoSuchConfigurationsException;


    /**
     * Returns the first configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching configurations, or <code>null</code> if a matching
     *         configurations could not be found
     */
    public Configurations fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Configurations> orderByComparator);


    /**
     * Returns the last configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching configurations
     * @throws NoSuchConfigurationsException if a matching configurations could not be
     *             found
     */
    public Configurations findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Configurations> orderByComparator)
            throws NoSuchConfigurationsException;


    /**
     * Returns the last configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching configurations, or <code>null</code> if a matching
     *         configurations could not be found
     */
    public Configurations fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Configurations> orderByComparator);


    /**
     * Returns the configurationses before and after the current configurations in the
     * ordered set where companyId = &#63;.
     *
     * @param configId the primary key of the current configurations
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next configurations
     * @throws NoSuchConfigurationsException if a configurations with the primary key
     *             could not be found
     */
    public Configurations[] findByCompanyId_PrevAndNext(long configId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Configurations> orderByComparator) throws NoSuchConfigurationsException;


    /**
     * Removes all the configurationses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching configurationses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the configurations in the entity cache if it is enabled.
     *
     * @param configurations the configurations
     */
    public void cacheResult(Configurations configurations);


    /**
     * Caches the configurationses in the entity cache if it is enabled.
     *
     * @param configurationses the configurationses
     */
    public void cacheResult(java.util.List<Configurations> configurationses);


    /**
     * Creates a new configurations with the primary key. Does not add the configurations
     * to the database.
     *
     * @param configId the primary key for the new configurations
     * @return the new configurations
     */
    public Configurations create(long configId);


    /**
     * Removes the configurations with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param configId the primary key of the configurations
     * @return the configurations that was removed
     * @throws NoSuchConfigurationsException if a configurations with the primary key
     *             could not be found
     */
    public Configurations remove(long configId) throws NoSuchConfigurationsException;


    public Configurations updateImpl(Configurations configurations);


    /**
     * Returns the configurations with the primary key or throws a
     * <code>NoSuchConfigurationsException</code> if it could not be found.
     *
     * @param configId the primary key of the configurations
     * @return the configurations
     * @throws NoSuchConfigurationsException if a configurations with the primary key
     *             could not be found
     */
    public Configurations findByPrimaryKey(long configId) throws NoSuchConfigurationsException;


    /**
     * Returns the configurations with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param configId the primary key of the configurations
     * @return the configurations, or <code>null</code> if a configurations with the
     *         primary key could not be found
     */
    public Configurations fetchByPrimaryKey(long configId);


    /**
     * Returns all the configurationses.
     *
     * @return the configurationses
     */
    public java.util.List<Configurations> findAll();


    /**
     * Returns a range of all the configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of configurationses
     * @param end the upper bound of the range of configurationses (not inclusive)
     * @return the range of configurationses
     */
    public java.util.List<Configurations> findAll(int start, int end);


    /**
     * Returns an ordered range of all the configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of configurationses
     * @param end the upper bound of the range of configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of configurationses
     */
    public java.util.List<Configurations> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Configurations> orderByComparator);


    /**
     * Returns an ordered range of all the configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of configurationses
     * @param end the upper bound of the range of configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of configurationses
     */
    public java.util.List<Configurations> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Configurations> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the configurationses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of configurationses.
     *
     * @return the number of configurationses
     */
    public int countAll();
}