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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.exception.NoSuchServicesException;
import com.alepo.se.crm.pc.model.Services;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the services service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServicesUtil
 * @generated
 */
@ProviderType
public interface ServicesPersistence extends BasePersistence<Services>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link ServicesUtil}
     * to access the services persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the services where serviceName = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServicesException</code> if it could not be found.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public Services findByServiceName(String serviceName, long companyId) throws NoSuchServicesException;


    /**
     * Returns the services where serviceName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    public Services fetchByServiceName(String serviceName, long companyId);


    /**
     * Returns the services where serviceName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    public Services fetchByServiceName(String serviceName, long companyId, boolean useFinderCache);


    /**
     * Removes the services where serviceName = &#63; and companyId = &#63; from the
     * database.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the services that was removed
     */
    public Services removeByServiceName(String serviceName, long companyId) throws NoSuchServicesException;


    /**
     * Returns the number of serviceses where serviceName = &#63; and companyId = &#63;.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    public int countByServiceName(String serviceName, long companyId);


    /**
     * Returns the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; or throws a <code>NoSuchServicesException</code> if it could not
     * be found.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public Services findBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId) throws NoSuchServicesException;


    /**
     * Returns the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    public Services fetchBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId);


    /**
     * Returns the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    public Services fetchBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the services that was removed
     */
    public Services removeBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId)
            throws NoSuchServicesException;


    /**
     * Returns the number of serviceses where subscriptionType = &#63; and serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    public int countBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId);


    /**
     * Returns all the serviceses where subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the matching serviceses
     */
    public java.util.List<Services> findBySubscriptionType(String subscriptionType, long companyId);


    /**
     * Returns a range of all the serviceses where subscriptionType = &#63; and companyId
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
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @return the range of matching serviceses
     */
    public java.util.List<Services> findBySubscriptionType(String subscriptionType, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the serviceses where subscriptionType = &#63; and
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
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching serviceses
     */
    public java.util.List<Services> findBySubscriptionType(String subscriptionType, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator);


    /**
     * Returns an ordered range of all the serviceses where subscriptionType = &#63; and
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
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching serviceses
     */
    public java.util.List<Services> findBySubscriptionType(String subscriptionType, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public Services findBySubscriptionType_First(String subscriptionType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator) throws NoSuchServicesException;


    /**
     * Returns the first services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    public Services fetchBySubscriptionType_First(String subscriptionType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator);


    /**
     * Returns the last services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public Services findBySubscriptionType_Last(String subscriptionType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator) throws NoSuchServicesException;


    /**
     * Returns the last services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    public Services fetchBySubscriptionType_Last(String subscriptionType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator);


    /**
     * Returns the serviceses before and after the current services in the ordered set
     * where subscriptionType = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the primary key of the current services
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    public Services[] findBySubscriptionType_PrevAndNext(long serviceIndex, String subscriptionType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator) throws NoSuchServicesException;


    /**
     * Removes all the serviceses where subscriptionType = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     */
    public void removeBySubscriptionType(String subscriptionType, long companyId);


    /**
     * Returns the number of serviceses where subscriptionType = &#63; and companyId =
     * &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    public int countBySubscriptionType(String subscriptionType, long companyId);


    /**
     * Returns all the serviceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching serviceses
     */
    public java.util.List<Services> findByCompanyId(long companyId);


    /**
     * Returns a range of all the serviceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @return the range of matching serviceses
     */
    public java.util.List<Services> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the serviceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching serviceses
     */
    public java.util.List<Services> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator);


    /**
     * Returns an ordered range of all the serviceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching serviceses
     */
    public java.util.List<Services> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public Services findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator)
            throws NoSuchServicesException;


    /**
     * Returns the first services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    public Services fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator);


    /**
     * Returns the last services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    public Services findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator)
            throws NoSuchServicesException;


    /**
     * Returns the last services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    public Services fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator);


    /**
     * Returns the serviceses before and after the current services in the ordered set
     * where companyId = &#63;.
     *
     * @param serviceIndex the primary key of the current services
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    public Services[] findByCompanyId_PrevAndNext(long serviceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator) throws NoSuchServicesException;


    /**
     * Removes all the serviceses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of serviceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the services in the entity cache if it is enabled.
     *
     * @param services the services
     */
    public void cacheResult(Services services);


    /**
     * Caches the serviceses in the entity cache if it is enabled.
     *
     * @param serviceses the serviceses
     */
    public void cacheResult(java.util.List<Services> serviceses);


    /**
     * Creates a new services with the primary key. Does not add the services to the
     * database.
     *
     * @param serviceIndex the primary key for the new services
     * @return the new services
     */
    public Services create(long serviceIndex);


    /**
     * Removes the services with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param serviceIndex the primary key of the services
     * @return the services that was removed
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    public Services remove(long serviceIndex) throws NoSuchServicesException;


    public Services updateImpl(Services services);


    /**
     * Returns the services with the primary key or throws a
     * <code>NoSuchServicesException</code> if it could not be found.
     *
     * @param serviceIndex the primary key of the services
     * @return the services
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    public Services findByPrimaryKey(long serviceIndex) throws NoSuchServicesException;


    /**
     * Returns the services with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param serviceIndex the primary key of the services
     * @return the services, or <code>null</code> if a services with the primary key could
     *         not be found
     */
    public Services fetchByPrimaryKey(long serviceIndex);


    /**
     * Returns all the serviceses.
     *
     * @return the serviceses
     */
    public java.util.List<Services> findAll();


    /**
     * Returns a range of all the serviceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @return the range of serviceses
     */
    public java.util.List<Services> findAll(int start, int end);


    /**
     * Returns an ordered range of all the serviceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of serviceses
     */
    public java.util.List<Services> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator);


    /**
     * Returns an ordered range of all the serviceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of serviceses
     */
    public java.util.List<Services> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Services> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the serviceses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of serviceses.
     *
     * @return the number of serviceses
     */
    public int countAll();
}