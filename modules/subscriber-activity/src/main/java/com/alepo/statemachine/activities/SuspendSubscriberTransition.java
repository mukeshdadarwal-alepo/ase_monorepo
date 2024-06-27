package com.alepo.statemachine.activities;

import com.alepo.se.crm.subscriber.enums.SubscriberEvents;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;


/**
 * The SuspendSubscriberTransition class implements the TransitionAction interface to
 * define the actions that occur during the suspension of a subscriber.
 *
 * This class provides the logic required to transition a subscriber from an active state
 * to a suspended state in response to certain events, as part of the state management in
 * a telecommunication system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SuspendSubscriberTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    /**
     * Retrieves the singleton instance of the SuspendSubscriberTransition class. This
     * method ensures that only one instance of the transition action is used throughout
     * the application, following the singleton design pattern.
     *
     * @return The singleton instance of SuspendSubscriberTransition.
     *
     * @AIGeneratedComment.
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new SuspendSubscriberTransition();
    }


    /**
     * Processes the state transition for a given subscriber based on specified events. It
     * handles the transition from one state to another and performs actions tied to the
     * transition.
     *
     * @param subscriber The subscriber object undergoing the state transition.
     * @param fromState The current state of the subscriber before the transition.
     * @param toState The target state of the subscriber after the transition.
     * @param event The event that triggers the state transition.
     * @param context The context providing additional information for the transition
     *            process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void process(Subscriber subscriber, SubscriberState fromState, SubscriberState toState, SubscriberEvents event, StateFullContext context)
            throws Exception
    {
        SubscriberLocalServiceUtil.suspendSubscriber(subscriber, context.getDateStamp());
    }
}
