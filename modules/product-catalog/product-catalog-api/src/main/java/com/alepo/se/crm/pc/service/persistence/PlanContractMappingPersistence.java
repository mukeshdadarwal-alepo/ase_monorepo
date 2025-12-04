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

import com.alepo.se.crm.pc.exception.NoSuchPlanContractMappingException;
import com.alepo.se.crm.pc.model.PlanContractMapping;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the plan contract mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanContractMappingUtil
 * @generated
 */
@ProviderType
public interface PlanContractMappingPersistence extends BasePersistence<PlanContractMapping>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PlanContractMappingUtil} to access the plan contract mapping persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the plan contract mappings where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching plan contract mappings
     */
    public java.util.List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId);


    /**
     * Returns a range of all the plan contract mappings where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @return the range of matching plan contract mappings
     */
    public java.util.List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the plan contract mappings where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan contract mappings
     */
    public java.util.List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator);


    /**
     * Returns an ordered range of all the plan contract mappings where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan contract mappings
     */
    public java.util.List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    public PlanContractMapping findByPlanContracts_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator) throws NoSuchPlanContractMappingException;


    /**
     * Returns the first plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping, or <code>null</code> if a
     *         matching plan contract mapping could not be found
     */
    public PlanContractMapping fetchByPlanContracts_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator);


    /**
     * Returns the last plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    public PlanContractMapping findByPlanContracts_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator) throws NoSuchPlanContractMappingException;


    /**
     * Returns the last plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping, or <code>null</code> if a matching
     *         plan contract mapping could not be found
     */
    public PlanContractMapping fetchByPlanContracts_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator);


    /**
     * Returns the plan contract mappings before and after the current plan contract
     * mapping in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planContractMappingIndex the primary key of the current plan contract
     *            mapping
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan contract mapping
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    public PlanContractMapping[] findByPlanContracts_PrevAndNext(long planContractMappingIndex, long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator) throws NoSuchPlanContractMappingException;


    /**
     * Removes all the plan contract mappings where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public void removeByPlanContracts(long planIndex, long companyId);


    /**
     * Returns the number of plan contract mappings where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching plan contract mappings
     */
    public int countByPlanContracts(long planIndex, long companyId);


    /**
     * Returns all the plan contract mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plan contract mappings
     */
    public java.util.List<PlanContractMapping> findByCompanyId(long companyId);


    /**
     * Returns a range of all the plan contract mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @return the range of matching plan contract mappings
     */
    public java.util.List<PlanContractMapping> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the plan contract mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan contract mappings
     */
    public java.util.List<PlanContractMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator);


    /**
     * Returns an ordered range of all the plan contract mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan contract mappings
     */
    public java.util.List<PlanContractMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    public PlanContractMapping findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator) throws NoSuchPlanContractMappingException;


    /**
     * Returns the first plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping, or <code>null</code> if a
     *         matching plan contract mapping could not be found
     */
    public PlanContractMapping fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator);


    /**
     * Returns the last plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    public PlanContractMapping findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator) throws NoSuchPlanContractMappingException;


    /**
     * Returns the last plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping, or <code>null</code> if a matching
     *         plan contract mapping could not be found
     */
    public PlanContractMapping fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator);


    /**
     * Returns the plan contract mappings before and after the current plan contract
     * mapping in the ordered set where companyId = &#63;.
     *
     * @param planContractMappingIndex the primary key of the current plan contract
     *            mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan contract mapping
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    public PlanContractMapping[] findByCompanyId_PrevAndNext(long planContractMappingIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator) throws NoSuchPlanContractMappingException;


    /**
     * Removes all the plan contract mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of plan contract mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plan contract mappings
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the plan contract mapping in the entity cache if it is enabled.
     *
     * @param planContractMapping the plan contract mapping
     */
    public void cacheResult(PlanContractMapping planContractMapping);


    /**
     * Caches the plan contract mappings in the entity cache if it is enabled.
     *
     * @param planContractMappings the plan contract mappings
     */
    public void cacheResult(java.util.List<PlanContractMapping> planContractMappings);


    /**
     * Creates a new plan contract mapping with the primary key. Does not add the plan
     * contract mapping to the database.
     *
     * @param planContractMappingIndex the primary key for the new plan contract mapping
     * @return the new plan contract mapping
     */
    public PlanContractMapping create(long planContractMappingIndex);


    /**
     * Removes the plan contract mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping that was removed
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    public PlanContractMapping remove(long planContractMappingIndex) throws NoSuchPlanContractMappingException;


    public PlanContractMapping updateImpl(PlanContractMapping planContractMapping);


    /**
     * Returns the plan contract mapping with the primary key or throws a
     * <code>NoSuchPlanContractMappingException</code> if it could not be found.
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    public PlanContractMapping findByPrimaryKey(long planContractMappingIndex) throws NoSuchPlanContractMappingException;


    /**
     * Returns the plan contract mapping with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping, or <code>null</code> if a plan contract mapping
     *         with the primary key could not be found
     */
    public PlanContractMapping fetchByPrimaryKey(long planContractMappingIndex);


    /**
     * Returns all the plan contract mappings.
     *
     * @return the plan contract mappings
     */
    public java.util.List<PlanContractMapping> findAll();


    /**
     * Returns a range of all the plan contract mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @return the range of plan contract mappings
     */
    public java.util.List<PlanContractMapping> findAll(int start, int end);


    /**
     * Returns an ordered range of all the plan contract mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plan contract mappings
     */
    public java.util.List<PlanContractMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator);


    /**
     * Returns an ordered range of all the plan contract mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plan contract mappings
     */
    public java.util.List<PlanContractMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanContractMapping> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the plan contract mappings from the database.
     */
    public void removeAll();


    /**
     * Returns the number of plan contract mappings.
     *
     * @return the number of plan contract mappings
     */
    public int countAll();
}