package com.alepo.statemachine.activities;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberEvents;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.CreditLineStatement;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The CreditLinePurchaseTransition class implements the logic for handling the transition
 * actions related to credit line purchases by subscribers. It encapsulates the state
 * transition logic specific to credit line purchase events and states.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CreditLinePurchaseTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Processes the state transition for a subscriber's credit line purchase. This method
     * handles the logic required to transition a subscriber from one state to another in
     * response to a given event within the provided context.
     *
     * @param sourceSubscriber The subscriber undergoing the transition.
     * @param sourceState The current state of the subscriber.
     * @param targetState The intended target state after the transition.
     * @param event The event triggering the transition.
     * @param context The context in which the transition occurs.
     * @throws Exception if any error occurs during the processing of the transition.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void process(Subscriber sourceSubscriber, SubscriberState sourceState, SubscriberState targetState, SubscriberEvents event,
            StateFullContext context) throws Exception
    {
        CreditLineStatement creditLineStatement = CreditLineStatementLocalServiceUtil.getUnrecoveredCreditLine(sourceSubscriber.getSubscriberIndex(),
                false);
        if (creditLineStatement != null)
        {
            int isRecovery = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("RecoverCreditLine", "Recovery", "Message.properties"));
            if (isRecovery != 0)
            {
                logger_.debug("Pending CreditLine" + creditLineStatement.toString());
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_CREDITLINE_RECOVEFRY_PEIDING, "bankTypeToCredit");
            }
            else
            {
                logger_.debug("Recovery setting is off");
            }
        }
    }


    /**
     * Retrieves the singleton instance of the CreditLinePurchaseTransition class.
     *
     * @return The singleton instance of the CreditLinePurchaseTransition.
     *
     * @AIGeneratedComment.
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new CreditLinePurchaseTransition();
    }
}