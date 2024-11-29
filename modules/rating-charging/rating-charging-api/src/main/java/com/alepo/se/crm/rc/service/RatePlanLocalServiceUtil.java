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

import com.alepo.se.crm.rc.model.RatePlan;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for RatePlan. This utility wraps
 * <code>com.alepo.se.crm.rc.service.impl.RatePlanLocalServiceImpl</code> and is an access
 * point for service operations in application layer code running on the local server.
 * Methods of this service will not have security checks based on the propagated JAAS
 * credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanLocalService
 * @generated
 */
public class RatePlanLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.rc.service.impl.RatePlanLocalServiceImpl</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the rate plan to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlan the rate plan
     * @return the rate plan that was added
     * @throws SystemException
     */
    public static RatePlan addRatePlan(RatePlan ratePlan) throws SystemException
    {
        return getService().addRatePlan(ratePlan);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new rate plan with the primary key. Does not add the rate plan to the
     * database.
     *
     * @param ratePlanIndex the primary key for the new rate plan
     * @return the new rate plan
     */
    public static RatePlan createRatePlan(long ratePlanIndex)
    {
        return getService().createRatePlan(ratePlanIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the rate plan with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan that was removed
     * @throws PortalException if a rate plan with the primary key could not be found
     */
    public static RatePlan deleteRatePlan(long ratePlanIndex) throws PortalException
    {
        return getService().deleteRatePlan(ratePlanIndex);
    }


    /**
     * Deletes the rate plan from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlan the rate plan
     * @return the rate plan that was removed
     * @throws SystemException
     */
    public static RatePlan deleteRatePlan(RatePlan ratePlan) throws SystemException
    {
        return getService().deleteRatePlan(ratePlan);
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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanModelImpl</code>.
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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanModelImpl</code>.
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


    public static RatePlan fetchRatePlan(long ratePlanIndex)
    {
        return getService().fetchRatePlan(ratePlanIndex);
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
     * Returns the rate plan with the primary key.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan
     * @throws PortalException if a rate plan with the primary key could not be found
     */
    public static RatePlan getRatePlan(long ratePlanIndex) throws PortalException
    {
        return getService().getRatePlan(ratePlanIndex);
    }


    /**
     * Retrieves a rate plan by its unique name. Throws a SystemException if there is an
     * issue accessing the data.
     *
     * @param name The name of the rate plan to retrieve.
     * @return The RatePlan object if found, otherwise null.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public static RatePlan getRatePlan(String name) throws SystemException
    {
        return getService().getRatePlan(name);
    }


    /**
     * Retrieves a rate plan by its name and associated identifiers for the rating group
     * and service. Throws a SystemException if there is an issue accessing the data.
     *
     * @param ratingGroupIdentifier The identifier for the rating group.
     * @param serviceIdentifier The identifier for the service.
     * @return The RatePlan object if found, otherwise null.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public static RatePlan getRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier) throws SystemException
    {
        return getService().getRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier);
    }


    /**
     * Retrieves a list of rate plans associated with a specific rating group identifier.
     * Throws a SystemException if there is an issue accessing the data.
     *
     * @param ratingGroupIdentifier The identifier for the rating group.
     * @return A list of RatePlan objects associated with the given rating group
     *         identifier.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public static List<RatePlan> getRatePlanByRatingGroupIdentifier(int ratingGroupIdentifier) throws SystemException
    {
        return getService().getRatePlanByRatingGroupIdentifier(ratingGroupIdentifier);
    }


    /**
     * Retrieves a list of rate plans associated with a specific service identifier.
     * Throws a SystemException if there is an issue accessing the data.
     *
     * @param serviceIdentifier The identifier for the service.
     * @return A list of RatePlan objects associated with the given service identifier.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public static List<RatePlan> getRatePlanByServiceIdentifier(int serviceIdentifier) throws SystemException
    {
        return getService().getRatePlanByServiceIdentifier(serviceIdentifier);
    }


    /**
     * Returns a range of all the rate plans.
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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @return the range of rate plans
     */
    public static List<RatePlan> getRatePlans(int start, int end)
    {
        return getService().getRatePlans(start, end);
    }


    /**
     * Returns the number of rate plans.
     *
     * @return the number of rate plans
     */
    public static int getRatePlansCount()
    {
        return getService().getRatePlansCount();
    }


    /**
     * Updates the rate plan in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlan the rate plan
     * @return the rate plan that was updated
     * @throws SystemException
     */
    public static RatePlan updateRatePlan(RatePlan ratePlan) throws SystemException
    {
        return getService().updateRatePlan(ratePlan);
    }


    public static RatePlanLocalService getService()
    {
        return _service;
    }

    private static volatile RatePlanLocalService _service;
}