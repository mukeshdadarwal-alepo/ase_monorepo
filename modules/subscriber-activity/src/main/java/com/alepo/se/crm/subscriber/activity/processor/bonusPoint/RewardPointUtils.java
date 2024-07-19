package com.alepo.se.crm.subscriber.activity.processor.bonusPoint;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.helper.ServiceRequestUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.crm.subscriber.service.RewardPointsStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.List;


/**
 * The RewardPointUtils class provides utility methods for managing reward points in a
 * system.
 *
 * This class includes methods for setting and retrieving reward points, checking if
 * certain operations are allowed for reward points accrual, and other reward point
 * related functionalities. It serves as a helper class for various components that deal
 * with reward points logic.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RewardPointUtils
{

    /**
     * Retrieves the list of operations that are allowed to accrue service reward points.
     * This private method accesses system configuration to obtain the list of operations
     * which, when performed, permit the accrual of reward points. It is used internally
     * to validate operations.
     *
     * @return A list of operation names that are allowed for reward point accrual.
     * @throws SystemException if there is an error retrieving the list from system
     *             configuration.
     *
     * @AIGeneratedComment.
     */
    private static List<String> getOperationsAllowedToAccrualServiceRewardPoint() throws SystemException
    {
        String operation = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "allowedOperationToAccrualRewardPoint",
                "operations");
        return Arrays.asList(operation.split(","));
    }


    /**
     * Checks if a certain operation is allowed for accrual of service reward points. This
     * method determines if the provided operation name is among those permitted to accrue
     * reward points, based on a predefined list of allowed operations.
     *
     * @param operaionName The name of the operation to check.
     * @return True if the operation is allowed, false otherwise.
     * @throws SystemException if there is an error accessing the list of allowed
     *             operations.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Obtains the total reward points available within the delegate context. This method
     * sums up all the reward points from various sources within the context, providing a
     * consolidated total. It is used for determining the current reward points balance.
     *
     * @param ctx The delegate context containing various reward point sources.
     * @return The total reward points available in the context.
     * @throws PortalException if there is an error specific to the portal.
     * @throws SystemException if there is a system-level error.
     * @throws AlepoRollBackException if there is a business logic error requiring a
     *             transaction rollback.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the comments associated with the current transaction from the delegate
     * context. This method is used to extract comments that may have been set during the
     * processing of a transaction, which can be used for logging or display purposes.
     *
     * @param ctx The delegate context from which to retrieve the comments.
     * @return The comments associated with the current transaction, or an empty string if
     *         no comments are set.
     *
     * @AIGeneratedComment.
     */
    public static String getComments(DelegateContext ctx)
    {
        String comments = (String) ctx.getValue("comments", "Reward points accural");
        if (ctx.getOperationCode().equalsIgnoreCase("refillBonusPoint"))
        {
            ctx.setValue("operationComments", comments);
        }
        return comments;
    }


    /**
     * Calculates the reward points from service transactions within the delegate context.
     * This method processes the transaction history in the context to compute the total
     * reward points. It is a private method, intended for internal use within the class.
     *
     * @param ctx The delegate context containing transaction information.
     * @return The calculated total reward points from the transactions.
     * @throws PortalException if there is an error specific to the portal.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    private static long getRewardPointFromServicesTransactions(DelegateContext ctx) throws PortalException, SystemException
    {
        long servicesTransactionIndex = GetterUtil.getLong(ctx.getStringValue("serviceTransactionIndex"));
        ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(servicesTransactionIndex);
        return serviceTransaction.fetchServiceOption().getRewardPoint();
    }


    /**
     * Retrieves the reward points associated with a service from the delegate context.
     * This private method extracts the reward points value based on the current service
     * options set within the context. It is typically used internally within the utility
     * class.
     *
     * @param ctx The delegate context containing service information.
     * @return The number of reward points associated with the service.
     * @throws AlepoRollBackException if there is a business logic error requiring a
     *             transaction rollback.
     * @throws NoSuchServiceOptionsException if the service options do not exist.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Sets the reward points for a subscriber and creates a transaction statement without
     * a payment number. This method updates the reward points balance for a given
     * subscriber and logs the transaction with provided comments. It is used when no
     * payment number is associated with the transaction.
     *
     * @param rewardPoint The number of reward points to set.
     * @param subscriberIndex The index of the subscriber to whom the reward points will
     *            be assigned.
     * @param comments A string containing comments about the transaction.
     * @param serviceOptionsidx A list of service option indexes associated with the
     *            transaction.
     *
     * @AIGeneratedComment.
     */
    public static void setRewardPointAndMakeStatement(long rewardPoint, long subscriberIndex, String comments, List<Long> serviceOptionsidx)
            throws SystemException
    {
        setRewardPointAndMakeStatement(rewardPoint, subscriberIndex, comments, 0, serviceOptionsidx);
    }


    /**
     * Sets the reward points for a subscriber and creates a transaction statement. This
     * method updates the reward points balance for a given subscriber, logs the
     * transaction with provided comments, and associates it with a specific payment
     * number and service options.
     *
     * @param rewardPoint The number of reward points to set.
     * @param subscriberIndex The index of the subscriber to whom the reward points will
     *            be assigned.
     * @param comments A string containing comments about the transaction.
     * @param paymentNumber The payment number associated with the transaction.
     * @param serviceOptionsidx A list of service option indexes associated with the
     *            transaction.
     * @throws SystemException if there is an error during the operation.
     *
     * @AIGeneratedComment.
     */
    public static void setRewardPointAndMakeStatement(long rewardPoint, long subscriberIndex, String comments, long paymentNumber,
            List<Long> serviceOptionsidx) throws SystemException
    {
        if (rewardPoint != 0)
        {
            SubscriberRewardPointLocalServiceUtil.addSubscriberRewardPoint(subscriberIndex, rewardPoint, serviceOptionsidx);
            RewardPointsStatementLocalServiceUtil.createRewardPointHistory(rewardPoint, subscriberIndex, comments, "Earned", null, paymentNumber);
        }
    }
}
