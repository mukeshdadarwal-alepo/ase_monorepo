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

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link AirtimeTransferHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeTransferHistoryLocalService
 * @generated
 */
public class AirtimeTransferHistoryLocalServiceWrapper
        implements
            AirtimeTransferHistoryLocalService,
            ServiceWrapper<AirtimeTransferHistoryLocalService>
{

    public AirtimeTransferHistoryLocalServiceWrapper(AirtimeTransferHistoryLocalService airtimeTransferHistoryLocalService)
    {
        _airtimeTransferHistoryLocalService = airtimeTransferHistoryLocalService;
    }


    /**
     * Adds the airtime transfer history to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeTransferHistory the airtime transfer history
     * @return the airtime transfer history that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.AirtimeTransferHistory addAirtimeTransferHistory(
            com.alepo.se.crm.subscriber.model.AirtimeTransferHistory airtimeTransferHistory)
    {
        return _airtimeTransferHistoryLocalService.addAirtimeTransferHistory(airtimeTransferHistory);
    }


    /**
     * Creates a new airtime transfer history with the primary key. Does not add the
     * airtime transfer history to the database.
     *
     * @param historyIndex the primary key for the new airtime transfer history
     * @return the new airtime transfer history
     */
    @Override
    public com.alepo.se.crm.subscriber.model.AirtimeTransferHistory createAirtimeTransferHistory(long historyIndex)
    {
        return _airtimeTransferHistoryLocalService.createAirtimeTransferHistory(historyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeTransferHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the airtime transfer history from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeTransferHistory the airtime transfer history
     * @return the airtime transfer history that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.AirtimeTransferHistory deleteAirtimeTransferHistory(
            com.alepo.se.crm.subscriber.model.AirtimeTransferHistory airtimeTransferHistory)
    {
        return _airtimeTransferHistoryLocalService.deleteAirtimeTransferHistory(airtimeTransferHistory);
    }


    /**
     * Deletes the airtime transfer history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param historyIndex the primary key of the airtime transfer history
     * @return the airtime transfer history that was removed
     * @throws PortalException if a airtime transfer history with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.AirtimeTransferHistory deleteAirtimeTransferHistory(long historyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeTransferHistoryLocalService.deleteAirtimeTransferHistory(historyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeTransferHistoryLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _airtimeTransferHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _airtimeTransferHistoryLocalService.dynamicQuery();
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
        return _airtimeTransferHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.AirtimeTransferHistoryModelImpl</code>.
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
        return _airtimeTransferHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.AirtimeTransferHistoryModelImpl</code>.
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
        return _airtimeTransferHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _airtimeTransferHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _airtimeTransferHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.AirtimeTransferHistory fetchAirtimeTransferHistory(long historyIndex)
    {
        return _airtimeTransferHistoryLocalService.fetchAirtimeTransferHistory(historyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _airtimeTransferHistoryLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns a range of all the airtime transfer histories.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.AirtimeTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transfer histories
     * @param end the upper bound of the range of airtime transfer histories (not
     *            inclusive)
     * @return the range of airtime transfer histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.AirtimeTransferHistory> getAirtimeTransferHistories(int start, int end)
    {
        return _airtimeTransferHistoryLocalService.getAirtimeTransferHistories(start, end);
    }


    /**
     * Returns the number of airtime transfer histories.
     *
     * @return the number of airtime transfer histories
     */
    @Override
    public int getAirtimeTransferHistoriesCount()
    {
        return _airtimeTransferHistoryLocalService.getAirtimeTransferHistoriesCount();
    }


    /**
     * Returns the airtime transfer history with the primary key.
     *
     * @param historyIndex the primary key of the airtime transfer history
     * @return the airtime transfer history
     * @throws PortalException if a airtime transfer history with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.AirtimeTransferHistory getAirtimeTransferHistory(long historyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeTransferHistoryLocalService.getAirtimeTransferHistory(historyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _airtimeTransferHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _airtimeTransferHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeTransferHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the airtime transfer history in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeTransferHistory the airtime transfer history
     * @return the airtime transfer history that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.AirtimeTransferHistory updateAirtimeTransferHistory(
            com.alepo.se.crm.subscriber.model.AirtimeTransferHistory airtimeTransferHistory)
    {
        return _airtimeTransferHistoryLocalService.updateAirtimeTransferHistory(airtimeTransferHistory);
    }


    @Override
    public AirtimeTransferHistoryLocalService getWrappedService()
    {
        return _airtimeTransferHistoryLocalService;
    }


    @Override
    public void setWrappedService(AirtimeTransferHistoryLocalService airtimeTransferHistoryLocalService)
    {
        _airtimeTransferHistoryLocalService = airtimeTransferHistoryLocalService;
    }

    private AirtimeTransferHistoryLocalService _airtimeTransferHistoryLocalService;
}