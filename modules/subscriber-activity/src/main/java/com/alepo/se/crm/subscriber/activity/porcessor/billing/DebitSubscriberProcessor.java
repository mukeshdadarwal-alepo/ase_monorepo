/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.porcessor.billing;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.billing.service.ManualBillingLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.apache.commons.lang.StringUtils;


@Component(service = RequestProcessorAbstract.class)
public class DebitSubscriberProcessor extends RequestProcessorAbstract
{

    private boolean generateInvoice;
    protected final static Log logger = LogFactoryUtil.getLog(DebitSubscriberProcessor.class.getName());


    public DebitSubscriberProcessor(String configParam) throws AlepoCustomException
    {
        super(configParam, false);
        if (StringUtils.isEmpty(configParam))
        {
            throw new AlepoCustomException("", BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configParam);
        }
        this.generateInvoice = GetterUtil.getBoolean(configParam);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return DebitSubscriberProcessor.debitSubscriberAccount(ctx, generateInvoice);
    }


    private static DelegateResponse debitSubscriberAccount(DelegateContext ctx, boolean generateInvoice)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            if (ctx.containsKey(Subscriber.class.getName()))
            {
                try
                {
                    Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
                    boolean isPrepaid = subscriber.isPrepaid();
                    double chargeAmount = GetterUtil.getDouble((String) ctx.getValue("Charge"));
                    String allowUpfrontRecoveryFlag = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "RecoverCreditLine",
                            "AllowUpfrontRecovery");
                    boolean IsAllowUpfrontRecoveryFlag = GetterUtil.getBoolean(allowUpfrontRecoveryFlag, false);
                    if (ctx.getOperationCode().equalsIgnoreCase("debitBalance") && isPrepaid)
                    {
                        double subscriberBalance = subscriber.getUserPaymentBalance();
                        List<BankInstances> walletBanks = subscriber.fetchWalletBanks();
                        if (isPrepaid && !walletBanks.isEmpty())
                        {
                            BankInstances bankInstances = walletBanks.get(0);
                            subscriberBalance = bankInstances.getBalance();
                        }
                        if (subscriberBalance >= 0)
                        {
                            if (IsAllowUpfrontRecoveryFlag)
                            {
                                // check for balance..
                                if (chargeAmount <= 0)
                                {
                                    LogFactoryUtil.getLog(DebitSubscriberProcessor.class)
                                            .debug(String.format("subscriber %s, charge amount is zero or less than, skipping further processing",
                                                    subscriber.getSubscriberId()));
                                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                                }
                                else
                                {
                                    LogFactoryUtil.getLog(DebitSubscriberProcessor.class)
                                            .debug(String.format("subscriber %s, is Prepaid %s", subscriber.getSubscriberId(), isPrepaid + ""));
                                    return DebitSubscriberProcessor.debitPrepaidSubscriber(generateInvoice, subscriber, ctx);
                                }
                            }
                            else
                            {
                                LogFactoryUtil.getLog(DebitSubscriberProcessor.class)
                                        .debug(String.format(
                                                "subscriber %s, balance amount is zero or more than, skipping further processing deduction",
                                                subscriber.getSubscriberId()));
                                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                            }
                        }
                        else
                        {
                            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INSUFFICIENT_BALANCE,
                                    String.valueOf(subscriberBalance), String.valueOf(chargeAmount));
                        }
                    }
                    else
                    {
                        // check for balance..
                        if (chargeAmount <= 0)
                        {
                            LogFactoryUtil.getLog(DebitSubscriberProcessor.class).debug(String.format(
                                    "subscriber %s, charge amount is zero or less than, skipping further processing", subscriber.getSubscriberId()));
                            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                        }
                        else
                        {
                            LogFactoryUtil.getLog(DebitSubscriberProcessor.class)
                                    .debug(String.format("subscriber %s, is Prepaid %s", subscriber.getSubscriberId(), isPrepaid + ""));
                            return DebitSubscriberProcessor.debitPrepaidSubscriber(generateInvoice, subscriber, ctx);
                        }
                    }
                }
                catch (AlepoRollBackException exception)
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), exception);
                }
                catch (SystemException exception)
                {
                    logger.error("Failed to debit subscriber balance " + exception);
                    throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, exception, exception.getMessage());
                }
                catch (PortalException exception)
                {
                    logger.error("Failed to debit subscriber balance " + exception);
                    throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, exception, exception.getMessage());
                }
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberID/subscriberIndex");
            }
        }
        catch (AlepoCustomException aex)
        {
            LogFactoryUtil.getLog(DebitSubscriberProcessor.class).debug(aex);
            response.setStatus(aex);
        }
        return response;
    }


    private static DelegateResponse debitPostpaidSubscriber(boolean generateInvoice, Subscriber subscriber, DelegateContext ctx)
            throws PortalException, SystemException, AlepoRollBackException
    {
        logger.debug("caling debitPostpaidSubscriberNoBillInAdvance method");
        // postpaid, add manual billing entry
        return DebitSubscriberProcessor.debitPostpaidSubscriberNoBillInAdvance(subscriber, ctx);
    }


    private static DelegateResponse debitPrepaidSubscriber(boolean generateInvoice, Subscriber subscriber, DelegateContext ctx)
            throws PortalException, SystemException, AlepoRollBackException
    {
        boolean isBillingCallRequired = GetterUtil.getBoolean(
                SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "eRefillPostpaidBillingCall"), Boolean.TRUE);
        logger.info("Following new flow for eRefill Postpaid Subscriber Billing Call : " + isBillingCallRequired);
        if ((isBillingCallRequired && (!subscriber.isPrepaid() || generateInvoice)) || (!isBillingCallRequired && generateInvoice))
        {
            logger.debug("calling executeBilling method");
            // (old flow with invoice) OR (new flow with postpaid) OR (new flow with
            // prepaid and generate invoice)
            return BillingExecuteProcessor.executeBilling("createInvoice", ctx);
        }
        else
        {
            logger.debug("calling debitBillInAdvanceSubscriberWithoutInvoice method");
            // (old flow and don't generate invoice) OR (new flow with prepaid and don't
            // generate invoice)
            return DebitSubscriberProcessor.debitBillInAdvanceSubscriberWithoutInvoice(subscriber, ctx);
        }
    }


    public static DelegateResponse debitBillInAdvanceSubscriberWithoutInvoice(Subscriber subscriber, DelegateContext ctx)
            throws PortalException, SystemException, AlepoRollBackException
    {
        DelegateResponse response = DelegateResponse.createResponse();
        double charge = GetterUtil.getDouble(ctx.getStringValue("charge"));
        Subscriber refreshedSubscriber = SubscriberLocalServiceUtil.debitAccount(subscriber, charge);
        ctx.setValue("newObject", refreshedSubscriber);
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    public static DelegateResponse debitPostpaidSubscriberNoBillInAdvance(Subscriber subscriber, DelegateContext ctx)
            throws PortalException, SystemException, AlepoRollBackException
    {
        DelegateResponse response = DelegateResponse.createResponse();
        float charge = GetterUtil.getFloat(ctx.getStringValue("charge"));
        int glCode = GetterUtil.getInteger(ctx.getStringValue("glCode"));
        String remark = ctx.getStringValue("remark");
        ManualBillingLocalServiceUtil.addManualBilling(subscriber.getSubscriberIndex(), "Debit", ctx.getUser().getUserId(), remark, charge, glCode);
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}