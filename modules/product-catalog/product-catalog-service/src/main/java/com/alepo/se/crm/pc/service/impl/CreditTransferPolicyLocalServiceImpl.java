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
package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.exception.NoSuchCreditTransferPolicyException;
import com.alepo.se.crm.pc.model.CreditTransferLimits;
import com.alepo.se.crm.pc.model.CreditTransferPolicy;
import com.alepo.se.crm.pc.service.CreditTransferLimitsLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.CreditTransferPolicyLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the credit transfer policy local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.CreditTransferPolicyLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferPolicyLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.CreditTransferPolicy", service = AopService.class)
public class CreditTransferPolicyLocalServiceImpl extends CreditTransferPolicyLocalServiceBaseImpl
{

    /** The Constant LOGGER. */
    private static Log logger_ = LogFactoryUtil.getLog(CreditTransferPolicyLocalServiceImpl.class);


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.base.CreditTransferPolicyLocalServiceBaseImpl#
     * updateCreditTransferPolicy(com.alepo.product.ase.model.CreditTransferPolicy)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.base.CreditTransferPolicyLocalServiceBaseImpl#
     * deleteCreditTransferPolicy(com.alepo.product.ase.model.CreditTransferPolicy)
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


    public List<CreditTransferPolicy> getCreditTransferPolicy() throws SystemException
    {
        return this.creditTransferPolicyPersistence.findAll();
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
     * Checks if a credit transfer policy is currently active based on its start and end
     * dates.
     *
     * @param creditTransferPolicy The credit transfer policy to be checked.
     * @return true if the policy is currently active, false otherwise.
     * @throws SystemException if there's an error in the system.
     */
    public boolean isActiveCreditTransfer(CreditTransferPolicy creditTransferPolicy) throws SystemException
    {
        Date currentDate = new Date();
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
     * Retrieves a CreditTransferPolicy based on gifter and giftee plans.
     *
     * @param gifterPlan The plan of the gifter.
     * @param gifteePlan The plan of the giftee.
     * @return The CreditTransferPolicy, or null if not found.
     * @throws NoSuchCreditTransferPolicyException If the policy is not found.
     * @throws SystemException If a system error occurs.
     */
    public CreditTransferPolicy getGiftPolicyByGifterAndGifteePlan(String gifterPlan, String gifteePlan) throws SystemException
    {
        CreditTransferPolicy creditTransferPolicy = null;
        try
        {
            // Attempt to find the policy
            creditTransferPolicy = this.creditTransferPolicyPersistence.findByGifterAndGifteePlan(gifterPlan, gifteePlan);
        }
        catch (NoSuchCreditTransferPolicyException e)
        {
            // Log a debug message if the policy is not found
            logger_.debug("No Such Gifting Policy exists with gifter plan index " + gifterPlan + " and giftee plan index " + gifteePlan);
        }
        return creditTransferPolicy;
    }
}