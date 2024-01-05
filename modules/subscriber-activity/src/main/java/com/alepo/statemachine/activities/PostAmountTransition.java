/*
 * Alepo Copyright
 */
package com.alepo.statemachine.activities;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.BillingTransactionsLocalServiceUtil;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberEvents;
import com.alepo.se.crm.subscriber.constants.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.utils.UIHelper;
import com.alepo.stateful.Guard;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class PostAmountTransition implements transition action to post the transition
 * state details for suspended, active and inactive subscribers.
 */
public class PostAmountTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.stateful.TransitionAction#process(java.lang.Object,
     * java.lang.Object, java.lang.Object, java.lang.Object,
     * com.alepo.stateful.context.StateFullContext)
     */
    @Override
    public void process(Subscriber subscriber, SubscriberState sourceState, SubscriberState finalState, SubscriberEvents e, StateFullContext ctx)
            throws Exception
    {
        if ((ctx.containsKey("invoiceNumber") && StringUtils.isNotBlank(ctx.getValue("invoiceNumber").toString()))
                && (ctx.containsKey("amount") && GetterUtil.getDouble((String) ctx.getValue("amount")) > 0))
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_PASS_ONLY_AMOUNT_OR_INVOICENUMBER);
        }
        validateMandatoryParameters(ctx);
        Payments payment = (Payments) UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(Payments.class));
        payment.setUserIndex((int) subscriber.getSubscriberIndex());
        if (ctx.containsKey("invoiceNumber") && StringUtils.isNotBlank(ctx.getValue("invoiceNumber").toString()))
        {
            Long invoiceNumber = Long.parseLong(ctx.getValue("invoiceNumber").toString());
            payment = PaymentsLocalServiceUtil.postPaymentByInvoice(payment, invoiceNumber, ctx.getUser().getScreenName(),
                    GetterUtil.getString((String) ctx.getValue("description")), ctx.getValue("transactionType").toString());
        }
        else
        {
            String defaultCurrency = ConfUtil.getInstance().getKeyValue("Constants", "CurrencyName", "");
            String paymentCurrency = (String) ctx.getValue("paymentCurrency", defaultCurrency);
            // convert currency value...
            JSONObject convertCurrency = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(payment.getAmount(), paymentCurrency);
            JSONObject convertTransactionFee = CurrencyExchangeRatesLocalServiceUtil
                    .convertCurrency(GetterUtil.getFloat(String.valueOf(ctx.getValue("transactionFee"))), paymentCurrency);
            float amountToPost = Float.valueOf(convertCurrency.getString("totalAmountToPost"));
            float transactionFee = Float.valueOf(convertTransactionFee.getString("totalAmountToPost"));
            if (ctx.getUser().getScreenName().equalsIgnoreCase("wsrc") && transactionFee != 0)
            {
                amountToPost = amountToPost - transactionFee;
                payment.setTransactionFee(transactionFee);
            }
            payment.setAmount(amountToPost);
            payment = PaymentsLocalServiceUtil.postPayment(payment, ctx.getUser().getScreenName(),
                    GetterUtil.getString((String) ctx.getValue("description")), null, ctx.getValue("transactionType").toString());
        }
        ctx.setValue("paymentNumber", payment.getPaymentNumber());
        // insert in billing transactions
        BillingTransactionsLocalServiceUtil.addBillingTransaction(payment);
        // update user payment balance
        SubscriberLocalServiceUtil.updateSubscriberPaymentBalance(subscriber, payment.getAmount());
    }


    private void validateMandatoryParameters(StateFullContext ctx) throws AlepoRollBackException
    {
        if (!ctx.containsKey("amount") && !ctx.containsKey("invoiceNumber"))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "amount/invoiceNumber");
        }
        if (ctx.containsKey("transactionType"))
        {
            if (!ctx.getValue("transactionType").toString().equalsIgnoreCase("Debit")
                    && !ctx.getValue("transactionType").toString().equalsIgnoreCase("Credit"))
            {
                throw new AlepoRollBackException(BasicErrorCodes.KEY_INVALID_VALUE, ctx.getValue("transactionType").toString(), "transactionType");
            }
        }
        else
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "transactionType");
        }
    }


    /**
     * Returns the single instance of post amount transition.
     * 
     * @return single instance of PostAmountTransition
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new PostAmountTransition();
    }


    /**
     * Returns the suspended subscriber post amount details.
     * 
     * @return the suspended to suspended subscriber guard
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getSuspendedToSuspendedSubscriberGuard()
    {
        return new SuspendedSubscriberPostAmount(SubscriberState.SUSPENDED, SubscriberState.SUSPENDED);
    }


    /**
     * Returns the active subscriber post amount details.
     * 
     * @return the suspended to active subscriber guard
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getSuspendedToActiveSubscriberGuard()
    {
        return new SuspendedSubscriberPostAmount(SubscriberState.SUSPENDED, SubscriberState.ACTIVE);
    }


    /**
     * Returns the inactive subscriber post amount details.
     * 
     * @return the suspended to active subscriber guard
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getSuspendedToInActiveSubscriberGuard()
    {
        return new SuspendedSubscriberPostAmount(SubscriberState.SUSPENDED, SubscriberState.INACTIVE);
    }

    /**
     * The class SuspendedSubscriberPostAmount.
     */
    private static class SuspendedSubscriberPostAmount implements Guard<Subscriber, SubscriberState, SubscriberEvents>
    {

        /** The allowed from state. */
        private SubscriberState allowedFromState;
        /** The allowed to state. */
        private SubscriberState allowedToState;


        /**
         * Instantiates a new suspended subscriber post amount.
         * 
         * @param fromState the from state
         * @param toState the to state
         */
        public SuspendedSubscriberPostAmount(SubscriberState fromState, SubscriberState toState)
        {
            this.allowedFromState = fromState;
            this.allowedToState = toState;
        }


        /*
         * (non-Javadoc)
         * 
         * @see com.alepo.stateful.Guard#getDescription()
         */
        @Override
        public String getDescription()
        {
            return "Guard for suspended subscriber";
        }


        /*
         * (non-Javadoc)
         * 
         * @see com.alepo.stateful.Guard#isStatisfied(java.lang.Object, java.lang.Object,
         * java.lang.Object, java.lang.Object,
         * com.alepo.stateful.context.StateFullContext)
         */
        @Override
        public boolean isStatisfied(Subscriber subscriber, SubscriberState fromState, SubscriberState toState, SubscriberEvents event,
                StateFullContext context)
        {
            LogFactoryUtil.getLog(this.getClass()).debug("Transition " + allowedFromState + " : " + allowedToState);
            try
            {
                double subscriberBalance = subscriber.fetchBalance();
                float amount = GetterUtil.getFloat((String) context.getValue("amount"));
                if (context.getValue("transactionType").toString().equalsIgnoreCase("Debit"))
                {
                    amount = -amount;
                }
                subscriberBalance = (subscriberBalance + amount);
                if (subscriberBalance >= 0 && subscriber.isUserActive() && allowedToState == SubscriberState.ACTIVE)
                {
                    return true;
                }
                else if (subscriberBalance < 0 && subscriber.isUserActive() && allowedToState == SubscriberState.SUSPENDED)
                {
                    return true;
                }
                else if (subscriberBalance < 0 && !subscriber.isUserActive() && allowedToState == SubscriberState.SUSPENDED)
                {
                    return true;
                }
                else if (subscriberBalance >= 0 && !subscriber.isUserActive() && allowedToState == SubscriberState.INACTIVE)
                {
                    return true;
                }
            }
            catch (PortalException exception)
            {
                LogFactoryUtil.getLog(this.getClass()).error(exception);
                return false;
            }
            catch (SystemException exception)
            {
                LogFactoryUtil.getLog(this.getClass()).error(exception);
                return false;
            }
            return false;
        }
    }
}