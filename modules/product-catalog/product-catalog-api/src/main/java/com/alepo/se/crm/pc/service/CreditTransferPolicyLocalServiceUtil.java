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

import com.alepo.se.crm.pc.model.CreditTransferPolicy;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for CreditTransferPolicy. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.CreditTransferPolicyLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferPolicyLocalService
 * @generated
 */
public class CreditTransferPolicyLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.CreditTransferPolicyLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the credit transfer policy to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferPolicy the credit transfer policy
     * @return the credit transfer policy that was added
     */
    public static CreditTransferPolicy addCreditTransferPolicy(CreditTransferPolicy creditTransferPolicy)
    {
        return getService().addCreditTransferPolicy(creditTransferPolicy);
    }


    /**
     * Creates a new credit transfer policy with the primary key. Does not add the credit
     * transfer policy to the database.
     *
     * @param creditTransferPolicyIndex the primary key for the new credit transfer policy
     * @return the new credit transfer policy
     */
    public static CreditTransferPolicy createCreditTransferPolicy(long creditTransferPolicyIndex)
    {
        return getService().createCreditTransferPolicy(creditTransferPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the credit transfer policy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferPolicy the credit transfer policy
     * @return the credit transfer policy that was removed
     * @throws SystemException
     */
    public static CreditTransferPolicy deleteCreditTransferPolicy(CreditTransferPolicy creditTransferPolicy) throws SystemException
    {
        return getService().deleteCreditTransferPolicy(creditTransferPolicy);
    }


    /**
     * Deletes the credit transfer policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy that was removed
     * @throws PortalException if a credit transfer policy with the primary key could not
     *             be found
     */
    public static CreditTransferPolicy deleteCreditTransferPolicy(long creditTransferPolicyIndex) throws PortalException
    {
        return getService().deleteCreditTransferPolicy(creditTransferPolicyIndex);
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
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferPolicyModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferPolicyModelImpl</code>.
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


    public static CreditTransferPolicy fetchCreditTransferPolicy(long creditTransferPolicyIndex)
    {
        return getService().fetchCreditTransferPolicy(creditTransferPolicyIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns a range of all the credit transfer policies.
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
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer policies
     * @param end the upper bound of the range of credit transfer policies (not inclusive)
     * @return the range of credit transfer policies
     */
    public static List<CreditTransferPolicy> getCreditTransferPolicies(int start, int end)
    {
        return getService().getCreditTransferPolicies(start, end);
    }


    /**
     * Returns the number of credit transfer policies.
     *
     * @return the number of credit transfer policies
     */
    public static int getCreditTransferPoliciesCount()
    {
        return getService().getCreditTransferPoliciesCount();
    }


    public static List<CreditTransferPolicy> getCreditTransferPolicy() throws SystemException
    {
        return getService().getCreditTransferPolicy();
    }


    /**
     * Returns the credit transfer policy with the primary key.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy
     * @throws PortalException if a credit transfer policy with the primary key could not
     *             be found
     */
    public static CreditTransferPolicy getCreditTransferPolicy(long creditTransferPolicyIndex) throws PortalException
    {
        return getService().getCreditTransferPolicy(creditTransferPolicyIndex);
    }


    /**
     * Retrieves a CreditTransferPolicy based on gifter and giftee plans.
     *
     * @param gifterPlan The plan of the gifter.
     * @param gifteePlan The plan of the giftee.
     * @return The CreditTransferPolicy, or null if not found.
     * @throws NoSuchCreditTransferPolicyException If the policy is not found.
     * @throws SystemException If a system error occurs.
     */
    public static CreditTransferPolicy getGiftPolicyByGifterAndGifteePlan(String gifterPlan, String gifteePlan) throws SystemException
    {
        return getService().getGiftPolicyByGifterAndGifteePlan(gifterPlan, gifteePlan);
    }


    /**
     * Retrieves the credit transfer policy based on the source and destination plan. This
     * method iterates through various combinations of gifter and giftee plans to find an
     * active policy.
     *
     * @param srcPlanIndex Plan index of the gifter.
     * @param destPlanIndex Plan index of the giftee.
     * @return The credit transfer policy if found; otherwise, null.
     * @throws SystemException If an error occurs during the process.
     */
    public static CreditTransferPolicy getGiftPolicyForTransaction(String srcPlanIndex, String destPlanIndex) throws SystemException
    {
        return getService().getGiftPolicyForTransaction(srcPlanIndex, destPlanIndex);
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
     * Checks if a credit transfer policy is currently active based on its start and end
     * dates.
     *
     * @param creditTransferPolicy The credit transfer policy to be checked.
     * @return true if the policy is currently active, false otherwise.
     * @throws SystemException if there's an error in the system.
     */
    public static boolean isActiveCreditTransfer(CreditTransferPolicy creditTransferPolicy) throws SystemException
    {
        return getService().isActiveCreditTransfer(creditTransferPolicy);
    }


    /**
     * Updates the credit transfer policy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferPolicy the credit transfer policy
     * @return the credit transfer policy that was updated
     * @throws SystemException
     */
    public static CreditTransferPolicy updateCreditTransferPolicy(CreditTransferPolicy creditTransferPolicy) throws SystemException
    {
        return getService().updateCreditTransferPolicy(creditTransferPolicy);
    }


    public static CreditTransferPolicyLocalService getService()
    {
        return _service;
    }

    private static volatile CreditTransferPolicyLocalService _service;
}