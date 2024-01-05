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
 * Provides a wrapper for {@link ManualPromotionLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ManualPromotionLocalService
 * @generated
 */
public class ManualPromotionLocalServiceWrapper implements ManualPromotionLocalService, ServiceWrapper<ManualPromotionLocalService>
{

    public ManualPromotionLocalServiceWrapper(ManualPromotionLocalService manualPromotionLocalService)
    {
        _manualPromotionLocalService = manualPromotionLocalService;
    }


    /**
     * Adds the manual promotion to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualPromotion the manual promotion
     * @return the manual promotion that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ManualPromotion addManualPromotion(com.alepo.se.crm.subscriber.model.ManualPromotion manualPromotion)
    {
        return _manualPromotionLocalService.addManualPromotion(manualPromotion);
    }


    /**
     * Creates a new manual promotion with the primary key. Does not add the manual
     * promotion to the database.
     *
     * @param manualPromotionIndex the primary key for the new manual promotion
     * @return the new manual promotion
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ManualPromotion createManualPromotion(long manualPromotionIndex)
    {
        return _manualPromotionLocalService.createManualPromotion(manualPromotionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _manualPromotionLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the manual promotion with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion that was removed
     * @throws PortalException if a manual promotion with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ManualPromotion deleteManualPromotion(long manualPromotionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _manualPromotionLocalService.deleteManualPromotion(manualPromotionIndex);
    }


    /**
     * Deletes the manual promotion from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualPromotion the manual promotion
     * @return the manual promotion that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ManualPromotion deleteManualPromotion(com.alepo.se.crm.subscriber.model.ManualPromotion manualPromotion)
    {
        return _manualPromotionLocalService.deleteManualPromotion(manualPromotion);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _manualPromotionLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _manualPromotionLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _manualPromotionLocalService.dynamicQuery();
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
        return _manualPromotionLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ManualPromotionModelImpl</code>.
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
        return _manualPromotionLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ManualPromotionModelImpl</code>.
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
        return _manualPromotionLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _manualPromotionLocalService.dynamicQueryCount(dynamicQuery);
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
        return _manualPromotionLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ManualPromotion fetchManualPromotion(long manualPromotionIndex)
    {
        return _manualPromotionLocalService.fetchManualPromotion(manualPromotionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _manualPromotionLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _manualPromotionLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the manual promotion with the primary key.
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion
     * @throws PortalException if a manual promotion with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ManualPromotion getManualPromotion(long manualPromotionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _manualPromotionLocalService.getManualPromotion(manualPromotionIndex);
    }


    /**
     * Returns a range of all the manual promotions.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @return the range of manual promotions
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ManualPromotion> getManualPromotions(int start, int end)
    {
        return _manualPromotionLocalService.getManualPromotions(start, end);
    }


    /**
     * Returns the number of manual promotions.
     *
     * @return the number of manual promotions
     */
    @Override
    public int getManualPromotionsCount()
    {
        return _manualPromotionLocalService.getManualPromotionsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _manualPromotionLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _manualPromotionLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the manual promotion in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualPromotion the manual promotion
     * @return the manual promotion that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ManualPromotion updateManualPromotion(com.alepo.se.crm.subscriber.model.ManualPromotion manualPromotion)
    {
        return _manualPromotionLocalService.updateManualPromotion(manualPromotion);
    }


    @Override
    public ManualPromotionLocalService getWrappedService()
    {
        return _manualPromotionLocalService;
    }


    @Override
    public void setWrappedService(ManualPromotionLocalService manualPromotionLocalService)
    {
        _manualPromotionLocalService = manualPromotionLocalService;
    }

    private ManualPromotionLocalService _manualPromotionLocalService;
}