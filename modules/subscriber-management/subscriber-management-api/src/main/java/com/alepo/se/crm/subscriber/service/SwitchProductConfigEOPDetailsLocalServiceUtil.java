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

import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;


/**
 * Provides the local service utility for SwitchProductConfigEOPDetails. This utility
 * wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.SwitchProductConfigEOPDetailsLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPDetailsLocalService
 * @generated
 */
public class SwitchProductConfigEOPDetailsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * SwitchProductConfigEOPDetailsLocalServiceImpl</code> and rerun ServiceBuilder to
     * regenerate this class.
     */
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
    public static SwitchProductConfigEOPDetails addSwitchProductConfigEOPDetails(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        return getService().addSwitchProductConfigEOPDetails(switchProductConfigEOPDetails);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new switch product config eop details with the primary key. Does not add
     * the switch product config eop details to the database.
     *
     * @param planChangeDetailsIndex the primary key for the new switch product config eop
     *            details
     * @return the new switch product config eop details
     */
    public static SwitchProductConfigEOPDetails createSwitchProductConfigEOPDetails(long planChangeDetailsIndex)
    {
        return getService().createSwitchProductConfigEOPDetails(planChangeDetailsIndex);
    }


    public static SwitchProductConfigEOPDetails createSwitchProductConfigEOPDetails(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            Map<String, String> inputDataParam)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().createSwitchProductConfigEOPDetails(subscriber, subscriberDetail, serviceOption, inputDataParam);
    }


    public static SwitchProductConfigEOPDetails createSwitchProductConfigEOPDetails(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            Map<String, String> inputDataParam, long servicesTransactionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().createSwitchProductConfigEOPDetails(subscriber, subscriberDetail, serviceOption, inputDataParam,
                servicesTransactionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static SwitchProductConfigEOPDetails deleteSwitchProductConfigEOPDetails(long planChangeDetailsIndex) throws PortalException
    {
        return getService().deleteSwitchProductConfigEOPDetails(planChangeDetailsIndex);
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
    public static SwitchProductConfigEOPDetails deleteSwitchProductConfigEOPDetails(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        return getService().deleteSwitchProductConfigEOPDetails(switchProductConfigEOPDetails);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static SwitchProductConfigEOPDetails fetchSwitchProductConfigEOPDetails(long planChangeDetailsIndex)
    {
        return getService().fetchSwitchProductConfigEOPDetails(planChangeDetailsIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static List<SwitchProductConfigEOPDetails> getByPlanChangeRequest(long planChangeRequestIndex) throws SystemException
    {
        return getService().getByPlanChangeRequest(planChangeRequestIndex);
    }


    public static SwitchProductConfigEOPDetails getByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException, SystemException
    {
        return getService().getByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex, serviceTransactionIndex);
    }


    public static SwitchProductConfigEOPDetails getByServiceTransactionIndex(long serviceTransactionIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException, SystemException
    {
        return getService().getByServiceTransactionIndex(serviceTransactionIndex);
    }


    public static List<SwitchProductConfigEOPDetails> getBySubscriptionIdAndState(long subscriptionIdentifierIndex, int state) throws SystemException
    {
        return getService().getBySubscriptionIdAndState(subscriptionIdentifierIndex, state);
    }


    public static List<SwitchProductConfigEOPDetails> getByUserIndex(long userIndex) throws SystemException
    {
        return getService().getByUserIndex(userIndex);
    }


    public static List<SwitchProductConfigEOPDetails> getByUserIndexAndCommandState(long userIndex, int commandState) throws SystemException
    {
        return getService().getByUserIndexAndCommandState(userIndex, commandState);
    }


    public static List<SwitchProductConfigEOPDetails> getByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex)
            throws SystemException
    {
        return getService().getByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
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
    public static SwitchProductConfigEOPDetails getSwitchProductConfigEOPDetails(long planChangeDetailsIndex) throws PortalException
    {
        return getService().getSwitchProductConfigEOPDetails(planChangeDetailsIndex);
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
    public static List<SwitchProductConfigEOPDetails> getSwitchProductConfigEOPDetailses(int start, int end)
    {
        return getService().getSwitchProductConfigEOPDetailses(start, end);
    }


    /**
     * Returns the number of switch product config eop detailses.
     *
     * @return the number of switch product config eop detailses
     */
    public static int getSwitchProductConfigEOPDetailsesCount()
    {
        return getService().getSwitchProductConfigEOPDetailsesCount();
    }


    public static void processSwitchProductDepositAmount(SwitchProductConfigEOPDetails switchProductConfigEOPDetails,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOptions, String waiverAmount, long contractIndex, String depositObjString)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().processSwitchProductDepositAmount(switchProductConfigEOPDetails, serviceOptions, waiverAmount, contractIndex, depositObjString);
    }


    public static void setParameterValueInColumn(String inputData, String storeValueIn, SwitchProductConfigEOPDetails switchProductConfig)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        getService().setParameterValueInColumn(inputData, storeValueIn, switchProductConfig);
    }


    public static void storeParameterValue(String inputData, String columnName, String tableName, SwitchProductConfigEOPDetails switchProductConfig)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        getService().storeParameterValue(inputData, columnName, tableName, switchProductConfig);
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
    public static SwitchProductConfigEOPDetails updateSwitchProductConfigEOPDetails(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        return getService().updateSwitchProductConfigEOPDetails(switchProductConfigEOPDetails);
    }


    public static SwitchProductConfigEOPDetailsLocalService getService()
    {
        return _service;
    }

    private static volatile SwitchProductConfigEOPDetailsLocalService _service;
}