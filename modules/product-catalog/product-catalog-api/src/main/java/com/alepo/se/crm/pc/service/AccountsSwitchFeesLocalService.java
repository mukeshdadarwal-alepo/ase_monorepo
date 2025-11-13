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
import com.alepo.se.crm.pc.model.AccountsSwitchFees;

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
import java.util.Map;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for AccountsSwitchFees. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see AccountsSwitchFeesLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface AccountsSwitchFeesLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.AccountsSwitchFeesLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the accounts switch fees local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * AccountsSwitchFeesLocalServiceUtil} if injection and service tracking are not
     * available.
     */

    /**
     * Adds the accounts switch fees to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFees the accounts switch fees
     * @return the accounts switch fees that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public AccountsSwitchFees addAccountsSwitchFees(AccountsSwitchFees accountsSwitchFees);


    /**
     * Creates a new accounts switch fees with the primary key. Does not add the accounts
     * switch fees to the database.
     *
     * @param accountsSwitchFeesIndex the primary key for the new accounts switch fees
     * @return the new accounts switch fees
     */
    @Transactional(enabled = false)
    public AccountsSwitchFees createAccountsSwitchFees(long accountsSwitchFeesIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Deletes the accounts switch fees from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFees the accounts switch fees
     * @return the accounts switch fees that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public AccountsSwitchFees deleteAccountsSwitchFees(AccountsSwitchFees accountsSwitchFees);


    /**
     * Deletes the accounts switch fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees that was removed
     * @throws PortalException if a accounts switch fees with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    public AccountsSwitchFees deleteAccountsSwitchFees(long accountsSwitchFeesIndex) throws PortalException;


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
     * <code>com.alepo.se.crm.pc.model.impl.AccountsSwitchFeesModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.AccountsSwitchFeesModelImpl</code>.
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
    public AccountsSwitchFees fetchAccountsSwitchFees(long accountsSwitchFeesIndex);


    /**
     * Returns the accounts switch fees with the primary key.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees
     * @throws PortalException if a accounts switch fees with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public AccountsSwitchFees getAccountsSwitchFees(long accountsSwitchFeesIndex) throws PortalException;


    /**
     * Returns a range of all the accounts switch feeses.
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
     * <code>com.alepo.se.crm.pc.model.impl.AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @return the range of accounts switch feeses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<AccountsSwitchFees> getAccountsSwitchFeeses(int start, int end);


    /**
     * Returns the number of accounts switch feeses.
     *
     * @return the number of accounts switch feeses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getAccountsSwitchFeesesCount();


    /**
     * Retrieves a list of fees associated with account switching for multiple scenarios.
     * This method compiles fees for different operation codes or conditions based on the
     * provided context, source and destination product indices.
     *
     * @param ctxMap The context map containing additional information required for fee
     *            calculation.
     * @param productIndex The index of the source product.
     * @param destProductIndex The index of the destination product.
     * @param operationCode The operation code that may affect the fee calculation.
     * @return A list of AccountsSwitchFees objects, each representing fees for a
     *         potential account switch scenario. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<AccountsSwitchFees> getAccountsSwitchFeess(Map<String, Object> ctxMap, int productIndex, int destProductIndex, String operationCode)
            throws SystemException;


    /**
     * Retrieves the fee associated with switching accounts from one product to another.
     * The method uses context information, source and destination product indices, and an
     * operation code to determine the appropriate switching fee.
     *
     * @param ctxMap The context map containing additional information required for fee
     *            calculation.
     * @param productIndex The index of the source product.
     * @param destProductIndex The index of the destination product.
     * @param OperationCode The operation code representing the type of account switch.
     * @return AccountsSwitchFees object representing the calculated fee for the account
     *         switch. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public AccountsSwitchFees getAccountSwithingFee(Map<String, Object> ctxMap, int productIndex, int destProductIndex, String OperationCode)
            throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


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
     * Updates the accounts switch fees in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFees the accounts switch fees
     * @return the accounts switch fees that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public AccountsSwitchFees updateAccountsSwitchFees(AccountsSwitchFees accountsSwitchFees);
}