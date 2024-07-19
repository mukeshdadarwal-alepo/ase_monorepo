package com.alepo.statemachine.activities;

import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.subscriber.enums.SubscriberEvents;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.SortedMap;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;


/**
 * The SwitchProductEOPTransition class handles the end-of-period product switching for
 * subscribers.
 *
 * This class implements the TransitionAction interface and is responsible for managing
 * the state transitions of subscribers during product switch events, ensuring that
 * subscribers are transitioned smoothly from one product to another at the end of a
 * billing period.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SwitchProductEOPTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Processes the state transition for a subscriber based on the given event.
     *
     * This method handles the transition of a subscriber's state from one state to
     * another. It takes into account the current event and updates the system's context
     * accordingly.
     *
     * @param subscriber The subscriber whose state is to be transitioned.
     * @param fromState The current state of the subscriber.
     * @param toState The state to which the subscriber is to be transitioned.
     * @param event The event that triggered the state transition.
     * @param ctx The context of the stateful process, containing additional information.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void process(Subscriber subscriber, SubscriberState fromState, SubscriberState toState, SubscriberEvents event, StateFullContext ctx)
            throws Exception
    {
        SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
        SortedMap<String, Object> changedAttributes = new TreeMap<String, Object>();
        String usersConfiguredNextPlanOnEOP = getPlanName(subscriber);
        logger_.info("existing configured plan from switch in EOP " + usersConfiguredNextPlanOnEOP);
        if (!StringUtils.isBlank(usersConfiguredNextPlanOnEOP))
        {
            originalAttributes.put("planName", usersConfiguredNextPlanOnEOP);
        }
        String productindex = String.valueOf(ctx.getValue("productIndex"));
        changedAttributes.put("planName", PlanLocalServiceUtil.getPlan(GetterUtil.getLong(productindex)).getPlanName());
        logger_.info("new plan from switch " + productindex);
        SubscriberDetailLocalServiceUtil.setNewPlanIndexForEOP(subscriber.getSubscriberIndex(), Integer.parseInt(productindex));
        ctx.setValue("originalAttributes", originalAttributes);
        ctx.setValue("changedAttributes", changedAttributes);
    }


    /**
     * Retrieves the plan name for the given subscriber.
     *
     * This method accesses the subscriber's associated plan and extracts its name. If the
     * plan information cannot be retrieved, it throws specific exceptions.
     *
     * @param subscriber The subscriber whose plan name is to be retrieved.
     * @return The name of the plan associated with the subscriber.
     * @throws PortalException If there is an issue with the portal's data retrieval.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    private String getPlanName(Subscriber subscriber) throws PortalException, SystemException
    {
        SubscriberDetail subscriberDetail = subscriber.fetchSubscriberDetail();
        if (subscriberDetail.getNewPlanIndex() == 0)
        {
            return "";
        }
        else
        {
            return PlanLocalServiceUtil.getPlan((long) subscriberDetail.getNewPlanIndex()).getPlanName();
        }
    }


    /**
     * Provides a singleton instance of the SwitchProductEOPTransition class.
     *
     * This method ensures that only one instance of the SwitchProductEOPTransition is
     * created and used throughout the application, following the singleton design
     * pattern.
     *
     * @return The single instance of the SwitchProductEOPTransition.
     *
     * @AIGeneratedComment.
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new SwitchProductEOPTransition();
    }
}
