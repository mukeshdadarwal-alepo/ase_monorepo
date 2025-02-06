package com.alepo.se.crm.subscriber.activity.processor.bank;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ServiceOptionType;
import com.alepo.se.crm.pc.model.AccountsSwitchFees;
import com.alepo.se.crm.pc.model.RolloverPolicies;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.utils.RolloverPolicyUtility;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceUtil;
import com.alepo.se.crm.subscriber.threadlocal.CanceledBankInstancesThreadLocal;
import com.alepo.se.crm.subscriber.threadlocal.CanceledServiceOptionThreadLocal;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * Handles the processing of plan switch rollovers for subscribers.
 *
 * This class extends RequestProcessorAbstract and is responsible for coordinating the
 * steps involved in rolling over subscriber's service banks and balances during a plan
 * switch. It includes methods for calculating new bank balances, restoring old bank
 * instances, and processing switch rollover requests.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PlanSwitchRollOverProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for PlanSwitchRollOverProcessor. Initializes a new instance of the
     * processor used for handling plan switch rollovers.
     * 
     * @throws AlepoCustomException If an error occurs during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public PlanSwitchRollOverProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for a plan switch. This method serves as the entry
     * point for handling requests related to plan switching, delegating tasks to specific
     * methods based on context.
     *
     * @param ctx The delegate context containing information about the request.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            processSwitchRollOver(ctx);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ROLLOVER_BALANCE);
        }
        catch (Throwable e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ROLLOVER_BALANCE);
        }
        return response;
    }


    /**
     * Processes the rollover of banks and balances as part of a plan switch operation.
     * This method orchestrates various steps required to handle the rollover of
     * subscriber's service banks and balances during the switch.
     *
     * @param ctx The delegate context containing additional information required for
     *            processing the switch rollover.
     * @throws PortalException If a portal-level error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that necessitates a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void processSwitchRollOver(DelegateContext ctx) throws PortalException, SystemException, AlepoRollBackException
    {
        long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        AccountsSwitchFees accountsSwitchFees = getAccountsSwitchFees(subscriber, ctx);
        logger_.debug("AccountsSwitchFees Object for plan switch : " + accountsSwitchFees);
        Map<Long, List<BankInstances>> oldBankInstances = CanceledBankInstancesThreadLocal.getCanceledBankInstances();
        List<Long> canceledServiceOptionIndices = CanceledServiceOptionThreadLocal.getCanceledServiceOption().values().stream()
                .flatMap(list -> list.stream()).collect(Collectors.toList());
        logger_.debug("oldBankInstances for plan switch : " + oldBankInstances);
        if (oldBankInstances != null)
        {
            List<BankInstances> oldBankInstancesList = oldBankInstances.get(subscriberIndex);
            logger_.debug(" Old BankInstance list while Purchasing service for Product switch : " + oldBankInstancesList);
            for (int bankInstancesIncrement = 0; bankInstancesIncrement < oldBankInstancesList.size(); bankInstancesIncrement++)
            {
                BankInstances newBankInstances = BankInstancesLocalServiceUtil
                        .getBankInstances(oldBankInstancesList.get(bankInstancesIncrement).getBankInstanceIndex());
                BankTypes bankType = BankTypesLocalServiceUtil.getBankTypes(newBankInstances.getBankTypeIndex());
                long restoredBank = restoreBankForActiveServiceInSourcePlan(newBankInstances, ctx, oldBankInstances);
                logger_.debug("New BankInstances List for " + bankType.getBankName() + " bank : " + newBankInstances
                        + " restoredBank from old service txn:" + restoredBank);
                if ((accountsSwitchFees.getCarryOverBank() == true) && !newBankInstances.isMainWallet() && restoredBank == 0)
                {
                    for (Long cancelServiceOptionIndex : canceledServiceOptionIndices)
                    {
                        Double rolledoverBalance = getRollOveredBanks(Long.parseLong(newBankInstances.getCrmSystemId()),
                                Long.parseLong(newBankInstances.getAssociatedServices()),
                                oldBankInstancesList.get(bankInstancesIncrement).getBankTypeIndex(),
                                oldBankInstancesList.get(bankInstancesIncrement).getBalance(), cancelServiceOptionIndex);
                        logger_.debug("Rollovered Balance : " + rolledoverBalance);
                        logger_.debug("New bank balance before rollover  : " + newBankInstances.getBalance());
                        RolloverPolicies policy = RolloverPolicyUtility.getInstance().fetchRolloverPolicy(cancelServiceOptionIndex,
                                oldBankInstancesList.get(bankInstancesIncrement).getBankTypeIndex());
                        if (!policy.isCarryForwardAcrossCycles())
                        {
                            rolledoverBalance = 0d;
                        }
                        if (rolledoverBalance > 0)
                        {
                            newBankInstances.setBalance(newBankInstances.getBalance() + rolledoverBalance);
                            UserBankLogLocalServiceUtil.addUserBankLog(newBankInstances.getCrmSystemId(), rolledoverBalance,
                                    newBankInstances.getBankTypeIndex(), "credit", "On Plan switch rollover value");
                            BankInstancesLocalServiceUtil.updateBankInstances(newBankInstances);
                        }
                    }
                }
            }
            CanceledBankInstancesThreadLocal.removeBankInstances(subscriberIndex);
            CanceledServiceOptionThreadLocal.removeServiceOption(subscriberIndex);
            logger_.debug("old BankInstance after remove-- " + oldBankInstances);
        }
    }


    /**
     * Restores bank instances for an active service in the source plan during the plan
     * switch process. This method is responsible for ensuring that the bank balances are
     * correctly restored to their state before the switch if required.
     *
     * @param newBankInstances The new bank instances that were created during the plan
     *            switch.
     * @param ctx The delegate context containing additional information required for
     *            processing.
     * @param oldBankInstances A map of old bank instances indexed by bank type.
     * @return The number of restored bank instances.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    private long restoreBankForActiveServiceInSourcePlan(BankInstances newBankInstances, DelegateContext ctx,
            Map<Long, List<BankInstances>> oldBankInstances)
    {
        Map<Long, Boolean> bankWithOneActiveServiceMap = ctx.getValue("bankWithOneActiveServiceMap") == null
                ? new HashMap<>()
                : (Map<Long, Boolean>) ctx.getValue("bankWithOneActiveServiceMap");
        if (bankWithOneActiveServiceMap.get(newBankInstances.getBankTypeIndex()) != null
                && bankWithOneActiveServiceMap.get(newBankInstances.getBankTypeIndex()))
        {
            logger_.debug("newBankInstances before restoring balance from old service -- " + newBankInstances);
            BankInstances oldBankInstance = oldBankInstances.values().stream().flatMap(list -> list.stream())
                    .filter(e -> e.getBankTypeIndex() == newBankInstances.getBankTypeIndex()).findFirst().get();
            newBankInstances.setBalance(newBankInstances.getBalance() + oldBankInstance.getBalance());
            logger_.debug("newBankInstances after restoring balance from old service -- " + newBankInstances);
            // setting the bank instance index to reset balance to 0 after billing
            ctx.setValue("resetBankInstanceBalance", newBankInstances.getBankInstanceIndex());
            if (ctx.getOperationCode().equalsIgnoreCase(PipelineOperationsConstants.SWITCHPRODUCTENDOFPERIOD))
            {
                boolean needToUpdate = false;
                if (newBankInstances.getBalance() < 0.0D)
                {
                    logger_.info("The Balance is negative after billing, so resetting it to zero.");
                    newBankInstances.setBalance(0.0D);
                    needToUpdate = true;
                }
                if (newBankInstances.getAccumulatedUsage() > 0.0D)
                {
                    logger_.info("The Accumulated Usage is positive after billing, so resetting it to zero.");
                    newBankInstances.setAccumulatedUsage(0.0D);
                    needToUpdate = true;
                }
                if (needToUpdate)
                {
                    try
                    {
                        BankInstancesLocalServiceUtil.updateBankInstances(newBankInstances);
                    }
                    catch (SystemException e)
                    {
                        logger_.error("Unable to update the bank instance. Error: " + e.getMessage());
                    }
                }
            }
            return oldBankInstance.getBankTypeIndex();
        }
        return 0;
    }


    /**
     * Retrieves the account switch fees applicable to a subscriber during a plan switch.
     * This method is typically called as part of the plan switch process to determine any
     * fees that should be applied.
     *
     * @param subscriber The subscriber for whom switch fees are being retrieved.
     * @param ctx The delegate context containing additional information required for
     *            processing.
     * @return The AccountsSwitchFees object containing the applicable fees information.
     * @throws PortalException If a portal-level error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    private AccountsSwitchFees getAccountsSwitchFees(Subscriber subscriber, DelegateContext ctx) throws PortalException, SystemException
    {
        AccountsSwitchFees accountsSwitchFees = null;
        if (ctx.getOperationCode().equalsIgnoreCase("switchProduct"))
        {
            accountsSwitchFees = (AccountsSwitchFees) ctx.getValue("accountSwitchFees");
        }
        else
        {
            accountsSwitchFees = AccountsSwitchFeesLocalServiceUtil.getAccountSwithingFee(ctx.getKeyparamMap(),
                    GetterUtil.getInteger(String.valueOf(subscriber.getOldPlanIndex())),
                    GetterUtil.getInteger(String.valueOf(subscriber.getProductIndex())), ctx.getOperationCode());
        }
        return accountsSwitchFees;
    }


    /**
     * Calculates the rolled-over bank balance for a subscriber's service transaction
     * based on bank type and old balance. It is used during the plan switch process to
     * determine the new bank balance that a subscriber will have after the switch.
     *
     * @param subscriberIndex The index of the subscriber whose bank balance is being
     *            calculated.
     * @param serviceTransactionIndex The index of the service transaction associated with
     *            the bank balance.
     * @param bankTypeIndex The index of the bank type for which the balance is being
     *            rolled over.
     * @param oldBankBalance The subscriber's old bank balance before the plan switch.
     * @param serviceOptionIndex The index of the service option related to the bank
     *            balance.
     * @return The new bank balance after rollover calculations.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs.
     * @throws AlepoRollBackException If an error occurs that necessitates a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public Double getRollOveredBanks(long subscriberIndex, long serviceTransactionIndex, long bankTypeIndex, Double oldBankBalance,
            long serviceOptionIndex) throws SystemException, PortalException, AlepoRollBackException
    {
        ServiceAllowance serviceBank = ServiceAllowanceLocalServiceUtil.getServiceBank(bankTypeIndex, serviceOptionIndex);
        logger_.debug("ServiceAllowance to rollover : " + serviceBank);
        double rollOveredBalance = 0;
        if (serviceBank == null)
        {
            logger_.debug("ServiceAllowance is not define for bankTypeIndex = " + bankTypeIndex + " and  serviceOptionIndex = " + serviceOptionIndex);
            rollOveredBalance = 0d;
            logger_.debug("roll Over Balance is set to 0");
            return rollOveredBalance;
        }
        else
        {
            RolloverPolicies policy = RolloverPolicyUtility.getInstance().fetchRolloverPolicy(serviceOptionIndex, bankTypeIndex);
            ServiceOptionType optionType = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceBank.getServiceOptionIndex())
                    .getServiceOptionType();
            if (optionType == ServiceOptionType.AUTORENEW && policy != null)
            {
                if (policy.getCarryForwardRolloverAmountInto() == 0)
                {
                    return RolloverPolicyUtility.getInstance().calculateRolloverBalance(policy, oldBankBalance);
                }
                RolloverPolicyUtility.getInstance().rolloverToAnotherBank(policy, serviceTransactionIndex, subscriberIndex, oldBankBalance,
                        serviceOptionIndex, null);
            }
            else
            {
                logger_.info("Skiping rollOver calculation as service option is not an auto renewed one the serviceOption type: " + optionType);
                return 0d;
            }
        }
        return 0d;
    }
}
