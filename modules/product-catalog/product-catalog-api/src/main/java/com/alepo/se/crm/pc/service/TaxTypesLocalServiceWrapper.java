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
 * Provides a wrapper for {@link TaxTypesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TaxTypesLocalService
 * @generated
 */
public class TaxTypesLocalServiceWrapper implements ServiceWrapper<TaxTypesLocalService>, TaxTypesLocalService
{

    public TaxTypesLocalServiceWrapper(TaxTypesLocalService taxTypesLocalService)
    {
        _taxTypesLocalService = taxTypesLocalService;
    }


    /**
     * Adds the tax types to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TaxTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param taxTypes the tax types
     * @return the tax types that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.TaxTypes addTaxTypes(com.alepo.se.crm.pc.model.TaxTypes taxTypes)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _taxTypesLocalService.addTaxTypes(taxTypes);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _taxTypesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new tax types with the primary key. Does not add the tax types to the
     * database.
     *
     * @param taxTypeIndex the primary key for the new tax types
     * @return the new tax types
     */
    @Override
    public com.alepo.se.crm.pc.model.TaxTypes createTaxTypes(long taxTypeIndex)
    {
        return _taxTypesLocalService.createTaxTypes(taxTypeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _taxTypesLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the tax types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TaxTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param taxTypeIndex the primary key of the tax types
     * @return the tax types that was removed
     * @throws PortalException if a tax types with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.TaxTypes deleteTaxTypes(long taxTypeIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _taxTypesLocalService.deleteTaxTypes(taxTypeIndex);
    }


    /**
     * Deletes the tax types from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TaxTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param taxTypes the tax types
     * @return the tax types that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.TaxTypes deleteTaxTypes(com.alepo.se.crm.pc.model.TaxTypes taxTypes)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _taxTypesLocalService.deleteTaxTypes(taxTypes);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _taxTypesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _taxTypesLocalService.dynamicQuery();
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
        return _taxTypesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.TaxTypesModelImpl</code>.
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
        return _taxTypesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.TaxTypesModelImpl</code>.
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
        return _taxTypesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _taxTypesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _taxTypesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.TaxTypes fetchTaxTypes(long taxTypeIndex)
    {
        return _taxTypesLocalService.fetchTaxTypes(taxTypeIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _taxTypesLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _taxTypesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _taxTypesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _taxTypesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the tax types with the primary key.
     *
     * @param taxTypeIndex the primary key of the tax types
     * @return the tax types
     * @throws PortalException if a tax types with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.TaxTypes getTaxTypes(long taxTypeIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _taxTypesLocalService.getTaxTypes(taxTypeIndex);
    }


    /**
     * Retrieves a TaxTypes object based on the given name.
     *
     * @param name The name of the tax type to retrieve.
     * @return The TaxTypes object associated with the specified name, or null if not
     *         found.
     * @throws SystemException if there is an issue with the underlying system or database
     *             access. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.TaxTypes getTaxTypes(String name) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _taxTypesLocalService.getTaxTypes(name);
    }


    /**
     * Returns a range of all the tax typeses.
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
     * <code>com.alepo.se.crm.pc.model.impl.TaxTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @return the range of tax typeses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.TaxTypes> getTaxTypeses(int start, int end)
    {
        return _taxTypesLocalService.getTaxTypeses(start, end);
    }


    /**
     * Returns the number of tax typeses.
     *
     * @return the number of tax typeses
     */
    @Override
    public int getTaxTypesesCount()
    {
        return _taxTypesLocalService.getTaxTypesesCount();
    }


    /**
     * Updates the tax types in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TaxTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param taxTypes the tax types
     * @return the tax types that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.TaxTypes updateTaxTypes(com.alepo.se.crm.pc.model.TaxTypes taxTypes)
    {
        return _taxTypesLocalService.updateTaxTypes(taxTypes);
    }


    @Override
    public TaxTypesLocalService getWrappedService()
    {
        return _taxTypesLocalService;
    }


    @Override
    public void setWrappedService(TaxTypesLocalService taxTypesLocalService)
    {
        _taxTypesLocalService = taxTypesLocalService;
    }

    private TaxTypesLocalService _taxTypesLocalService;
}