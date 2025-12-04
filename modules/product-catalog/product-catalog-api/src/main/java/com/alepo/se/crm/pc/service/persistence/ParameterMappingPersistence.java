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

import com.alepo.se.crm.pc.exception.NoSuchParameterMappingException;
import com.alepo.se.crm.pc.model.ParameterMapping;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the parameter mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ParameterMappingUtil
 * @generated
 */
@ProviderType
public interface ParameterMappingPersistence extends BasePersistence<ParameterMapping>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ParameterMappingUtil} to access the parameter mapping persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the parameter mappings where provisioningTargetIndex = &#63; and
     * serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @return the matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId);


    /**
     * Returns a range of all the parameter mappings where provisioningTargetIndex = &#63;
     * and serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, int start, int end);


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63; and companyId =
     * &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public ParameterMapping findByProvisioningTargetAndServiceParameter_First(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator)
            throws NoSuchParameterMappingException;


    /**
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63; and companyId =
     * &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public ParameterMapping fetchByProvisioningTargetAndServiceParameter_First(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63; and serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public ParameterMapping findByProvisioningTargetAndServiceParameter_Last(long provisioningTargetIndex, long serviceParameterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException;


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63; and serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public ParameterMapping fetchByProvisioningTargetAndServiceParameter_Last(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns the parameter mappings before and after the current parameter mapping in
     * the ordered set where provisioningTargetIndex = &#63; and serviceParameterIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parameterMappingIndex the primary key of the current parameter mapping
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public ParameterMapping[] findByProvisioningTargetAndServiceParameter_PrevAndNext(long parameterMappingIndex, long provisioningTargetIndex,
            long serviceParameterIndex, long companyId, com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator)
            throws NoSuchParameterMappingException;


    /**
     * Removes all the parameter mappings where provisioningTargetIndex = &#63; and
     * serviceParameterIndex = &#63; and companyId = &#63; from the database.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     */
    public void removeByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex, long companyId);


    /**
     * Returns the number of parameter mappings where provisioningTargetIndex = &#63; and
     * serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @return the number of matching parameter mappings
     */
    public int countByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex, long companyId);


    /**
     * Returns all the parameter mappings where serviceParameterIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @return the matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByServiceParameter(long serviceParameterIndex, long companyId);


    /**
     * Returns a range of all the parameter mappings where serviceParameterIndex = &#63;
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
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByServiceParameter(long serviceParameterIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the parameter mappings where serviceParameterIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByServiceParameter(long serviceParameterIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns an ordered range of all the parameter mappings where serviceParameterIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByServiceParameter(long serviceParameterIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first parameter mapping in the ordered set where serviceParameterIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public ParameterMapping findByServiceParameter_First(long serviceParameterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException;


    /**
     * Returns the first parameter mapping in the ordered set where serviceParameterIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public ParameterMapping fetchByServiceParameter_First(long serviceParameterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns the last parameter mapping in the ordered set where serviceParameterIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public ParameterMapping findByServiceParameter_Last(long serviceParameterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException;


    /**
     * Returns the last parameter mapping in the ordered set where serviceParameterIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public ParameterMapping fetchByServiceParameter_Last(long serviceParameterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns the parameter mappings before and after the current parameter mapping in
     * the ordered set where serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * @param parameterMappingIndex the primary key of the current parameter mapping
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public ParameterMapping[] findByServiceParameter_PrevAndNext(long parameterMappingIndex, long serviceParameterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException;


    /**
     * Removes all the parameter mappings where serviceParameterIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     */
    public void removeByServiceParameter(long serviceParameterIndex, long companyId);


    /**
     * Returns the number of parameter mappings where serviceParameterIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @return the number of matching parameter mappings
     */
    public int countByServiceParameter(long serviceParameterIndex, long companyId);


    /**
     * Returns all the parameter mappings where provisioningTargetIndex = &#63; and
     * companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @return the matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId);


    /**
     * Returns a range of all the parameter mappings where provisioningTargetIndex = &#63;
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
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public ParameterMapping findByProvisioningTargetIndex_First(long provisioningTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException;


    /**
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public ParameterMapping fetchByProvisioningTargetIndex_First(long provisioningTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public ParameterMapping findByProvisioningTargetIndex_Last(long provisioningTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException;


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public ParameterMapping fetchByProvisioningTargetIndex_Last(long provisioningTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns the parameter mappings before and after the current parameter mapping in
     * the ordered set where provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param parameterMappingIndex the primary key of the current parameter mapping
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public ParameterMapping[] findByProvisioningTargetIndex_PrevAndNext(long parameterMappingIndex, long provisioningTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException;


    /**
     * Removes all the parameter mappings where provisioningTargetIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     */
    public void removeByProvisioningTargetIndex(long provisioningTargetIndex, long companyId);


    /**
     * Returns the number of parameter mappings where provisioningTargetIndex = &#63; and
     * companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @return the number of matching parameter mappings
     */
    public int countByProvisioningTargetIndex(long provisioningTargetIndex, long companyId);


    /**
     * Returns all the parameter mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByCompanyId(long companyId);


    /**
     * Returns a range of all the parameter mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the parameter mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns an ordered range of all the parameter mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching parameter mappings
     */
    public java.util.List<ParameterMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first parameter mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public ParameterMapping findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException;


    /**
     * Returns the first parameter mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public ParameterMapping fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns the last parameter mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public ParameterMapping findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator)
            throws NoSuchParameterMappingException;


    /**
     * Returns the last parameter mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public ParameterMapping fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns the parameter mappings before and after the current parameter mapping in
     * the ordered set where companyId = &#63;.
     *
     * @param parameterMappingIndex the primary key of the current parameter mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public ParameterMapping[] findByCompanyId_PrevAndNext(long parameterMappingIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException;


    /**
     * Removes all the parameter mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of parameter mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching parameter mappings
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the parameter mapping in the entity cache if it is enabled.
     *
     * @param parameterMapping the parameter mapping
     */
    public void cacheResult(ParameterMapping parameterMapping);


    /**
     * Caches the parameter mappings in the entity cache if it is enabled.
     *
     * @param parameterMappings the parameter mappings
     */
    public void cacheResult(java.util.List<ParameterMapping> parameterMappings);


    /**
     * Creates a new parameter mapping with the primary key. Does not add the parameter
     * mapping to the database.
     *
     * @param parameterMappingIndex the primary key for the new parameter mapping
     * @return the new parameter mapping
     */
    public ParameterMapping create(long parameterMappingIndex);


    /**
     * Removes the parameter mapping with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping that was removed
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public ParameterMapping remove(long parameterMappingIndex) throws NoSuchParameterMappingException;


    public ParameterMapping updateImpl(ParameterMapping parameterMapping);


    /**
     * Returns the parameter mapping with the primary key or throws a
     * <code>NoSuchParameterMappingException</code> if it could not be found.
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public ParameterMapping findByPrimaryKey(long parameterMappingIndex) throws NoSuchParameterMappingException;


    /**
     * Returns the parameter mapping with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping, or <code>null</code> if a parameter mapping with the
     *         primary key could not be found
     */
    public ParameterMapping fetchByPrimaryKey(long parameterMappingIndex);


    /**
     * Returns all the parameter mappings.
     *
     * @return the parameter mappings
     */
    public java.util.List<ParameterMapping> findAll();


    /**
     * Returns a range of all the parameter mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of parameter mappings
     */
    public java.util.List<ParameterMapping> findAll(int start, int end);


    /**
     * Returns an ordered range of all the parameter mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of parameter mappings
     */
    public java.util.List<ParameterMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator);


    /**
     * Returns an ordered range of all the parameter mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of parameter mappings
     */
    public java.util.List<ParameterMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the parameter mappings from the database.
     */
    public void removeAll();


    /**
     * Returns the number of parameter mappings.
     *
     * @return the number of parameter mappings
     */
    public int countAll();
}