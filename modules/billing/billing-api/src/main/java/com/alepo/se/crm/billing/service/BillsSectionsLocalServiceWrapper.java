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
package com.alepo.se.crm.billing.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link BillsSectionsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BillsSectionsLocalService
 * @generated
 */
public class BillsSectionsLocalServiceWrapper implements BillsSectionsLocalService, ServiceWrapper<BillsSectionsLocalService>
{

    public BillsSectionsLocalServiceWrapper(BillsSectionsLocalService billsSectionsLocalService)
    {
        _billsSectionsLocalService = billsSectionsLocalService;
    }


    /**
     * Adds the bills sections to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillsSectionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billsSections the bills sections
     * @return the bills sections that was added
     */
    @Override
    public com.alepo.se.crm.billing.model.BillsSections addBillsSections(com.alepo.se.crm.billing.model.BillsSections billsSections)
    {
        return _billsSectionsLocalService.addBillsSections(billsSections);
    }


    /**
     * Creates a new bills sections with the primary key. Does not add the bills sections
     * to the database.
     *
     * @param billsSectionsPK the primary key for the new bills sections
     * @return the new bills sections
     */
    @Override
    public com.alepo.se.crm.billing.model.BillsSections createBillsSections(
            com.alepo.se.crm.billing.service.persistence.BillsSectionsPK billsSectionsPK)
    {
        return _billsSectionsLocalService.createBillsSections(billsSectionsPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billsSectionsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the bills sections from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillsSectionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billsSections the bills sections
     * @return the bills sections that was removed
     */
    @Override
    public com.alepo.se.crm.billing.model.BillsSections deleteBillsSections(com.alepo.se.crm.billing.model.BillsSections billsSections)
    {
        return _billsSectionsLocalService.deleteBillsSections(billsSections);
    }


    /**
     * Deletes the bills sections with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillsSectionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections that was removed
     * @throws PortalException if a bills sections with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.billing.model.BillsSections deleteBillsSections(
            com.alepo.se.crm.billing.service.persistence.BillsSectionsPK billsSectionsPK) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billsSectionsLocalService.deleteBillsSections(billsSectionsPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billsSectionsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _billsSectionsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _billsSectionsLocalService.dynamicQuery();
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
        return _billsSectionsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.billing.model.impl.BillsSectionsModelImpl</code>.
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
        return _billsSectionsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.billing.model.impl.BillsSectionsModelImpl</code>.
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
        return _billsSectionsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _billsSectionsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _billsSectionsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.BillsSections fetchBillsSections(
            com.alepo.se.crm.billing.service.persistence.BillsSectionsPK billsSectionsPK)
    {
        return _billsSectionsLocalService.fetchBillsSections(billsSectionsPK);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _billsSectionsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the bills sections with the primary key.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections
     * @throws PortalException if a bills sections with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.billing.model.BillsSections getBillsSections(com.alepo.se.crm.billing.service.persistence.BillsSectionsPK billsSectionsPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billsSectionsLocalService.getBillsSections(billsSectionsPK);
    }


    /**
     * Returns a range of all the bills sectionses.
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
     * <code>com.alepo.se.crm.billing.model.impl.BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @return the range of bills sectionses
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.BillsSections> getBillsSectionses(int start, int end)
    {
        return _billsSectionsLocalService.getBillsSectionses(start, end);
    }


    /**
     * Returns the number of bills sectionses.
     *
     * @return the number of bills sectionses
     */
    @Override
    public int getBillsSectionsesCount()
    {
        return _billsSectionsLocalService.getBillsSectionsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _billsSectionsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _billsSectionsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billsSectionsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the bills sections in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillsSectionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billsSections the bills sections
     * @return the bills sections that was updated
     */
    @Override
    public com.alepo.se.crm.billing.model.BillsSections updateBillsSections(com.alepo.se.crm.billing.model.BillsSections billsSections)
    {
        return _billsSectionsLocalService.updateBillsSections(billsSections);
    }


    @Override
    public BillsSectionsLocalService getWrappedService()
    {
        return _billsSectionsLocalService;
    }


    @Override
    public void setWrappedService(BillsSectionsLocalService billsSectionsLocalService)
    {
        _billsSectionsLocalService = billsSectionsLocalService;
    }

    private BillsSectionsLocalService _billsSectionsLocalService;
}