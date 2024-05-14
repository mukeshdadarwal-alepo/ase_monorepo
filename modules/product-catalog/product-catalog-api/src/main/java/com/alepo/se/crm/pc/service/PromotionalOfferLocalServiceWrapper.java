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
package com.alepo.se.crm.pc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link PromotionalOfferLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PromotionalOfferLocalService
 * @generated
 */
public class PromotionalOfferLocalServiceWrapper implements PromotionalOfferLocalService, ServiceWrapper<PromotionalOfferLocalService>
{

    public PromotionalOfferLocalServiceWrapper(PromotionalOfferLocalService promotionalOfferLocalService)
    {
        _promotionalOfferLocalService = promotionalOfferLocalService;
    }


    /**
     * Adds the promotional offer to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PromotionalOfferLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param promotionalOffer the promotional offer
     * @return the promotional offer that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalOffer addPromotionalOffer(com.alepo.se.crm.pc.model.PromotionalOffer promotionalOffer)
    {
        return _promotionalOfferLocalService.addPromotionalOffer(promotionalOffer);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _promotionalOfferLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new promotional offer with the primary key. Does not add the promotional
     * offer to the database.
     *
     * @param promotionalOfferIndex the primary key for the new promotional offer
     * @return the new promotional offer
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalOffer createPromotionalOffer(long promotionalOfferIndex)
    {
        return _promotionalOfferLocalService.createPromotionalOffer(promotionalOfferIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _promotionalOfferLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the promotional offer with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PromotionalOfferLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param promotionalOfferIndex the primary key of the promotional offer
     * @return the promotional offer that was removed
     * @throws PortalException if a promotional offer with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalOffer deletePromotionalOffer(long promotionalOfferIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _promotionalOfferLocalService.deletePromotionalOffer(promotionalOfferIndex);
    }


    /**
     * Deletes the promotional offer from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PromotionalOfferLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param promotionalOffer the promotional offer
     * @return the promotional offer that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalOffer deletePromotionalOffer(com.alepo.se.crm.pc.model.PromotionalOffer promotionalOffer)
    {
        return _promotionalOfferLocalService.deletePromotionalOffer(promotionalOffer);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _promotionalOfferLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _promotionalOfferLocalService.dynamicQuery();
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
        return _promotionalOfferLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.PromotionalOfferModelImpl</code>.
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
        return _promotionalOfferLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.PromotionalOfferModelImpl</code>.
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
        return _promotionalOfferLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _promotionalOfferLocalService.dynamicQueryCount(dynamicQuery);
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
        return _promotionalOfferLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.PromotionalOffer fetchPromotionalOffer(long promotionalOfferIndex)
    {
        return _promotionalOfferLocalService.fetchPromotionalOffer(promotionalOfferIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _promotionalOfferLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _promotionalOfferLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _promotionalOfferLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _promotionalOfferLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the promotional offer with the primary key.
     *
     * @param promotionalOfferIndex the primary key of the promotional offer
     * @return the promotional offer
     * @throws PortalException if a promotional offer with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalOffer getPromotionalOffer(long promotionalOfferIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _promotionalOfferLocalService.getPromotionalOffer(promotionalOfferIndex);
    }


    /**
     * Returns a range of all the promotional offers.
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
     * <code>com.alepo.se.crm.pc.model.impl.PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @return the range of promotional offers
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PromotionalOffer> getPromotionalOffers(int start, int end)
    {
        return _promotionalOfferLocalService.getPromotionalOffers(start, end);
    }


    /**
     * Returns the number of promotional offers.
     *
     * @return the number of promotional offers
     */
    @Override
    public int getPromotionalOffersCount()
    {
        return _promotionalOfferLocalService.getPromotionalOffersCount();
    }


    /**
     * Updates the promotional offer in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PromotionalOfferLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param promotionalOffer the promotional offer
     * @return the promotional offer that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalOffer updatePromotionalOffer(com.alepo.se.crm.pc.model.PromotionalOffer promotionalOffer)
    {
        return _promotionalOfferLocalService.updatePromotionalOffer(promotionalOffer);
    }


    @Override
    public PromotionalOfferLocalService getWrappedService()
    {
        return _promotionalOfferLocalService;
    }


    @Override
    public void setWrappedService(PromotionalOfferLocalService promotionalOfferLocalService)
    {
        _promotionalOfferLocalService = promotionalOfferLocalService;
    }

    private PromotionalOfferLocalService _promotionalOfferLocalService;
}