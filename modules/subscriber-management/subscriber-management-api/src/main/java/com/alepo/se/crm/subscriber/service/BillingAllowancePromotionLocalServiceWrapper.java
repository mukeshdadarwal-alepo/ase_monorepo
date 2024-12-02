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
 * Provides a wrapper for {@link BillingAllowancePromotionLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BillingAllowancePromotionLocalService
 * @generated
 */
public class BillingAllowancePromotionLocalServiceWrapper
        implements
            BillingAllowancePromotionLocalService,
            ServiceWrapper<BillingAllowancePromotionLocalService>
{

    public BillingAllowancePromotionLocalServiceWrapper(BillingAllowancePromotionLocalService billingAllowancePromotionLocalService)
    {
        _billingAllowancePromotionLocalService = billingAllowancePromotionLocalService;
    }


    /**
     * Adds the billing allowance promotion to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingAllowancePromotionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingAllowancePromotion the billing allowance promotion
     * @return the billing allowance promotion that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillingAllowancePromotion addBillingAllowancePromotion(
            com.alepo.se.crm.subscriber.model.BillingAllowancePromotion billingAllowancePromotion)
    {
        return _billingAllowancePromotionLocalService.addBillingAllowancePromotion(billingAllowancePromotion);
    }


    /**
     * Creates a new billing allowance promotion with the primary key. Does not add the
     * billing allowance promotion to the database.
     *
     * @param promotionIndex the primary key for the new billing allowance promotion
     * @return the new billing allowance promotion
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillingAllowancePromotion createBillingAllowancePromotion(long promotionIndex)
    {
        return _billingAllowancePromotionLocalService.createBillingAllowancePromotion(promotionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingAllowancePromotionLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the billing allowance promotion from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingAllowancePromotionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingAllowancePromotion the billing allowance promotion
     * @return the billing allowance promotion that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillingAllowancePromotion deleteBillingAllowancePromotion(
            com.alepo.se.crm.subscriber.model.BillingAllowancePromotion billingAllowancePromotion)
    {
        return _billingAllowancePromotionLocalService.deleteBillingAllowancePromotion(billingAllowancePromotion);
    }


    /**
     * Deletes the billing allowance promotion with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingAllowancePromotionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion that was removed
     * @throws PortalException if a billing allowance promotion with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillingAllowancePromotion deleteBillingAllowancePromotion(long promotionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingAllowancePromotionLocalService.deleteBillingAllowancePromotion(promotionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingAllowancePromotionLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _billingAllowancePromotionLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _billingAllowancePromotionLocalService.dynamicQuery();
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
        return _billingAllowancePromotionLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillingAllowancePromotionModelImpl</code>.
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
        return _billingAllowancePromotionLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillingAllowancePromotionModelImpl</code>.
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
        return _billingAllowancePromotionLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _billingAllowancePromotionLocalService.dynamicQueryCount(dynamicQuery);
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
        return _billingAllowancePromotionLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BillingAllowancePromotion fetchBillingAllowancePromotion(long promotionIndex)
    {
        return _billingAllowancePromotionLocalService.fetchBillingAllowancePromotion(promotionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _billingAllowancePromotionLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the billing allowance promotion with the primary key.
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion
     * @throws PortalException if a billing allowance promotion with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillingAllowancePromotion getBillingAllowancePromotion(long promotionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingAllowancePromotionLocalService.getBillingAllowancePromotion(promotionIndex);
    }


    /**
     * Returns a range of all the billing allowance promotions.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing allowance promotions
     * @param end the upper bound of the range of billing allowance promotions (not
     *            inclusive)
     * @return the range of billing allowance promotions
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BillingAllowancePromotion> getBillingAllowancePromotions(int start, int end)
    {
        return _billingAllowancePromotionLocalService.getBillingAllowancePromotions(start, end);
    }


    /**
     * Returns the number of billing allowance promotions.
     *
     * @return the number of billing allowance promotions
     */
    @Override
    public int getBillingAllowancePromotionsCount()
    {
        return _billingAllowancePromotionLocalService.getBillingAllowancePromotionsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _billingAllowancePromotionLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _billingAllowancePromotionLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingAllowancePromotionLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the billing allowance promotion in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingAllowancePromotionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingAllowancePromotion the billing allowance promotion
     * @return the billing allowance promotion that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillingAllowancePromotion updateBillingAllowancePromotion(
            com.alepo.se.crm.subscriber.model.BillingAllowancePromotion billingAllowancePromotion)
    {
        return _billingAllowancePromotionLocalService.updateBillingAllowancePromotion(billingAllowancePromotion);
    }


    /**
     * Updates the billing allowance promotion details in the database. This method takes
     * a status code and a BillingAllowancePromotion object as input, updates the
     * corresponding record in the database with the new details, and returns the updated
     * BillingAllowancePromotion object.
     *
     * @param statusCode The status code that indicates the new state of the promotion.
     * @param billingAllowancePromotion The BillingAllowancePromotion object containing
     *            the updated details.
     * @return The updated BillingAllowancePromotion object after persisting changes to
     *         the database. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillingAllowancePromotion updateBillingAllowancePromotion(long statusCode,
            com.alepo.se.crm.subscriber.model.BillingAllowancePromotion billingAllowancePromotion)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _billingAllowancePromotionLocalService.updateBillingAllowancePromotion(statusCode, billingAllowancePromotion);
    }


    @Override
    public BillingAllowancePromotionLocalService getWrappedService()
    {
        return _billingAllowancePromotionLocalService;
    }


    @Override
    public void setWrappedService(BillingAllowancePromotionLocalService billingAllowancePromotionLocalService)
    {
        _billingAllowancePromotionLocalService = billingAllowancePromotionLocalService;
    }

    private BillingAllowancePromotionLocalService _billingAllowancePromotionLocalService;
}