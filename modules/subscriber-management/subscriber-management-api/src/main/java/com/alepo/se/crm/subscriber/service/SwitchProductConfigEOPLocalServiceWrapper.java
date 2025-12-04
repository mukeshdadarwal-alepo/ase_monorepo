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
 * Provides a wrapper for {@link SwitchProductConfigEOPLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPLocalService
 * @generated
 */
public class SwitchProductConfigEOPLocalServiceWrapper
        implements
            ServiceWrapper<SwitchProductConfigEOPLocalService>,
            SwitchProductConfigEOPLocalService
{

    public SwitchProductConfigEOPLocalServiceWrapper(SwitchProductConfigEOPLocalService switchProductConfigEOPLocalService)
    {
        _switchProductConfigEOPLocalService = switchProductConfigEOPLocalService;
    }


    /**
     * Adds the switch product config eop to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SwitchProductConfigEOPLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param switchProductConfigEOP the switch product config eop
     * @return the switch product config eop that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP addSwitchProductConfigEOP(
            com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP switchProductConfigEOP)
    {
        return _switchProductConfigEOPLocalService.addSwitchProductConfigEOP(switchProductConfigEOP);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _switchProductConfigEOPLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new switch product config eop with the primary key. Does not add the
     * switch product config eop to the database.
     *
     * @param planChangeRequestIndex the primary key for the new switch product config eop
     * @return the new switch product config eop
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP createSwitchProductConfigEOP(long planChangeRequestIndex)
    {
        return _switchProductConfigEOPLocalService.createSwitchProductConfigEOP(planChangeRequestIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _switchProductConfigEOPLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the switch product config eop with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SwitchProductConfigEOPLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planChangeRequestIndex the primary key of the switch product config eop
     * @return the switch product config eop that was removed
     * @throws PortalException if a switch product config eop with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP deleteSwitchProductConfigEOP(long planChangeRequestIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _switchProductConfigEOPLocalService.deleteSwitchProductConfigEOP(planChangeRequestIndex);
    }


    /**
     * Deletes the switch product config eop from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SwitchProductConfigEOPLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param switchProductConfigEOP the switch product config eop
     * @return the switch product config eop that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP deleteSwitchProductConfigEOP(
            com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP switchProductConfigEOP)
    {
        return _switchProductConfigEOPLocalService.deleteSwitchProductConfigEOP(switchProductConfigEOP);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _switchProductConfigEOPLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _switchProductConfigEOPLocalService.dynamicQuery();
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
        return _switchProductConfigEOPLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPModelImpl</code>.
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
        return _switchProductConfigEOPLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPModelImpl</code>.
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
        return _switchProductConfigEOPLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _switchProductConfigEOPLocalService.dynamicQueryCount(dynamicQuery);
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
        return _switchProductConfigEOPLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP fetchSwitchProductConfigEOP(long planChangeRequestIndex)
    {
        return _switchProductConfigEOPLocalService.fetchSwitchProductConfigEOP(planChangeRequestIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _switchProductConfigEOPLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _switchProductConfigEOPLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _switchProductConfigEOPLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _switchProductConfigEOPLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the switch product config eop with the primary key.
     *
     * @param planChangeRequestIndex the primary key of the switch product config eop
     * @return the switch product config eop
     * @throws PortalException if a switch product config eop with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP getSwitchProductConfigEOP(long planChangeRequestIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _switchProductConfigEOPLocalService.getSwitchProductConfigEOP(planChangeRequestIndex);
    }


    /**
     * Returns a range of all the switch product config eops.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of switch product config eops
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP> getSwitchProductConfigEOPs(int start, int end)
    {
        return _switchProductConfigEOPLocalService.getSwitchProductConfigEOPs(start, end);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP> getSwitchProductConfigEOPsByEffectiveDate(
            java.util.Date effectiveDate) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPLocalService.getSwitchProductConfigEOPsByEffectiveDate(effectiveDate);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP> getSwitchProductConfigEOPsByPlanIndex(long planIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPLocalService.getSwitchProductConfigEOPsByPlanIndex(planIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP> getSwitchProductConfigEOPsByUserIndex(long userIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPLocalService.getSwitchProductConfigEOPsByUserIndex(userIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP> getSwitchProductConfigEOPsByUserIndexAndOperationType(
            long userIndex, String operationType) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPLocalService.getSwitchProductConfigEOPsByUserIndexAndOperationType(userIndex, operationType);
    }


    /**
     * Returns the number of switch product config eops.
     *
     * @return the number of switch product config eops
     */
    @Override
    public int getSwitchProductConfigEOPsCount()
    {
        return _switchProductConfigEOPLocalService.getSwitchProductConfigEOPsCount();
    }


    /**
     * Updates the switch product config eop in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SwitchProductConfigEOPLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param switchProductConfigEOP the switch product config eop
     * @return the switch product config eop that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP updateSwitchProductConfigEOP(
            com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP switchProductConfigEOP)
    {
        return _switchProductConfigEOPLocalService.updateSwitchProductConfigEOP(switchProductConfigEOP);
    }


    @Override
    public SwitchProductConfigEOPLocalService getWrappedService()
    {
        return _switchProductConfigEOPLocalService;
    }


    @Override
    public void setWrappedService(SwitchProductConfigEOPLocalService switchProductConfigEOPLocalService)
    {
        _switchProductConfigEOPLocalService = switchProductConfigEOPLocalService;
    }

    private SwitchProductConfigEOPLocalService _switchProductConfigEOPLocalService;
}