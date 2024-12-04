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

import com.alepo.se.crm.subscriber.model.BillTestUsers;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for BillTestUsers. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.BillTestUsersLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BillTestUsersLocalService
 * @generated
 */
public class BillTestUsersLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.BillTestUsersLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the bill test users to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestUsersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestUsers the bill test users
     * @return the bill test users that was added
     */
    public static BillTestUsers addBillTestUsers(BillTestUsers billTestUsers)
    {
        return getService().addBillTestUsers(billTestUsers);
    }


    /**
     * Creates a new bill test users with the primary key. Does not add the bill test
     * users to the database.
     *
     * @param id the primary key for the new bill test users
     * @return the new bill test users
     */
    public static BillTestUsers createBillTestUsers(long id)
    {
        return getService().createBillTestUsers(id);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the bill test users from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestUsersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestUsers the bill test users
     * @return the bill test users that was removed
     */
    public static BillTestUsers deleteBillTestUsers(BillTestUsers billTestUsers)
    {
        return getService().deleteBillTestUsers(billTestUsers);
    }


    /**
     * Deletes the bill test users with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestUsersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param id the primary key of the bill test users
     * @return the bill test users that was removed
     * @throws PortalException if a bill test users with the primary key could not be
     *             found
     */
    public static BillTestUsers deleteBillTestUsers(long id) throws PortalException
    {
        return getService().deleteBillTestUsers(id);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestUsersModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestUsersModelImpl</code>.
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


    public static BillTestUsers fetchBillTestUsers(long id)
    {
        return getService().fetchBillTestUsers(id);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the bill test users with the primary key.
     *
     * @param id the primary key of the bill test users
     * @return the bill test users
     * @throws PortalException if a bill test users with the primary key could not be
     *             found
     */
    public static BillTestUsers getBillTestUsers(long id) throws PortalException
    {
        return getService().getBillTestUsers(id);
    }


    /**
     * Returns a range of all the bill test userses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestUsersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test userses
     * @param end the upper bound of the range of bill test userses (not inclusive)
     * @return the range of bill test userses
     */
    public static List<BillTestUsers> getBillTestUserses(int start, int end)
    {
        return getService().getBillTestUserses(start, end);
    }


    /**
     * Returns the number of bill test userses.
     *
     * @return the number of bill test userses
     */
    public static int getBillTestUsersesCount()
    {
        return getService().getBillTestUsersesCount();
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
     * Retrieves a list of BillTestUsers entities associated with the specified
     * targetIndex. This method is typically used to obtain all user relations for a given
     * target. If there is a system error while retrieving the data, a SystemException is
     * thrown.
     *
     * @param targetIndex the index of the target entity for which relations are to be
     *            retrieved
     * @return a list of BillTestUsers entities related to the given targetIndex
     * @throws SystemException if a system-level error occurs during
     *             retrieval @AIGeneratedComment.
     */
    public static List<BillTestUsers> getRelationsByTargetIndex(long targetIndex) throws SystemException
    {
        return getService().getRelationsByTargetIndex(targetIndex);
    }


    /**
     * Retrieves a BillTestUsers entity based on the provided targetIndex and userId. This
     * method is used to fetch the relationship information for a specific user and
     * target. If the BillTestUsers entity is not found, a NoSuchBillTestUsersException is
     * thrown.
     *
     * @param targetIndex the index of the target entity
     * @param userIIndex the index of the user entity
     * @return the BillTestUsers entity corresponding to the given targetIndex and userId
     * @throws NoSuchBillTestUsersException if the BillTestUsers entity is not found
     * @throws SystemException if a system-level error occurs @AIGeneratedComment.
     */
    public static BillTestUsers getRelationsByTargetIndexAndUserId(long targetIndex, long userIIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillTestUsersException, SystemException
    {
        return getService().getRelationsByTargetIndexAndUserId(targetIndex, userIIndex);
    }


    /**
     * Updates the bill test users in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestUsersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestUsers the bill test users
     * @return the bill test users that was updated
     */
    public static BillTestUsers updateBillTestUsers(BillTestUsers billTestUsers)
    {
        return getService().updateBillTestUsers(billTestUsers);
    }


    public static BillTestUsersLocalService getService()
    {
        return _service;
    }

    private static volatile BillTestUsersLocalService _service;
}