package com.alepo.se.crm.subscriber.activity.processor.utils;

import java.util.Calendar;
import java.util.Date;

import com.alepo.ase.utils.PipelineOperationsConstants;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandlerThreadLocal;
import com.alepo.product.ase.model.RolloverPolicies;
import com.alepo.product.ase.model.ServiceAllowance;
import com.alepo.product.ase.service.BankInstancesLocalServiceUtil;
import com.alepo.product.ase.service.RolloverPoliciesLocalServiceUtil;
import com.alepo.product.ase.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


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
        // return rolloverBalance > policy.getMaxBankLimit() ? policy.getMaxBankLimit() : rolloverBalance;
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
        serviceEndDate = serviceEndDate -  currentTimeTotalSeconds;      
        long bankValidity =  policy.getValidFor();
        long bankValidityToApply = bankValidity > serviceEndDate ? serviceEndDate : bankValidity;
        logger.debug("bankValidity To Apply:" + bankValidityToApply);
        return bankValidityToApply;
    }
}
