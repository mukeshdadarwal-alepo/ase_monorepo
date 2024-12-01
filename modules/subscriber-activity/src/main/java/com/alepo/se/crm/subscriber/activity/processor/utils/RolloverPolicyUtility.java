package com.alepo.se.crm.subscriber.activity.processor.utils;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.RolloverPolicies;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.service.RolloverPoliciesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Calendar;
import java.util.Date;


/**
 * The RolloverPolicyUtility class is designed to manage and apply rollover policies for
 * subscriber balances and validity.
 *
 * It provides mechanisms to calculate the new balance and validity period after a
 * rollover event, based on predefined policies. The utility supports operations like
 * fetching the applicable rollover policy, calculating the rollover balance, and managing
 * the validity period extension.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RolloverPolicyUtility
{

    /**
     * The singleton instance of RolloverPolicyUtility, initialized on class loading.
     *
     * @AIGeneratedComment.
     */
    private static RolloverPolicyUtility instance = new RolloverPolicyUtility();
    private static final Log logger = LogFactoryUtil.getLog(RolloverPolicyUtility.class);
    private static final int customRolloverAmount = 1;


    /**
     * Constructor for RolloverPolicyUtility. Initializes the utility for managing
     * rollover policies.
     *
     * @AIGeneratedComment.
     */
    public RolloverPolicyUtility()
    {
    }


    /**
     * Provides singleton access to the RolloverPolicyUtility instance.
     *
     * @return The singleton instance of RolloverPolicyUtility.
     *
     * @AIGeneratedComment.
     */
    public static RolloverPolicyUtility getInstance()
    {
        return instance;
    }


    /**
     * Fetches the rollover policy for the given service option and bank type indices.
     *
     * @param serviceOptionIndex The index of the service option.
     * @param bankTypeIndex The index of the bank type.
     * @return The fetched RolloverPolicies object.
     *
     * @AIGeneratedComment.
     */
    public RolloverPolicies fetchRolloverPolicy(long serviceOptionIndex, long bankTypeIndex)
    {
        try
        {
            ServiceAllowance allowance = ServiceAllowanceLocalServiceUtil.getServiceBank(bankTypeIndex, serviceOptionIndex);
            if (allowance != null && allowance.getRolloverpoliciesindex() > 0)
            {
                return RolloverPoliciesLocalServiceUtil.getRolloverPolicies(allowance.getRolloverpoliciesindex());
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.error(e.getCause());
        }
        return null;
    }


    /**
     * Calculates the new balance after applying the rollover policy to the old balance.
     *
     * @param policy The rollover policy to be applied.
     * @param oldBalance The balance amount before rollover.
     * @return The new balance after rollover is applied.
     *
     * @AIGeneratedComment.
     */
    public double calculateRolloverBalance(RolloverPolicies policy, double oldBalance)
    {
        double rolloverBalance = 0d;
        logger.info("Is carry forward across cycle: "+policy.isCarryForwardAcrossCycles());
        if (!policy.isCarryForwardAcrossCycles()) {
            logger.info("rollOveredBalance:"+ rolloverBalance);
            rolloverBalance=0d;
            return rolloverBalance;
        }
        if (policy.getRolloverAmountType() == customRolloverAmount)
        {
            if (policy.getRolloverAmount() > oldBalance)
            {
                rolloverBalance = oldBalance;
            }
            else
            {
                rolloverBalance = policy.getRolloverAmount();
            }
        }
        else
        {
            rolloverBalance = oldBalance;
        }
        // if (policy.getMaxBankLimit() > 0)
        // {
        // return rolloverBalance > policy.getMaxBankLimit() ? policy.getMaxBankLimit() :
        // rolloverBalance;
        // }
        logger.debug("rollover balance:" + rolloverBalance);
        return rolloverBalance;
    }


    /**
     * Processes the rollover of a subscriber's balance to another bank based on the
     * specified policy.
     *
     * @param policy The rollover policy to be applied.
     * @param serviceTransactionIndex The index of the service transaction.
     * @param subscriberIndex The subscriber's index.
     * @param oldbalance The subscriber's old balance before rollover.
     * @param serviceOptionIndex The index of the service option.
     * @param calculatedEndDate The end date used for calculating rollover.
     * @throws PortalException If a portal-related exception occurs.
     * @throws SystemException If a system-level exception occurs.
     * @throws AlepoRollBackException If a rollback is required due to an exception.
     *
     * @AIGeneratedComment.
     */
    public void rolloverToAnotherBank(RolloverPolicies policy, long serviceTransactionIndex, Long subscriberIndex, double oldbalance,
            long serviceOptionIndex, Date calculatedEndDate) throws PortalException, SystemException, AlepoRollBackException
    {
        if (policy.getCarryForwardRolloverAmountInto() == 0)
        {
            return;
        }
        ServiceAllowance allowance = ServiceAllowanceLocalServiceUtil.createServiceAllowance(0);
        allowance.setBankTypeIndex(policy.getRolloverBank());
        allowance.setCreditValue((long) calculateRolloverBalance(policy, oldbalance));
        allowance.setIsUnlimited(false);
        allowance.setValidity(calculateRolloverValidity(serviceTransactionIndex, policy, calculatedEndDate));
        allowance.setServiceOptionIndex(serviceOptionIndex);
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        if (ctx == null)
        {
            ctx = new DelegateContext();
            ctx.setOperationCode(PipelineOperationsConstants.RENEWSUBSCRIBERSERVICE);
            DelegateHandlerThreadLocal.getThreadObect().setContext(ctx);
        }
        ctx.setValue("transferRolloverBank", String.valueOf(policy.getRolloverBank()));
        BankInstancesLocalServiceUtil.allocateSubscriberBank(allowance, serviceTransactionIndex, subscriberIndex, getDate(policy.getValidFor()));
        allowance.setCreditLimit(policy.getMaxBankLimit());
    }


    /**
     * Computes a Date object representing a future date that is 'validFor' milliseconds
     * from now.
     *
     * @param validFor The number of milliseconds from the current date to calculate the
     *            future date.
     * @return The calculated future Date.
     *
     * @AIGeneratedComment.
     */
    private Date getDate(long validFor)
    {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.add(Calendar.SECOND, (int) validFor);
        return cal.getTime();
    }


    /**
     * Calculates the rollover validity period based on the given policy and end date.
     *
     * @param serviceTransactionIndex The index of the service transaction.
     * @param policy The rollover policy to be applied.
     * @param calculatedEndDate The end date from which the validity period starts.
     * @return The calculated rollover validity period in long format.
     *
     * @AIGeneratedComment.
     */
    private long calculateRolloverValidity(long serviceTransactionIndex, RolloverPolicies policy, Date calculatedEndDate)
            throws PortalException, SystemException
    {
        long currentTimeTotalSeconds = new Date().getTime() / 1000;
        long serviceEndDate = calculatedEndDate != null
                ? calculatedEndDate.getTime() / 1000
                : ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex).getEndDate().getTime() / 1000;
        serviceEndDate = serviceEndDate - currentTimeTotalSeconds;
        long bankValidity = policy.getValidFor();
        long bankValidityToApply = bankValidity > serviceEndDate ? serviceEndDate : bankValidity;
        logger.debug("bankValidity To Apply:" + bankValidityToApply);
        return bankValidityToApply;
    }
}
