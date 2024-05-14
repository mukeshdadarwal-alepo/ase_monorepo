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
package com.alepo.se.crm.inventory.service;

import com.alepo.se.crm.inventory.model.StockTransferNoteDetail;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for StockTransferNoteDetail. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.impl.StockTransferNoteDetailLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferNoteDetailLocalService
 * @generated
 */
public class StockTransferNoteDetailLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.inventory.service.impl.
     * StockTransferNoteDetailLocalServiceImpl</code> and rerun ServiceBuilder to
     * regenerate this class.
     */
    /**
     * Adds the stock transfer note detail to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferNoteDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferNoteDetail the stock transfer note detail
     * @return the stock transfer note detail that was added
     */
    public static StockTransferNoteDetail addStockTransferNoteDetail(StockTransferNoteDetail stockTransferNoteDetail)
    {
        return getService().addStockTransferNoteDetail(stockTransferNoteDetail);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new stock transfer note detail with the primary key. Does not add the
     * stock transfer note detail to the database.
     *
     * @param stockTransferNoteDetailIndex the primary key for the new stock transfer note
     *            detail
     * @return the new stock transfer note detail
     */
    public static StockTransferNoteDetail createStockTransferNoteDetail(long stockTransferNoteDetailIndex)
    {
        return getService().createStockTransferNoteDetail(stockTransferNoteDetailIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the stock transfer note detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferNoteDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferNoteDetailIndex the primary key of the stock transfer note
     *            detail
     * @return the stock transfer note detail that was removed
     * @throws PortalException if a stock transfer note detail with the primary key could
     *             not be found
     */
    public static StockTransferNoteDetail deleteStockTransferNoteDetail(long stockTransferNoteDetailIndex) throws PortalException
    {
        return getService().deleteStockTransferNoteDetail(stockTransferNoteDetailIndex);
    }


    /**
     * Deletes the stock transfer note detail from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferNoteDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferNoteDetail the stock transfer note detail
     * @return the stock transfer note detail that was removed
     */
    public static StockTransferNoteDetail deleteStockTransferNoteDetail(StockTransferNoteDetail stockTransferNoteDetail)
    {
        return getService().deleteStockTransferNoteDetail(stockTransferNoteDetail);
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferNoteDetailModelImpl</code>.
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferNoteDetailModelImpl</code>.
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


    public static StockTransferNoteDetail fetchStockTransferNoteDetail(long stockTransferNoteDetailIndex)
    {
        return getService().fetchStockTransferNoteDetail(stockTransferNoteDetailIndex);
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
     * Returns the stock transfer note detail with the primary key.
     *
     * @param stockTransferNoteDetailIndex the primary key of the stock transfer note
     *            detail
     * @return the stock transfer note detail
     * @throws PortalException if a stock transfer note detail with the primary key could
     *             not be found
     */
    public static StockTransferNoteDetail getStockTransferNoteDetail(long stockTransferNoteDetailIndex) throws PortalException
    {
        return getService().getStockTransferNoteDetail(stockTransferNoteDetailIndex);
    }


    /**
     * Returns a range of all the stock transfer note details.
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferNoteDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer note details
     * @param end the upper bound of the range of stock transfer note details (not
     *            inclusive)
     * @return the range of stock transfer note details
     */
    public static List<StockTransferNoteDetail> getStockTransferNoteDetails(int start, int end)
    {
        return getService().getStockTransferNoteDetails(start, end);
    }


    /**
     * Returns the number of stock transfer note details.
     *
     * @return the number of stock transfer note details
     */
    public static int getStockTransferNoteDetailsCount()
    {
        return getService().getStockTransferNoteDetailsCount();
    }


    /**
     * Updates the stock transfer note detail in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferNoteDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferNoteDetail the stock transfer note detail
     * @return the stock transfer note detail that was updated
     */
    public static StockTransferNoteDetail updateStockTransferNoteDetail(StockTransferNoteDetail stockTransferNoteDetail)
    {
        return getService().updateStockTransferNoteDetail(stockTransferNoteDetail);
    }


    public static StockTransferNoteDetailLocalService getService()
    {
        return _service;
    }

    private static volatile StockTransferNoteDetailLocalService _service;
}