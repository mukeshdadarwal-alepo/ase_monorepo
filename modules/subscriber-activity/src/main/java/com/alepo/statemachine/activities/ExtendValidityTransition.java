/*
 * Alepo Copyright
 */
package com.alepo.statemachine.activities;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.service.UserAccumulateDaysLocalServiceUtil;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberEvents;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.enums.SubscriberType;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.stateful.Guard;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class ExtendValidityTransition is used to extend the service validity of a subscriber.
 */
public class ExtendValidityTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    /** The logger_. */
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    @Override
    public void process(Subscriber subscriber, SubscriberState fromState, SubscriberState toState, SubscriberEvents event, StateFullContext ctx)
            throws Exception
    {
        if (subscriber.getType() == SubscriberType.CYCLIC)
        {
            logger_.info("As subscriber is cyclic so skiping validity adjustment " + subscriber.getSubscriberId());
        }
        else
        {
            logger_.info("As subscriber is NON cyclic so invoking validity adjustment " + subscriber.getSubscriberId());
            validateServiceIdentifer(ctx);
            validateRequest(subscriber, ctx);
            extendValidity(subscriber, fromState, toState, event, ctx);
            ctx.setValue("newSubscriberExpirydate ", subscriber.getExpiryDateString());
        }
    }


    private void validateServiceIdentifer(StateFullContext ctx) throws AlepoRollBackException, SystemException
    {
        String serviceIdentifierName = "";
        String serviceIdentifierValue = "";
        List<ServiceParameters> serviceParamIdentifiers = ServiceParametersLocalServiceUtil.getSubscriptionIdentifierParameters();
        for (ServiceParameters serviceIdentifier : serviceParamIdentifiers)
        {
            if (ctx.containsKey(serviceIdentifier.getParameterName()))
            {
                if (serviceIdentifier.getStoreValueIn().contains("ServicesTransactions"))
                {
                    serviceIdentifierName = serviceIdentifier.getParameterName();
                    serviceIdentifierValue = ctx.getStringValue(serviceIdentifier.getParameterName());
                    ctx.setValue("serviceIdentifierName", serviceIdentifierName);
                    ctx.setValue("serviceIdentifierValue", serviceIdentifierValue);
                    return;
                }
                else
                {
                    serviceIdentifierName = serviceIdentifier.getParameterName();
                    serviceIdentifierValue = ctx.getStringValue(serviceIdentifier.getParameterName());
                    ctx.setValue("serviceIdentifierName", serviceIdentifierName);
                    ctx.setValue("serviceIdentifierValue", serviceIdentifierValue);
                }
            }
        }
        if (StringUtils.isBlank(serviceIdentifierName) || StringUtils.isBlank(serviceIdentifierValue))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EMPTY_SERVICE_SERVICEIDENTIFIER);
        }
    }


    /**
     * Gets the suspended to suspended subscriber guard.
     * 
     * @return the suspended to suspended subscriber guard
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getExpireToExpireTransition()
    {
        return new ExpireSubscriberExtendValidity(SubscriberState.EXPIRED, SubscriberState.EXPIRED);
    }


    /**
     * Gets the suspended to suspended subscriber guard.
     * 
     * @return the suspended to suspended subscriber guard
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getExpireToActiveTransition()
    {
        return new ExpireSubscriberExtendValidity(SubscriberState.EXPIRED, SubscriberState.ACTIVE);
    }


    /**
     * Gets the dunning to dunning subscriber guard.
     * 
     * @return the dunning to dunning subscriber guard
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getDunningToDunningTransition()
    {
        return new ExpireSubscriberExtendValidity(SubscriberState.DUNNING, SubscriberState.DUNNING);
    }


    private void validateRequest(Subscriber subscriber, StateFullContext ctx) throws AlepoRollBackException, PortalException, SystemException
    {
        String transactionType = GetterUtil.getString(String.valueOf(ctx.getValue("transactionType", "credit")));
        String durationOption = GetterUtil.getString(String.valueOf(ctx.getValue("validityUnit", "seconds")));
        String duration = GetterUtil.getString(String.valueOf(ctx.getValue("validity", "0")));
        if (StringUtils.isBlank(transactionType) || StringUtils.isBlank(durationOption) || StringUtils.isBlank(duration))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "transactionType/timeOption/expireValue");
        }
        ctx.setValue("transactionType", transactionType);
        ctx.setValue("durationOption", durationOption);
        ctx.setValue("duration", duration);
        ctx.setValue("oldSubscriberExpirydate ", subscriber.getExpiryDateString());
        if (!ctx.containsKey("maxValidity"))
        {
            ctx.setValue("maxValidity", "true");
        }
    }


    /**
     * Extends the subscriber's service validity.
     * 
     * @param subscriber the subscriber
     * @param fromState the from state
     * @param toState the to state
     * @param event the event
     * @param ctx the ctx
     * @throws Exception the exception
     */
    private void extendValidity(Subscriber subscriber, SubscriberState fromState, SubscriberState toState, SubscriberEvents event,
            StateFullContext ctx) throws Exception
    {
        try
        {
            logger_.info(
                    "request to extend validity for transaction type  " + String.valueOf(ctx.getValue("transactionType")) + " for service Identifier "
                            + String.valueOf(ctx.getValue("serviceIdentifierName")) + "=" + String.valueOf(ctx.getValue("serviceIdentifierValue"))
                            + " for  " + String.valueOf(ctx.getValue("duration")) + " " + String.valueOf(ctx.getValue("durationOption")));
            // adjusting service transactions of subscriber
            List<Long> adjustService = ServicesTransactionsLocalServiceUtil.adjustServiceValidity(
                    String.valueOf(ctx.getValue("serviceIdentifierName")), String.valueOf(ctx.getValue("serviceIdentifierValue")),
                    String.valueOf(ctx.getValue("transactionType")), String.valueOf(ctx.getValue("durationOption")),
                    String.valueOf(ctx.getValue("duration")), String.valueOf(ctx.getValue("maxValidity")));
            logger_.info("list of service index which get adjust " + adjustService.toString());
            Date maxDate = ServicesTransactionsLocalServiceUtil.getMaxServiceDate(subscriber.getSubscriberIndex(), subscriber.getProductIndex(),
                    adjustService);
            logger_.info("increasing subscriber validity maxDate ");
            SubscriberLocalServiceUtil.adjustValidity(subscriber, maxDate);
            UserAccumulateDaysLocalServiceUtil.logSubscriberAccumulateDays(subscriber.getSubscriberIndex(),
                    String.valueOf(ctx.getValue("transactionType")), String.valueOf(ctx.getValue("durationOption")),
                    String.valueOf(ctx.getValue("duration")), adjustService,
                    String.valueOf(ctx.getValue("serviceIdentifierName")) + "=" + String.valueOf(ctx.getValue("serviceIdentifierValue")));
        }
        catch (PortalException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILD_ADJUST_SUBSCRIBER_VALIDITY, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILD_ADJUST_SUBSCRIBER_VALIDITY, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILD_ADJUST_SUBSCRIBER_VALIDITY);
        }
    }


    /**
     * Returns the single instance of extend validity transition.
     * 
     * @return single instance of ExtendValidityTransition
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new ExtendValidityTransition();
    }

    /**
     * The Class SuspendedSubscriberPostAmount.
     */
    private static class ExpireSubscriberExtendValidity implements Guard<Subscriber, SubscriberState, SubscriberEvents>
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
        public ExpireSubscriberExtendValidity(SubscriberState fromState, SubscriberState toState)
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
         * @see com.alepo.stateful.Guard#isStatisfied(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object,
         * com.alepo.stateful.context.StateFullContext)
         */
        @Override
        public boolean isStatisfied(Subscriber subscriber, SubscriberState fromState, SubscriberState toState, SubscriberEvents event,
                StateFullContext context)
        {
            LogFactoryUtil.getLog(this.getClass()).debug("Transition " + allowedFromState + " : " + allowedToState);
            try
            {
                if (subscriber.isPrepaid() && fromState == SubscriberState.EXPIRED && toState == SubscriberState.ACTIVE)
                {
                    return true;
                }
                else if (!subscriber.isPrepaid() && fromState == SubscriberState.EXPIRED && toState == SubscriberState.EXPIRED)
                {
                    return true;
                }
                else if (!subscriber.isPrepaid() && fromState == SubscriberState.DUNNING && toState == SubscriberState.DUNNING)
                {
                    return true;
                }
            }
            catch (SystemException ex)
            {
                LogFactoryUtil.getLog(this.getClass()).debug(ex);
                return false;
            }
            catch (PortalException ex)
            {
                LogFactoryUtil.getLog(this.getClass()).debug(ex);
                return false;
            }
            return false;
        }
    }
}
