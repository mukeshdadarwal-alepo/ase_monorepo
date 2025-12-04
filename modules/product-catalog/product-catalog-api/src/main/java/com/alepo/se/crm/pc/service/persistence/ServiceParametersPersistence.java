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

import com.alepo.se.crm.pc.exception.NoSuchServiceParametersException;
import com.alepo.se.crm.pc.model.ServiceParameters;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the service parameters service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceParametersUtil
 * @generated
 */
@ProviderType
public interface ServiceParametersPersistence extends BasePersistence<ServiceParameters>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ServiceParametersUtil} to access the service parameters persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    public java.util.List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId);


    /**
     * Returns a range of all the service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId, int start,
            int end);


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findByOverridenAllParameter_First(int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public ServiceParameters fetchByOverridenAllParameter_First(int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findByOverridenAllParameter_Last(int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public ServiceParameters fetchByOverridenAllParameter_Last(int serviceIndex, int serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where serviceIndex = &#63; and serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public ServiceParameters[] findByOverridenAllParameter_PrevAndNext(long serviceParameterIndex, int serviceIndex, int serviceOptionIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator)
            throws NoSuchServiceParametersException;


    /**
     * Removes all the service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public void removeByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId);


    /**
     * Returns the number of service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public int countByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId);


    /**
     * Returns the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServiceParametersException</code> if it could not be found.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId)
            throws NoSuchServiceParametersException;


    /**
     * Returns the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    public ServiceParameters fetchByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId);


    /**
     * Returns the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    public ServiceParameters fetchByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId,
            boolean useFinderCache);


    /**
     * Removes the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the service parameters that was removed
     */
    public ServiceParameters removeByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId)
            throws NoSuchServiceParametersException;


    /**
     * Returns the number of service parameterses where parameterName = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public int countByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId);


    /**
     * Returns the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServiceParametersException</code> if it could not be found.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn, long companyId)
            throws NoSuchServiceParametersException;


    /**
     * Returns the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    public ServiceParameters fetchByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn, long companyId);


    /**
     * Returns the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    public ServiceParameters fetchByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn, long companyId,
            boolean useFinderCache);


    /**
     * Removes the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the service parameters that was removed
     */
    public ServiceParameters removeByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn, long companyId)
            throws NoSuchServiceParametersException;


    /**
     * Returns the number of service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and serviceTransactionColumn = &#63; and companyId =
     * &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public int countByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn, long companyId);


    /**
     * Returns all the service parameterses where inventoryTypeIndex = &#63; and companyId
     * = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    public java.util.List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId);


    /**
     * Returns a range of all the service parameterses where inventoryTypeIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service parameterses where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns an ordered range of all the service parameterses where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findByInventoryType_First(int inventoryTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Returns the first service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public ServiceParameters fetchByInventoryType_First(int inventoryTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns the last service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findByInventoryType_Last(int inventoryTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Returns the last service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public ServiceParameters fetchByInventoryType_Last(int inventoryTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public ServiceParameters[] findByInventoryType_PrevAndNext(long serviceParameterIndex, int inventoryTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Removes all the service parameterses where inventoryTypeIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     */
    public void removeByInventoryType(int inventoryTypeIndex, long companyId);


    /**
     * Returns the number of service parameterses where inventoryTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public int countByInventoryType(int inventoryTypeIndex, long companyId);


    /**
     * Returns all the service parameterses where serviceIdentifier = &#63; and companyId
     * = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    public java.util.List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId);


    /**
     * Returns a range of all the service parameterses where serviceIdentifier = &#63; and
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
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service parameterses where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns an ordered range of all the service parameterses where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findBySubscriptionIdentifierParameter_First(boolean serviceIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Returns the first service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public ServiceParameters fetchBySubscriptionIdentifierParameter_First(boolean serviceIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns the last service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findBySubscriptionIdentifierParameter_Last(boolean serviceIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Returns the last service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public ServiceParameters fetchBySubscriptionIdentifierParameter_Last(boolean serviceIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public ServiceParameters[] findBySubscriptionIdentifierParameter_PrevAndNext(long serviceParameterIndex, boolean serviceIdentifier,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator)
            throws NoSuchServiceParametersException;


    /**
     * Removes all the service parameterses where serviceIdentifier = &#63; and companyId
     * = &#63; from the database.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     */
    public void removeBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId);


    /**
     * Returns the number of service parameterses where serviceIdentifier = &#63; and
     * companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public int countBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId);


    /**
     * Returns all the service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    public java.util.List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier,
            long companyId);


    /**
     * Returns a range of all the service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier,
            long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findByServiceAndSubscriptionIdentifierParameter_First(int serviceIndex, boolean serviceIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public ServiceParameters fetchByServiceAndSubscriptionIdentifierParameter_First(int serviceIndex, boolean serviceIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findByServiceAndSubscriptionIdentifierParameter_Last(int serviceIndex, boolean serviceIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public ServiceParameters fetchByServiceAndSubscriptionIdentifierParameter_Last(int serviceIndex, boolean serviceIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where serviceIndex = &#63; and serviceIdentifier = &#63; and
     * companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public ServiceParameters[] findByServiceAndSubscriptionIdentifierParameter_PrevAndNext(long serviceParameterIndex, int serviceIndex,
            boolean serviceIdentifier, long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator)
            throws NoSuchServiceParametersException;


    /**
     * Removes all the service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     */
    public void removeByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId);


    /**
     * Returns the number of service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public int countByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId);


    /**
     * Returns all the service parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    public java.util.List<ServiceParameters> findByCompanyId(long companyId);


    /**
     * Returns a range of all the service parameterses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service parameterses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns an ordered range of all the service parameterses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    public java.util.List<ServiceParameters> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Returns the first service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public ServiceParameters fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns the last service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public ServiceParameters findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Returns the last service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public ServiceParameters fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public ServiceParameters[] findByCompanyId_PrevAndNext(long serviceParameterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException;


    /**
     * Removes all the service parameterses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of service parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the service parameters in the entity cache if it is enabled.
     *
     * @param serviceParameters the service parameters
     */
    public void cacheResult(ServiceParameters serviceParameters);


    /**
     * Caches the service parameterses in the entity cache if it is enabled.
     *
     * @param serviceParameterses the service parameterses
     */
    public void cacheResult(java.util.List<ServiceParameters> serviceParameterses);


    /**
     * Creates a new service parameters with the primary key. Does not add the service
     * parameters to the database.
     *
     * @param serviceParameterIndex the primary key for the new service parameters
     * @return the new service parameters
     */
    public ServiceParameters create(long serviceParameterIndex);


    /**
     * Removes the service parameters with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters that was removed
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public ServiceParameters remove(long serviceParameterIndex) throws NoSuchServiceParametersException;


    public ServiceParameters updateImpl(ServiceParameters serviceParameters);


    /**
     * Returns the service parameters with the primary key or throws a
     * <code>NoSuchServiceParametersException</code> if it could not be found.
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public ServiceParameters findByPrimaryKey(long serviceParameterIndex) throws NoSuchServiceParametersException;


    /**
     * Returns the service parameters with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters, or <code>null</code> if a service parameters with
     *         the primary key could not be found
     */
    public ServiceParameters fetchByPrimaryKey(long serviceParameterIndex);


    /**
     * Returns all the service parameterses.
     *
     * @return the service parameterses
     */
    public java.util.List<ServiceParameters> findAll();


    /**
     * Returns a range of all the service parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of service parameterses
     */
    public java.util.List<ServiceParameters> findAll(int start, int end);


    /**
     * Returns an ordered range of all the service parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service parameterses
     */
    public java.util.List<ServiceParameters> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator);


    /**
     * Returns an ordered range of all the service parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service parameterses
     */
    public java.util.List<ServiceParameters> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the service parameterses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of service parameterses.
     *
     * @return the number of service parameterses
     */
    public int countAll();
}