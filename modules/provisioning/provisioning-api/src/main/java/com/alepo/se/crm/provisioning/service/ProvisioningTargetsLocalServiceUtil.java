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
package com.alepo.se.crm.provisioning.service;

import com.alepo.se.crm.provisioning.model.ProvisioningTargets;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ProvisioningTargets. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.impl.ProvisioningTargetsLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetsLocalService
 * @generated
 */
public class ProvisioningTargetsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.provisioning.service.impl.
     * ProvisioningTargetsLocalServiceImpl</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    /**
     * Adds the provisioning targets to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargets the provisioning targets
     * @return the provisioning targets that was added
     * @throws SystemException
     */
    public static ProvisioningTargets addProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException
    {
        return getService().addProvisioningTargets(provisioningTargets);
    }


    /**
     * Clears the cache holding ProvisioningTargets. This method should be called when
     * there is a need to refresh the cache, typically after updates to the provisioning
     * targets data to ensure that subsequent retrievals reflect the most recent state.
     *
     * @AIGeneratedComment.
     */
    public static void clearCache()
    {
        getService().clearCache();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new provisioning targets with the primary key. Does not add the
     * provisioning targets to the database.
     *
     * @param provisioningTargetIndex the primary key for the new provisioning targets
     * @return the new provisioning targets
     */
    public static ProvisioningTargets createProvisioningTargets(long provisioningTargetIndex)
    {
        return getService().createProvisioningTargets(provisioningTargetIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the provisioning targets with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets that was removed
     * @throws PortalException if a provisioning targets with the primary key could not be
     *             found
     */
    public static ProvisioningTargets deleteProvisioningTargets(long provisioningTargetIndex) throws PortalException
    {
        return getService().deleteProvisioningTargets(provisioningTargetIndex);
    }


    /**
     * Deletes the provisioning targets from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargets the provisioning targets
     * @return the provisioning targets that was removed
     * @throws SystemException
     */
    public static ProvisioningTargets deleteProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException
    {
        return getService().deleteProvisioningTargets(provisioningTargets);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsModelImpl</code>.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsModelImpl</code>.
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


    public static ProvisioningTargets fetchProvisioningTargets(long provisioningTargetIndex)
    {
        return getService().fetchProvisioningTargets(provisioningTargetIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of active provisioning targets. These are targets that are
     * currently operational and in use. The method checks the cache first and then the
     * persistent storage if necessary.
     *
     * @return A list of active ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve active provisioning targets
     *             is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    public static List<ProvisioningTargets> getActiveProvisioningTargets() throws ClassNotFoundException, IllegalAccessException,
            IllegalArgumentException, java.lang.reflect.InvocationTargetException, NoSuchMethodException, SystemException
    {
        return getService().getActiveProvisioningTargets();
    }


    /**
     * Retrieves a list of asynchronous provisioning targets. These targets can be
     * processed without immediate response to the requester. The method checks the cache
     * first and then the persistent storage if necessary.
     *
     * @return A list of asynchronous ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve asynchronous provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    public static List<ProvisioningTargets> getAsyncProvisioningTargets() throws ClassNotFoundException, IllegalAccessException,
            IllegalArgumentException, java.lang.reflect.InvocationTargetException, NoSuchMethodException, SystemException
    {
        return getService().getAsyncProvisioningTargets();
    }


    /**
     * Retrieves a list of inactive provisioning targets. These are targets that are not
     * currently in use or operational. The method checks the cache first and then the
     * persistent storage if necessary.
     *
     * @return A list of inactive ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve inactive provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    public static List<ProvisioningTargets> getInActiveProvisioningTargets() throws ClassNotFoundException, IllegalAccessException,
            IllegalArgumentException, java.lang.reflect.InvocationTargetException, NoSuchMethodException, SystemException
    {
        return getService().getInActiveProvisioningTargets();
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
     * Returns the provisioning targets with the primary key.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets
     * @throws PortalException if a provisioning targets with the primary key could not be
     *             found
     */
    public static ProvisioningTargets getProvisioningTargets(long provisioningTargetIndex) throws PortalException
    {
        return getService().getProvisioningTargets(provisioningTargetIndex);
    }


    /**
     * Retrieves a provisioning target by its name. This method looks up the target in the
     * cache first and, if not found, attempts to retrieve it from persistent storage.
     *
     * @param provisioningTargetsName The name of the provisioning target to retrieve.
     * @return The ProvisioningTargets object associated with the given name.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchProvisioningTargetsException If the provisioning target does not
     *             exist. @AIGeneratedComment.
     */
    public static ProvisioningTargets getProvisioningTargets(String provisioningTargetsName)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException, SystemException
    {
        return getService().getProvisioningTargets(provisioningTargetsName);
    }


    /**
     * Returns a range of all the provisioning targetses.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of provisioning targetses
     */
    public static List<ProvisioningTargets> getProvisioningTargetses(int start, int end)
    {
        return getService().getProvisioningTargetses(start, end);
    }


    /**
     * Returns the number of provisioning targetses.
     *
     * @return the number of provisioning targetses
     */
    public static int getProvisioningTargetsesCount()
    {
        return getService().getProvisioningTargetsesCount();
    }


    /**
     * Retrieves a list of synchronous provisioning targets. These are provisioning
     * targets that require immediate processing. The method checks the cache first and
     * then the persistent storage if necessary.
     *
     * @return A list of synchronous ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve synchronous provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    public static List<ProvisioningTargets> getSyncProvisioningTargets() throws ClassNotFoundException, IllegalAccessException,
            IllegalArgumentException, java.lang.reflect.InvocationTargetException, NoSuchMethodException, SystemException
    {
        return getService().getSyncProvisioningTargets();
    }


    /**
     * Updates the provisioning targets in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargets the provisioning targets
     * @return the provisioning targets that was updated
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    public static ProvisioningTargets updateProvisioningTargets(ProvisioningTargets provisioningTargets)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().updateProvisioningTargets(provisioningTargets);
    }


    public static ProvisioningTargetsLocalService getService()
    {
        return _service;
    }

    private static volatile ProvisioningTargetsLocalService _service;
}