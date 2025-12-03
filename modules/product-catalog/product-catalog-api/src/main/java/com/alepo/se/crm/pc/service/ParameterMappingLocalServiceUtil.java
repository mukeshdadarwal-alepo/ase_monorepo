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

import com.alepo.se.crm.pc.model.ParameterMapping;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ParameterMapping. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.ParameterMappingLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ParameterMappingLocalService
 * @generated
 */
public class ParameterMappingLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.ParameterMappingLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the parameter mapping to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ParameterMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterMapping the parameter mapping
     * @return the parameter mapping that was added
     */
    public static ParameterMapping addParameterMapping(ParameterMapping parameterMapping)
    {
        return getService().addParameterMapping(parameterMapping);
    }


    /**
     * Clears the cache holding ParameterMapping instances. This method should be called
     * to remove all cached data when updates are made to the parameter mappings.
     *
     * @AIGeneratedComment.
     */
    public static void clearCache()
    {
        getService().clearCache();
    }


    /**
     * Creates a new parameter mapping with the primary key. Does not add the parameter
     * mapping to the database.
     *
     * @param parameterMappingIndex the primary key for the new parameter mapping
     * @return the new parameter mapping
     */
    public static ParameterMapping createParameterMapping(long parameterMappingIndex)
    {
        return getService().createParameterMapping(parameterMappingIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the parameter mapping with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ParameterMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping that was removed
     * @throws PortalException if a parameter mapping with the primary key could not be
     *             found
     */
    public static ParameterMapping deleteParameterMapping(long parameterMappingIndex) throws PortalException
    {
        return getService().deleteParameterMapping(parameterMappingIndex);
    }


    /**
     * Deletes the parameter mapping from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ParameterMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterMapping the parameter mapping
     * @return the parameter mapping that was removed
     */
    public static ParameterMapping deleteParameterMapping(ParameterMapping parameterMapping)
    {
        return getService().deleteParameterMapping(parameterMapping);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
     * <code>com.alepo.se.crm.pc.model.impl.ParameterMappingModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.ParameterMappingModelImpl</code>.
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


    public static ParameterMapping fetchParameterMapping(long parameterMappingIndex)
    {
        return getService().fetchParameterMapping(parameterMappingIndex);
    }


    /**
     * Finds a single ParameterMapping entry that matches both the provisioning target and
     * service parameter indices. This method is intended for use cases where a unique
     * parameter mapping is expected for the given criteria.
     *
     * @param provisioningTargetIndex The index of the provisioning target.
     * @param serviceParameterIndex The index of the service parameter.
     * @return The ParameterMapping object if found, or null if no match is
     *         found. @AIGeneratedComment.
     */
    public static ParameterMapping findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
            throws SystemException
    {
        return getService().findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex);
    }


    /**
     * Finds all ParameterMapping entries that are associated with a given service
     * parameter index. This method is used when it is necessary to locate all parameter
     * mappings that correspond to a particular service parameter.
     *
     * @param serviceParameterIndex The index of the service parameter to search for.
     * @return A list of ParameterMapping objects associated with the service parameter
     *         index.
     * @throws SystemException If there is a problem querying the
     *             datastore. @AIGeneratedComment.
     */
    public static List<ParameterMapping> findByServiceParameter(long serviceParameterIndex) throws SystemException
    {
        return getService().findByServiceParameter(serviceParameterIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
     * Returns the parameter mapping with the primary key.
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping
     * @throws PortalException if a parameter mapping with the primary key could not be
     *             found
     */
    public static ParameterMapping getParameterMapping(long parameterMappingIndex) throws PortalException
    {
        return getService().getParameterMapping(parameterMappingIndex);
    }


    /**
     * Retrieves a list of ParameterMapping objects associated with a specific
     * provisioning target. This method queries the cache or datastore using the
     * provisioning target index to find all related parameter mappings.
     *
     * @param provisioningTargetIndex The index of the provisioning target to look up.
     * @return A list of ParameterMapping objects linked to the specified provisioning
     *         target.
     * @throws SystemException If there is an issue accessing the
     *             datastore. @AIGeneratedComment.
     */
    public static List<ParameterMapping> getParameterMappingByProvisioningTarget(long provisioningTargetIndex) throws SystemException
    {
        return getService().getParameterMappingByProvisioningTarget(provisioningTargetIndex);
    }


    /**
     * Retrieves a list of ParameterMapping objects based on a combination of provisioning
     * target and service parameter indices. This method is useful for finding the
     * specific set of parameter mappings that apply to both a given provisioning target
     * and service parameter.
     *
     * @param provisioningTargetIndex The provisioning target index to match against.
     * @param serviceParameterIndex The service parameter index to match against.
     * @return A list of matching ParameterMapping objects, or an empty list if no matches
     *         are found. @AIGeneratedComment.
     */
    public static List<ParameterMapping> getParameterMappingByProvisioningTargetAndServiceParameter(long provisioningTargetIndex,
            long serviceParameterIndex) throws SystemException
    {
        return getService().getParameterMappingByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex);
    }


    /**
     * Returns a range of all the parameter mappings.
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
     * <code>com.alepo.se.crm.pc.model.impl.ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of parameter mappings
     */
    public static List<ParameterMapping> getParameterMappings(int start, int end)
    {
        return getService().getParameterMappings(start, end);
    }


    /**
     * Returns the number of parameter mappings.
     *
     * @return the number of parameter mappings
     */
    public static int getParameterMappingsCount()
    {
        return getService().getParameterMappingsCount();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the parameter mapping in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ParameterMappingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterMapping the parameter mapping
     * @return the parameter mapping that was updated
     */
    public static ParameterMapping updateParameterMapping(ParameterMapping parameterMapping)
    {
        return getService().updateParameterMapping(parameterMapping);
    }


    public static ParameterMappingLocalService getService()
    {
        return _service;
    }

    private static volatile ParameterMappingLocalService _service;
}