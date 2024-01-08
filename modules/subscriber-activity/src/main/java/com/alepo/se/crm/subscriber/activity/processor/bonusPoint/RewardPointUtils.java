package com.alepo.se.crm.subscriber.activity.processor.bonusPoint;

import java.util.Arrays;
import java.util.List;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.vo.ServiceRequest;
import com.alepo.product.ase.NoSuchServiceOptionsException;
import com.alepo.product.ase.model.ServiceOptions;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.service.RewardPointsStatementLocalServiceUtil;
import com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.product.ase.vo.helper.ServiceRequestUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class RewardPointUtils
{

    private static List<String> getOperationsAllowedToAccrualServiceRewardPoint() throws SystemException
    {
        String operation = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "allowedOperationToAccrualRewardPoint",
                "operations");
        return Arrays.asList(operation.split(","));
    }


    public static boolean isOperationAllowed(String operaionName) throws SystemException
    {
        List<String> operations = getOperationsAllowedToAccrualServiceRewardPoint();
        if (operations.contains(operaionName))
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    public static long getRewardPoint(DelegateContext ctx) throws PortalException, SystemException, AlepoRollBackException
    {
        long bonusPoint = 0;
        String operationName = ctx.getOperationCode();
        if (operationName.equalsIgnoreCase("refillBonusPoint"))
        {
            bonusPoint = GetterUtil.getLong((String) ctx.getValue("bonusPoint"), 0);
            if (bonusPoint == 0)
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FAIL_TO_ZERO_BONUS_POINTS_NOT_ALLOWED);
            }
        }
        else if (operationName.equalsIgnoreCase("RenewSubscriberService") || operationName.equalsIgnoreCase("manualRenew"))
        {
            bonusPoint = getRewardPointFromServicesTransactions(ctx);
        }
        else
        {
            bonusPoint = getRewardPointFromService(ctx);
        }
        return bonusPoint;
    }


    public static String getComments(DelegateContext ctx)
    {
        String comments = (String) ctx.getValue("comments", "Reward points accural");
        if (ctx.getOperationCode().equalsIgnoreCase("refillBonusPoint"))
        {
            ctx.setValue("operationComments", comments);
        }
        return comments;
    }


    private static long getRewardPointFromServicesTransactions(DelegateContext ctx) throws PortalException, SystemException
    {
        long servicesTransactionIndex = GetterUtil.getLong(ctx.getStringValue("serviceTransactionIndex"));
        ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(servicesTransactionIndex);
        return serviceTransaction.fetchServiceOption().getRewardPoint();
    }


    private static long getRewardPointFromService(DelegateContext ctx) throws AlepoRollBackException, NoSuchServiceOptionsException, SystemException
    {
        long bonusPoint = 0;
        List<ServiceRequest> serviceRequests = ServiceRequestUtil.processContextAndValidate(ctx);
        for (ServiceRequest serviceRequest : serviceRequests)
        {
            ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceRequest.getServiceOptionName());
            bonusPoint = bonusPoint + serviceOption.getRewardPoint();
        }
        return bonusPoint;
    }


    public static void setRewardPointAndMakeStatement(long rewardPoint, long subscriberIndex, String comments,List<Long> serviceOptionsidx) throws SystemException
    {
        setRewardPointAndMakeStatement(rewardPoint, subscriberIndex, comments, 0,serviceOptionsidx);
    }


    public static void setRewardPointAndMakeStatement(long rewardPoint, long subscriberIndex, String comments, long paymentNumber,List<Long> serviceOptionsidx)
            throws SystemException
    {
        if (rewardPoint != 0)
        {
            SubscriberRewardPointLocalServiceUtil.addSubscriberRewardPoint(subscriberIndex, rewardPoint,serviceOptionsidx);
            RewardPointsStatementLocalServiceUtil.createRewardPointHistory(rewardPoint, subscriberIndex, comments, "Earned", null, paymentNumber);
        }
    }
}
