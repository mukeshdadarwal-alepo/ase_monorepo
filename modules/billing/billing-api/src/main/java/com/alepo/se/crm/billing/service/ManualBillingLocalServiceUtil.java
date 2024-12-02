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

import com.alepo.se.crm.billing.model.ManualBilling;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ManualBilling. This utility wraps
 * <code>com.alepo.se.crm.billing.service.impl.ManualBillingLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ManualBillingLocalService
 * @generated
 */
public class ManualBillingLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.ManualBillingLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds a manual billing entry for a subscriber without specifying a GL code. This
     * method creates a new manual billing record with the given details.
     *
     * @param subscriberIndex The index of the subscriber for whom the manual billing is
     *            to be added.
     * @param transactionType The type of transaction being recorded.
     * @param loggedInUserid The user ID of the user adding the manual billing.
     * @param description A description of the manual billing transaction.
     * @param amount The amount to be billed manually.
     * @return The newly created ManualBilling object. @AIGeneratedComment.
     */
    public static ManualBilling addManualBilling(long subscriberIndex, String transactionType, long loggedInUserid, String description, float amount)
            throws SystemException
    {
        return getService().addManualBilling(subscriberIndex, transactionType, loggedInUserid, description, amount);
    }


    /**
     * Adds a manual billing entry for a subscriber. This method creates a new manual
     * billing record with the given details and associates it with the specified GL code.
     *
     * @param subscriberIndex The index of the subscriber for whom the manual billing is
     *            to be added.
     * @param transactionType The type of transaction being recorded.
     * @param loggedInUserid The user ID of the user adding the manual billing.
     * @param description A description of the manual billing transaction.
     * @param amount The amount to be billed manually.
     * @param glcode The general ledger (GL) code associated with this transaction.
     * @return The newly created ManualBilling object.
     * @throws SystemException if there is an error during the creation of the manual
     *             billing record. @AIGeneratedComment.
     */
    public static ManualBilling addManualBilling(long subscriberIndex, String transactionType, long loggedInUserid, String description, float amount,
            int glcode) throws SystemException
    {
        return getService().addManualBilling(subscriberIndex, transactionType, loggedInUserid, description, amount, glcode);
    }


    /**
     * Adds the manual billing to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualBillingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualBilling the manual billing
     * @return the manual billing that was added
     */
    public static ManualBilling addManualBilling(ManualBilling manualBilling)
    {
        return getService().addManualBilling(manualBilling);
    }


    /**
     * Creates a new manual billing with the primary key. Does not add the manual billing
     * to the database.
     *
     * @param manualBillingIndex the primary key for the new manual billing
     * @return the new manual billing
     */
    public static ManualBilling createManualBilling(long manualBillingIndex)
    {
        return getService().createManualBilling(manualBillingIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the manual billing with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualBillingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualBillingIndex the primary key of the manual billing
     * @return the manual billing that was removed
     * @throws PortalException if a manual billing with the primary key could not be found
     */
    public static ManualBilling deleteManualBilling(long manualBillingIndex) throws PortalException
    {
        return getService().deleteManualBilling(manualBillingIndex);
    }


    /**
     * Deletes the manual billing from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualBillingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualBilling the manual billing
     * @return the manual billing that was removed
     */
    public static ManualBilling deleteManualBilling(ManualBilling manualBilling)
    {
        return getService().deleteManualBilling(manualBilling);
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
     * <code>com.alepo.se.crm.billing.model.impl.ManualBillingModelImpl</code>.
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
     * <code>com.alepo.se.crm.billing.model.impl.ManualBillingModelImpl</code>.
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


    public static ManualBilling fetchManualBilling(long manualBillingIndex)
    {
        return getService().fetchManualBilling(manualBillingIndex);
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
     * Returns the manual billing with the primary key.
     *
     * @param manualBillingIndex the primary key of the manual billing
     * @return the manual billing
     * @throws PortalException if a manual billing with the primary key could not be found
     */
    public static ManualBilling getManualBilling(long manualBillingIndex) throws PortalException
    {
        return getService().getManualBilling(manualBillingIndex);
    }


    /**
     * Returns a range of all the manual billings.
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
     * <code>com.alepo.se.crm.billing.model.impl.ManualBillingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual billings
     * @param end the upper bound of the range of manual billings (not inclusive)
     * @return the range of manual billings
     */
    public static List<ManualBilling> getManualBillings(int start, int end)
    {
        return getService().getManualBillings(start, end);
    }


    /**
     * Returns the number of manual billings.
     *
     * @return the number of manual billings
     */
    public static int getManualBillingsCount()
    {
        return getService().getManualBillingsCount();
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
     * Updates the manual billing in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualBillingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualBilling the manual billing
     * @return the manual billing that was updated
     */
    public static ManualBilling updateManualBilling(ManualBilling manualBilling)
    {
        return getService().updateManualBilling(manualBilling);
    }


    public static ManualBillingLocalService getService()
    {
        return _service;
    }

    private static volatile ManualBillingLocalService _service;
}