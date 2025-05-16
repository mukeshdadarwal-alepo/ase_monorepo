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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ServicesTransactionsUpdateHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsUpdateHistoryLocalService
 * @generated
 */
public class ServicesTransactionsUpdateHistoryLocalServiceWrapper
        implements
            ServicesTransactionsUpdateHistoryLocalService,
            ServiceWrapper<ServicesTransactionsUpdateHistoryLocalService>
{

    public ServicesTransactionsUpdateHistoryLocalServiceWrapper(
            ServicesTransactionsUpdateHistoryLocalService servicesTransactionsUpdateHistoryLocalService)
    {
        _servicesTransactionsUpdateHistoryLocalService = servicesTransactionsUpdateHistoryLocalService;
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory(
            com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsUpdateHistoryLocalService.addServicesTransactionsUpdateHistory(servicesTransactionsUpdateHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesTransactionsUpdateHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new services transactions update history with the primary key. Does not
     * add the services transactions update history to the database.
     *
     * @param historyIndex the primary key for the new services transactions update
     *            history
     * @return the new services transactions update history
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory createServicesTransactionsUpdateHistory(long historyIndex)
    {
        return _servicesTransactionsUpdateHistoryLocalService.createServicesTransactionsUpdateHistory(historyIndex);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions createServicesTransactionsUpdateHistory(
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
    {
        return _servicesTransactionsUpdateHistoryLocalService.createServicesTransactionsUpdateHistory(transaction);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesTransactionsUpdateHistoryLocalService.deletePersistedModel(persistedModel);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory deleteServicesTransactionsUpdateHistory(long historyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesTransactionsUpdateHistoryLocalService.deleteServicesTransactionsUpdateHistory(historyIndex);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory deleteServicesTransactionsUpdateHistory(
            com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        return _servicesTransactionsUpdateHistoryLocalService.deleteServicesTransactionsUpdateHistory(servicesTransactionsUpdateHistory);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _servicesTransactionsUpdateHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _servicesTransactionsUpdateHistoryLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _servicesTransactionsUpdateHistoryLocalService.dynamicQuery(dynamicQuery);
    }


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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _servicesTransactionsUpdateHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
    }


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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _servicesTransactionsUpdateHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _servicesTransactionsUpdateHistoryLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _servicesTransactionsUpdateHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory fetchServicesTransactionsUpdateHistory(long historyIndex)
    {
        return _servicesTransactionsUpdateHistoryLocalService.fetchServicesTransactionsUpdateHistory(historyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _servicesTransactionsUpdateHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _servicesTransactionsUpdateHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _servicesTransactionsUpdateHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesTransactionsUpdateHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory> getServicesTransactionsUpdateHistories(int start,
            int end)
    {
        return _servicesTransactionsUpdateHistoryLocalService.getServicesTransactionsUpdateHistories(start, end);
    }


    /**
     * Returns the number of services transactions update histories.
     *
     * @return the number of services transactions update histories
     */
    @Override
    public int getServicesTransactionsUpdateHistoriesCount()
    {
        return _servicesTransactionsUpdateHistoryLocalService.getServicesTransactionsUpdateHistoriesCount();
    }


    /**
     * Returns the services transactions update history with the primary key.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history
     * @throws PortalException if a services transactions update history with the primary
     *             key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory getServicesTransactionsUpdateHistory(long historyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesTransactionsUpdateHistoryLocalService.getServicesTransactionsUpdateHistory(historyIndex);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory getTransactionHistoryFromDB(
            com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsUpdateHistoryLocalService.getTransactionHistoryFromDB(addServicesTransactionsUpdateHistory);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory updateServicesTransactionsUpdateHistory(
            com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        return _servicesTransactionsUpdateHistoryLocalService.updateServicesTransactionsUpdateHistory(servicesTransactionsUpdateHistory);
    }


    @Override
    public ServicesTransactionsUpdateHistoryLocalService getWrappedService()
    {
        return _servicesTransactionsUpdateHistoryLocalService;
    }


    @Override
    public void setWrappedService(ServicesTransactionsUpdateHistoryLocalService servicesTransactionsUpdateHistoryLocalService)
    {
        _servicesTransactionsUpdateHistoryLocalService = servicesTransactionsUpdateHistoryLocalService;
    }

    private ServicesTransactionsUpdateHistoryLocalService _servicesTransactionsUpdateHistoryLocalService;
}