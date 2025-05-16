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
package com.alepo.se.crm.subscriber.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;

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
 * Provides the local service interface for ServicesTransactionsUpdateHistory. Methods of
 * this service will not have security checks based on the propagated JAAS credentials
 * because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsUpdateHistoryLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface ServicesTransactionsUpdateHistoryLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * ServicesTransactionsUpdateHistoryLocalServiceImpl</code> and rerun ServiceBuilder
     * to automatically copy the method declarations to this interface. Consume the
     * services transactions update history local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * ServicesTransactionsUpdateHistoryLocalServiceUtil} if injection and service
     * tracking are not available.
     */
    /**
     * Adds the services transactions update history to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect
     * ServicesTransactionsUpdateHistoryLocalServiceImpl for overloaded versions of the
     * method. If provided, use these entry points to the API, as the implementation logic
     * may require the additional parameters defined there.
     * </p>
     *
     * @param servicesTransactionsUpdateHistory the services transactions update history
     * @return the services transactions update history that was added
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
            throws SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new services transactions update history with the primary key. Does not
     * add the services transactions update history to the database.
     *
     * @param historyIndex the primary key for the new services transactions update
     *            history
     * @return the new services transactions update history
     */
    @Transactional(enabled = false)
    public ServicesTransactionsUpdateHistory createServicesTransactionsUpdateHistory(long historyIndex);


    /**
     * Creates a new ServicesTransactions entry that represents an update history for a
     * service transaction. This method takes an existing transaction object, records its
     * update history, and saves it to the database.
     *
     * @param transaction The ServicesTransactions object to record the update history
     *            for.
     * @return The newly created ServicesTransactions object that contains the update
     *         history. @AIGeneratedComment.
     */
    public ServicesTransactions createServicesTransactionsUpdateHistory(ServicesTransactions transaction);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the services transactions update history with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect
     * ServicesTransactionsUpdateHistoryLocalServiceImpl for overloaded versions of the
     * method. If provided, use these entry points to the API, as the implementation logic
     * may require the additional parameters defined there.
     * </p>
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history that was removed
     * @throws PortalException if a services transactions update history with the primary
     *             key could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public ServicesTransactionsUpdateHistory deleteServicesTransactionsUpdateHistory(long historyIndex) throws PortalException;


    /**
     * Deletes the services transactions update history from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect
     * ServicesTransactionsUpdateHistoryLocalServiceImpl for overloaded versions of the
     * method. If provided, use these entry points to the API, as the implementation logic
     * may require the additional parameters defined there.
     * </p>
     *
     * @param servicesTransactionsUpdateHistory the services transactions update history
     * @return the services transactions update history that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public ServicesTransactionsUpdateHistory deleteServicesTransactionsUpdateHistory(
            ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory);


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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsUpdateHistoryModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsUpdateHistoryModelImpl</code>.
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
    public ServicesTransactionsUpdateHistory fetchServicesTransactionsUpdateHistory(long historyIndex);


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
     * Returns a range of all the services transactions update histories.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @return the range of services transactions update histories
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactionsUpdateHistory> getServicesTransactionsUpdateHistories(int start, int end);


    /**
     * Returns the number of services transactions update histories.
     *
     * @return the number of services transactions update histories
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getServicesTransactionsUpdateHistoriesCount();


    /**
     * Returns the services transactions update history with the primary key.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history
     * @throws PortalException if a services transactions update history with the primary
     *             key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServicesTransactionsUpdateHistory getServicesTransactionsUpdateHistory(long historyIndex) throws PortalException;


    /**
     * Retrieves a ServicesTransactionsUpdateHistory record from the database. This method
     * fetches the transaction history associated with a given
     * ServicesTransactionsUpdateHistory object.
     *
     * @param addServicesTransactionsUpdateHistory The ServicesTransactionsUpdateHistory
     *            object used to query the database.
     * @return The corresponding ServicesTransactionsUpdateHistory object from the
     *         database if found, otherwise null. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServicesTransactionsUpdateHistory getTransactionHistoryFromDB(ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory)
            throws SystemException;


    /**
     * Updates the services transactions update history in the database or adds it if it
     * does not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect
     * ServicesTransactionsUpdateHistoryLocalServiceImpl for overloaded versions of the
     * method. If provided, use these entry points to the API, as the implementation logic
     * may require the additional parameters defined there.
     * </p>
     *
     * @param servicesTransactionsUpdateHistory the services transactions update history
     * @return the services transactions update history that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public ServicesTransactionsUpdateHistory updateServicesTransactionsUpdateHistory(
            ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory);
}