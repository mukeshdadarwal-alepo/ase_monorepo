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


/**
 * The SwitchProductEOPFacade class provides a facade for handling the end of provisioning
 * (EOP) related to product switching. It encapsulates the complex logic of service
 * transitions, bank rollovers, and renewals, providing a simplified interface to clients.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SwitchProductEOPFacade
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Provides access to the singleton instance of the SwitchProductEOPFacade class. This
     * method ensures that only one instance of the facade is used throughout the
     * application.
     *
     * @return The singleton instance of SwitchProductEOPFacade.
     *
     * @AIGeneratedComment.
     */
    public static SwitchProductEOPFacade getInstance()
    {
        return new SwitchProductEOPFacade();
    }


    /**
     * Manages the renewal of a service for a user. This method processes the renewal and
     * generates a response indicating the success or failure of the operation.
     *
     * @param ctx The delegate context with details required for the service renewal.
     * @return A DelegateResponse object that represents the outcome of the renewal
     *         process.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Resets the bank balances to zero. This method is typically called during certain
     * service plan changes or terminations where it is necessary to clear the existing
     * balances.
     *
     * @param ctx The delegate context with information on the user and service for
     *            balance reset.
     * @throws AlepoCustomException If an error specific to the Alepo system occurs during
     *             balance reset.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Handles the renewal of service banks for a user. This method is involved in
     * updating the service usage counters and ensuring the correct service state
     * post-renewal.
     *
     * @param ctx The delegate context with data necessary for renewing service banks.
     * @throws AlepoCustomException If an Alepo-specific issue arises during service bank
     *             renewal.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Performs the rollover of bank balances for a user's account. This private method is
     * used to transfer or reset balances as part of service renewal or plan changes.
     *
     * @param ctx The delegate context with user and service information for the rollover.
     * @throws AlepoCustomException If an Alepo-specific exception occurs during the
     *             rollover.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Manages the cancellation of a service at the end of provisioning (EOP). It
     * generates a response object that reflects the result of the cancellation process.
     *
     * @param ctx The delegate context containing information needed for service
     *            cancellation.
     * @return A DelegateResponse object that indicates the result of the cancellation
     *         operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Handles the purchase of a service at the end of provisioning (EOP). It creates a
     * response object that indicates the success or failure of the service purchase.
     *
     * @param ctx The delegate context with details necessary for the service purchase.
     * @return A DelegateResponse object representing the outcome of the purchase
     *         operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Initiates the purchase of a service for a user. This private method is called
     * internally to handle the business logic associated with purchasing a service.
     *
     * @param ctx The delegate context with information required for the service purchase.
     * @throws AlepoCustomException If an exception specific to the Alepo system occurs
     *             during purchase.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Executes the rollover process for a plan switch. This method is responsible for
     * handling the transition of services and balances when a user switches to a new
     * plan.
     *
     * @param ctx The delegate context containing necessary data for the rollover process.
     * @throws AlepoCustomException If a custom exception occurs during the plan switch
     *             rollover.
     * @throws AlepoRollBackException If an error occurs that requires rolling back the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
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
    
    public DelegateResponse prepareSwitchProductConfigContextForEOP(DelegateContext ctx)
    {
        return new SwitchProductFacade(ctx.getOperationCode()).createContextToGetCancellableService(ctx);
    }

}
