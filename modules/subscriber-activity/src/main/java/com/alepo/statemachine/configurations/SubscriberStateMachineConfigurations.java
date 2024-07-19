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


/**
 * The SubscriberStateMachineConfigurations class implements the StateMachineConfig
 * interface to define the state machine configurations for subscriber entities.
 *
 * This class is responsible for setting up the states, events, and transitions specific
 * to the subscriber's lifecycle within a telecommunication system. It ensures that all
 * subscriber state changes occur according to the predefined rules and business logic.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = StateMachineConfig.class)
public class SubscriberStateMachineConfigurations implements StateMachineConfig
{

    private static Log log_ = LogFactoryUtil.getLog(SubscriberStateMachineConfigurations.class);
    private FsmBuilder<Subscriber, SubscriberState, SubscriberEvents> subscriberFSM;


    /**
     * Retrieves the finite state machine (FSM) builder for subscriber states and events.
     * This method provides a builder that is used to define the state transitions and
     * event handling for subscriber lifecycle management within the system.
     *
     * @return An instance of FsmBuilder configured for subscriber states and events.
     *
     * @AIGeneratedComment.
     */
    private FsmBuilder<Subscriber, SubscriberState, SubscriberEvents> getSubscriberFSM()
    {
        return new FsmBuilder<Subscriber, SubscriberState, SubscriberEvents>(Subscriber.class);
    }


    /**
     * Loads all system configurations required for operation. This method is responsible
     * for initializing and loading various configurations that are essential for the
     * system's functionality. It throws an exception if any configuration fails to load.
     *
     * @throws Exception if there is an error loading the configurations.
     *
     * @AIGeneratedComment.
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
     * Prepares the configurations for end-of-period product switching. This method
     * establishes the criteria and process for subscribers to switch products at the end
     * of their current billing period, ensuring seamless transitions.
     *
     * @AIGeneratedComment.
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
     * Sets up the system configuration for gifting features. This method configures the
     * rules and limitations for subscribers to gift services or credits to other
     * subscribers, including validation and recording of such transactions.
     *
     * @AIGeneratedComment.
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
     * Defines the credit line configurations for subscribers. This method sets up the
     * credit limit rules, credit allocation processes, and the conditions under which
     * credit lines are adjusted or revoked.
     *
     * @AIGeneratedComment.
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
     * Configures the parameters for suspending subscriber services. This method includes
     * the setup for suspension triggers, duration of suspension, and the impact on
     * subscriber service access during suspension.
     *
     * @AIGeneratedComment.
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
     * Establishes the configuration for extending the validity period of subscriber
     * accounts. This method outlines the criteria and procedures for extending account
     * validity, such as eligibility checks and extension limits.
     *
     * @AIGeneratedComment.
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
     * Configures the adjustment of bank accounts within the system. This method specifies
     * the guidelines for adjusting bank balances, including triggers, limits, and
     * reconciliation processes.
     *
     * @AIGeneratedComment.
     */
    private void createAdjustBanksConfiguration()
    {
        TransitionAction<Subscriber, SubscriberState, SubscriberEvents> adjustBankAction = BankAdjustmentTransition.getInstance();
        subscriberFSM.addTransition(new DefaultTransition<Subscriber, SubscriberState, SubscriberEvents>(SubscriberState.ACTIVE,
                SubscriberState.ACTIVE, SubscriberEvents.ADJUSTBANK).addTransitionAction(adjustBankAction));
    }


    /**
     * Sets up the configuration for posting amounts to the subscriber's account. This
     * method defines the rules and parameters needed to ensure correct posting of
     * amounts, including validations and account updates.
     *
     * @AIGeneratedComment.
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
     * Initializes the configuration for posting amounts with WSRC (Web Service Resource
     * Control). This method sets up the necessary parameters and rules required for the
     * WSRC process to handle amount postings effectively.
     *
     * @AIGeneratedComment.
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
