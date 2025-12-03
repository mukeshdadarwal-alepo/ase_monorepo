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


/**
 * Implements the TransitionAction interface to provide the logic for extending the
 * validity of a subscriber's service.
 *
 * The ExtendValidityTransition class encapsulates the actions taken when a subscriber's
 * service validity needs to be extended. This could involve updating subscription
 * records, notifying the subscriber, and other related tasks as part of the transition
 * action.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ExtendValidityTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Processes a state transition for a subscriber based on the specified event. This
     * method manages the transition of a subscriber's state from one state to another,
     * handling the associated business logic and context updates.
     *
     * @param subscriber The subscriber whose state is being transitioned.
     * @param fromState The current state of the subscriber.
     * @param toState The target state to transition the subscriber to.
     * @param event The event that triggered the state transition.
     * @param ctx The context with additional information for the transition.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Validates the service identifier within the provided context. This method checks
     * the integrity and validity of the service identifier to ensure it meets the
     * system's requirements. It throws exceptions if validation fails.
     *
     * @param ctx The context containing the service identifier to be validated.
     * @throws AlepoRollBackException if the service identifier does not meet the
     *             validation criteria.
     * @throws SystemException if there is a system-level error during validation.
     *
     * @AIGeneratedComment.
     */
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
     * Retrieves the Guard instance responsible for handling the transition from an
     * expired state to another expired state.
     *
     * @return The Guard instance for the expire to expire state transition.
     *
     * @AIGeneratedComment.
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getExpireToExpireTransition()
    {
        return new ExpireSubscriberExtendValidity(SubscriberState.EXPIRED, SubscriberState.EXPIRED);
    }


    /**
     * Retrieves the Guard instance responsible for handling the transition from an
     * expired state to an active state.
     *
     * @return The Guard instance for the expire to active state transition.
     *
     * @AIGeneratedComment.
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getExpireToActiveTransition()
    {
        return new ExpireSubscriberExtendValidity(SubscriberState.EXPIRED, SubscriberState.ACTIVE);
    }


    /**
     * Retrieves the Guard instance responsible for handling the transition from a dunning
     * state to another dunning state.
     *
     * @return The Guard instance for the dunning to dunning state transition.
     *
     * @AIGeneratedComment.
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getDunningToDunningTransition()
    {
        return new ExpireSubscriberExtendValidity(SubscriberState.DUNNING, SubscriberState.DUNNING);
    }


    /**
     * Validates the request to extend the validity of a subscriber within a given
     * context.
     *
     * @param subscriber The subscriber whose request is to be validated.
     * @param ctx The context containing information pertinent to the validity extension
     *            request.
     * @throws AlepoRollBackException if the validation fails and the operation needs to
     *             be rolled back.
     * @throws PortalException if there is a portal-related issue during validation.
     * @throws SystemException if there is a system-level error during validation.
     *
     * @AIGeneratedComment.
     */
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
     * Extends the validity of the given subscriber based on the current state, target
     * state, event, and context.
     *
     * @param subscriber The subscriber whose validity is to be extended.
     * @param fromState The current state of the subscriber.
     * @param toState The target state after extending validity.
     * @param event The event that triggered the validity extension.
     * @param ctx The context with additional information for the operation.
     * @throws Exception if there is an error during the extension of validity.
     *
     * @AIGeneratedComment.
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
     * Provides a singleton instance of the TransitionAction for the
     * ExpireSubscriberExtendValidity guard.
     *
     * @return The singleton instance of the TransitionAction.
     *
     * @AIGeneratedComment.
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new ExtendValidityTransition();
    }

    /**
     * The ExpireSubscriberExtendValidity class implements the Guard interface to provide
     * logic for extending the validity of an expired subscriber.
     *
     * This class is responsible for determining if a subscriber's state transition
     * related to validity extension should be allowed to proceed.
     *
     * @AIGeneratedComment.
     * 
     * @author jitendra.jaware
     */
    private static class ExpireSubscriberExtendValidity implements Guard<Subscriber, SubscriberState, SubscriberEvents>
    {

        private SubscriberState allowedFromState;
        private SubscriberState allowedToState;


        /**
         * Constructs an instance of ExpireSubscriberExtendValidity guard with the
         * specified from and to states.
         *
         * @param fromState The initial state of the subscriber before the guard is
         *            applied.
         * @param toState The target state of the subscriber after the guard is applied.
         *
         * @AIGeneratedComment.
         */
        public ExpireSubscriberExtendValidity(SubscriberState fromState, SubscriberState toState)
        {
            this.allowedFromState = fromState;
            this.allowedToState = toState;
        }


        /**
         * Retrieves a description of the ExpireSubscriberExtendValidity guard.
         *
         * @return A string representing the description of the guard.
         *
         * @AIGeneratedComment.
         */
        @Override
        public String getDescription()
        {
            return "Guard for suspended subscriber";
        }


        /**
         * Determines if the specified transition from one subscriber state to another is
         * satisfied based on the given event and context.
         *
         * @param subscriber The subscriber undergoing the state transition.
         * @param fromState The initial state of the subscriber.
         * @param toState The target state to transition to.
         * @param event The event that triggers the transition.
         * @param context The context providing additional information for the transition.
         * @return True if the transition condition is satisfied, false otherwise.
         *
         * @AIGeneratedComment.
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
