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
package com.alepo.se.crm.pc.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the Plan service. Represents a row in the
 * &quot;plans&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see PlanModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.pc.model.impl.PlanImpl")
@ProviderType
public interface Plan extends PersistedModel, PlanModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.pc.model.impl.PlanImpl</code> and rerun ServiceBuilder to
     * automatically copy the method declarations to this interface.
     */
    public static final Accessor<Plan, Long> PLAN_INDEX_ACCESSOR = new Accessor<Plan, Long>()
    {

        @Override
        public Long get(Plan plan)
        {
            return plan.getPlanIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<Plan> getTypeClass()
        {
            return Plan.class;
        }
    };


    /**
     * Performs validation checks to ensure the plan is eligible for purchase.
     *
     * This method encompasses various checks such as availability, restrictions, and
     * prerequisites. If any validation fails, an AlepoRollBackException is thrown to
     * indicate the purchase cannot proceed.
     *
     * @throws AlepoRollBackException if the validation fails and the purchase cannot
     *             proceed. @AIGeneratedComment.
     */
    public void validatePlanForPurchase() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException;


    /**
     * Validates if the plan is available for purchase on the current day of the week.
     *
     * This method checks if the plan has restrictions on specific days of the week. An
     * exception is thrown if the plan is not available for purchase on the current day.
     *
     * @throws AlepoRollBackException if the plan is not available on the current
     *             day. @AIGeneratedComment.
     */
    public void checkPlanIsAvailableToPurchaseByDay() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException;


    /**
     * Validates if the plan is available for purchase based on the current date.
     *
     * This method checks whether the plan's availability date range aligns with the
     * current date. If the plan is not available, an AlepoRollBackException is thrown.
     *
     * @throws AlepoRollBackException if the plan is not available for purchase on the
     *             current date. @AIGeneratedComment.
     */
    public void checkPlanIsAvailableToPurchaseByDate() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException;


    /**
     * Checks if the current billing policy has been withdrawn.
     *
     * This method ensures that operations are not performed against a withdrawn billing
     * policy. An exception is thrown if the policy is found to be withdrawn.
     *
     * @throws PortalException if there is a portal-related exception.
     * @throws SystemException if there is a system-level error.
     * @throws AlepoRollBackException if the billing policy is withdrawn and a rollback is
     *             required. @AIGeneratedComment.
     */
    public void checkIfBillingPolicyIsWithdrawn() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the current BillingPolicy instance.
     *
     * @return The BillingPolicy instance representing the current billing rules and
     *         calculations.
     * @throws PortalException if there is a portal-related exception.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    public BillingPolicy billingPolicy()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;
}