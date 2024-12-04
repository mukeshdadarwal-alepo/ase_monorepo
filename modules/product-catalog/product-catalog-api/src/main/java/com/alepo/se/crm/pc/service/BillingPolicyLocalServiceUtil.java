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

import com.alepo.se.crm.pc.model.BillingPolicy;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for BillingPolicy. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.BillingPolicyLocalServiceImpl</code> and is an
 * access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BillingPolicyLocalService
 * @generated
 */
public class BillingPolicyLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.BillingPolicyLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the billing policy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingPolicy the billing policy
     * @return the billing policy that was added
     * @throws AlepoRollBackException
     * @throws NumberFormatException
     * @throws SystemException
     */
    public static BillingPolicy addBillingPolicy(BillingPolicy billingPolicy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, NumberFormatException, SystemException
    {
        return getService().addBillingPolicy(billingPolicy);
    }


    /**
     * Creates a new billing policy with the primary key. Does not add the billing policy
     * to the database.
     *
     * @param billingPolicyIndex the primary key for the new billing policy
     * @return the new billing policy
     */
    public static BillingPolicy createBillingPolicy(long billingPolicyIndex)
    {
        return getService().createBillingPolicy(billingPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the billing policy from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingPolicy the billing policy
     * @return the billing policy that was removed
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws SystemException
     */
    public static BillingPolicy deleteBillingPolicy(BillingPolicy billingPolicy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().deleteBillingPolicy(billingPolicy);
    }


    /**
     * Deletes the billing policy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy that was removed
     * @throws PortalException if a billing policy with the primary key could not be found
     */
    public static BillingPolicy deleteBillingPolicy(long billingPolicyIndex) throws PortalException
    {
        return getService().deleteBillingPolicy(billingPolicyIndex);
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
     * <code>com.alepo.se.crm.pc.model.impl.BillingPolicyModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.BillingPolicyModelImpl</code>.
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


    public static BillingPolicy fetchBillingPolicy(long billingPolicyIndex)
    {
        return getService().fetchBillingPolicy(billingPolicyIndex);
    }


    /**
     * Retrieves the freeze account policy associated with the given billing policy index.
     *
     * @param billingPolicyIndex The index of the billing policy.
     * @return The FreezeAccountPolicy object if found, otherwise
     *         null. @AIGeneratedComment.
     */
    public static com.alepo.se.crm.pc.model.FreezeAccountPolicy fetchFreezeAccountPolicy(long billingPolicyIndex)
    {
        return getService().fetchFreezeAccountPolicy(billingPolicyIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of all active billing policies.
     *
     * @return An ArrayList of active BillingPolicy objects.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static java.util.ArrayList<BillingPolicy> getActiveBillingPolicies() throws SystemException
    {
        return getService().getActiveBillingPolicies();
    }


    /**
     * Returns a range of all the billing policies.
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
     * <code>com.alepo.se.crm.pc.model.impl.BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @return the range of billing policies
     */
    public static List<BillingPolicy> getBillingPolicies(int start, int end)
    {
        return getService().getBillingPolicies(start, end);
    }


    /**
     * Returns the number of billing policies.
     *
     * @return the number of billing policies
     */
    public static int getBillingPoliciesCount()
    {
        return getService().getBillingPoliciesCount();
    }


    /**
     * Returns the billing policy with the primary key.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy
     * @throws PortalException if a billing policy with the primary key could not be found
     */
    public static BillingPolicy getBillingPolicy(long billingPolicyIndex) throws PortalException
    {
        return getService().getBillingPolicy(billingPolicyIndex);
    }


    /**
     * Retrieves the billing policy object based on its name.
     *
     * @param billingPolicyName The name of the billing policy to retrieve.
     * @return The billing policy object if found, otherwise throws
     *         SystemException. @AIGeneratedComment.
     */
    public static BillingPolicy getBillingPolicy(String billingPolicyName) throws SystemException
    {
        return getService().getBillingPolicy(billingPolicyName);
    }


    /**
     * Retrieves a list of billing policies associated with a specific tax type index.
     *
     * @param taxTypeIndex The index of the tax type used to filter billing policies.
     * @return A list of BillingPolicy objects that match the given tax type index.
     * @throws SystemException If a system-level error occurs.
     * @throws NoSuchBillingPolicyException If no billing policies are found for the given
     *             tax type index. @AIGeneratedComment.
     */
    public static List<BillingPolicy> getBillingPolicyByTaxType(int taxTypeIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException, SystemException
    {
        return getService().getBillingPolicyByTaxType(taxTypeIndex);
    }


    /**
     * Retrieves the name of the billing policy corresponding to the given index.
     *
     * @param billingPolicyIndex The index of the billing policy to retrieve the name for.
     * @return The name of the billing policy if found, otherwise throws PortalException
     *         or SystemException. @AIGeneratedComment.
     */
    public static String getBillingPolicyName(Long billingPolicyIndex) throws PortalException, SystemException
    {
        return getService().getBillingPolicyName(billingPolicyIndex);
    }


    /**
     * Retrieves a billing policy by its name.
     *
     * @param billingPolicyName The name of the billing policy to retrieve.
     * @return The BillingPolicy object if found.
     * @throws SystemException If a system-level error occurs.
     * @throws NoSuchBillingPolicyException If no billing policy is found with the given
     *             name. @AIGeneratedComment.
     */
    public static BillingPolicy getBillingPolicyName(String billingPolicyName)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException, SystemException
    {
        return getService().getBillingPolicyName(billingPolicyName);
    }


    /**
     * Determines the end date for a service based on the account index, service option,
     * and start date.
     *
     * @param accountIndex The index of the account for which to calculate the end date.
     * @param serviceOption The service option associated with the account.
     * @param startDate The start date of the service.
     * @param dateStamp The current date used for calculation.
     * @return The calculated end date as a Date object.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static java.util.Date getEndDate(long accountIndex, com.alepo.se.crm.pc.model.ServiceOptions serviceOption, java.util.Date startDate,
            java.util.Date dateStamp) throws PortalException, SystemException
    {
        return getService().getEndDate(accountIndex, serviceOption, startDate, dateStamp);
    }


    /**
     * Calculates the end date of a renew option based on various billing parameters.
     *
     * @param cycleDuration The duration of a billing cycle.
     * @param cyclesBeforeInvoicing The number of cycles before invoicing is required.
     * @param billOnAnniversary Whether billing should occur on the anniversary date.
     * @param cycleDate The specific day of the cycle to consider.
     * @param autoRenew Whether the renewal is automatic.
     * @param recurringFeeCycle The recurring fee cycle.
     * @param startDate The start date of the service.
     * @param dateStamp The date stamp used for calculation.
     * @return The calculated end date as a Date object.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static java.util.Date getEndDateOfRenewOption(int cycleDuration, int cyclesBeforeInvoicing, boolean billOnAnniversary, int cycleDate,
            boolean autoRenew, int recurringFeeCycle, java.util.Date startDate, java.util.Date dateStamp) throws PortalException, SystemException
    {
        return getService().getEndDateOfRenewOption(cycleDuration, cyclesBeforeInvoicing, billOnAnniversary, cycleDate, autoRenew, recurringFeeCycle,
                startDate, dateStamp);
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
     * Calculates the prorate coefficient for a given billing policy and service option up
     * to a specified end date.
     *
     * @param billingPolicyIndex The index of the billing policy.
     * @param servicEndDate The end date for the prorate calculation.
     * @param serviceOptionIndex The index of the service option.
     * @return The prorate coefficient as a double.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public static double getProrateCoefficient(long billingPolicyIndex, java.util.Date servicEndDate, long serviceOptionIndex)
            throws PortalException, SystemException
    {
        return getService().getProrateCoefficient(billingPolicyIndex, servicEndDate, serviceOptionIndex);
    }


    /**
     * Checks if the provided billing policy includes an advance payment promotion type.
     *
     * @param billingPolicy The billing policy to check.
     * @return True if the billing policy includes an advance payment promotion, false
     *         otherwise. @AIGeneratedComment.
     */
    public static boolean hasAdvancePaymentPromotionType(BillingPolicy billingPolicy)
    {
        return getService().hasAdvancePaymentPromotionType(billingPolicy);
    }


    /**
     * Checks if the billing policy with the given index is associated with any
     * subscriber.
     *
     * @param billingPolicyIndex The index of the billing policy to check for association
     *            with subscribers.
     * @throws SystemException If there is a system-level error during the check.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    public static void isBillingPolicyAssociateWithSubscriber(Long billingPolicyIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().isBillingPolicyAssociateWithSubscriber(billingPolicyIndex);
    }


    /**
     * Determines if the billing policy identified by the given index is cyclic.
     *
     * @param billingPolicyIndex The index of the billing policy to check for cyclic
     *            nature.
     * @return True if the billing policy is cyclic, false otherwise.
     * @throws PortalException If the billing policy index is invalid or not found.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public static boolean isCyclic(Long billingPolicyIndex) throws PortalException, SystemException
    {
        return getService().isCyclic(billingPolicyIndex);
    }


    /**
     * Updates the billing policy in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingPolicy the billing policy
     * @return the billing policy that was updated
     * @throws AlepoRollBackException
     * @throws NumberFormatException
     * @throws SystemException
     */
    public static BillingPolicy updateBillingPolicy(BillingPolicy billingPolicy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, NumberFormatException, SystemException
    {
        return getService().updateBillingPolicy(billingPolicy);
    }


    public static BillingPolicyLocalService getService()
    {
        return _service;
    }

    private static volatile BillingPolicyLocalService _service;
}