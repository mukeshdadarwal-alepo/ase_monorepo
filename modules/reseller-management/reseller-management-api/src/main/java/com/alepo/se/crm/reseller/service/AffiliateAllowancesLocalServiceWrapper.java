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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link AffiliateAllowancesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateAllowancesLocalService
 * @generated
 */
public class AffiliateAllowancesLocalServiceWrapper implements AffiliateAllowancesLocalService, ServiceWrapper<AffiliateAllowancesLocalService>
{

    public AffiliateAllowancesLocalServiceWrapper(AffiliateAllowancesLocalService affiliateAllowancesLocalService)
    {
        _affiliateAllowancesLocalService = affiliateAllowancesLocalService;
    }


    /**
     * Adds the affiliate allowances to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateAllowancesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateAllowances the affiliate allowances
     * @return the affiliate allowances that was added
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateAllowances addAffiliateAllowances(
            com.alepo.se.crm.reseller.model.AffiliateAllowances affiliateAllowances)
    {
        return _affiliateAllowancesLocalService.addAffiliateAllowances(affiliateAllowances);
    }


    /**
     * Creates a new affiliate allowances with the primary key. Does not add the affiliate
     * allowances to the database.
     *
     * @param bankInstanceIndex the primary key for the new affiliate allowances
     * @return the new affiliate allowances
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateAllowances createAffiliateAllowances(long bankInstanceIndex)
    {
        return _affiliateAllowancesLocalService.createAffiliateAllowances(bankInstanceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateAllowancesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the affiliate allowances from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateAllowancesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateAllowances the affiliate allowances
     * @return the affiliate allowances that was removed
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateAllowances deleteAffiliateAllowances(
            com.alepo.se.crm.reseller.model.AffiliateAllowances affiliateAllowances)
    {
        return _affiliateAllowancesLocalService.deleteAffiliateAllowances(affiliateAllowances);
    }


    /**
     * Deletes the affiliate allowances with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateAllowancesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstanceIndex the primary key of the affiliate allowances
     * @return the affiliate allowances that was removed
     * @throws PortalException if a affiliate allowances with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateAllowances deleteAffiliateAllowances(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateAllowancesLocalService.deleteAffiliateAllowances(bankInstanceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateAllowancesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _affiliateAllowancesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _affiliateAllowancesLocalService.dynamicQuery();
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
        return _affiliateAllowancesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliateAllowancesModelImpl</code>.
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
        return _affiliateAllowancesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliateAllowancesModelImpl</code>.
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
        return _affiliateAllowancesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _affiliateAllowancesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _affiliateAllowancesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.reseller.model.AffiliateAllowances fetchAffiliateAllowances(long bankInstanceIndex)
    {
        return _affiliateAllowancesLocalService.fetchAffiliateAllowances(bankInstanceIndex);
    }


    /**
     * Fetches a single AffiliateAllowances entry based on the affiliate index and bank
     * type index.
     *
     * @param affiliateIndex The index of the affiliate.
     * @param bankTypeIndex The index of the bank type.
     * @return The AffiliateAllowances object if found, or null if not
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateAllowances fetchByAffiliateIndexAndBankTypeIndex(long affiliateIndex, long bankTypeIndex)
    {
        return _affiliateAllowancesLocalService.fetchByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex);
    }


    /**
     * Retrieves a list of AffiliateAllowances for a given affiliate index.
     *
     * @param affiliateIndex The index of the affiliate for which allowances are to be
     *            retrieved.
     * @return A list of AffiliateAllowances associated with the specified affiliate
     *         index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.AffiliateAllowances> findByAffiliateIndex(long affiliateIndex)
    {
        return _affiliateAllowancesLocalService.findByAffiliateIndex(affiliateIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _affiliateAllowancesLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the affiliate allowances with the primary key.
     *
     * @param bankInstanceIndex the primary key of the affiliate allowances
     * @return the affiliate allowances
     * @throws PortalException if a affiliate allowances with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateAllowances getAffiliateAllowances(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateAllowancesLocalService.getAffiliateAllowances(bankInstanceIndex);
    }


    /**
     * Returns a range of all the affiliate allowanceses.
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
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @return the range of affiliate allowanceses
     */
    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.AffiliateAllowances> getAffiliateAllowanceses(int start, int end)
    {
        return _affiliateAllowancesLocalService.getAffiliateAllowanceses(start, end);
    }


    /**
     * Returns the number of affiliate allowanceses.
     *
     * @return the number of affiliate allowanceses
     */
    @Override
    public int getAffiliateAllowancesesCount()
    {
        return _affiliateAllowancesLocalService.getAffiliateAllowancesesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _affiliateAllowancesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _affiliateAllowancesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateAllowancesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the affiliate allowances in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateAllowancesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateAllowances the affiliate allowances
     * @return the affiliate allowances that was updated
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateAllowances updateAffiliateAllowances(
            com.alepo.se.crm.reseller.model.AffiliateAllowances affiliateAllowances)
    {
        return _affiliateAllowancesLocalService.updateAffiliateAllowances(affiliateAllowances);
    }


    @Override
    public AffiliateAllowancesLocalService getWrappedService()
    {
        return _affiliateAllowancesLocalService;
    }


    @Override
    public void setWrappedService(AffiliateAllowancesLocalService affiliateAllowancesLocalService)
    {
        _affiliateAllowancesLocalService = affiliateAllowancesLocalService;
    }

    private AffiliateAllowancesLocalService _affiliateAllowancesLocalService;
}