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

import com.alepo.se.administrator.model.TransactionHandler;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for TransactionHandler. This utility wraps
 * <code>com.alepo.se.administrator.service.impl.TransactionHandlerLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TransactionHandlerLocalService
 * @generated
 */
public class TransactionHandlerLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.administrator.service.impl.TransactionHandlerLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static TransactionHandler addTransactionHandler(TransactionHandler transactionHandler)
    {
        return getService().addTransactionHandler(transactionHandler);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new transaction handler with the primary key. Does not add the
     * transaction handler to the database.
     *
     * @param queryId the primary key for the new transaction handler
     * @return the new transaction handler
     */
    public static TransactionHandler createTransactionHandler(long queryId)
    {
        return getService().createTransactionHandler(queryId);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static TransactionHandler deleteTransactionHandler(long queryId) throws PortalException
    {
        return getService().deleteTransactionHandler(queryId);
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
    public static TransactionHandler deleteTransactionHandler(TransactionHandler transactionHandler)
    {
        return getService().deleteTransactionHandler(transactionHandler);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static TransactionHandler fetchTransactionHandler(long queryId)
    {
        return getService().fetchTransactionHandler(queryId);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves the current session associated with the transaction handler. This session
     * is used to interact with the persistent store (e.g., database). If no session is
     * available, a new one is created.
     *
     * @return The current session object. @AIGeneratedComment.
     */
    public static com.liferay.portal.kernel.dao.orm.Session getSession()
    {
        return getService().getSession();
    }


    /**
     * Returns the transaction handler with the primary key.
     *
     * @param queryId the primary key of the transaction handler
     * @return the transaction handler
     * @throws PortalException if a transaction handler with the primary key could not be
     *             found
     */
    public static TransactionHandler getTransactionHandler(long queryId) throws PortalException
    {
        return getService().getTransactionHandler(queryId);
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
    public static List<TransactionHandler> getTransactionHandlers(int start, int end)
    {
        return getService().getTransactionHandlers(start, end);
    }


    /**
     * Returns the number of transaction handlers.
     *
     * @return the number of transaction handlers
     */
    public static int getTransactionHandlersCount()
    {
        return getService().getTransactionHandlersCount();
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
    public static void process(com.alepo.se.administrator.pojo.TransactionCommitHandlerVO handlerObject)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.custom.exception.ErrorCodeProcessorException,
            com.alepo.se.administrator.custom.exception.TransactionCommitExeception
    {
        getService().process(handlerObject);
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
    public static TransactionHandler updateTransactionHandler(TransactionHandler transactionHandler)
    {
        return getService().updateTransactionHandler(transactionHandler);
    }


    public static TransactionHandlerLocalService getService()
    {
        return _service;
    }

    private static volatile TransactionHandlerLocalService _service;
}