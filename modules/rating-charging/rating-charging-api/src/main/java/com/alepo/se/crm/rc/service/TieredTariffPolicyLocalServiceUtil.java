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
package com.alepo.se.crm.rc.service;

import com.alepo.se.crm.rc.model.TieredTariffPolicy;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for TieredTariffPolicy. This utility wraps
 * <code>com.alepo.se.crm.rc.service.impl.TieredTariffPolicyLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariffPolicyLocalService
 * @generated
 */
public class TieredTariffPolicyLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.rc.service.impl.TieredTariffPolicyLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the tiered tariff policy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicy the tiered tariff policy
     * @return the tiered tariff policy that was added
     * @throws SystemException
     */
    public static TieredTariffPolicy addTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException
    {
        return getService().addTieredTariffPolicy(tieredTariffPolicy);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new tiered tariff policy with the primary key. Does not add the tiered
     * tariff policy to the database.
     *
     * @param tieredTariffPolicyIndex the primary key for the new tiered tariff policy
     * @return the new tiered tariff policy
     */
    public static TieredTariffPolicy createTieredTariffPolicy(long tieredTariffPolicyIndex)
    {
        return getService().createTieredTariffPolicy(tieredTariffPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the tiered tariff policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy that was removed
     * @throws PortalException if a tiered tariff policy with the primary key could not be
     *             found
     */
    public static TieredTariffPolicy deleteTieredTariffPolicy(long tieredTariffPolicyIndex) throws PortalException
    {
        return getService().deleteTieredTariffPolicy(tieredTariffPolicyIndex);
    }


    /**
     * Deletes the tiered tariff policy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicy the tiered tariff policy
     * @return the tiered tariff policy that was removed
     * @throws SystemException
     */
    public static TieredTariffPolicy deleteTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException
    {
        return getService().deleteTieredTariffPolicy(tieredTariffPolicy);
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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffPolicyModelImpl</code>.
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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffPolicyModelImpl</code>.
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


    public static TieredTariffPolicy fetchTieredTariffPolicy(long tieredTariffPolicyIndex)
    {
        return getService().fetchTieredTariffPolicy(tieredTariffPolicyIndex);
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
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the tiered tariff policies.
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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @return the range of tiered tariff policies
     */
    public static List<TieredTariffPolicy> getTieredTariffPolicies(int start, int end)
    {
        return getService().getTieredTariffPolicies(start, end);
    }


    /**
     * Returns the number of tiered tariff policies.
     *
     * @return the number of tiered tariff policies
     */
    public static int getTieredTariffPoliciesCount()
    {
        return getService().getTieredTariffPoliciesCount();
    }


    /**
     * Returns the tiered tariff policy with the primary key.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy
     * @throws PortalException if a tiered tariff policy with the primary key could not be
     *             found
     */
    public static TieredTariffPolicy getTieredTariffPolicy(long tieredTariffPolicyIndex) throws PortalException
    {
        return getService().getTieredTariffPolicy(tieredTariffPolicyIndex);
    }


    /**
     * Retrieves a TieredTariffPolicy entity by its name. This method is used to fetch a
     * specific tariff policy given its unique name.
     *
     * @param name The name of the TieredTariffPolicy to retrieve.
     * @return The TieredTariffPolicy entity if found, otherwise
     *         null. @AIGeneratedComment.
     */
    public static TieredTariffPolicy getTieredTariffPolicy(String name)
    {
        return getService().getTieredTariffPolicy(name);
    }


    /**
     * Retrieves a list of TieredTariffPolicy entities by their associated rating group
     * identifier. This method fetches all tariff policies that are linked to a specific
     * rating group.
     *
     * @param ratingGroupIdentifier The unique identifier of the rating group.
     * @return A list of TieredTariffPolicy entities associated with the given rating
     *         group identifier.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    public static List<TieredTariffPolicy> getTieredTariffPolicyByRatingGroupIdentifier(int ratingGroupIdentifier) throws SystemException
    {
        return getService().getTieredTariffPolicyByRatingGroupIdentifier(ratingGroupIdentifier);
    }


    /**
     * Retrieves a list of TieredTariffPolicy entities by their associated service
     * identifier. This method fetches all tariff policies that are linked to a specific
     * service.
     *
     * @param serviceIdentifier The unique identifier of the service.
     * @return A list of TieredTariffPolicy entities associated with the given service
     *         identifier.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    public static List<TieredTariffPolicy> getTieredTariffPolicyByServiceIdentifier(int serviceIdentifier) throws SystemException
    {
        return getService().getTieredTariffPolicyByServiceIdentifier(serviceIdentifier);
    }


    /**
     * Updates the tiered tariff policy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicy the tiered tariff policy
     * @return the tiered tariff policy that was updated
     * @throws SystemException
     */
    public static TieredTariffPolicy updateTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException
    {
        return getService().updateTieredTariffPolicy(tieredTariffPolicy);
    }


    public static TieredTariffPolicyLocalService getService()
    {
        return _service;
    }

    private static volatile TieredTariffPolicyLocalService _service;
}