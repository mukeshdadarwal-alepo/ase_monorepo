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


    /**
     * Clears the cache used to store service parameters and other related information.
     * This method should be called to ensure that stale data is not used in subsequent
     * operations.
     *
     * @AIGeneratedComment.
     */
    public static void clearCache()
    {
        getService().clearCache();
    }


    /**
     * Clones a list of service parameters to a new service and service option based on
     * the provided indices. This method is typically used when creating a new service
     * option that should inherit parameters from an existing one.
     *
     * @param olServiceParameters The original list of service parameters to clone.
     * @param serviceIndex The index of the new service to associate with the cloned
     *            parameters.
     * @param serviceOptionIndex The index of the new service option to associate with the
     *            cloned parameters. @AIGeneratedComment.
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
     * Deletes overridden service parameters identified by the given service index and
     * service option index. This operation is used to remove customizations for a service
     * option, reverting it to default parameters.
     *
     * @param serviceIndex The index of the service whose overridden parameters are to be
     *            deleted.
     * @param serviceOptionIndex The index of the service option whose overridden
     *            parameters are to be deleted.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     * @throws AlepoRollBackException If the transaction needs to be rolled back due to an
     *             inconsistency or error. @AIGeneratedComment.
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
     * Fetches the value associated with a provisioning target and its specific parameter
     * based on the provided indices.
     *
     * @param serviceIndex The index identifying the service in the context.
     * @param targetParamName The name of the target parameter to fetch the value for.
     * @param taregetIndex The index identifying the target in the context.
     * @return The fetched value as a String, or null if no value is
     *         found. @AIGeneratedComment.
     */
    public static String fetchValueByProvisioningTargetAndTargetParam(int serviceIndex, String targetParamName, int taregetIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().fetchValueByProvisioningTargetAndTargetParam(serviceIndex, targetParamName, taregetIndex);
    }


    /**
     * Finds and returns the service parameters associated with a specific service and
     * service option. This method is useful for determining the effective parameters that
     * apply to a service option, including any overrides.
     *
     * @param serviceParam The name of the service parameter to find.
     * @param serviceIndex The index of the service associated with the parameter.
     * @param serviceOptionIndex The index of the service option associated with the
     *            parameter.
     * @return The service parameters object if found, otherwise
     *         null. @AIGeneratedComment.
     */
    public static ServiceParameters findParameterServiceAndServiceOptions(String serviceParam, int serviceIndex, int serviceOptionIndex)
            throws SystemException
    {
        return getService().findParameterServiceAndServiceOptions(serviceParam, serviceIndex, serviceOptionIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves all parameters for a given service and service option index. This method
     * may throw a SystemException if it encounters issues during retrieval.
     *
     * @param serviceIndex The index of the service.
     * @param serviceOptionIndex The index of the service option.
     * @return A list of ServiceParameters for the specified service and option index.
     * @throws SystemException If retrieval of parameters fails due to a system
     *             error. @AIGeneratedComment.
     */
    public static List<ServiceParameters> getAllParameters(int serviceIndex, int serviceOptionIndex) throws SystemException
    {
        return getService().getAllParameters(serviceIndex, serviceOptionIndex);
    }


    /**
     * Retrieves a map of all service parameters associated with a given service option.
     * This method throws a SystemException if it encounters issues during the retrieval
     * process.
     *
     * @param serviceIndex The service index
     * @param serviceOptionIndex The service option index
     * @return A map of parameter names to ServiceParameters objects.
     * @throws SystemException If retrieval of parameters fails due to a system
     *             error. @AIGeneratedComment.
     */
    public static Map<String, ServiceParameters> getAllServiceParameter(int serviceIndex, long serviceOptionIndex)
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
    public static Map<String, ServiceParameters> getAllServiceParameter(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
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
     * Obtains a list of overridden service parameters for a specified service and service
     * option index. It throws a SystemException in case of retrieval issues.
     *
     * @param serviceIndex The index of the service.
     * @param serviceOptionIndex The index of the service option.
     * @return A list of overridden ServiceParameters.
     * @throws SystemException If the retrieval process encounters a system
     *             error. @AIGeneratedComment.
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
     * Gets a specific ServiceParameters instance based on the service option index,
     * service index, and input data.
     *
     * @param serviceOptionIndex The index representing the service option.
     * @param serviceIndex The index representing the service.
     * @param inputData The input data used to identify the specific ServiceParameters.
     * @return The corresponding ServiceParameters object, or null if no matching
     *         parameter is found. @AIGeneratedComment.
     */
    public static ServiceParameters getServiceParameter(int serviceOptionIndex, int serviceIndex, String inputData)
    {
        return getService().getServiceParameter(serviceOptionIndex, serviceIndex, inputData);
    }


    /**
     * Retrieves a list of service parameters associated with a specific inventory type.
     * This method is useful for filtering service parameters that are applicable to a
     * particular type of inventory.
     *
     * @param inventoryTypeIndex The index of the inventory type for which to retrieve the
     *            service parameters.
     * @return A list of service parameters associated with the specified inventory type.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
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
     * Fetches a list of ServiceParameters based on the service index provided. In case of
     * failure during the process, a SystemException is thrown.
     *
     * @param serviceIndex The index identifying the service.
     * @return A list of ServiceParameters associated with the given service index.
     * @throws SystemException If there is an error in retrieving the service
     *             parameters. @AIGeneratedComment.
     */
    public static List<ServiceParameters> getServiceParamters(int serviceIndex) throws SystemException
    {
        return getService().getServiceParamters(serviceIndex);
    }


    /**
     * Retrieves a set of all subscription identifier parameter names. This set maintains
     * the order of insertion and ensures that the parameter names are unique.
     *
     * @return A set of unique subscription identifier parameter
     *         names. @AIGeneratedComment.
     */
    public static Set<String> getSubscriptionIdentifierParameterNameSet()
    {
        return getService().getSubscriptionIdentifierParameterNameSet();
    }


    /**
     * Retrieves a set of subscription identifier parameter names for a given service
     * index. The set maintains the order of insertion and ensures that parameter names
     * are unique.
     *
     * @param serviceIndex The index of the service to retrieve identifier parameter names
     *            for.
     * @return A set of unique subscription identifier parameter
     *         names. @AIGeneratedComment.
     */
    public static Set<String> getSubscriptionIdentifierParameterNameSet(int serviceIndex)
    {
        return getService().getSubscriptionIdentifierParameterNameSet(serviceIndex);
    }


    /**
     * Fetches a list of ServiceParameters that are used as subscription identifiers.
     *
     * @return A list of ServiceParameters that act as subscription identifiers.
     * @throws SystemException if there is an issue retrieving the
     *             parameters. @AIGeneratedComment.
     */
    public static List<ServiceParameters> getSubscriptionIdentifierParameters() throws SystemException
    {
        return getService().getSubscriptionIdentifierParameters();
    }


    /**
     * Checks if any other subscription identifier already exists for the given service
     * and service option indices and parameter index.
     *
     * @param serviceIndex The index of the service to check within.
     * @param serviceOptionIndex The index of the service option to check within.
     * @param serviceParameterIndex The index of the service parameter to check for
     *            existing identifiers.
     * @return True if another subscription identifier exists, false
     *         otherwise. @AIGeneratedComment.
     */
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