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

import com.alepo.se.crm.subscriber.model.RecurringGiftTransfer;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for RecurringGiftTransfer. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.RecurringGiftTransferLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see RecurringGiftTransferLocalService
 * @generated
 */
public class RecurringGiftTransferLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * RecurringGiftTransferLocalServiceImpl</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    /**
     * Adds the recurring gift transfer to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RecurringGiftTransferLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recurringGiftTransfer the recurring gift transfer
     * @return the recurring gift transfer that was added
     */
    public static RecurringGiftTransfer addRecurringGiftTransfer(RecurringGiftTransfer recurringGiftTransfer)
    {
        return getService().addRecurringGiftTransfer(recurringGiftTransfer);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new recurring gift transfer with the primary key. Does not add the
     * recurring gift transfer to the database.
     *
     * @param recurringGiftTransferIndex the primary key for the new recurring gift
     *            transfer
     * @return the new recurring gift transfer
     */
    public static RecurringGiftTransfer createRecurringGiftTransfer(long recurringGiftTransferIndex)
    {
        return getService().createRecurringGiftTransfer(recurringGiftTransferIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the recurring gift transfer with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RecurringGiftTransferLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer that was removed
     * @throws PortalException if a recurring gift transfer with the primary key could not
     *             be found
     */
    public static RecurringGiftTransfer deleteRecurringGiftTransfer(long recurringGiftTransferIndex) throws PortalException
    {
        return getService().deleteRecurringGiftTransfer(recurringGiftTransferIndex);
    }


    /**
     * Deletes the recurring gift transfer from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RecurringGiftTransferLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recurringGiftTransfer the recurring gift transfer
     * @return the recurring gift transfer that was removed
     */
    public static RecurringGiftTransfer deleteRecurringGiftTransfer(RecurringGiftTransfer recurringGiftTransfer)
    {
        return getService().deleteRecurringGiftTransfer(recurringGiftTransfer);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RecurringGiftTransferModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RecurringGiftTransferModelImpl</code>.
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


    public static RecurringGiftTransfer fetchRecurringGiftTransfer(long recurringGiftTransferIndex)
    {
        return getService().fetchRecurringGiftTransfer(recurringGiftTransferIndex);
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
     * Returns the recurring gift transfer with the primary key.
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer
     * @throws PortalException if a recurring gift transfer with the primary key could not
     *             be found
     */
    public static RecurringGiftTransfer getRecurringGiftTransfer(long recurringGiftTransferIndex) throws PortalException
    {
        return getService().getRecurringGiftTransfer(recurringGiftTransferIndex);
    }


    /**
     * Returns a range of all the recurring gift transfers.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of recurring gift transfers
     */
    public static List<RecurringGiftTransfer> getRecurringGiftTransfers(int start, int end)
    {
        return getService().getRecurringGiftTransfers(start, end);
    }


    /**
     * Returns the number of recurring gift transfers.
     *
     * @return the number of recurring gift transfers
     */
    public static int getRecurringGiftTransfersCount()
    {
        return getService().getRecurringGiftTransfersCount();
    }


    /**
     * Updates the recurring gift transfer in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RecurringGiftTransferLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recurringGiftTransfer the recurring gift transfer
     * @return the recurring gift transfer that was updated
     */
    public static RecurringGiftTransfer updateRecurringGiftTransfer(RecurringGiftTransfer recurringGiftTransfer)
    {
        return getService().updateRecurringGiftTransfer(recurringGiftTransfer);
    }


    public static RecurringGiftTransferLocalService getService()
    {
        return _service;
    }

    private static volatile RecurringGiftTransferLocalService _service;
}