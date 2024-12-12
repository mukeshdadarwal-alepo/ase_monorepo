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
 * Provides a wrapper for {@link QrCodeLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see QrCodeLocalService
 * @generated
 */
public class QrCodeLocalServiceWrapper implements QrCodeLocalService, ServiceWrapper<QrCodeLocalService>
{

    public QrCodeLocalServiceWrapper(QrCodeLocalService qrCodeLocalService)
    {
        _qrCodeLocalService = qrCodeLocalService;
    }


    /**
     * Adds the qr code to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect QrCodeLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param qrCode the qr code
     * @return the qr code that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCode addQrCode(com.alepo.se.crm.subscriber.model.QrCode qrCode)
    {
        return _qrCodeLocalService.addQrCode(qrCode);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _qrCodeLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new qr code with the primary key. Does not add the qr code to the
     * database.
     *
     * @param qrCodeIndex the primary key for the new qr code
     * @return the new qr code
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCode createQrCode(long qrCodeIndex)
    {
        return _qrCodeLocalService.createQrCode(qrCodeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _qrCodeLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the qr code with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect QrCodeLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param qrCodeIndex the primary key of the qr code
     * @return the qr code that was removed
     * @throws PortalException if a qr code with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCode deleteQrCode(long qrCodeIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _qrCodeLocalService.deleteQrCode(qrCodeIndex);
    }


    /**
     * Deletes the qr code from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect QrCodeLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param qrCode the qr code
     * @return the qr code that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCode deleteQrCode(com.alepo.se.crm.subscriber.model.QrCode qrCode)
    {
        return _qrCodeLocalService.deleteQrCode(qrCode);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _qrCodeLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _qrCodeLocalService.dynamicQuery();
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
        return _qrCodeLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.QrCodeModelImpl</code>.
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
        return _qrCodeLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.QrCodeModelImpl</code>.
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
        return _qrCodeLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _qrCodeLocalService.dynamicQueryCount(dynamicQuery);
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
        return _qrCodeLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.QrCode fetchQrCode(long qrCodeIndex)
    {
        return _qrCodeLocalService.fetchQrCode(qrCodeIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _qrCodeLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _qrCodeLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _qrCodeLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _qrCodeLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the qr code with the primary key.
     *
     * @param qrCodeIndex the primary key of the qr code
     * @return the qr code
     * @throws PortalException if a qr code with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCode getQrCode(long qrCodeIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _qrCodeLocalService.getQrCode(qrCodeIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.QrCode getQrCodeBySubscriberAndEntity(long subscriberIndex, String entity, long entityIndex)
    {
        return _qrCodeLocalService.getQrCodeBySubscriberAndEntity(subscriberIndex, entity, entityIndex);
    }


    /**
     * Returns a range of all the qr codes.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.QrCodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @return the range of qr codes
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.QrCode> getQrCodes(int start, int end)
    {
        return _qrCodeLocalService.getQrCodes(start, end);
    }


    /**
     * Returns the number of qr codes.
     *
     * @return the number of qr codes
     */
    @Override
    public int getQrCodesCount()
    {
        return _qrCodeLocalService.getQrCodesCount();
    }


    /**
     * Updates the qr code in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect QrCodeLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param qrCode the qr code
     * @return the qr code that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.QrCode updateQrCode(com.alepo.se.crm.subscriber.model.QrCode qrCode)
    {
        return _qrCodeLocalService.updateQrCode(qrCode);
    }


    @Override
    public QrCodeLocalService getWrappedService()
    {
        return _qrCodeLocalService;
    }


    @Override
    public void setWrappedService(QrCodeLocalService qrCodeLocalService)
    {
        _qrCodeLocalService = qrCodeLocalService;
    }


    @Override
    public com.alepo.se.crm.subscriber.model.QrCode getQrCodeBySubscriberIndex(long subscriberIndex)
    {
        return _qrCodeLocalService.getQrCodeBySubscriberIndex(subscriberIndex);
    }

    private QrCodeLocalService _qrCodeLocalService;
}