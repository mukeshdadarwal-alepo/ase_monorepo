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
package com.alepo.se.crm.pc.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.exception.*;
import com.alepo.se.crm.pc.model.CreditTransferLimits;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for CreditTransferLimits. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferLimitsLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface CreditTransferLimitsLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.CreditTransferLimitsLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the credit transfer limits local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * CreditTransferLimitsLocalServiceUtil} if injection and service tracking are not
     * available.
     */

    /**
     * Adds the credit transfer limits to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferLimitsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferLimits the credit transfer limits
     * @return the credit transfer limits that was added
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public CreditTransferLimits addCreditTransferLimits(CreditTransferLimits creditTransferLimits) throws SystemException;


    /**
     * Creates a new credit transfer limits with the primary key. Does not add the credit
     * transfer limits to the database.
     *
     * @param creditTransferLimitIndex the primary key for the new credit transfer limits
     * @return the new credit transfer limits
     */
    @Transactional(enabled = false)
    public CreditTransferLimits createCreditTransferLimits(long creditTransferLimitIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Deletes the credit transfer limits from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferLimitsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferLimits the credit transfer limits
     * @return the credit transfer limits that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public CreditTransferLimits deleteCreditTransferLimits(CreditTransferLimits creditTransferLimits);


    /**
     * Deletes the credit transfer limits with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferLimitsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits that was removed
     * @throws PortalException if a credit transfer limits with the primary key could not
     *             be found
     */
    @Indexable(type = IndexableType.DELETE)
    public CreditTransferLimits deleteCreditTransferLimits(long creditTransferLimitIndex) throws PortalException;


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public CreditTransferLimits fetchCreditTransferLimits(long creditTransferLimitIndex);


    /**
     * Finds all CreditTransferLimits entities associated with a particular credit
     * transfer policy index. This method is used to retrieve all limit configurations for
     * a given policy.
     *
     * @param creditTransferPolicyIndex The credit transfer policy index to search for.
     * @return A list of CreditTransferLimits entities.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public List<CreditTransferLimits> findByCreditTransferPolicyIndex(long creditTransferPolicyIndex) throws PortalException, SystemException;


    /**
     * Retrieves a CreditTransferLimits entity based on a combination of credit transfer
     * policy index, limit type, and bank type index. This method is useful for obtaining
     * specific limit settings that apply to a particular policy at a given bank.
     *
     * @param creditTransferPolicyIndex The index of the credit transfer policy.
     * @param limitType The type of limit to retrieve (e.g., daily, monthly).
     * @param bankTypeIndex The index of the bank type.
     * @return The CreditTransferLimits entity matching the criteria, or null if not
     *         found. @AIGeneratedComment.
     */
    public CreditTransferLimits findByPolicyLimitypeAndBank(long creditTransferPolicyIndex, int limitType, long bankTypeIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Returns the credit transfer limits with the primary key.
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits
     * @throws PortalException if a credit transfer limits with the primary key could not
     *             be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public CreditTransferLimits getCreditTransferLimits(long creditTransferLimitIndex) throws PortalException;


    /**
     * Returns a range of all the credit transfer limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @return the range of credit transfer limitses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<CreditTransferLimits> getCreditTransferLimitses(int start, int end);


    /**
     * Returns the number of credit transfer limitses.
     *
     * @return the number of credit transfer limitses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getCreditTransferLimitsesCount();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Updates the credit transfer limits in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferLimitsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferLimits the credit transfer limits
     * @return the credit transfer limits that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public CreditTransferLimits updateCreditTransferLimits(CreditTransferLimits creditTransferLimits);
}