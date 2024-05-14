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
 * @author hussain.rana
 *
 */
public class RolloverPolicyUtility
{

    private static RolloverPolicyUtility instance = new RolloverPolicyUtility();
    private static final Log logger = LogFactoryUtil.getLog(RolloverPolicyUtility.class);
    private static final int customRolloverAmount = 1;


    public RolloverPolicyUtility()
    {
    }


    public static RolloverPolicyUtility getInstance()
    {
        return instance;
    }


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


    public double calculateRolloverBalance(RolloverPolicies policy, double oldBalance)
    {
        double rolloverBalance = 0d;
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


    private Date getDate(long validFor)
    {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.add(Calendar.SECOND, (int) validFor);
        return cal.getTime();
    }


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
