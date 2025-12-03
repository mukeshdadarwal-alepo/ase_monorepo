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
package com.alepo.se.crm.billing.service;

import com.alepo.se.crm.billing.model.InstalmentCharge;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for InstalmentCharge. This utility wraps
 * <code>com.alepo.se.crm.billing.service.impl.InstalmentChargeLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see InstalmentChargeLocalService
 * @generated
 */
public class InstalmentChargeLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.InstalmentChargeLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the instalment charge to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InstalmentChargeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param instalmentCharge the instalment charge
     * @return the instalment charge that was added
     */
    public static InstalmentCharge addInstalmentCharge(InstalmentCharge instalmentCharge)
    {
        return getService().addInstalmentCharge(instalmentCharge);
    }


    /**
     * Creates a new instalment charge with the primary key. Does not add the instalment
     * charge to the database.
     *
     * @param instalmentChargeIndex the primary key for the new instalment charge
     * @return the new instalment charge
     */
    public static InstalmentCharge createInstalmentCharge(long instalmentChargeIndex)
    {
        return getService().createInstalmentCharge(instalmentChargeIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the instalment charge from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InstalmentChargeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param instalmentCharge the instalment charge
     * @return the instalment charge that was removed
     */
    public static InstalmentCharge deleteInstalmentCharge(InstalmentCharge instalmentCharge)
    {
        return getService().deleteInstalmentCharge(instalmentCharge);
    }


    /**
     * Deletes the instalment charge with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InstalmentChargeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge that was removed
     * @throws PortalException if a instalment charge with the primary key could not be
     *             found
     */
    public static InstalmentCharge deleteInstalmentCharge(long instalmentChargeIndex) throws PortalException
    {
        return getService().deleteInstalmentCharge(instalmentChargeIndex);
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
     * <code>com.alepo.se.crm.billing.model.impl.InstalmentChargeModelImpl</code>.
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
     * <code>com.alepo.se.crm.billing.model.impl.InstalmentChargeModelImpl</code>.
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


    public static InstalmentCharge fetchInstalmentCharge(long instalmentChargeIndex)
    {
        return getService().fetchInstalmentCharge(instalmentChargeIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of InstalmentCharge objects that represent the balance setup fee
     * for a given subscriber, product, and service option. This method filters the
     * charges based on the charge type provided.
     *
     * @param subscriberIndex The index of the subscriber for whom the charges are being
     *            retrieved.
     * @param productIndex The index of the product associated with the charges.
     * @param serviceOptionIndex The index of the service option associated with the
     *            charges.
     * @param chargeType The type of charge to be retrieved.
     * @return A list of InstalmentCharge objects corresponding to the balance setup
     *         fees. @AIGeneratedComment.
     */
    public static List<InstalmentCharge> getBalanceSetupFee(long subscriberIndex, long productIndex, long serviceOptionIndex, int chargeType)
            throws PortalException, SystemException
    {
        return getService().getBalanceSetupFee(subscriberIndex, productIndex, serviceOptionIndex, chargeType);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the instalment charge with the primary key.
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge
     * @throws PortalException if a instalment charge with the primary key could not be
     *             found
     */
    public static InstalmentCharge getInstalmentCharge(long instalmentChargeIndex) throws PortalException
    {
        return getService().getInstalmentCharge(instalmentChargeIndex);
    }


    /**
     * Returns a range of all the instalment charges.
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
     * <code>com.alepo.se.crm.billing.model.impl.InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @return the range of instalment charges
     */
    public static List<InstalmentCharge> getInstalmentCharges(int start, int end)
    {
        return getService().getInstalmentCharges(start, end);
    }


    /**
     * Returns the number of instalment charges.
     *
     * @return the number of instalment charges
     */
    public static int getInstalmentChargesCount()
    {
        return getService().getInstalmentChargesCount();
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
     * Updates the instalment charge in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InstalmentChargeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param instalmentCharge the instalment charge
     * @return the instalment charge that was updated
     */
    public static InstalmentCharge updateInstalmentCharge(InstalmentCharge instalmentCharge)
    {
        return getService().updateInstalmentCharge(instalmentCharge);
    }


    public static InstalmentChargeLocalService getService()
    {
        return _service;
    }

    private static volatile InstalmentChargeLocalService _service;
}