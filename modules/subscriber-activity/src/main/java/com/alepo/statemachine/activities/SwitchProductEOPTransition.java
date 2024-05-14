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


public class SwitchProductEOPTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    /** The logger_. */
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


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
     * Returns the single instance of switch product EOP transition.
     * 
     * @return single instance of SwitchProductEOPTransition
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new SwitchProductEOPTransition();
    }
}
