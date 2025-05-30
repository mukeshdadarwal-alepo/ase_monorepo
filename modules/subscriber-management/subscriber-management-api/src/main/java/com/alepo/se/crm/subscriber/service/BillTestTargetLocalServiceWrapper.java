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
 * Provides a wrapper for {@link BillTestTargetLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BillTestTargetLocalService
 * @generated
 */
public class BillTestTargetLocalServiceWrapper implements BillTestTargetLocalService, ServiceWrapper<BillTestTargetLocalService>
{

    public BillTestTargetLocalServiceWrapper(BillTestTargetLocalService billTestTargetLocalService)
    {
        _billTestTargetLocalService = billTestTargetLocalService;
    }


    /**
     * Adds the bill test target to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestTargetLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestTarget the bill test target
     * @return the bill test target that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestTarget addBillTestTarget(com.alepo.se.crm.subscriber.model.BillTestTarget billTestTarget)
    {
        return _billTestTargetLocalService.addBillTestTarget(billTestTarget);
    }


    /**
     * Creates a new bill test target with the primary key. Does not add the bill test
     * target to the database.
     *
     * @param billTestTargetIndex the primary key for the new bill test target
     * @return the new bill test target
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestTarget createBillTestTarget(long billTestTargetIndex)
    {
        return _billTestTargetLocalService.createBillTestTarget(billTestTargetIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billTestTargetLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the bill test target from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestTargetLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestTarget the bill test target
     * @return the bill test target that was removed
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestTarget deleteBillTestTarget(com.alepo.se.crm.subscriber.model.BillTestTarget billTestTarget)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _billTestTargetLocalService.deleteBillTestTarget(billTestTarget);
    }


    /**
     * Deletes the bill test target with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestTargetLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target that was removed
     * @throws PortalException if a bill test target with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestTarget deleteBillTestTarget(long billTestTargetIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billTestTargetLocalService.deleteBillTestTarget(billTestTargetIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billTestTargetLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _billTestTargetLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _billTestTargetLocalService.dynamicQuery();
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
        return _billTestTargetLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestTargetModelImpl</code>.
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
        return _billTestTargetLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestTargetModelImpl</code>.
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
        return _billTestTargetLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _billTestTargetLocalService.dynamicQueryCount(dynamicQuery);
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
        return _billTestTargetLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BillTestTarget fetchBillTestTarget(long billTestTargetIndex)
    {
        return _billTestTargetLocalService.fetchBillTestTarget(billTestTargetIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _billTestTargetLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the bill test target with the primary key.
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target
     * @throws PortalException if a bill test target with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestTarget getBillTestTarget(long billTestTargetIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billTestTargetLocalService.getBillTestTarget(billTestTargetIndex);
    }


    /**
     * Returns a range of all the bill test targets.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @return the range of bill test targets
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BillTestTarget> getBillTestTargets(int start, int end)
    {
        return _billTestTargetLocalService.getBillTestTargets(start, end);
    }


    /**
     * Returns the number of bill test targets.
     *
     * @return the number of bill test targets
     */
    @Override
    public int getBillTestTargetsCount()
    {
        return _billTestTargetLocalService.getBillTestTargetsCount();
    }


    /**
     * Retrieves a BillTestTarget entity based on its name.
     *
     * This method searches for a BillTestTarget entity with the specified name. If found,
     * it returns the entity, otherwise, it throws a NoSuchBillTestTargetException. If the
     * operation cannot be completed due to a system error, a SystemException is thrown.
     *
     * @param billTestTargetName The name of the BillTestTarget to retrieve.
     * @return The BillTestTarget entity with the specified name.
     * @throws SystemException If there is a system-level error that prevents the
     *             operation.
     * @throws NoSuchBillTestTargetException If no BillTestTarget is found with the given
     *             name. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestTarget getByBillTestTargetName(String billTestTargetName)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billTestTargetLocalService.getByBillTestTargetName(billTestTargetName);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _billTestTargetLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _billTestTargetLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billTestTargetLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the bill test target in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestTargetLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestTarget the bill test target
     * @return the bill test target that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestTarget updateBillTestTarget(com.alepo.se.crm.subscriber.model.BillTestTarget billTestTarget)
    {
        return _billTestTargetLocalService.updateBillTestTarget(billTestTarget);
    }


    @Override
    public BillTestTargetLocalService getWrappedService()
    {
        return _billTestTargetLocalService;
    }


    @Override
    public void setWrappedService(BillTestTargetLocalService billTestTargetLocalService)
    {
        _billTestTargetLocalService = billTestTargetLocalService;
    }

    private BillTestTargetLocalService _billTestTargetLocalService;
}