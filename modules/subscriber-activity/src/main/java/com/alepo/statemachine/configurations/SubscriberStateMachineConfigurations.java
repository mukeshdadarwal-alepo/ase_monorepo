/*
 * Alepo Copyright
 */
package com.alepo.statemachine.configurations;

import com.alepo.se.crm.subscriber.enums.SubscriberEvents;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.stateful.Transition;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.config.factory.FsmBuilder;
import com.alepo.stateful.impl.DefaultTransition;
import com.alepo.statemachine.StateMachineConfig;
import com.alepo.statemachine.activities.BankAdjustmentTransition;
import com.alepo.statemachine.activities.CreditLinePurchaseTransition;
import com.alepo.statemachine.activities.ExtendValidityTransition;
import com.alepo.statemachine.activities.GiftCreditSubscriberTransition;
import com.alepo.statemachine.activities.PostAmountTransition;
import com.alepo.statemachine.activities.SuspendSubscriberTransition;
import com.alepo.statemachine.activities.SwitchProductEOPTransition;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class SubscriberStateMachineConfigurations is used to create the varied state
 * machine configurations for a subscriber.
 */
@Component(immediate = true, service = StateMachineConfig.class)
public class SubscriberStateMachineConfigurations implements StateMachineConfig
{

    /** The log_. */
    private static Log log_ = LogFactoryUtil.getLog(SubscriberStateMachineConfigurations.class);
    /** The subscriber fsm. */
    private FsmBuilder<Subscriber, SubscriberState, SubscriberEvents> subscriberFSM;


    /**
     * Returns the subscriber fsm.
     * 
     * @return the subscriber fsm
     */
    private FsmBuilder<Subscriber, SubscriberState, SubscriberEvents> getSubscriberFSM()
    {
        return new FsmBuilder<Subscriber, SubscriberState, SubscriberEvents>(Subscriber.class);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.statemachine.StateMachineConfig#loadConfigurations()
     */
    @Activate
    @Override
    public void loadConfigurations() throws Exception
    {
        subscriberFSM = getSubscriberFSM();
        createPostAmountConfiguration();
        createPostAmountWsrcConfiguration();
        createAdjustBanksConfiguration();
        createExtendValidityConfiguration();
        createSuspendSubscriberConfigurations();
        createGiftingConfigurations();
        createCreditLineConfigurations();
        createSwtichProductEOPConfigurations();
        subscriberFSM.done();
        log_.info("User state machine initialized");
    }


    /**
     * Creates the switch product EOP configuration.
     */
    private void createSwtichProductEOPConfigurations()
    {
        TransitionAction<Subscriber, SubscriberState, SubscriberEvents> switchProductEOPTransition = SwitchProductEOPTransition.getInstance();
        // build transitions
        // Active Subscriber
        subscriberFSM.addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.ACTIVE,
                SubscriberState.ACTIVE, SubscriberEvents.SWITCHPRODUCTEOP).addTransitionAction(switchProductEOPTransition));
    }


    /**
     * Creates the gifting configuration.
     */
    private void createGiftingConfigurations()
    {
        TransitionAction<Subscriber, SubscriberState, SubscriberEvents> giftCreditTransition = GiftCreditSubscriberTransition.getInstance();
        // build transitions
        // Active Subscriber
        subscriberFSM.addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.ACTIVE,
                SubscriberState.ACTIVE, SubscriberEvents.GIFTCREDIT).addTransitionAction(giftCreditTransition));
    }


    /**
     * Creates the gifting configuration.
     */
    private void createCreditLineConfigurations()
    {
        TransitionAction<Subscriber, SubscriberState, SubscriberEvents> CreditLineTransition = CreditLinePurchaseTransition.getInstance();
        // build transitions
        // Active Subscriber
        subscriberFSM
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.EXPIRED, SubscriberState.EXPIRED,
                        SubscriberEvents.CREDITLINEPURCHASE).addTransitionAction(CreditLineTransition))
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.INACTIVE,
                        SubscriberState.INACTIVE, SubscriberEvents.CREDITLINEPURCHASE).addTransitionAction(CreditLineTransition))
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.ACTIVE, SubscriberState.ACTIVE,
                        SubscriberEvents.CREDITLINEPURCHASE).addTransitionAction(CreditLineTransition));
    }


    /**
     * Creates the suspended subscriber configuration.
     */
    private void createSuspendSubscriberConfigurations()
    {
        TransitionAction<Subscriber, SubscriberState, SubscriberEvents> suspendSubscriberAction = SuspendSubscriberTransition.getInstance();
        // build transitions
        // Active Subscriber
        subscriberFSM
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.ACTIVE, SubscriberState.SUSPENDED,
                        SubscriberEvents.SUSPENDSUBSCRIBER).addTransitionAction(suspendSubscriberAction))
                // Expired Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.EXPIRED,
                        SubscriberState.SUSPENDED, SubscriberEvents.SUSPENDSUBSCRIBER).addTransitionAction(suspendSubscriberAction))
                // NOT_STARTED Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.NOT_STARTED,
                        SubscriberState.SUSPENDED, SubscriberEvents.SUSPENDSUBSCRIBER).addTransitionAction(suspendSubscriberAction))
                // UNAPPROVED Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.UNAPPROVED,
                        SubscriberState.SUSPENDED, SubscriberEvents.SUSPENDSUBSCRIBER).addTransitionAction(suspendSubscriberAction));
    }


    /**
     * Creates the extend validity configuration.
     */
    private void createExtendValidityConfiguration()
    {
        TransitionAction<Subscriber, SubscriberState, SubscriberEvents> adjustValidityAction = ExtendValidityTransition.getInstance();
        Transition<Subscriber, SubscriberState, SubscriberEvents> expireToExpireTransition = new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(
                SubscriberState.EXPIRED, SubscriberState.EXPIRED, SubscriberEvents.EXTENDVALIDITY).addTransitionAction(adjustValidityAction)
                        .addGuard(ExtendValidityTransition.getExpireToExpireTransition());
        Transition<Subscriber, SubscriberState, SubscriberEvents> expireToActiveTransition = new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(
                SubscriberState.EXPIRED, SubscriberState.ACTIVE, SubscriberEvents.EXTENDVALIDITY).addTransitionAction(adjustValidityAction)
                        .addGuard(ExtendValidityTransition.getExpireToActiveTransition());
        Transition<Subscriber, SubscriberState, SubscriberEvents> dunningToDunningTransition = new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(
                SubscriberState.DUNNING, SubscriberState.DUNNING, SubscriberEvents.EXTENDVALIDITY).addTransitionAction(adjustValidityAction)
                        .addGuard(ExtendValidityTransition.getDunningToDunningTransition());
        subscriberFSM
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.ACTIVE, SubscriberState.ACTIVE,
                        SubscriberEvents.EXTENDVALIDITY).addTransitionAction(adjustValidityAction))
                .addTransition(expireToActiveTransition).addTransition(expireToExpireTransition)
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.INACTIVE, SubscriberState.ACTIVE,
                        SubscriberEvents.EXTENDVALIDITY).addTransitionAction(adjustValidityAction))
                .addTransition(dunningToDunningTransition);
    }


    /**
     * Creates the adjust banks configuration.
     */
    private void createAdjustBanksConfiguration()
    {
        TransitionAction<Subscriber, SubscriberState, SubscriberEvents> adjustBankAction = BankAdjustmentTransition.getInstance();
        subscriberFSM.addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.ACTIVE,
                SubscriberState.ACTIVE, SubscriberEvents.ADJUSTBANK).addTransitionAction(adjustBankAction));
    }


    /**
     * Creates the post amount configuration.
     */
    private void createPostAmountConfiguration()
    {
        TransitionAction<Subscriber, SubscriberState, SubscriberEvents> postAmountAction = PostAmountTransition.getInstance();
        Transition<Subscriber, SubscriberState, SubscriberEvents> suspendedToSuspendedTransition = new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(
                SubscriberState.SUSPENDED, SubscriberState.SUSPENDED, SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction)
                        .addGuard(PostAmountTransition.getSuspendedToSuspendedSubscriberGuard());
        Transition<Subscriber, SubscriberState, SubscriberEvents> suspendedToActiveTransition = new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(
                SubscriberState.SUSPENDED, SubscriberState.ACTIVE, SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction)
                        .addGuard(PostAmountTransition.getSuspendedToActiveSubscriberGuard());
        Transition<Subscriber, SubscriberState, SubscriberEvents> suspendedToInActiveTransition = new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(
                SubscriberState.SUSPENDED, SubscriberState.INACTIVE, SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction)
                        .addGuard(PostAmountTransition.getSuspendedToInActiveSubscriberGuard());
        // build transitions
        // Active Subscriber
        subscriberFSM
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.ACTIVE, SubscriberState.ACTIVE,
                        SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction))
                // Expired Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.EXPIRED, SubscriberState.EXPIRED,
                        SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction))
                // NOT_STARTED Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.NOT_STARTED,
                        SubscriberState.NOT_STARTED, SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction))
                // UNAPPROVED Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.UNAPPROVED,
                        SubscriberState.UNAPPROVED, SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction))
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.FINALIZED,
                        SubscriberState.FINALIZED, SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction))
                // SUSPENDED Subscriber
                .addTransition(suspendedToSuspendedTransition).addTransition(suspendedToActiveTransition).addTransition(suspendedToInActiveTransition)
                // INACTIVE Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.INACTIVE,
                        SubscriberState.INACTIVE, SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction))
                // PAYMENTPENDING Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.PAYMENTPENDING,
                        SubscriberState.PAYMENTPENDING, SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction))
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.DUNNING, SubscriberState.DUNNING,
                        SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction))
                // blocked subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.BLOCKED, SubscriberState.BLOCKED,
                        SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction))
                // Freeze subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.FREEZE, SubscriberState.FREEZE,
                        SubscriberEvents.POSTAMOUNT).addTransitionAction(postAmountAction));
    }


    /**
     * Creates the post amount configuration.
     */
    private void createPostAmountWsrcConfiguration()
    {
        TransitionAction<Subscriber, SubscriberState, SubscriberEvents> postAmountAction = PostAmountTransition.getInstance();
        Transition<Subscriber, SubscriberState, SubscriberEvents> suspendedToSuspendedTransition = new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(
                SubscriberState.SUSPENDED, SubscriberState.SUSPENDED, SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction)
                        .addGuard(PostAmountTransition.getSuspendedToSuspendedSubscriberGuard());
        Transition<Subscriber, SubscriberState, SubscriberEvents> suspendedToActiveTransition = new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(
                SubscriberState.SUSPENDED, SubscriberState.ACTIVE, SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction)
                        .addGuard(PostAmountTransition.getSuspendedToActiveSubscriberGuard());
        Transition<Subscriber, SubscriberState, SubscriberEvents> suspendedToInActiveTransition = new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(
                SubscriberState.SUSPENDED, SubscriberState.INACTIVE, SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction)
                        .addGuard(PostAmountTransition.getSuspendedToInActiveSubscriberGuard());
        // build transitions
        // Active Subscriber
        subscriberFSM
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.ACTIVE, SubscriberState.ACTIVE,
                        SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction))
                // Expired Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.EXPIRED, SubscriberState.EXPIRED,
                        SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction))
                // NOT_STARTED Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.NOT_STARTED,
                        SubscriberState.NOT_STARTED, SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction))
                // UNAPPROVED Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.UNAPPROVED,
                        SubscriberState.UNAPPROVED, SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction))
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.FINALIZED,
                        SubscriberState.FINALIZED, SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction))
                // SUSPENDED Subscriber
                .addTransition(suspendedToSuspendedTransition).addTransition(suspendedToActiveTransition).addTransition(suspendedToInActiveTransition)
                // INACTIVE Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.INACTIVE,
                        SubscriberState.INACTIVE, SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction))
                // PAYMENTPENDING Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.PAYMENTPENDING,
                        SubscriberState.PAYMENTPENDING, SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction))
                // DUNNING Subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.DUNNING, SubscriberState.DUNNING,
                        SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction))
                // blocked subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.BLOCKED, SubscriberState.BLOCKED,
                        SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction))
                // Freeze subscriber
                .addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.FREEZE, SubscriberState.FREEZE,
                        SubscriberEvents.POSTAMOUNTWSRC).addTransitionAction(postAmountAction));
    }
}
