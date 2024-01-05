/*
 * Alepo Copyright
 */
package com.alepo.statemachine.activities;

import com.alepo.se.crm.subscriber.constants.SubscriberEvents;
import com.alepo.se.crm.subscriber.constants.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;


// TODO: Auto-generated Javadoc
/**
 * The class SuspendSubscriberTransition is used to perform the transition action to suspend the subscriber.
 */
public class SuspendSubscriberTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    /**
     * Returns the single instance of suspended subscriber transition.
     *
     * @return single instance of SuspendSubscriberTransition
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new SuspendSubscriberTransition();
    }


    /* (non-Javadoc)
     * @see com.alepo.stateful.TransitionAction#process(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, com.alepo.stateful.context.StateFullContext)
     */
    @Override
    public void process(Subscriber subscriber, SubscriberState fromState, SubscriberState toState, SubscriberEvents event, StateFullContext context)
            throws Exception
    {
        SubscriberLocalServiceUtil.suspendSubscriber(subscriber, context.getDateStamp());
    }
}