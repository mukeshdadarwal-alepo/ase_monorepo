package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.exception.NoSuchCreditTransferPolicyException;
import com.alepo.se.crm.pc.model.CreditTransferLimits;
import com.alepo.se.crm.pc.model.CreditTransferPolicy;
import com.alepo.se.crm.pc.service.CreditTransferLimitsLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.CreditTransferPolicyLocalServiceBaseImpl;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Implements the local service layer for managing credit transfer policies. This class
 * provides the business logic for creating, retrieving, updating, and deleting credit
 * transfer policies.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.CreditTransferPolicy", service = AopService.class)
public class CreditTransferPolicyLocalServiceImpl extends CreditTransferPolicyLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.CreditTransferPolicyLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.CreditTransferPolicyLocalServiceUtil</code>.
     */

    private static Log logger_ = LogFactoryUtil.getLog(CreditTransferPolicyLocalServiceImpl.class);


    /**
     * Updates an existing credit transfer policy with new information. This method is
     * crucial for maintaining the relevance and accuracy of credit transfer rules as
     * business requirements change.
     * 
     * @param creditTransferPolicy The credit transfer policy with updated information.
     * @return The updated CreditTransferPolicy object.
     * @throws SystemException if there is an error during the update process.
     *
     * @AIGeneratedComment.
     */
    public CreditTransferPolicy updateCreditTransferPolicy(CreditTransferPolicy creditTransferPolicy) throws SystemException
    {
        try
        {
            String AllowedTransfer = creditTransferPolicy.getAllowedTransfer();
            List<CreditTransferLimits> list = CreditTransferLimitsLocalServiceUtil
                    .findByCreditTransferPolicyIndex(creditTransferPolicy.getCreditTransferPolicyIndex());
            for (CreditTransferLimits limit : list)
            {
                if (!AllowedTransfer.contains(String.valueOf(limit.getBankTypeIndex())))
                {
                    CreditTransferLimitsLocalServiceUtil.deleteCreditTransferLimits(limit);
                }
            }
        }
        catch (PortalException e)
        {
            logger_.debug(e.getMessage());
        }
        return super.updateCreditTransferPolicy(creditTransferPolicy);
    }


    /**
     * Deletes the specified credit transfer policy from the system. This method is used
     * to remove a policy that is no longer applicable or needed.
     * 
     * @param creditTransferPolicy The credit transfer policy to be deleted.
     * @return The deleted CreditTransferPolicy object.
     * @throws SystemException if there is a system-level error during the deletion
     *             process.
     *
     * @AIGeneratedComment.
     */
    public CreditTransferPolicy deleteCreditTransferPolicy(CreditTransferPolicy creditTransferPolicy) throws SystemException
    {
        try
        {
            List<CreditTransferLimits> list = CreditTransferLimitsLocalServiceUtil
                    .findByCreditTransferPolicyIndex(creditTransferPolicy.getCreditTransferPolicyIndex());
            for (CreditTransferLimits limit : list)
            {
                CreditTransferLimitsLocalServiceUtil.deleteCreditTransferLimits(limit);
            }
        }
        catch (PortalException e)
        {
            logger_.debug(e.getMessage());
        }
        return super.deleteCreditTransferPolicy(creditTransferPolicy);
    }


    /**
     * Retrieves a list of all credit transfer policies. This method is used to obtain all
     * policies that govern the credit transfer process within the system.
     * 
     * @return A list of CreditTransferPolicy objects representing all the credit transfer
     *         policies available.
     * @throws SystemException if there is an error retrieving the policies from the
     *             system.
     *
     * @AIGeneratedComment.
     */
    public List<CreditTransferPolicy> getCreditTransferPolicy() throws SystemException
    {
        return this.creditTransferPolicyPersistence.findAll();
    }


    /**
     * Retrieves the credit transfer policy for a gift transaction based on the source and
     * destination plan indices. This method is used to fetch the specific policy that
     * governs the credit transfer between two distinct plans.
     * 
     * @param srcPlanIndex The index of the source plan in the transaction.
     * @param destPlanIndex The index of the destination plan in the transaction.
     * @return The CreditTransferPolicy applicable for the transaction between the
     *         specified plans.
     * @throws SystemException if there is a system-level error while fetching the policy.
     *
     * @AIGeneratedComment.
     */
    public CreditTransferPolicy getGiftPolicyForTransaction(String srcPlanIndex, String destPlanIndex) throws SystemException
    {
        CreditTransferPolicy creditTransferPolicy = null;
        String[] gifterPlans = {srcPlanIndex, "0"};
        String[] gifteePlans = {destPlanIndex, "0"};
        // The following loops iterate through the combinations of gifter and giftee
        // plans for the gifting policy in priority order (1 is highest, 4 is lowest).
        // 1. Gifter: srcPlanIndex, Giftee: destPlanIndex
        // 2. Gifter: srcPlanIndex, Giftee: 0
        // 3. Gifter: 0, Giftee: destPlanIndex
        // 4. Gifter: 0, Giftee: 0
        for (String currentGifterPlan : gifterPlans)
        {
            for (String currentGifteePlan : gifteePlans)
            {
                CreditTransferPolicy policy = getGiftPolicyByGifterAndGifteePlan(currentGifterPlan, currentGifteePlan);
                if (policy != null && isActiveCreditTransfer(policy))
                {
                    creditTransferPolicy = policy;
                    break;
                }
            }
            if (creditTransferPolicy != null)
            {
                break;
            }
        }
        logger_.info("Retrieved gift policy: " + creditTransferPolicy);
        return creditTransferPolicy;
    }


    /**
     * Checks if the provided credit transfer policy is currently active. This method is
     * essential for validating whether credit transfers can be performed under the
     * specified policy.
     * 
     * @param creditTransferPolicy The credit transfer policy to be checked for activity.
     * @return True if the policy is active, false otherwise.
     * @throws SystemException if there is a system-level error during the check.
     *
     * @AIGeneratedComment.
     */
    public boolean isActiveCreditTransfer(CreditTransferPolicy creditTransferPolicy) throws SystemException
    {
        Date currentDate = AjaxHelper.getCurrentDateTime();
        if ((creditTransferPolicy.getEndDate() != null && currentDate.after(creditTransferPolicy.getEndDate()))
                || (creditTransferPolicy.getStartDate() != null && currentDate.before(creditTransferPolicy.getStartDate())))
        {
            logger_.debug("Policy " + creditTransferPolicy.getPolicyName() + " is not active. Current Date: " + currentDate.toString()
                    + ", Start Date: " + creditTransferPolicy.getStartDate() + ", End Date: " + creditTransferPolicy.getEndDate());
            return false;
        }
        return true;
    }


    /**
     * Retrieves the credit transfer policy based on the plans of the gifter and giftee.
     * This method is used to determine the applicable policy for a gift transaction
     * between two users with specific plans.
     * 
     * @param gifterPlan The plan of the user who is gifting credits.
     * @param gifteePlan The plan of the user who is receiving the gift.
     * @return The CreditTransferPolicy that applies to the given gifter and giftee plans.
     * @throws SystemException if there is a system-level error while retrieving the
     *             policy.
     *
     * @AIGeneratedComment.
     */
    public CreditTransferPolicy getGiftPolicyByGifterAndGifteePlan(String gifterPlan, String gifteePlan) throws SystemException
    {
        CreditTransferPolicy creditTransferPolicy = null;
        try
        {
            // Attempt to find the policy
            creditTransferPolicy = this.creditTransferPolicyPersistence.findByGifterAndGifteePlan(gifterPlan, gifteePlan,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchCreditTransferPolicyException e)
        {
            // Log a debug message if the policy is not found
            logger_.debug("No Such Gifting Policy exists with gifter plan index " + gifterPlan + " and giftee plan index " + gifteePlan);
        }
        return creditTransferPolicy;
    }
}
