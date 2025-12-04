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

import com.alepo.se.crm.pc.model.FreezeAccountPolicy;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for FreezeAccountPolicy. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.FreezeAccountPolicyLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see FreezeAccountPolicyLocalService
 * @generated
 */
public class FreezeAccountPolicyLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.FreezeAccountPolicyLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the freeze account policy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeAccountPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeAccountPolicy the freeze account policy
     * @return the freeze account policy that was added
     */
    public static FreezeAccountPolicy addFreezeAccountPolicy(FreezeAccountPolicy freezeAccountPolicy)
    {
        return getService().addFreezeAccountPolicy(freezeAccountPolicy);
    }


    /**
     * Creates a new freeze account policy with the primary key. Does not add the freeze
     * account policy to the database.
     *
     * @param freezeAccountPolicyIndex the primary key for the new freeze account policy
     * @return the new freeze account policy
     */
    public static FreezeAccountPolicy createFreezeAccountPolicy(long freezeAccountPolicyIndex)
    {
        return getService().createFreezeAccountPolicy(freezeAccountPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the freeze account policy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeAccountPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeAccountPolicy the freeze account policy
     * @return the freeze account policy that was removed
     */
    public static FreezeAccountPolicy deleteFreezeAccountPolicy(FreezeAccountPolicy freezeAccountPolicy)
    {
        return getService().deleteFreezeAccountPolicy(freezeAccountPolicy);
    }


    /**
     * Deletes the freeze account policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeAccountPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy that was removed
     * @throws PortalException if a freeze account policy with the primary key could not
     *             be found
     */
    public static FreezeAccountPolicy deleteFreezeAccountPolicy(long freezeAccountPolicyIndex) throws PortalException
    {
        return getService().deleteFreezeAccountPolicy(freezeAccountPolicyIndex);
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
     * <code>com.alepo.se.crm.pc.model.impl.FreezeAccountPolicyModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.FreezeAccountPolicyModelImpl</code>.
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


    public static FreezeAccountPolicy fetchFreezeAccountPolicy(long freezeAccountPolicyIndex)
    {
        return getService().fetchFreezeAccountPolicy(freezeAccountPolicyIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of all active freeze account policies.
     *
     * This method queries the database to find all FreezeAccountPolicy instances that are
     * currently active and returns them in a list.
     *
     * @return A list of FreezeAccountPolicy objects representing the active
     *         policies. @AIGeneratedComment.
     */
    public static List<FreezeAccountPolicy> getActiveFreezePolicies()
    {
        return getService().getActiveFreezePolicies();
    }


    /**
     * Returns a range of all the freeze account policies.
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
     * <code>com.alepo.se.crm.pc.model.impl.FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @return the range of freeze account policies
     */
    public static List<FreezeAccountPolicy> getFreezeAccountPolicies(int start, int end)
    {
        return getService().getFreezeAccountPolicies(start, end);
    }


    /**
     * Returns the number of freeze account policies.
     *
     * @return the number of freeze account policies
     */
    public static int getFreezeAccountPoliciesCount()
    {
        return getService().getFreezeAccountPoliciesCount();
    }


    /**
     * Fetches the freeze account policy.
     *
     * This method retrieves the current freeze account policy from the database. If
     * multiple policies exist, it should define the logic to determine which policy is
     * applicable, typically the most recently added or updated.
     *
     * @return The FreezeAccountPolicy object, or null if no policy is
     *         found. @AIGeneratedComment.
     */
    public static FreezeAccountPolicy getFreezeAccountPolicy()
    {
        return getService().getFreezeAccountPolicy();
    }


    /**
     * Returns the freeze account policy with the primary key.
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy
     * @throws PortalException if a freeze account policy with the primary key could not
     *             be found
     */
    public static FreezeAccountPolicy getFreezeAccountPolicy(long freezeAccountPolicyIndex) throws PortalException
    {
        return getService().getFreezeAccountPolicy(freezeAccountPolicyIndex);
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
     * Updates the freeze account policy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeAccountPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeAccountPolicy the freeze account policy
     * @return the freeze account policy that was updated
     */
    public static FreezeAccountPolicy updateFreezeAccountPolicy(FreezeAccountPolicy freezeAccountPolicy)
    {
        return getService().updateFreezeAccountPolicy(freezeAccountPolicy);
    }


    public static FreezeAccountPolicyLocalService getService()
    {
        return _service;
    }

    private static volatile FreezeAccountPolicyLocalService _service;
}