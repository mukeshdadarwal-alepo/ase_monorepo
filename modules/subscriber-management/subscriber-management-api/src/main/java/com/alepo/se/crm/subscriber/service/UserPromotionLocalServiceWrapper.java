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
 * Provides a wrapper for {@link UserPromotionLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see UserPromotionLocalService
 * @generated
 */
public class UserPromotionLocalServiceWrapper implements ServiceWrapper<UserPromotionLocalService>, UserPromotionLocalService
{

    public UserPromotionLocalServiceWrapper(UserPromotionLocalService userPromotionLocalService)
    {
        _userPromotionLocalService = userPromotionLocalService;
    }


    /**
     * Adds the user promotion to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userPromotion the user promotion
     * @return the user promotion that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserPromotion addUserPromotion(com.alepo.se.crm.subscriber.model.UserPromotion userPromotion)
    {
        return _userPromotionLocalService.addUserPromotion(userPromotion);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userPromotionLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new user promotion with the primary key. Does not add the user promotion
     * to the database.
     *
     * @param userPromotionIndex the primary key for the new user promotion
     * @return the new user promotion
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserPromotion createUserPromotion(long userPromotionIndex)
    {
        return _userPromotionLocalService.createUserPromotion(userPromotionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userPromotionLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the user promotion with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userPromotionIndex the primary key of the user promotion
     * @return the user promotion that was removed
     * @throws PortalException if a user promotion with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserPromotion deleteUserPromotion(long userPromotionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userPromotionLocalService.deleteUserPromotion(userPromotionIndex);
    }


    /**
     * Deletes the user promotion from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userPromotion the user promotion
     * @return the user promotion that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserPromotion deleteUserPromotion(com.alepo.se.crm.subscriber.model.UserPromotion userPromotion)
    {
        return _userPromotionLocalService.deleteUserPromotion(userPromotion);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _userPromotionLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _userPromotionLocalService.dynamicQuery();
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
        return _userPromotionLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.UserPromotionModelImpl</code>.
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
        return _userPromotionLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.UserPromotionModelImpl</code>.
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
        return _userPromotionLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _userPromotionLocalService.dynamicQueryCount(dynamicQuery);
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
        return _userPromotionLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.UserPromotion fetchUserPromotion(long userPromotionIndex)
    {
        return _userPromotionLocalService.fetchUserPromotion(userPromotionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _userPromotionLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _userPromotionLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _userPromotionLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userPromotionLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the user promotion with the primary key.
     *
     * @param userPromotionIndex the primary key of the user promotion
     * @return the user promotion
     * @throws PortalException if a user promotion with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserPromotion getUserPromotion(long userPromotionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userPromotionLocalService.getUserPromotion(userPromotionIndex);
    }


    /**
     * Returns a range of all the user promotions.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.UserPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user promotions
     * @param end the upper bound of the range of user promotions (not inclusive)
     * @return the range of user promotions
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.UserPromotion> getUserPromotions(int start, int end)
    {
        return _userPromotionLocalService.getUserPromotions(start, end);
    }


    /**
     * Returns the number of user promotions.
     *
     * @return the number of user promotions
     */
    @Override
    public int getUserPromotionsCount()
    {
        return _userPromotionLocalService.getUserPromotionsCount();
    }


    /**
     * Updates the user promotion in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserPromotionLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userPromotion the user promotion
     * @return the user promotion that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserPromotion updateUserPromotion(com.alepo.se.crm.subscriber.model.UserPromotion userPromotion)
    {
        return _userPromotionLocalService.updateUserPromotion(userPromotion);
    }


    @Override
    public UserPromotionLocalService getWrappedService()
    {
        return _userPromotionLocalService;
    }


    @Override
    public void setWrappedService(UserPromotionLocalService userPromotionLocalService)
    {
        _userPromotionLocalService = userPromotionLocalService;
    }

    private UserPromotionLocalService _userPromotionLocalService;
}