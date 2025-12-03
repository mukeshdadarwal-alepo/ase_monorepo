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
 * Provides a wrapper for {@link FunctionalDomainLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see FunctionalDomainLocalService
 * @generated
 */
public class FunctionalDomainLocalServiceWrapper implements FunctionalDomainLocalService, ServiceWrapper<FunctionalDomainLocalService>
{

    public FunctionalDomainLocalServiceWrapper(FunctionalDomainLocalService functionalDomainLocalService)
    {
        _functionalDomainLocalService = functionalDomainLocalService;
    }


    /**
     * Adds the functional domain to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FunctionalDomainLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param functionalDomain the functional domain
     * @return the functional domain that was added
     */
    @Override
    public com.alepo.product.ase.model.FunctionalDomain addFunctionalDomain(com.alepo.product.ase.model.FunctionalDomain functionalDomain)
    {
        return _functionalDomainLocalService.addFunctionalDomain(functionalDomain);
    }


    /**
     * Creates a new functional domain with the primary key. Does not add the functional
     * domain to the database.
     *
     * @param WebserivceIndex the primary key for the new functional domain
     * @return the new functional domain
     */
    @Override
    public com.alepo.product.ase.model.FunctionalDomain createFunctionalDomain(long WebserivceIndex)
    {
        return _functionalDomainLocalService.createFunctionalDomain(WebserivceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _functionalDomainLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the functional domain from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FunctionalDomainLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param functionalDomain the functional domain
     * @return the functional domain that was removed
     */
    @Override
    public com.alepo.product.ase.model.FunctionalDomain deleteFunctionalDomain(com.alepo.product.ase.model.FunctionalDomain functionalDomain)
    {
        return _functionalDomainLocalService.deleteFunctionalDomain(functionalDomain);
    }


    /**
     * Deletes the functional domain with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FunctionalDomainLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param WebserivceIndex the primary key of the functional domain
     * @return the functional domain that was removed
     * @throws PortalException if a functional domain with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.product.ase.model.FunctionalDomain deleteFunctionalDomain(long WebserivceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _functionalDomainLocalService.deleteFunctionalDomain(WebserivceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _functionalDomainLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _functionalDomainLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _functionalDomainLocalService.dynamicQuery();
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
        return _functionalDomainLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.product.ase.model.impl.FunctionalDomainModelImpl</code>.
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
        return _functionalDomainLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.product.ase.model.impl.FunctionalDomainModelImpl</code>.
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
        return _functionalDomainLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _functionalDomainLocalService.dynamicQueryCount(dynamicQuery);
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
        return _functionalDomainLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.product.ase.model.FunctionalDomain fetchFunctionalDomain(long WebserivceIndex)
    {
        return _functionalDomainLocalService.fetchFunctionalDomain(WebserivceIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _functionalDomainLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the functional domain with the primary key.
     *
     * @param WebserivceIndex the primary key of the functional domain
     * @return the functional domain
     * @throws PortalException if a functional domain with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.product.ase.model.FunctionalDomain getFunctionalDomain(long WebserivceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _functionalDomainLocalService.getFunctionalDomain(WebserivceIndex);
    }


    /**
     * Returns a range of all the functional domains.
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
     * <code>com.alepo.product.ase.model.impl.FunctionalDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of functional domains
     * @param end the upper bound of the range of functional domains (not inclusive)
     * @return the range of functional domains
     */
    @Override
    public java.util.List<com.alepo.product.ase.model.FunctionalDomain> getFunctionalDomains(int start, int end)
    {
        return _functionalDomainLocalService.getFunctionalDomains(start, end);
    }


    /**
     * Returns the number of functional domains.
     *
     * @return the number of functional domains
     */
    @Override
    public int getFunctionalDomainsCount()
    {
        return _functionalDomainLocalService.getFunctionalDomainsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _functionalDomainLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _functionalDomainLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _functionalDomainLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the functional domain in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FunctionalDomainLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param functionalDomain the functional domain
     * @return the functional domain that was updated
     */
    @Override
    public com.alepo.product.ase.model.FunctionalDomain updateFunctionalDomain(com.alepo.product.ase.model.FunctionalDomain functionalDomain)
    {
        return _functionalDomainLocalService.updateFunctionalDomain(functionalDomain);
    }


    @Override
    public FunctionalDomainLocalService getWrappedService()
    {
        return _functionalDomainLocalService;
    }


    @Override
    public void setWrappedService(FunctionalDomainLocalService functionalDomainLocalService)
    {
        _functionalDomainLocalService = functionalDomainLocalService;
    }

    private FunctionalDomainLocalService _functionalDomainLocalService;
}