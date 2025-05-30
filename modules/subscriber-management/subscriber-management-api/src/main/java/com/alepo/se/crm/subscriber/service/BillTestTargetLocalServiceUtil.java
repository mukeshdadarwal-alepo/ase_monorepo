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

import com.alepo.se.crm.subscriber.model.BillTestTarget;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for BillTestTarget. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.BillTestTargetLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BillTestTargetLocalService
 * @generated
 */
public class BillTestTargetLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.BillTestTargetLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the bill test target to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestTargetLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestTarget the bill test target
     * @return the bill test target that was added
     */
    public static BillTestTarget addBillTestTarget(BillTestTarget billTestTarget)
    {
        return getService().addBillTestTarget(billTestTarget);
    }


    /**
     * Creates a new bill test target with the primary key. Does not add the bill test
     * target to the database.
     *
     * @param billTestTargetIndex the primary key for the new bill test target
     * @return the new bill test target
     */
    public static BillTestTarget createBillTestTarget(long billTestTargetIndex)
    {
        return getService().createBillTestTarget(billTestTargetIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the bill test target from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestTargetLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestTarget the bill test target
     * @return the bill test target that was removed
     * @throws SystemException
     */
    public static BillTestTarget deleteBillTestTarget(BillTestTarget billTestTarget) throws SystemException
    {
        return getService().deleteBillTestTarget(billTestTarget);
    }


    /**
     * Deletes the bill test target with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestTargetLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target that was removed
     * @throws PortalException if a bill test target with the primary key could not be
     *             found
     */
    public static BillTestTarget deleteBillTestTarget(long billTestTargetIndex) throws PortalException
    {
        return getService().deleteBillTestTarget(billTestTargetIndex);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestTargetModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestTargetModelImpl</code>.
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


    public static BillTestTarget fetchBillTestTarget(long billTestTargetIndex)
    {
        return getService().fetchBillTestTarget(billTestTargetIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the bill test target with the primary key.
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target
     * @throws PortalException if a bill test target with the primary key could not be
     *             found
     */
    public static BillTestTarget getBillTestTarget(long billTestTargetIndex) throws PortalException
    {
        return getService().getBillTestTarget(billTestTargetIndex);
    }


    /**
     * Returns a range of all the bill test targets.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @return the range of bill test targets
     */
    public static List<BillTestTarget> getBillTestTargets(int start, int end)
    {
        return getService().getBillTestTargets(start, end);
    }


    /**
     * Returns the number of bill test targets.
     *
     * @return the number of bill test targets
     */
    public static int getBillTestTargetsCount()
    {
        return getService().getBillTestTargetsCount();
    }


    /**
     * Retrieves a BillTestTarget entity based on its name.
     *
     * This method searches for a BillTestTarget entity with the specified name. If found,
     * it returns the entity, otherwise, it throws a NoSuchBillTestTargetException. If the
     * operation cannot be completed due to a system error, a SystemException is thrown.
     *
     * @param billTestTargetName The name of the BillTestTarget to retrieve.
     * @return The BillTestTarget entity with the specified name.
     * @throws SystemException If there is a system-level error that prevents the
     *             operation.
     * @throws NoSuchBillTestTargetException If no BillTestTarget is found with the given
     *             name. @AIGeneratedComment.
     */
    public static BillTestTarget getByBillTestTargetName(String billTestTargetName)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException, SystemException
    {
        return getService().getByBillTestTargetName(billTestTargetName);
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
     * Updates the bill test target in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestTargetLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestTarget the bill test target
     * @return the bill test target that was updated
     */
    public static BillTestTarget updateBillTestTarget(BillTestTarget billTestTarget)
    {
        return getService().updateBillTestTarget(billTestTarget);
    }


    public static BillTestTargetLocalService getService()
    {
        return _service;
    }

    private static volatile BillTestTargetLocalService _service;
}