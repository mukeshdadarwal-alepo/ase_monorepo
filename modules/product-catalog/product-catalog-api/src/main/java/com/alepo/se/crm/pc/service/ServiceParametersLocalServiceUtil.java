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

import com.alepo.se.crm.pc.model.ServiceParameters;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;


/**
 * Provides the local service utility for ServiceParameters. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.ServiceParametersLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceParametersLocalService
 * @generated
 */
public class ServiceParametersLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.ServiceParametersLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the service parameters to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceParameters the service parameters
     * @return the service parameters that was added
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    public static ServiceParameters addServiceParameters(ServiceParameters serviceParameters)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().addServiceParameters(serviceParameters);
    }


    public static void clearCache()
    {
        getService().clearCache();
    }


    /**
     * Clones the service parameters.
     *
     * @param olServiceParameters the ol service parameters
     * @param serviceIndex the new service index
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    public static void clonedServiceParameters(List<ServiceParameters> olServiceParameters, Long serviceIndex, Long serviceOptionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().clonedServiceParameters(olServiceParameters, serviceIndex, serviceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new service parameters with the primary key. Does not add the service
     * parameters to the database.
     *
     * @param serviceParameterIndex the primary key for the new service parameters
     * @return the new service parameters
     */
    public static ServiceParameters createServiceParameters(long serviceParameterIndex)
    {
        return getService().createServiceParameters(serviceParameterIndex);
    }


    /**
     * Delete the overRidden service parameter
     *
     * @param service Index
     * @param service option index
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    public static void deleteOverriddenServiceParameter(int serviceIndex, Long serviceOptionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().deleteOverriddenServiceParameter(serviceIndex, serviceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service parameters with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters that was removed
     * @throws PortalException if a service parameters with the primary key could not be
     *             found
     */
    public static ServiceParameters deleteServiceParameters(long serviceParameterIndex) throws PortalException
    {
        return getService().deleteServiceParameters(serviceParameterIndex);
    }


    /**
     * Deletes the service parameters from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceParameters the service parameters
     * @return the service parameters that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    public static ServiceParameters deleteServiceParameters(ServiceParameters serviceParameters)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().deleteServiceParameters(serviceParameters);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceParametersModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceParametersModelImpl</code>.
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


    public static ServiceParameters fetchServiceParameters(long serviceParameterIndex)
    {
        return getService().fetchServiceParameters(serviceParameterIndex);
    }


    /**
     * @param serviceIndex
     * @param targetParamName
     * @param taregetIndex
     * @return
     * @throws SystemException
     * @throws PortalException
     * @throws AlepoRollBackException fetches default value configured in the service
     *             parameter which is mapped to a give provisioningTarget and
     *             provisioningTarget Parameter
     */
    public static String fetchValueByProvisioningTargetAndTargetParam(int serviceIndex, String targetParamName, int taregetIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().fetchValueByProvisioningTargetAndTargetParam(serviceIndex, targetParamName, taregetIndex);
    }


    public static ServiceParameters findParameterServiceAndServiceOptions(String serviceParam, int serviceIndex, int serviceOptionIndex)
            throws SystemException
    {
        return getService().findParameterServiceAndServiceOptions(serviceParam, serviceIndex, serviceOptionIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static List<ServiceParameters> getAllParameters(int serviceIndex, int serviceOptionIndex) throws SystemException
    {
        return getService().getAllParameters(serviceIndex, serviceOptionIndex);
    }


    /**
     * Retrieves a map of all service parameters associated with a given service option.
     * This method throws a SystemException if it encounters issues during the retrieval
     * process.
     *
     * @param serviceIndex the service index
     * @param serviceIndex the service option index
     * @return A map of parameter names to ServiceParameters objects.
     * @throws SystemException If retrieval of parameters fails due to a system
     *             error. @AIGeneratedComment.
     */
    public static Map<String, ServiceParameters> getAllServiceParameter(int serviceIndex, long serviceOptionIndex) throws SystemException
    {
        return getService().getAllServiceParameter(serviceIndex, serviceOptionIndex);
    }


    /**
     * Retrieves a map of all service parameters associated with a given service option.
     * This method throws a SystemException if it encounters issues during the retrieval
     * process.
     *
     * @param serviceOption The ServiceOptions object for which parameters are to be
     *            retrieved.
     * @return A map of parameter names to ServiceParameters objects.
     * @throws SystemException If retrieval of parameters fails due to a system
     *             error. @AIGeneratedComment.
     */
    public static Map<String, ServiceParameters> getAllServiceParameter(com.alepo.se.crm.pc.model.ServiceOptions serviceOption) throws SystemException
    {
        return getService().getAllServiceParameter(serviceOption);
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
     * Returns the list of service overridden parameters.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @return the overriden service paramters
     * @throws SystemException the system exception
     */
    public static List<ServiceParameters> getOverridenServiceParamters(int serviceIndex, int serviceOptionIndex) throws SystemException
    {
        return getService().getOverridenServiceParamters(serviceIndex, serviceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the service parameter object, if exists with the service at service level
     * or overrides the parameter which has service transaction column containing input
     * date value or returns null if not.
     *
     * @param serviceOptionIndex the service option index
     * @param inputData the input data
     * @return the service parameter
     */
    public static ServiceParameters getServiceParameter(int serviceOptionIndex, int serviceIndex, String inputData)
    {
        return getService().getServiceParameter(serviceOptionIndex, serviceIndex, inputData);
    }


    public static List<ServiceParameters> getServiceParameterByInventoryType(int inventoryTypeIndex) throws SystemException
    {
        return getService().getServiceParameterByInventoryType(inventoryTypeIndex);
    }


    /**
     * Returns the service parameters with the primary key.
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters
     * @throws PortalException if a service parameters with the primary key could not be
     *             found
     */
    public static ServiceParameters getServiceParameters(long serviceParameterIndex) throws PortalException
    {
        return getService().getServiceParameters(serviceParameterIndex);
    }


    /**
     * Returns a range of all the service parameterses.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of service parameterses
     */
    public static List<ServiceParameters> getServiceParameterses(int start, int end)
    {
        return getService().getServiceParameterses(start, end);
    }


    /**
     * Returns the number of service parameterses.
     *
     * @return the number of service parameterses
     */
    public static int getServiceParametersesCount()
    {
        return getService().getServiceParametersesCount();
    }


    /**
     * Returns the list of service parameters.
     *
     * @param serviceIndex the service index
     * @return the service paramters
     * @throws SystemException the system exception
     */
    public static List<ServiceParameters> getServiceParamters(int serviceIndex) throws SystemException
    {
        return getService().getServiceParamters(serviceIndex);
    }


    /**
     * Returns the list of subscription identifier name.
     *
     * @throws SystemException the system exception
     */
    public static Set<String> getSubscriptionIdentifierParameterNameSet()
    {
        return getService().getSubscriptionIdentifierParameterNameSet();
    }


    public static Set<String> getSubscriptionIdentifierParameterNameSet(int serviceIndex)
    {
        return getService().getSubscriptionIdentifierParameterNameSet(serviceIndex);
    }


    public static List<ServiceParameters> getSubscriptionIdentifierParameters() throws SystemException
    {
        return getService().getSubscriptionIdentifierParameters();
    }


    public static boolean isAnyOtherSubscriptionIdentifierAlreadyExist(int serviceIndex, int serviceOptionIndex, long serviceParameterIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().isAnyOtherSubscriptionIdentifierAlreadyExist(serviceIndex, serviceOptionIndex, serviceParameterIndex);
    }


    /**
     * Updates the service parameters in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceParameters the service parameters
     * @return the service parameters that was updated
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    public static ServiceParameters updateServiceParameters(ServiceParameters serviceParameters)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().updateServiceParameters(serviceParameters);
    }


    public static ServiceParametersLocalService getService()
    {
        return _service;
    }

    private static volatile ServiceParametersLocalService _service;
}