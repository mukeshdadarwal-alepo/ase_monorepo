package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;


/**
 * The PlanImpl class provides a concrete implementation of the Plan interface.
 *
 * This class extends PlanBaseImpl and is responsible for implementing plan-related
 * operations such as validation, purchase eligibility checks, and interactions with
 * billing policies.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PlanImpl extends PlanBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link com.alepo.se.crm.pc.model.Plan}
     * instead.
     */

    private static final Log _logger = LogFactoryUtil.getLog(PlanImpl.class);


    /**
     * Performs validation checks to ensure the plan is eligible for purchase.
     *
     * This method encompasses various checks such as availability, restrictions, and
     * prerequisites. If any validation fails, an AlepoRollBackException is thrown to
     * indicate the purchase cannot proceed.
     *
     * @throws AlepoRollBackException if the validation fails and the purchase cannot
     *             proceed.
     *
     * @AIGeneratedComment.
     */
    public void validatePlanForPurchase() throws AlepoRollBackException
    {
        if (isActive())
        {
            checkPlanIsAvailableToPurchaseByDate();
            checkPlanIsAvailableToPurchaseByDay();
        }
        else
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_INACTIVE_PLAN);
        }
    }


    /**
     * Validates if the plan is available for purchase on the current day of the week.
     *
     * This method checks if the plan has restrictions on specific days of the week. An
     * exception is thrown if the plan is not available for purchase on the current day.
     *
     * @throws AlepoRollBackException if the plan is not available on the current day.
     *
     * @AIGeneratedComment.
     */
    public void checkPlanIsAvailableToPurchaseByDay() throws AlepoRollBackException
    {
        int weekNumber = Calendar.getInstance().get(Calendar.DAY_OF_WEEK);
        int currentDay = (int) Math.pow(2, weekNumber);
        List<Integer> planAvailableOn = new ArrayList<Integer>();
        _logger.debug("Current day is " + currentDay);
        int planAvailableDay = getAvailableOnDays();
        for (int i = 1; i <= 7; i++)
        {
            planAvailableOn.add((planAvailableDay & (int) Math.pow(2, i)));
        }
        if (planAvailableOn.contains(currentDay))
        {
            _logger.info("Plan is allowed to purchase on day");
        }
        else
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_PLAN_IS_NOT_ALLOWED_ON_THIS_DAY);
        }
    }


    /**
     * Validates if the plan is available for purchase based on the current date.
     *
     * This method checks whether the plan's availability date range aligns with the
     * current date. If the plan is not available, an AlepoRollBackException is thrown.
     *
     * @throws AlepoRollBackException if the plan is not available for purchase on the
     *             current date.
     *
     * @AIGeneratedComment.
     */
    public void checkPlanIsAvailableToPurchaseByDate() throws AlepoRollBackException
    {
        Date currentDate = AjaxHelper.getCurrentDateTime();
        Date startDate = getStartDate();
        Date endDate = getEndDate();
        if (startDate != null)
        {
            if (currentDate.after(startDate))
            {
                _logger.info("current Date " + currentDate + "is after start date " + startDate);
            }
            else
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_PLAN_IS_NOT_ALIVALABLE_TO_USE);
            }
        }
        if (startDate != null && endDate != null)
        {
            if (currentDate.compareTo(startDate) >= 0 && currentDate.compareTo(endDate) <= 0)
            {
                _logger.info("current Date " + currentDate + "is between  start date " + startDate + " and end date " + endDate);
            }
            else
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_PLAN_IS_NOT_ALIVALABLE_TO_USE);
            }
        }
    }

    @Override
    public Date getStartDate() {
    	return AjaxHelper.getTenantDateTimeAsDate(super.getStartDate());
    }

    @Override
    public Date getEndDate() {
    	return AjaxHelper.getTenantDateTimeAsDate(super.getEndDate());
    }
    /**
     * Checks if the current billing policy has been withdrawn.
     *
     * This method ensures that operations are not performed against a withdrawn billing
     * policy. An exception is thrown if the policy is found to be withdrawn.
     *
     * @throws PortalException if there is a portal-related exception.
     * @throws SystemException if there is a system-level error.
     * @throws AlepoRollBackException if the billing policy is withdrawn and a rollback is
     *             required.
     *
     * @AIGeneratedComment.
     */
    public void checkIfBillingPolicyIsWithdrawn() throws PortalException, SystemException, AlepoRollBackException
    {
        BillingPolicy billingPolicy = billingPolicy();
        boolean isWithdrawn = billingPolicy.isIsWithdrawn();
        _logger.info("Billing policy is withdrawn : " + isWithdrawn);
        if (isWithdrawn)
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_BILLING_POLICY_IS_WITHDRAWAN);
        }
    }


    /**
     * Retrieves the current BillingPolicy instance.
     *
     * @return The BillingPolicy instance representing the current billing rules and
     *         calculations.
     * @throws PortalException if there is a portal-related exception.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public BillingPolicy billingPolicy() throws PortalException, SystemException
    {
        return BillingPolicyLocalServiceUtil.getBillingPolicy(getBillingPolicyIndex());
    }
}
