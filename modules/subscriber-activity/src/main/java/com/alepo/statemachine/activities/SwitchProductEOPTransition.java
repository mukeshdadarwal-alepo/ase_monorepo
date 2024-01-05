package com.alepo.statemachine.activities;

import com.alepo.se.crm.subscriber.constants.SubscriberEvents;
import com.alepo.se.crm.subscriber.constants.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class SwitchProductEOPTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    /** The logger_. */
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    @Override
    public void process(Subscriber subscriber, SubscriberState fromState, SubscriberState toState, SubscriberEvents event, StateFullContext ctx)
            throws Exception
    {
        String productindex = String.valueOf(ctx.getValue("productIndex"));
        logger_.info("new plan from switch " + productindex);
        SubscriberDetailLocalServiceUtil.setNewPlanIndexForEOP(subscriber.getSubscriberIndex(), Integer.parseInt(productindex));
    }


    /**
     * Returns the single instance of switch product EOP transition.
     * 
     * @return single instance of SwitchProductEOPTransition
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new SwitchProductEOPTransition();
    }
}