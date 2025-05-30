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
 * Provides a wrapper for {@link SwitchProductConfigEOPDetailsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPDetailsLocalService
 * @generated
 */
public class SwitchProductConfigEOPDetailsLocalServiceWrapper
        implements
            ServiceWrapper<SwitchProductConfigEOPDetailsLocalService>,
            SwitchProductConfigEOPDetailsLocalService
{

    public SwitchProductConfigEOPDetailsLocalServiceWrapper(SwitchProductConfigEOPDetailsLocalService switchProductConfigEOPDetailsLocalService)
    {
        _switchProductConfigEOPDetailsLocalService = switchProductConfigEOPDetailsLocalService;
    }


    /**
     * Adds the switch product config eop details to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SwitchProductConfigEOPDetailsLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param switchProductConfigEOPDetails the switch product config eop details
     * @return the switch product config eop details that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails addSwitchProductConfigEOPDetails(
            com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        return _switchProductConfigEOPDetailsLocalService.addSwitchProductConfigEOPDetails(switchProductConfigEOPDetails);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _switchProductConfigEOPDetailsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new switch product config eop details with the primary key. Does not add
     * the switch product config eop details to the database.
     *
     * @param planChangeDetailsIndex the primary key for the new switch product config eop
     *            details
     * @return the new switch product config eop details
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails createSwitchProductConfigEOPDetails(long planChangeDetailsIndex)
    {
        return _switchProductConfigEOPDetailsLocalService.createSwitchProductConfigEOPDetails(planChangeDetailsIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails createSwitchProductConfigEOPDetails(
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption, java.util.Map<String, String> inputDataParam)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPDetailsLocalService.createSwitchProductConfigEOPDetails(subscriber, subscriberDetail, serviceOption,
                inputDataParam);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails createSwitchProductConfigEOPDetails(
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption, java.util.Map<String, String> inputDataParam, long servicesTransactionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPDetailsLocalService.createSwitchProductConfigEOPDetails(subscriber, subscriberDetail, serviceOption,
                inputDataParam, servicesTransactionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _switchProductConfigEOPDetailsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the switch product config eop details with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SwitchProductConfigEOPDetailsLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param planChangeDetailsIndex the primary key of the switch product config eop
     *            details
     * @return the switch product config eop details that was removed
     * @throws PortalException if a switch product config eop details with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails deleteSwitchProductConfigEOPDetails(long planChangeDetailsIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _switchProductConfigEOPDetailsLocalService.deleteSwitchProductConfigEOPDetails(planChangeDetailsIndex);
    }


    /**
     * Deletes the switch product config eop details from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SwitchProductConfigEOPDetailsLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param switchProductConfigEOPDetails the switch product config eop details
     * @return the switch product config eop details that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails deleteSwitchProductConfigEOPDetails(
            com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        return _switchProductConfigEOPDetailsLocalService.deleteSwitchProductConfigEOPDetails(switchProductConfigEOPDetails);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _switchProductConfigEOPDetailsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _switchProductConfigEOPDetailsLocalService.dynamicQuery();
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
        return _switchProductConfigEOPDetailsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPDetailsModelImpl</code>.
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
        return _switchProductConfigEOPDetailsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPDetailsModelImpl</code>.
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
        return _switchProductConfigEOPDetailsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _switchProductConfigEOPDetailsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _switchProductConfigEOPDetailsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails fetchSwitchProductConfigEOPDetails(long planChangeDetailsIndex)
    {
        return _switchProductConfigEOPDetailsLocalService.fetchSwitchProductConfigEOPDetails(planChangeDetailsIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _switchProductConfigEOPDetailsLocalService.getActionableDynamicQuery();
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails> getByPlanChangeRequest(long planChangeRequestIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPDetailsLocalService.getByPlanChangeRequest(planChangeRequestIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails getByPlanChangeRequestIndexAndServiceTransactionIndex(
            long planChangeRequestIndex, long serviceTransactionIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPDetailsLocalService.getByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex,
                serviceTransactionIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails getByServiceTransactionIndex(long serviceTransactionIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPDetailsLocalService.getByServiceTransactionIndex(serviceTransactionIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails> getBySubscriptionIdAndState(
            long subscriptionIdentifierIndex, int state) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPDetailsLocalService.getBySubscriptionIdAndState(subscriptionIdentifierIndex, state);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails> getByUserIndex(long userIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPDetailsLocalService.getByUserIndex(userIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails> getByUserIndexAndCommandState(long userIndex,
            int commandState) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPDetailsLocalService.getByUserIndexAndCommandState(userIndex, commandState);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails> getByUserIndexAndServiceTransactionIndex(long userIndex,
            long serviceTransactionIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _switchProductConfigEOPDetailsLocalService.getByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _switchProductConfigEOPDetailsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _switchProductConfigEOPDetailsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _switchProductConfigEOPDetailsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the switch product config eop details with the primary key.
     *
     * @param planChangeDetailsIndex the primary key of the switch product config eop
     *            details
     * @return the switch product config eop details
     * @throws PortalException if a switch product config eop details with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails getSwitchProductConfigEOPDetails(long planChangeDetailsIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _switchProductConfigEOPDetailsLocalService.getSwitchProductConfigEOPDetails(planChangeDetailsIndex);
    }


    /**
     * Returns a range of all the switch product config eop detailses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of switch product config eop detailses
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails> getSwitchProductConfigEOPDetailses(int start, int end)
    {
        return _switchProductConfigEOPDetailsLocalService.getSwitchProductConfigEOPDetailses(start, end);
    }


    /**
     * Returns the number of switch product config eop detailses.
     *
     * @return the number of switch product config eop detailses
     */
    @Override
    public int getSwitchProductConfigEOPDetailsesCount()
    {
        return _switchProductConfigEOPDetailsLocalService.getSwitchProductConfigEOPDetailsesCount();
    }


    @Override
    public void processSwitchProductDepositAmount(com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails switchProductConfigEOPDetails,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOptions, String waiverAmount, long contractIndex, String depositObjString)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _switchProductConfigEOPDetailsLocalService.processSwitchProductDepositAmount(switchProductConfigEOPDetails, serviceOptions, waiverAmount,
                contractIndex, depositObjString);
    }


    @Override
    public void setParameterValueInColumn(String inputData, String storeValueIn,
            com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails switchProductConfig)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        _switchProductConfigEOPDetailsLocalService.setParameterValueInColumn(inputData, storeValueIn, switchProductConfig);
    }


    @Override
    public void storeParameterValue(String inputData, String columnName, String tableName,
            com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails switchProductConfig)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        _switchProductConfigEOPDetailsLocalService.storeParameterValue(inputData, columnName, tableName, switchProductConfig);
    }


    /**
     * Updates the switch product config eop details in the database or adds it if it does
     * not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SwitchProductConfigEOPDetailsLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param switchProductConfigEOPDetails the switch product config eop details
     * @return the switch product config eop details that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails updateSwitchProductConfigEOPDetails(
            com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        return _switchProductConfigEOPDetailsLocalService.updateSwitchProductConfigEOPDetails(switchProductConfigEOPDetails);
    }


    @Override
    public SwitchProductConfigEOPDetailsLocalService getWrappedService()
    {
        return _switchProductConfigEOPDetailsLocalService;
    }


    @Override
    public void setWrappedService(SwitchProductConfigEOPDetailsLocalService switchProductConfigEOPDetailsLocalService)
    {
        _switchProductConfigEOPDetailsLocalService = switchProductConfigEOPDetailsLocalService;
    }

    private SwitchProductConfigEOPDetailsLocalService _switchProductConfigEOPDetailsLocalService;
}