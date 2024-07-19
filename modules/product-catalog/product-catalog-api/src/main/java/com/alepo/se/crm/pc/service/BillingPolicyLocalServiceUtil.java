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
     * This method is used to fetch freeze policy associated with the billing policy.
     *
     * @param billingPolicyIndex
     * @return
     * @throws PortalException
     * @throws SystemException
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
     * This method will return list of active billing policies.
     *
     * @return list of Billing Policy
     * @throws SystemException the system exception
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


    public static BillingPolicy getBillingPolicy(String billingPolicyName) throws SystemException
    {
        return getService().getBillingPolicy(billingPolicyName);
    }


    /**
     * This method will give Billing Policy details according to the TaxType Index.
     *
     * @param taxTypeIndex the tax type index
     * @return Billing Policy Object
     * @throws SystemException the system exception
     * @throws NoSuchBillingPolicyException the no such billing policy exception
     */
    public static List<BillingPolicy> getBillingPolicyByTaxType(int taxTypeIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException, SystemException
    {
        return getService().getBillingPolicyByTaxType(taxTypeIndex);
    }


    /**
     * purpose of this function to return billing policy name on the base of billing
     * index.
     *
     * @param billingPolicyIndex the billing policy index
     * @return billing policy name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public static String getBillingPolicyName(Long billingPolicyIndex) throws PortalException, SystemException
    {
        return getService().getBillingPolicyName(billingPolicyIndex);
    }


    /**
     * This method will give Billing Policy details according to the billing Policy Name.
     *
     * @param billingPolicyName
     * @return
     * @throws SystemException
     * @throws NoSuchBillingPolicyException
     */
    public static BillingPolicy getBillingPolicyName(String billingPolicyName)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException, SystemException
    {
        return getService().getBillingPolicyName(billingPolicyName);
    }


    public static java.util.Date getEndDate(long accountIndex, com.alepo.se.crm.pc.model.ServiceOptions serviceOption, java.util.Date startDate,
            java.util.Date dateStamp) throws PortalException, SystemException
    {
        return getService().getEndDate(accountIndex, serviceOption, startDate, dateStamp);
    }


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
     * This method calculate proratedCofficent as per service start date and end date
     *
     * @param proratedCofficent
     * @return
     * @throws SystemException
     * @throws PortalException
     */
    public static double getProrateCoefficient(long billingPolicyIndex, java.util.Date servicEndDate, long serviceOptionIndex)
            throws PortalException, SystemException
    {
        return getService().getProrateCoefficient(billingPolicyIndex, servicEndDate, serviceOptionIndex);
    }


    /**
     * Purpose of this function is to check given billing policy contain advance advance
     * payment discount type.
     *
     * @param billingPolicy the billing policy
     * @return true or false
     */
    public static boolean hasAdvancePaymentPromotionType(BillingPolicy billingPolicy)
    {
        return getService().hasAdvancePaymentPromotionType(billingPolicy);
    }


    /**
     * purpose of this function is to check wither given billing policy index is
     * associated with subscriber.
     *
     * @param billingPolicyIndex the billing policy index
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static void isBillingPolicyAssociateWithSubscriber(Long billingPolicyIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().isBillingPolicyAssociateWithSubscriber(billingPolicyIndex);
    }


    /**
     * purpose of this function is to check wither given billing policy is cyclic.
     *
     * @param billingPolicyIndex the billing policy index
     * @return cyclic or not
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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