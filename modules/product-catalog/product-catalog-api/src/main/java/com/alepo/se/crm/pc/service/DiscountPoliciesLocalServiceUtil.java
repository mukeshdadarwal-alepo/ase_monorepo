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

import com.alepo.se.crm.pc.model.DiscountPolicies;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for DiscountPolicies. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.DiscountPoliciesLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see DiscountPoliciesLocalService
 * @generated
 */
public class DiscountPoliciesLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.DiscountPoliciesLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the discount policies to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DiscountPoliciesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param discountPolicies the discount policies
     * @return the discount policies that was added
     * @throws SystemException
     */
    public static DiscountPolicies addDiscountPolicies(DiscountPolicies discountPolicies) throws SystemException
    {
        return getService().addDiscountPolicies(discountPolicies);
    }


    /**
     * Creates a new discount policies with the primary key. Does not add the discount
     * policies to the database.
     *
     * @param discountPolicyIndex the primary key for the new discount policies
     * @return the new discount policies
     */
    public static DiscountPolicies createDiscountPolicies(long discountPolicyIndex)
    {
        return getService().createDiscountPolicies(discountPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the discount policies from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DiscountPoliciesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param discountPolicies the discount policies
     * @return the discount policies that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    public static DiscountPolicies deleteDiscountPolicies(DiscountPolicies discountPolicies)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().deleteDiscountPolicies(discountPolicies);
    }


    /**
     * Deletes the discount policies with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DiscountPoliciesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies that was removed
     * @throws PortalException if a discount policies with the primary key could not be
     *             found
     */
    public static DiscountPolicies deleteDiscountPolicies(long discountPolicyIndex) throws PortalException
    {
        return getService().deleteDiscountPolicies(discountPolicyIndex);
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
     * <code>com.alepo.se.crm.pc.model.impl.DiscountPoliciesModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.DiscountPoliciesModelImpl</code>.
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


    public static DiscountPolicies fetchDiscountPolicies(long discountPolicyIndex)
    {
        return getService().fetchDiscountPolicies(discountPolicyIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of all active discount policies. This method compiles a list of
     * discount policies that are currently active and available for use.
     *
     * @return A List of DiscountPolicies that are active.
     * @throws SystemException if there is an error accessing the policy
     *             data. @AIGeneratedComment.
     */
    public static List<DiscountPolicies> getActiveDiscountPolicies() throws SystemException
    {
        return getService().getActiveDiscountPolicies();
    }


    /**
     * Returns the discount policies with the primary key.
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies
     * @throws PortalException if a discount policies with the primary key could not be
     *             found
     */
    public static DiscountPolicies getDiscountPolicies(long discountPolicyIndex) throws PortalException
    {
        return getService().getDiscountPolicies(discountPolicyIndex);
    }


    /**
     * Retrieves a discount policy by its name. This method searches for a discount policy
     * that matches the given name and returns it if found.
     *
     * @param discountPolicyName The name of the discount policy to retrieve.
     * @return The DiscountPolicies object corresponding to the given name, or null if no
     *         matching policy is found.
     * @throws SystemException if there is an error accessing the policy
     *             data. @AIGeneratedComment.
     */
    public static DiscountPolicies getDiscountPolicies(String discountPolicyName) throws SystemException
    {
        return getService().getDiscountPolicies(discountPolicyName);
    }


    /**
     * Retrieves the discount policies based on the number of rentals. This method fetches
     * discount policies that are applicable for a specific number of rental transactions.
     *
     * @param noOfRentals The number of rentals to find applicable discount policies for.
     * @return DiscountPolicies object containing the applicable discount policies.
     * @throws SystemException if there is an error accessing the policy
     *             data. @AIGeneratedComment.
     */
    public static DiscountPolicies getDiscountPoliciesByNoOfRentals(int noOfRentals) throws SystemException
    {
        return getService().getDiscountPoliciesByNoOfRentals(noOfRentals);
    }


    /**
     * Returns a range of all the discount policieses.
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
     * <code>com.alepo.se.crm.pc.model.impl.DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @return the range of discount policieses
     */
    public static List<DiscountPolicies> getDiscountPolicieses(int start, int end)
    {
        return getService().getDiscountPolicieses(start, end);
    }


    /**
     * Returns the number of discount policieses.
     *
     * @return the number of discount policieses
     */
    public static int getDiscountPoliciesesCount()
    {
        return getService().getDiscountPoliciesesCount();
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
     * Checks if the discount policy identified by the index is of the type 'Advance
     * Payment Promotion'. This method is used to determine if a particular discount
     * policy encourages advance payments.
     *
     * @param discountPolicyIndex The index of the discount policy to check.
     * @return True if the discount policy is an 'Advance Payment Promotion' type, false
     *         otherwise.
     * @throws PortalException if the discount policy index is not valid.
     * @throws SystemException if there is an error accessing the policy
     *             data. @AIGeneratedComment.
     */
    public static boolean isAdvancePaymentPromotionType(long discountPolicyIndex) throws PortalException, SystemException
    {
        return getService().isAdvancePaymentPromotionType(discountPolicyIndex);
    }


    /**
     * Checks for the existence of a discount policy with the given index. This method is
     * used to verify if a discount policy with the specified index already exists to
     * prevent duplicates.
     *
     * @param discountPolicyIndex The index of the discount policy to check for
     *            duplication.
     * @return True if a duplicate discount policy exists, false otherwise.
     * @throws NumberFormatException if the discount policy index is not a valid number.
     * @throws SystemException if there is an error accessing the policy
     *             data. @AIGeneratedComment.
     */
    public static boolean isDuplicateDiscoutType(String discountPolicyIndex) throws NumberFormatException, SystemException
    {
        return getService().isDuplicateDiscoutType(discountPolicyIndex);
    }


    /**
     * Updates the discount policies in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DiscountPoliciesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param discountPolicies the discount policies
     * @return the discount policies that was updated
     */
    public static DiscountPolicies updateDiscountPolicies(DiscountPolicies discountPolicies)
    {
        return getService().updateDiscountPolicies(discountPolicies);
    }


    public static DiscountPoliciesLocalService getService()
    {
        return _service;
    }

    private static volatile DiscountPoliciesLocalService _service;
}