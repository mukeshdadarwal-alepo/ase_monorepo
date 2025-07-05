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
package com.alepo.se.notification.service.persistence;

import com.alepo.se.notification.exception.NoSuchSMPPConfigurationException;
import com.alepo.se.notification.model.SMPPConfiguration;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the smpp configuration service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SMPPConfigurationUtil
 * @generated
 */
@ProviderType
public interface SMPPConfigurationPersistence extends BasePersistence<SMPPConfiguration>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SMPPConfigurationUtil} to access the smpp configuration persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Returns all the smpp configurations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching smpp configurations
     */
    public java.util.List<SMPPConfiguration> findByCompanyId(long companyId);


    /**
     * Returns a range of all the smpp configurations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @return the range of matching smpp configurations
     */
    public java.util.List<SMPPConfiguration> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the smpp configurations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching smpp configurations
     */
    public java.util.List<SMPPConfiguration> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMPPConfiguration> orderByComparator);


    /**
     * Returns an ordered range of all the smpp configurations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching smpp configurations
     */
    public java.util.List<SMPPConfiguration> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMPPConfiguration> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smpp configuration
     * @throws NoSuchSMPPConfigurationException if a matching smpp configuration could not
     *             be found
     */
    public SMPPConfiguration findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMPPConfiguration> orderByComparator) throws NoSuchSMPPConfigurationException;


    /**
     * Returns the first smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smpp configuration, or <code>null</code> if a matching
     *         smpp configuration could not be found
     */
    public SMPPConfiguration fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMPPConfiguration> orderByComparator);


    /**
     * Returns the last smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smpp configuration
     * @throws NoSuchSMPPConfigurationException if a matching smpp configuration could not
     *             be found
     */
    public SMPPConfiguration findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMPPConfiguration> orderByComparator) throws NoSuchSMPPConfigurationException;


    /**
     * Returns the last smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smpp configuration, or <code>null</code> if a matching
     *         smpp configuration could not be found
     */
    public SMPPConfiguration fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMPPConfiguration> orderByComparator);


    /**
     * Returns the smpp configurations before and after the current smpp configuration in
     * the ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current smpp configuration
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next smpp configuration
     * @throws NoSuchSMPPConfigurationException if a smpp configuration with the primary
     *             key could not be found
     */
    public SMPPConfiguration[] findByCompanyId_PrevAndNext(int recId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SMPPConfiguration> orderByComparator) throws NoSuchSMPPConfigurationException;


    /**
     * Removes all the smpp configurations where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of smpp configurations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching smpp configurations
     */
    public int countByCompanyId(long companyId);


    /**
     * Returns the smpp configuration where recId = &#63; and companyId = &#63; or throws
     * a <code>NoSuchSMPPConfigurationException</code> if it could not be found.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the matching smpp configuration
     * @throws NoSuchSMPPConfigurationException if a matching smpp configuration could not
     *             be found
     */
    public SMPPConfiguration findByRecIdAndCompanyId(int recId, long companyId) throws NoSuchSMPPConfigurationException;


    /**
     * Returns the smpp configuration where recId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the matching smpp configuration, or <code>null</code> if a matching smpp
     *         configuration could not be found
     */
    public SMPPConfiguration fetchByRecIdAndCompanyId(int recId, long companyId);


    /**
     * Returns the smpp configuration where recId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching smpp configuration, or <code>null</code> if a matching smpp
     *         configuration could not be found
     */
    public SMPPConfiguration fetchByRecIdAndCompanyId(int recId, long companyId, boolean useFinderCache);


    /**
     * Removes the smpp configuration where recId = &#63; and companyId = &#63; from the
     * database.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the smpp configuration that was removed
     */
    public SMPPConfiguration removeByRecIdAndCompanyId(int recId, long companyId) throws NoSuchSMPPConfigurationException;


    /**
     * Returns the number of smpp configurations where recId = &#63; and companyId =
     * &#63;.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the number of matching smpp configurations
     */
    public int countByRecIdAndCompanyId(int recId, long companyId);


    /**
     * Caches the smpp configuration in the entity cache if it is enabled.
     *
     * @param smppConfiguration the smpp configuration
     */
    public void cacheResult(SMPPConfiguration smppConfiguration);


    /**
     * Caches the smpp configurations in the entity cache if it is enabled.
     *
     * @param smppConfigurations the smpp configurations
     */
    public void cacheResult(java.util.List<SMPPConfiguration> smppConfigurations);


    /**
     * Creates a new smpp configuration with the primary key. Does not add the smpp
     * configuration to the database.
     *
     * @param recId the primary key for the new smpp configuration
     * @return the new smpp configuration
     */
    public SMPPConfiguration create(int recId);


    /**
     * Removes the smpp configuration with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recId the primary key of the smpp configuration
     * @return the smpp configuration that was removed
     * @throws NoSuchSMPPConfigurationException if a smpp configuration with the primary
     *             key could not be found
     */
    public SMPPConfiguration remove(int recId) throws NoSuchSMPPConfigurationException;


    public SMPPConfiguration updateImpl(SMPPConfiguration smppConfiguration);


    /**
     * Returns the smpp configuration with the primary key or throws a
     * <code>NoSuchSMPPConfigurationException</code> if it could not be found.
     *
     * @param recId the primary key of the smpp configuration
     * @return the smpp configuration
     * @throws NoSuchSMPPConfigurationException if a smpp configuration with the primary
     *             key could not be found
     */
    public SMPPConfiguration findByPrimaryKey(int recId) throws NoSuchSMPPConfigurationException;


    /**
     * Returns the smpp configuration with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param recId the primary key of the smpp configuration
     * @return the smpp configuration, or <code>null</code> if a smpp configuration with
     *         the primary key could not be found
     */
    public SMPPConfiguration fetchByPrimaryKey(int recId);


    /**
     * Returns all the smpp configurations.
     *
     * @return the smpp configurations
     */
    public java.util.List<SMPPConfiguration> findAll();


    /**
     * Returns a range of all the smpp configurations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @return the range of smpp configurations
     */
    public java.util.List<SMPPConfiguration> findAll(int start, int end);


    /**
     * Returns an ordered range of all the smpp configurations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of smpp configurations
     */
    public java.util.List<SMPPConfiguration> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMPPConfiguration> orderByComparator);


    /**
     * Returns an ordered range of all the smpp configurations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of smpp configurations
     */
    public java.util.List<SMPPConfiguration> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SMPPConfiguration> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the smpp configurations from the database.
     */
    public void removeAll();


    /**
     * Returns the number of smpp configurations.
     *
     * @return the number of smpp configurations
     */
    public int countAll();
}