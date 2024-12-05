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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the service transactions bank mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceTransactionsBankMappingUtil
 * @generated
 */
@ProviderType
public interface ServiceTransactionsBankMappingPersistence extends BasePersistence<ServiceTransactionsBankMapping>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ServiceTransactionsBankMappingUtil} to access the service transactions bank mapping
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the service transactions bank mappings where serviceTransactionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId);


    /**
     * Returns a range of all the service transactions bank mappings where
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
     * include the default ORDER BY logic from
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of matching service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId, int start,
            int end);


    /**
     * Returns an ordered range of all the service transactions bank mappings where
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
     * include the default ORDER BY logic from
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator);


    /**
     * Returns an ordered range of all the service transactions bank mappings where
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
     * include the default ORDER BY logic from
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping findByServiceTransactionIndex_First(Long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws NoSuchServiceTransactionsBankMappingException;


    /**
     * Returns the first service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping fetchByServiceTransactionIndex_First(Long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator);


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping findByServiceTransactionIndex_Last(Long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws NoSuchServiceTransactionsBankMappingException;


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping fetchByServiceTransactionIndex_Last(Long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator);


    /**
     * Returns the service transactions bank mappings before and after the current service
     * transactions bank mapping in the ordered set where serviceTransactionIndex = &#63;
     * and companyId = &#63;.
     *
     * @param serviceTransactionBankIndex the primary key of the current service
     *            transactions bank mapping
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    public ServiceTransactionsBankMapping[] findByServiceTransactionIndex_PrevAndNext(long serviceTransactionBankIndex, Long serviceTransactionIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws NoSuchServiceTransactionsBankMappingException;


    /**
     * Removes all the service transactions bank mappings where serviceTransactionIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     */
    public void removeByServiceTransactionIndex(Long serviceTransactionIndex, long companyId);


    /**
     * Returns the number of service transactions bank mappings where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
     */
    public int countByServiceTransactionIndex(Long serviceTransactionIndex, long companyId);


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; or throws a
     * <code>NoSuchServiceTransactionsBankMappingException</code> if it could not be
     * found.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping findByBankInstanceIndex(Long bankInstanceIndex, long companyId)
            throws NoSuchServiceTransactionsBankMappingException;


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping fetchByBankInstanceIndex(Long bankInstanceIndex, long companyId);


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping fetchByBankInstanceIndex(Long bankInstanceIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the service transactions bank mapping that was removed
     */
    public ServiceTransactionsBankMapping removeByBankInstanceIndex(Long bankInstanceIndex, long companyId)
            throws NoSuchServiceTransactionsBankMappingException;


    /**
     * Returns the number of service transactions bank mappings where bankInstanceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
     */
    public int countByBankInstanceIndex(Long bankInstanceIndex, long companyId);


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServiceTransactionsBankMappingException</code> if it could not be
     * found.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping findByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId)
            throws NoSuchServiceTransactionsBankMappingException;


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping fetchByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId);


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping fetchByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId,
            boolean useFinderCache);


    /**
     * Removes the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the service transactions bank mapping that was removed
     */
    public ServiceTransactionsBankMapping removeByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId)
            throws NoSuchServiceTransactionsBankMappingException;


    /**
     * Returns the number of service transactions bank mappings where bankInstanceIndex =
     * &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
     */
    public int countByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId);


    /**
     * Returns all the service transactions bank mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findByCompanyId(long companyId);


    /**
     * Returns a range of all the service transactions bank mappings where companyId =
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of matching service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service transactions bank mappings where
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
     * include the default ORDER BY logic from
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator);


    /**
     * Returns an ordered range of all the service transactions bank mappings where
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
     * include the default ORDER BY logic from
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws NoSuchServiceTransactionsBankMappingException;


    /**
     * Returns the first service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator);


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws NoSuchServiceTransactionsBankMappingException;


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    public ServiceTransactionsBankMapping fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator);


    /**
     * Returns the service transactions bank mappings before and after the current service
     * transactions bank mapping in the ordered set where companyId = &#63;.
     *
     * @param serviceTransactionBankIndex the primary key of the current service
     *            transactions bank mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    public ServiceTransactionsBankMapping[] findByCompanyId_PrevAndNext(long serviceTransactionBankIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws NoSuchServiceTransactionsBankMappingException;


    /**
     * Removes all the service transactions bank mappings where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of service transactions bank mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the service transactions bank mapping in the entity cache if it is enabled.
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     */
    public void cacheResult(ServiceTransactionsBankMapping serviceTransactionsBankMapping);


    /**
     * Caches the service transactions bank mappings in the entity cache if it is enabled.
     *
     * @param serviceTransactionsBankMappings the service transactions bank mappings
     */
    public void cacheResult(java.util.List<ServiceTransactionsBankMapping> serviceTransactionsBankMappings);


    /**
     * Creates a new service transactions bank mapping with the primary key. Does not add
     * the service transactions bank mapping to the database.
     *
     * @param serviceTransactionBankIndex the primary key for the new service transactions
     *            bank mapping
     * @return the new service transactions bank mapping
     */
    public ServiceTransactionsBankMapping create(long serviceTransactionBankIndex);


    /**
     * Removes the service transactions bank mapping with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping that was removed
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    public ServiceTransactionsBankMapping remove(long serviceTransactionBankIndex) throws NoSuchServiceTransactionsBankMappingException;


    public ServiceTransactionsBankMapping updateImpl(ServiceTransactionsBankMapping serviceTransactionsBankMapping);


    /**
     * Returns the service transactions bank mapping with the primary key or throws a
     * <code>NoSuchServiceTransactionsBankMappingException</code> if it could not be
     * found.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    public ServiceTransactionsBankMapping findByPrimaryKey(long serviceTransactionBankIndex) throws NoSuchServiceTransactionsBankMappingException;


    /**
     * Returns the service transactions bank mapping with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping, or <code>null</code> if a service
     *         transactions bank mapping with the primary key could not be found
     */
    public ServiceTransactionsBankMapping fetchByPrimaryKey(long serviceTransactionBankIndex);


    /**
     * Returns all the service transactions bank mappings.
     *
     * @return the service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findAll();


    /**
     * Returns a range of all the service transactions bank mappings.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findAll(int start, int end);


    /**
     * Returns an ordered range of all the service transactions bank mappings.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator);


    /**
     * Returns an ordered range of all the service transactions bank mappings.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service transactions bank mappings
     */
    public java.util.List<ServiceTransactionsBankMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceTransactionsBankMapping> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the service transactions bank mappings from the database.
     */
    public void removeAll();


    /**
     * Returns the number of service transactions bank mappings.
     *
     * @return the number of service transactions bank mappings
     */
    public int countAll();
}