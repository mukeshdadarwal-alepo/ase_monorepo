package com.alepo.se.crm.subscriber.activity.processor.bank;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.PipelineOperationsConstants;
import com.alepo.constants.ServiceOptionType;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.AccountsSwitchFees;
import com.alepo.product.ase.model.BankInstances;
import com.alepo.product.ase.model.BankTypes;
import com.alepo.product.ase.model.RolloverPolicies;
import com.alepo.product.ase.model.ServiceAllowance;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.AccountsSwitchFeesLocalServiceUtil;
import com.alepo.product.ase.service.BankInstancesLocalServiceUtil;
import com.alepo.product.ase.service.BankTypesLocalServiceUtil;
import com.alepo.product.ase.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.product.ase.service.UserBankLogLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.utils.RolloverPolicyUtility;
import com.alepo.threadlocal.CanceledBankInstancesThreadLocal;
import com.alepo.threadlocal.CanceledServiceOptionThreadLocal;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class PlanSwitchRollOverProcessor extends RequestProcessor
{

    public PlanSwitchRollOverProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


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
