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
package com.alepo.se.administrator.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link TransactionHandlerLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TransactionHandlerLocalService
 * @generated
 */
public class TransactionHandlerLocalServiceWrapper implements ServiceWrapper<TransactionHandlerLocalService>, TransactionHandlerLocalService
{

    public TransactionHandlerLocalServiceWrapper(TransactionHandlerLocalService transactionHandlerLocalService)
    {
        _transactionHandlerLocalService = transactionHandlerLocalService;
    }


    /**
     * Adds the transaction handler to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TransactionHandlerLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param transactionHandler the transaction handler
     * @return the transaction handler that was added
     */
    @Override
    public com.alepo.se.administrator.model.TransactionHandler addTransactionHandler(
            com.alepo.se.administrator.model.TransactionHandler transactionHandler)
    {
        return _transactionHandlerLocalService.addTransactionHandler(transactionHandler);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _transactionHandlerLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new transaction handler with the primary key. Does not add the
     * transaction handler to the database.
     *
     * @param queryId the primary key for the new transaction handler
     * @return the new transaction handler
     */
    @Override
    public com.alepo.se.administrator.model.TransactionHandler createTransactionHandler(long queryId)
    {
        return _transactionHandlerLocalService.createTransactionHandler(queryId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _transactionHandlerLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the transaction handler with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TransactionHandlerLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler that was removed
     * @throws PortalException if a transaction handler with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.TransactionHandler deleteTransactionHandler(long queryId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _transactionHandlerLocalService.deleteTransactionHandler(queryId);
    }


    /**
     * Deletes the transaction handler from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TransactionHandlerLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param transactionHandler the transaction handler
     * @return the transaction handler that was removed
     */
    @Override
    public com.alepo.se.administrator.model.TransactionHandler deleteTransactionHandler(
            com.alepo.se.administrator.model.TransactionHandler transactionHandler)
    {
        return _transactionHandlerLocalService.deleteTransactionHandler(transactionHandler);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _transactionHandlerLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _transactionHandlerLocalService.dynamicQuery();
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
        return _transactionHandlerLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.TransactionHandlerModelImpl</code>.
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
        return _transactionHandlerLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.TransactionHandlerModelImpl</code>.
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
        return _transactionHandlerLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _transactionHandlerLocalService.dynamicQueryCount(dynamicQuery);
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
        return _transactionHandlerLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.TransactionHandler fetchTransactionHandler(long queryId)
    {
        return _transactionHandlerLocalService.fetchTransactionHandler(queryId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _transactionHandlerLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _transactionHandlerLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _transactionHandlerLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _transactionHandlerLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves the current session associated with the transaction handler. This session
     * is used to interact with the persistent store (e.g., database). If no session is
     * available, a new one is created.
     *
     * @return The current session object. @AIGeneratedComment.
     */
    @Override
    public com.liferay.portal.kernel.dao.orm.Session getSession()
    {
        return _transactionHandlerLocalService.getSession();
    }


    /**
     * Returns the transaction handler with the primary key.
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler
     * @throws PortalException if a transaction handler with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.TransactionHandler getTransactionHandler(long queryId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _transactionHandlerLocalService.getTransactionHandler(queryId);
    }


    /**
     * Returns a range of all the transaction handlers.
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
     * <code>com.alepo.se.administrator.model.impl.TransactionHandlerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of transaction handlers
     * @param end the upper bound of the range of transaction handlers (not inclusive)
     * @return the range of transaction handlers
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.TransactionHandler> getTransactionHandlers(int start, int end)
    {
        return _transactionHandlerLocalService.getTransactionHandlers(start, end);
    }


    /**
     * Returns the number of transaction handlers.
     *
     * @return the number of transaction handlers
     */
    @Override
    public int getTransactionHandlersCount()
    {
        return _transactionHandlerLocalService.getTransactionHandlersCount();
    }


    /**
     * Processes the given transaction commit handler object. This method is responsible
     * for executing the business logic associated with the transaction commit. It may
     * involve committing a transaction, performing cleanup, or triggering further actions
     * based on the transaction's outcome.
     *
     * @param handlerObject The transaction commit handler value object containing the
     *            necessary data to process the transaction. @AIGeneratedComment.
     */
    @Override
    public void process(com.alepo.se.administrator.pojo.TransactionCommitHandlerVO handlerObject)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.custom.exception.ErrorCodeProcessorException,
            com.alepo.se.administrator.custom.exception.TransactionCommitExeception
    {
        _transactionHandlerLocalService.process(handlerObject);
    }


    /**
     * Updates the transaction handler in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TransactionHandlerLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param transactionHandler the transaction handler
     * @return the transaction handler that was updated
     */
    @Override
    public com.alepo.se.administrator.model.TransactionHandler updateTransactionHandler(
            com.alepo.se.administrator.model.TransactionHandler transactionHandler)
    {
        return _transactionHandlerLocalService.updateTransactionHandler(transactionHandler);
    }


    @Override
    public TransactionHandlerLocalService getWrappedService()
    {
        return _transactionHandlerLocalService;
    }


    @Override
    public void setWrappedService(TransactionHandlerLocalService transactionHandlerLocalService)
    {
        _transactionHandlerLocalService = transactionHandlerLocalService;
    }

    private TransactionHandlerLocalService _transactionHandlerLocalService;
}