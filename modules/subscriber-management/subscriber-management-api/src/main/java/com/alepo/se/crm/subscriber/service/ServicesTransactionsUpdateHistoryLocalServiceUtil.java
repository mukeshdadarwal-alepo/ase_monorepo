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

import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ServicesTransactionsUpdateHistory. This utility
 * wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.ServicesTransactionsUpdateHistoryLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsUpdateHistoryLocalService
 * @generated
 */
public class ServicesTransactionsUpdateHistoryLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * ServicesTransactionsUpdateHistoryLocalServiceImpl</code> and rerun ServiceBuilder
     * to regenerate this class.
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
    public static ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory(
            ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory) throws SystemException
    {
        return getService().addServicesTransactionsUpdateHistory(servicesTransactionsUpdateHistory);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new services transactions update history with the primary key. Does not
     * add the services transactions update history to the database.
     *
     * @param historyIndex the primary key for the new services transactions update
     *            history
     * @return the new services transactions update history
     */
    public static ServicesTransactionsUpdateHistory createServicesTransactionsUpdateHistory(long historyIndex)
    {
        return getService().createServicesTransactionsUpdateHistory(historyIndex);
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
    public static com.alepo.se.crm.subscriber.model.ServicesTransactions createServicesTransactionsUpdateHistory(
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
    {
        return getService().createServicesTransactionsUpdateHistory(transaction);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static ServicesTransactionsUpdateHistory deleteServicesTransactionsUpdateHistory(long historyIndex) throws PortalException
    {
        return getService().deleteServicesTransactionsUpdateHistory(historyIndex);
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
    public static ServicesTransactionsUpdateHistory deleteServicesTransactionsUpdateHistory(
            ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        return getService().deleteServicesTransactionsUpdateHistory(servicesTransactionsUpdateHistory);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsUpdateHistoryModelImpl</code>.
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


    public static ServicesTransactionsUpdateHistory fetchServicesTransactionsUpdateHistory(long historyIndex)
    {
        return getService().fetchServicesTransactionsUpdateHistory(historyIndex);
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
    public static List<ServicesTransactionsUpdateHistory> getServicesTransactionsUpdateHistories(int start, int end)
    {
        return getService().getServicesTransactionsUpdateHistories(start, end);
    }


    /**
     * Returns the number of services transactions update histories.
     *
     * @return the number of services transactions update histories
     */
    public static int getServicesTransactionsUpdateHistoriesCount()
    {
        return getService().getServicesTransactionsUpdateHistoriesCount();
    }


    /**
     * Returns the services transactions update history with the primary key.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history
     * @throws PortalException if a services transactions update history with the primary
     *             key could not be found
     */
    public static ServicesTransactionsUpdateHistory getServicesTransactionsUpdateHistory(long historyIndex) throws PortalException
    {
        return getService().getServicesTransactionsUpdateHistory(historyIndex);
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
    public static ServicesTransactionsUpdateHistory getTransactionHistoryFromDB(
            ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory) throws SystemException
    {
        return getService().getTransactionHistoryFromDB(addServicesTransactionsUpdateHistory);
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
    public static ServicesTransactionsUpdateHistory updateServicesTransactionsUpdateHistory(
            ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        return getService().updateServicesTransactionsUpdateHistory(servicesTransactionsUpdateHistory);
    }


    public static ServicesTransactionsUpdateHistoryLocalService getService()
    {
        return _service;
    }

    private static volatile ServicesTransactionsUpdateHistoryLocalService _service;
}