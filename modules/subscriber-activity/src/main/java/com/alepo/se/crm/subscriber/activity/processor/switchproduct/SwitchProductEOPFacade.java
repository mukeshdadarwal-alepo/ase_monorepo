package com.alepo.se.crm.subscriber.activity.processor.switchproduct;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.switchproduct.eop.PurchaseServiceEOPProcessor;
import com.alepo.se.crm.subscriber.activity.processor.bank.PlanSwitchRollOverProcessor;
import com.alepo.se.crm.subscriber.activity.processor.bank.SetBankBalanceToZeroProcessor;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.List;


public class SwitchProductEOPFacade
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    public static SwitchProductEOPFacade getInstance()
    {
        return new SwitchProductEOPFacade();
    }


    public DelegateResponse renewService(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            setBankBalanceToZero(ctx);
            renewServiceBanks(ctx);
            rollOverBanks(ctx);
        }
        catch (AlepoCustomException e)
        {
            response.setStatusKey(ctx.getOperationCode(), e.getErrorKey());
        }
        return response;
    }


    private void setBankBalanceToZero(DelegateContext ctx) throws AlepoCustomException
    {
        long servicesTransactionIndex = GetterUtil.getLong(ctx.getStringValue("serviceTransactionIndex"));
        try
        {
            SetBankBalanceToZeroProcessor setOldBanks = new SetBankBalanceToZeroProcessor();
            setOldBanks.storeOldBankInstancesForRollover(ctx, servicesTransactionIndex);
            ServiceBankFacade.getInstance()
                    .restServiceBankBalance(ServicesTransactionsLocalServiceUtil.getServicesTransactions(servicesTransactionIndex));
        }
        catch (SystemException | AlepoCustomException | PortalException | IllegalAccessException | InstantiationException | InvocationTargetException
                | NoSuchMethodException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_BANK_BALANCE);
        }
    }


    private void renewServiceBanks(DelegateContext ctx) throws AlepoCustomException
    {
        ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
        try
        {
            serviceFacade.processSubscriberBanksRenew(ctx);
        }
        catch (PortalException | SystemException | AlepoRollBackException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_TO_FAILED_RENEW_SERVICE);
        }
    }


    private void rollOverBanks(DelegateContext ctx) throws AlepoCustomException
    {
        long serviceOptionIndex = GetterUtil.getLong(ctx.getStringValue("serviceOptionIndexForRollover"));
        try
        {
            @SuppressWarnings("unchecked")
            List<BankInstances> bankInstances = (List<BankInstances>) ctx.getValue("oldBankInstancesList");
            for (BankInstances bankInstance : bankInstances)
            {
                Double rolledoverBalance = BankInstancesLocalServiceUtil.getRollOveredBanks(bankInstance, serviceOptionIndex);
                logger_.debug("Rollovered Balance -- " + rolledoverBalance);
                BankInstances newBankInstances = BankInstancesLocalServiceUtil.getBankInstances(bankInstance.getBankInstanceIndex());
                logger_.debug("Balance before rollover  -- " + newBankInstances.getBalance());
                newBankInstances.setBalance(newBankInstances.getBalance() + rolledoverBalance);
                BankInstancesLocalServiceUtil.updateBankInstances(newBankInstances);
            }
        }
        catch (SystemException | PortalException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_ROLLOVER_BALANCE);
        }
    }


    public DelegateResponse cancelServiceEOP(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            long serviceTransactionIndex = GetterUtil.getLong(ctx.getValue("serviceTransactionIndex") + "");
            ServiceFacade serviceface = ServiceFacade.getInstance(ctx.getOperationCode());
            ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
            serviceface.cancelServiceEOP(ctx, serviceTransaction, ctx.getDateStamp());
        }
        catch (SystemException | PortalException | AlepoRollBackException se)
        {
            logger_.error(se);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILD_TO_CANCEL_SERVICE_IN_EOP_SWITCH);
        }
        return response;
    }


    public DelegateResponse purchaseServiceEOP(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            pucrhaseService(ctx);
        }
        catch (AlepoCustomException e)
        {
            response.setStatusKey(ctx.getOperationCode(), e.getErrorKey());
        }
        return response;
    }


    private void pucrhaseService(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            PurchaseServiceEOPProcessor purchaseService = new PurchaseServiceEOPProcessor();
            purchaseService.createServiceRequest(ctx, subscriber);
            ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
            serviceFacade.purchaseServices(ctx);
        }
        catch (PortalException | SystemException | AlepoRollBackException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILD_TO_PURCHASE_SERVICE_IN_EOP_SWITCH);
        }
    }


    public void planSwitchRollOver(DelegateContext ctx) throws AlepoCustomException, AlepoRollBackException
    {
        try
        {
            PlanSwitchRollOverProcessor processRollOver = new PlanSwitchRollOverProcessor();
            processRollOver.processSwitchRollOver(ctx);
        }
        catch (PortalException | SystemException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_ROLLOVER_BALANCE);
        }
    }
}
