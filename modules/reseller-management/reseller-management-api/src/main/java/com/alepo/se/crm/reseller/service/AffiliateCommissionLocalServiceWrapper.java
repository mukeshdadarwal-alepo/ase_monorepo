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
package com.alepo.se.crm.reseller.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link AffiliateCommissionLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateCommissionLocalService
 * @generated
 */
public class AffiliateCommissionLocalServiceWrapper implements AffiliateCommissionLocalService, ServiceWrapper<AffiliateCommissionLocalService>
{

    public AffiliateCommissionLocalServiceWrapper(AffiliateCommissionLocalService affiliateCommissionLocalService)
    {
        _affiliateCommissionLocalService = affiliateCommissionLocalService;
    }


    /**
     * Adds the affiliate commission to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateCommissionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateCommission the affiliate commission
     * @return the affiliate commission that was added
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateCommission addAffiliateCommission(
            com.alepo.se.crm.reseller.model.AffiliateCommission affiliateCommission)
    {
        return _affiliateCommissionLocalService.addAffiliateCommission(affiliateCommission);
    }


    /**
     * Creates a new affiliate commission with the primary key. Does not add the affiliate
     * commission to the database.
     *
     * @param affiliateCommissionIndex the primary key for the new affiliate commission
     * @return the new affiliate commission
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateCommission createAffiliateCommission(long affiliateCommissionIndex)
    {
        return _affiliateCommissionLocalService.createAffiliateCommission(affiliateCommissionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateCommissionLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the affiliate commission from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateCommissionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateCommission the affiliate commission
     * @return the affiliate commission that was removed
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateCommission deleteAffiliateCommission(
            com.alepo.se.crm.reseller.model.AffiliateCommission affiliateCommission)
    {
        return _affiliateCommissionLocalService.deleteAffiliateCommission(affiliateCommission);
    }


    /**
     * Deletes the affiliate commission with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateCommissionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateCommissionIndex the primary key of the affiliate commission
     * @return the affiliate commission that was removed
     * @throws PortalException if a affiliate commission with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateCommission deleteAffiliateCommission(long affiliateCommissionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateCommissionLocalService.deleteAffiliateCommission(affiliateCommissionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateCommissionLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _affiliateCommissionLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _affiliateCommissionLocalService.dynamicQuery();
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
        return _affiliateCommissionLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliateCommissionModelImpl</code>.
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
        return _affiliateCommissionLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliateCommissionModelImpl</code>.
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
        return _affiliateCommissionLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _affiliateCommissionLocalService.dynamicQueryCount(dynamicQuery);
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
        return _affiliateCommissionLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.reseller.model.AffiliateCommission fetchAffiliateCommission(long affiliateCommissionIndex)
    {
        return _affiliateCommissionLocalService.fetchAffiliateCommission(affiliateCommissionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _affiliateCommissionLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the affiliate commission with the primary key.
     *
     * @param affiliateCommissionIndex the primary key of the affiliate commission
     * @return the affiliate commission
     * @throws PortalException if a affiliate commission with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateCommission getAffiliateCommission(long affiliateCommissionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateCommissionLocalService.getAffiliateCommission(affiliateCommissionIndex);
    }


    /**
     * Returns a range of all the affiliate commissions.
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
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @return the range of affiliate commissions
     */
    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.AffiliateCommission> getAffiliateCommissions(int start, int end)
    {
        return _affiliateCommissionLocalService.getAffiliateCommissions(start, end);
    }


    /**
     * Returns the number of affiliate commissions.
     *
     * @return the number of affiliate commissions
     */
    @Override
    public int getAffiliateCommissionsCount()
    {
        return _affiliateCommissionLocalService.getAffiliateCommissionsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _affiliateCommissionLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _affiliateCommissionLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateCommissionLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the affiliate commission in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateCommissionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateCommission the affiliate commission
     * @return the affiliate commission that was updated
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateCommission updateAffiliateCommission(
            com.alepo.se.crm.reseller.model.AffiliateCommission affiliateCommission)
    {
        return _affiliateCommissionLocalService.updateAffiliateCommission(affiliateCommission);
    }


    @Override
    public AffiliateCommissionLocalService getWrappedService()
    {
        return _affiliateCommissionLocalService;
    }


    @Override
    public void setWrappedService(AffiliateCommissionLocalService affiliateCommissionLocalService)
    {
        _affiliateCommissionLocalService = affiliateCommissionLocalService;
    }

    private AffiliateCommissionLocalService _affiliateCommissionLocalService;
}