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
package com.alepo.se.crm.rc.service;

import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.model.BankTypes;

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
 * Provides the local service interface for BankTypes. Methods of this service will not
 * have security checks based on the propagated JAAS credentials because this service can
 * only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BankTypesLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public interface BankTypesLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.rc.service.impl.BankTypesLocalServiceImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     * Consume the bank types local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * BankTypesLocalServiceUtil} if injection and service tracking are not available.
     */
    /**
     * Activates the banks.
     *
     * @param bankIndex the bank index
     * @return Delegate Response
     * @throws SystemException the system exception
     */
    public boolean activateBanks(String bankIndex) throws SystemException;


    /**
     * Adds the bank types to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypes the bank types
     * @return the bank types that was added
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public BankTypes addBankTypes(BankTypes bankTypes) throws SystemException;


    /**
     * Creates a new bank types with the primary key. Does not add the bank types to the
     * database.
     *
     * @param bankTypeIndex the primary key for the new bank types
     * @return the new bank types
     */
    @Transactional(enabled = false)
    public BankTypes createBankTypes(long bankTypeIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Checks the association of bank with Discount Policy, Rate Plan, Service Option and
     * Credit Transfer Policy. If bank is not associated with any of these, it will not
     * de-activate the bank.
     *
     * @param bankIndex the bank index
     * @return Delegate Response
     * @throws SystemException the system exception
     */
    public boolean deActivateBanks(String bankIndex) throws SystemException;


    /**
     * Deletes the bank types from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypes the bank types
     * @return the bank types that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public BankTypes deleteBankTypes(BankTypes bankTypes);


    /**
     * Deletes the bank types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types that was removed
     * @throws PortalException if a bank types with the primary key could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public BankTypes deleteBankTypes(long bankTypeIndex) throws PortalException;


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
     * <code>com.alepo.se.crm.rc.model.impl.BankTypesModelImpl</code>.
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
     * <code>com.alepo.se.crm.rc.model.impl.BankTypesModelImpl</code>.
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
    public BankTypes fetchBankTypes(long bankTypeIndex);


    public List<BankTypes> findByBankTypesByCategory(int bankCategory) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Returns the list of active banks.
     *
     * @return the active banks
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankTypes> getActiveBanks() throws SystemException;


    /**
     * Returns the bank category index based on bank type.
     *
     * @param bankTypeIndex the bank type index
     * @return bank category index
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getBankCategory(Long bankTypeIndex) throws PortalException, SystemException;


    /**
     * Returns the bank object via bank name. If no such bank exists, return null.
     *
     * @param bankName the bank name
     * @return the bank type
     * @throws NoSuchBankTypesException the no such bank types exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankTypes getBankType(String bankName) throws NoSuchBankTypesException, SystemException;


    /**
     * Returns the bank types with the primary key.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types
     * @throws PortalException if a bank types with the primary key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankTypes getBankTypes(long bankTypeIndex) throws PortalException;


    /**
     * Returns a range of all the bank typeses.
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
     * <code>com.alepo.se.crm.rc.model.impl.BankTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of bank typeses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankTypes> getBankTypeses(int start, int end);


    /**
     * Returns the number of bank typeses.
     *
     * @return the number of bank typeses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getBankTypesesCount();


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
     * Checks whether the bank type contains bank category or not.
     *
     * @param bankIndex the bank index
     * @param bankCategory the bank category
     * @return true or false
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean iskBankTypeHasCategory(long bankIndex, int bankCategory) throws PortalException, SystemException;


    /**
     * Updates the bank types in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypes the bank types
     * @return the bank types that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public BankTypes updateBankTypes(BankTypes bankTypes);
}