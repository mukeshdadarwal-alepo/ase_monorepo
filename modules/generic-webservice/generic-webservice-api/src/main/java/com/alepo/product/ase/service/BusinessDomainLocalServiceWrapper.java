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
package com.alepo.product.ase.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link BusinessDomainLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BusinessDomainLocalService
 * @generated
 */
public class BusinessDomainLocalServiceWrapper implements BusinessDomainLocalService, ServiceWrapper<BusinessDomainLocalService>
{

    public BusinessDomainLocalServiceWrapper(BusinessDomainLocalService businessDomainLocalService)
    {
        _businessDomainLocalService = businessDomainLocalService;
    }


    /**
     * Adds the business domain to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BusinessDomainLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param businessDomain the business domain
     * @return the business domain that was added
     */
    @Override
    public com.alepo.product.ase.model.BusinessDomain addBusinessDomain(com.alepo.product.ase.model.BusinessDomain businessDomain)
    {
        return _businessDomainLocalService.addBusinessDomain(businessDomain);
    }


    /**
     * Creates a new business domain with the primary key. Does not add the business
     * domain to the database.
     *
     * @param webserivceIndex the primary key for the new business domain
     * @return the new business domain
     */
    @Override
    public com.alepo.product.ase.model.BusinessDomain createBusinessDomain(long webserivceIndex)
    {
        return _businessDomainLocalService.createBusinessDomain(webserivceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _businessDomainLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the business domain from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BusinessDomainLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param businessDomain the business domain
     * @return the business domain that was removed
     */
    @Override
    public com.alepo.product.ase.model.BusinessDomain deleteBusinessDomain(com.alepo.product.ase.model.BusinessDomain businessDomain)
    {
        return _businessDomainLocalService.deleteBusinessDomain(businessDomain);
    }


    /**
     * Deletes the business domain with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BusinessDomainLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webserivceIndex the primary key of the business domain
     * @return the business domain that was removed
     * @throws PortalException if a business domain with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.product.ase.model.BusinessDomain deleteBusinessDomain(long webserivceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _businessDomainLocalService.deleteBusinessDomain(webserivceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _businessDomainLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _businessDomainLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _businessDomainLocalService.dynamicQuery();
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
        return _businessDomainLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.product.ase.model.impl.BusinessDomainModelImpl</code>.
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
        return _businessDomainLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.product.ase.model.impl.BusinessDomainModelImpl</code>.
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
        return _businessDomainLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _businessDomainLocalService.dynamicQueryCount(dynamicQuery);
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
        return _businessDomainLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.product.ase.model.BusinessDomain fetchBusinessDomain(long webserivceIndex)
    {
        return _businessDomainLocalService.fetchBusinessDomain(webserivceIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _businessDomainLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the business domain with the primary key.
     *
     * @param webserivceIndex the primary key of the business domain
     * @return the business domain
     * @throws PortalException if a business domain with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.product.ase.model.BusinessDomain getBusinessDomain(long webserivceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _businessDomainLocalService.getBusinessDomain(webserivceIndex);
    }


    /**
     * Returns a range of all the business domains.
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
     * <code>com.alepo.product.ase.model.impl.BusinessDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business domains
     * @param end the upper bound of the range of business domains (not inclusive)
     * @return the range of business domains
     */
    @Override
    public java.util.List<com.alepo.product.ase.model.BusinessDomain> getBusinessDomains(int start, int end)
    {
        return _businessDomainLocalService.getBusinessDomains(start, end);
    }


    /**
     * Returns the number of business domains.
     *
     * @return the number of business domains
     */
    @Override
    public int getBusinessDomainsCount()
    {
        return _businessDomainLocalService.getBusinessDomainsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _businessDomainLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _businessDomainLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _businessDomainLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the business domain in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BusinessDomainLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param businessDomain the business domain
     * @return the business domain that was updated
     */
    @Override
    public com.alepo.product.ase.model.BusinessDomain updateBusinessDomain(com.alepo.product.ase.model.BusinessDomain businessDomain)
    {
        return _businessDomainLocalService.updateBusinessDomain(businessDomain);
    }


    @Override
    public BusinessDomainLocalService getWrappedService()
    {
        return _businessDomainLocalService;
    }


    @Override
    public void setWrappedService(BusinessDomainLocalService businessDomainLocalService)
    {
        _businessDomainLocalService = businessDomainLocalService;
    }

    private BusinessDomainLocalService _businessDomainLocalService;
}