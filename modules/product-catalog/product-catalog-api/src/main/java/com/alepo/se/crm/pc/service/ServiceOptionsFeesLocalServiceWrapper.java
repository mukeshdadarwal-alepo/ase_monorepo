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
 * Provides a wrapper for {@link ServiceOptionsFeesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsFeesLocalService
 * @generated
 */
public class ServiceOptionsFeesLocalServiceWrapper implements ServiceOptionsFeesLocalService, ServiceWrapper<ServiceOptionsFeesLocalService>
{

    public ServiceOptionsFeesLocalServiceWrapper(ServiceOptionsFeesLocalService serviceOptionsFeesLocalService)
    {
        _serviceOptionsFeesLocalService = serviceOptionsFeesLocalService;
    }


    /**
     * Adds the service options fees to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionsFees the service options fees
     * @return the service options fees that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionsFees addServiceOptionsFees(com.alepo.se.crm.pc.model.ServiceOptionsFees serviceOptionsFees)
    {
        return _serviceOptionsFeesLocalService.addServiceOptionsFees(serviceOptionsFees);
    }


    /**
     * clone existing ServiceOptionFees from existing ServiceOption to new ServiceOption
     */
    @Override
    public void cloneServiceOptionFees(long oldServiceOptionIndex, long newServiceOptionIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        _serviceOptionsFeesLocalService.cloneServiceOptionFees(oldServiceOptionIndex, newServiceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionsFeesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new service options fees with the primary key. Does not add the service
     * options fees to the database.
     *
     * @param serviceOptionFeeIndex the primary key for the new service options fees
     * @return the new service options fees
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionsFees createServiceOptionsFees(long serviceOptionFeeIndex)
    {
        return _serviceOptionsFeesLocalService.createServiceOptionsFees(serviceOptionFeeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionsFeesLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service options fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees that was removed
     * @throws PortalException if a service options fees with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionsFees deleteServiceOptionsFees(long serviceOptionFeeIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionsFeesLocalService.deleteServiceOptionsFees(serviceOptionFeeIndex);
    }


    /**
     * Deletes the service options fees from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionsFees the service options fees
     * @return the service options fees that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionsFees deleteServiceOptionsFees(com.alepo.se.crm.pc.model.ServiceOptionsFees serviceOptionsFees)
    {
        return _serviceOptionsFeesLocalService.deleteServiceOptionsFees(serviceOptionsFees);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _serviceOptionsFeesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _serviceOptionsFeesLocalService.dynamicQuery();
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
        return _serviceOptionsFeesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsFeesModelImpl</code>.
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
        return _serviceOptionsFeesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsFeesModelImpl</code>.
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
        return _serviceOptionsFeesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _serviceOptionsFeesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _serviceOptionsFeesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionsFees fetchServiceOptionsFees(long serviceOptionFeeIndex)
    {
        return _serviceOptionsFeesLocalService.fetchServiceOptionsFees(serviceOptionFeeIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceOptionsFees> findByServiceOption(long serviceOptionIndex)
    {
        return _serviceOptionsFeesLocalService.findByServiceOption(serviceOptionIndex);
    }


    /**
     * Finds ServiceOptionsFees by the service option index and fee category.
     *
     * @param serviceOptionIndex The index of the service option
     * @param feeCategory The category of the fee
     * @return A list of ServiceOptionsFees found for the given service option index and
     *         fee category, or null if not found or an error occurs
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceOptionsFees> findByServiceOptionAndFeeCategory(long serviceOptionIndex, int feeCategory)
    {
        return _serviceOptionsFeesLocalService.findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory);
    }


    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionsFees findByServiceOptionAndFeeType(long serviceOptionIndex, long feeTypeIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionsFeesLocalService.findByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex);
    }


    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionsFees findByServiceOptionAndFeeTypeGLCode(long serviceOptionIndex, int glCode)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionsFeesLocalService.findByServiceOptionAndFeeTypeGLCode(serviceOptionIndex, glCode);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _serviceOptionsFeesLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _serviceOptionsFeesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _serviceOptionsFeesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionsFeesLocalService.getPersistedModel(primaryKeyObj);
    }


    @Override
    public java.util.List<Object> getReferenceColumns(String referenceTable) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionsFeesLocalService.getReferenceColumns(referenceTable);
    }


    /**
     * Returns the service options fees with the primary key.
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees
     * @throws PortalException if a service options fees with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionsFees getServiceOptionsFees(long serviceOptionFeeIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceOptionsFeesLocalService.getServiceOptionsFees(serviceOptionFeeIndex);
    }


    /**
     * Returns a range of all the service options feeses.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of service options feeses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceOptionsFees> getServiceOptionsFeeses(int start, int end)
    {
        return _serviceOptionsFeesLocalService.getServiceOptionsFeeses(start, end);
    }


    /**
     * Returns the number of service options feeses.
     *
     * @return the number of service options feeses
     */
    @Override
    public int getServiceOptionsFeesesCount()
    {
        return _serviceOptionsFeesLocalService.getServiceOptionsFeesesCount();
    }


    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionsFees updateServiceOptionsFees(long serviceOptionIndex, long feeTypeIndex, double feeAmount,
            String optionFeePriceColumn, double feeMultiplier, boolean formulateFeeFlag, int feeCategory)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceOptionsFeesLocalService.updateServiceOptionsFees(serviceOptionIndex, feeTypeIndex, feeAmount, optionFeePriceColumn,
                feeMultiplier, formulateFeeFlag, feeCategory);
    }


    /**
     * Updates the service options fees in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionsFees the service options fees
     * @return the service options fees that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceOptionsFees updateServiceOptionsFees(com.alepo.se.crm.pc.model.ServiceOptionsFees serviceOptionsFees)
    {
        return _serviceOptionsFeesLocalService.updateServiceOptionsFees(serviceOptionsFees);
    }


    @Override
    public ServiceOptionsFeesLocalService getWrappedService()
    {
        return _serviceOptionsFeesLocalService;
    }


    @Override
    public void setWrappedService(ServiceOptionsFeesLocalService serviceOptionsFeesLocalService)
    {
        _serviceOptionsFeesLocalService = serviceOptionsFeesLocalService;
    }

    private ServiceOptionsFeesLocalService _serviceOptionsFeesLocalService;
}