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
 * Provides a wrapper for {@link QrCodeHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see QrCodeHistoryLocalService
 * @generated
 */
public class QrCodeHistoryLocalServiceWrapper implements QrCodeHistoryLocalService, ServiceWrapper<QrCodeHistoryLocalService>
{

    public QrCodeHistoryLocalServiceWrapper(QrCodeHistoryLocalService qrCodeHistoryLocalService)
    {
        _qrCodeHistoryLocalService = qrCodeHistoryLocalService;
    }


    /**
     * Adds the qr code history to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect QrCodeHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param qrCodeHistory the qr code history
     * @return the qr code history that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCodeHistory addQrCodeHistory(com.alepo.se.crm.subscriber.model.QrCodeHistory qrCodeHistory)
    {
        return _qrCodeHistoryLocalService.addQrCodeHistory(qrCodeHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _qrCodeHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new qr code history with the primary key. Does not add the qr code
     * history to the database.
     *
     * @param qrCodeHistoryIndex the primary key for the new qr code history
     * @return the new qr code history
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCodeHistory createQrCodeHistory(long qrCodeHistoryIndex)
    {
        return _qrCodeHistoryLocalService.createQrCodeHistory(qrCodeHistoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _qrCodeHistoryLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the qr code history with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect QrCodeHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param qrCodeHistoryIndex the primary key of the qr code history
     * @return the qr code history that was removed
     * @throws PortalException if a qr code history with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCodeHistory deleteQrCodeHistory(long qrCodeHistoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _qrCodeHistoryLocalService.deleteQrCodeHistory(qrCodeHistoryIndex);
    }


    /**
     * Deletes the qr code history from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect QrCodeHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param qrCodeHistory the qr code history
     * @return the qr code history that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCodeHistory deleteQrCodeHistory(com.alepo.se.crm.subscriber.model.QrCodeHistory qrCodeHistory)
    {
        return _qrCodeHistoryLocalService.deleteQrCodeHistory(qrCodeHistory);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _qrCodeHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _qrCodeHistoryLocalService.dynamicQuery();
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
        return _qrCodeHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.QrCodeHistoryModelImpl</code>.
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
        return _qrCodeHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.QrCodeHistoryModelImpl</code>.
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
        return _qrCodeHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _qrCodeHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _qrCodeHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.QrCodeHistory fetchQrCodeHistory(long qrCodeHistoryIndex)
    {
        return _qrCodeHistoryLocalService.fetchQrCodeHistory(qrCodeHistoryIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _qrCodeHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _qrCodeHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _qrCodeHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _qrCodeHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the qr code histories.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @return the range of qr code histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.QrCodeHistory> getQrCodeHistories(int start, int end)
    {
        return _qrCodeHistoryLocalService.getQrCodeHistories(start, end);
    }


    /**
     * Returns the number of qr code histories.
     *
     * @return the number of qr code histories
     */
    @Override
    public int getQrCodeHistoriesCount()
    {
        return _qrCodeHistoryLocalService.getQrCodeHistoriesCount();
    }


    /**
     * Returns the qr code history with the primary key.
     *
     * @param qrCodeHistoryIndex the primary key of the qr code history
     * @return the qr code history
     * @throws PortalException if a qr code history with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCodeHistory getQrCodeHistory(long qrCodeHistoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _qrCodeHistoryLocalService.getQrCodeHistory(qrCodeHistoryIndex);
    }


    /**
     * Updates the qr code history in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect QrCodeHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param qrCodeHistory the qr code history
     * @return the qr code history that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCodeHistory updateQrCodeHistory(com.alepo.se.crm.subscriber.model.QrCodeHistory qrCodeHistory)
    {
        return _qrCodeHistoryLocalService.updateQrCodeHistory(qrCodeHistory);
    }


    @Override
    public QrCodeHistoryLocalService getWrappedService()
    {
        return _qrCodeHistoryLocalService;
    }


    @Override
    public void setWrappedService(QrCodeHistoryLocalService qrCodeHistoryLocalService)
    {
        _qrCodeHistoryLocalService = qrCodeHistoryLocalService;
    }

    private QrCodeHistoryLocalService _qrCodeHistoryLocalService;
}