/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class CreditLinePurchaseTransition is used to perform the purchase creditLine a subscriber.
 */
public class CreditLinePurchaseTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    /** The logger_. */
    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.stateful.TransitionAction#process(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object,
     * com.alepo.stateful.context.StateFullContext)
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
     * Returns the single instance of CreditLine Purchase subscriber transition.
     *
     * @return single instance of CreditLinePurchaseTransition
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new CreditLinePurchaseTransition();
    }
}