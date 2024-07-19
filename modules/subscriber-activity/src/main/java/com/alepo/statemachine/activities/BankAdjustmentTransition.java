package com.alepo.statemachine.activities;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.RefillFacade;
import com.alepo.se.crm.subscriber.enums.SubscriberEvents;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.RefillBank;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * The BankAdjustmentTransition class implements the TransitionAction interface to handle
 * state transitions for Subscriber objects in the context of bank adjustments.
 *
 * This class encapsulates the logic required to perform actions when a Subscriber's state
 * changes, particularly in relation to banking transactions, such as crediting or
 * debiting an account based on the Subscriber's events and state transitions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BankAdjustmentTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    private static final Log logger = LogFactoryUtil.getLog(BankAdjustmentTransition.class.getName());


    /**
     * Processes the transition of a Subscriber from one state to another.
     *
     * This method applies the necessary business logic to handle the state transition for
     * a Subscriber object, which may involve adjusting bank account balances or other
     * state-dependent actions. It uses the provided context to maintain state throughout
     * the transition.
     *
     * @param subscriber The Subscriber object undergoing the state transition.
     * @param fromState The initial state of the Subscriber.
     * @param toState The final state of the Subscriber after the transition.
     * @param event The event that triggered the state transition.
     * @param ctx The context object that holds stateful information for the transition.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void process(Subscriber subscriber, SubscriberState fromState, SubscriberState toState, SubscriberEvents event, StateFullContext ctx)
            throws Exception
    {
        String bankName = (String) ctx.getValue("BankName");
        if (!StringUtils.isNotBlank(bankName))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "BankName");
        }
        try
        {
            RefillBank refillBank = new RefillBank();
            RefillFacade refillFacade = new RefillFacade();
            refillFacade.setAndValidateServiceIdentifier(ctx.getKeyparamMap(), refillBank);
            Map<String, String> serviceIdentifiers = ServicesTransactionsLocalServiceUtil.getServiceIdentifiers(subscriber);
            logger.info("Service Identifiers of the Subscriber" + serviceIdentifiers);
            List<String> identifierList = Arrays.asList(serviceIdentifiers.get(refillBank.getServiceIdentifierName()).split(","));
            if (!(identifierList.contains(refillBank.getServiceIdentifierValue())))
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_SERVICEIDENTIFIER);
            }
            BankInstances bankInstances = BankInstancesLocalServiceUtil.getSubscriberBankByNameAndIndentifier(bankName,
                    subscriber.getSubscriberIndex(), refillBank.getServiceIdentifierName(), refillBank.getServiceIdentifierValue());
            if (bankInstances == null)
            {
                throw new AlepoCustomException("BankAdjustment", SubscriberActivityErrorKeys.KEY_NO_BANK_EXISTS);
            }
            ctx.overRideOldObjectValue("oldObject", bankInstances.clone());
            bankInstances = BankInstancesLocalServiceUtil.adjustBank(bankInstances, subscriber.getSubscriberIndex(),
                    (String) ctx.getValue("transactionType"), Double.parseDouble((String) ctx.getValue("transactionValue")));
            ctx.setValue("newObject", bankInstances);
        }
        catch (NumberFormatException e)
        {
            throw new AlepoRollBackException(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_VALUE, "BankName");
        }
        catch (SystemException e)
        {
            throw new AlepoRollBackException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_ADJUST_BANK);
        }
    }


    /**
     * Provides a singleton instance of the BankAdjustmentTransition class.
     *
     * This method ensures that only one instance of the BankAdjustmentTransition is used
     * throughout the application, following the singleton design pattern.
     *
     * @return A singleton instance of the BankAdjustmentTransition.
     *
     * @AIGeneratedComment.
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new BankAdjustmentTransition();
    }
}
