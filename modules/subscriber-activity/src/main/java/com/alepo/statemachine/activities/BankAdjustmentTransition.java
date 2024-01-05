/*
 * Alepo Copyright
 */
package com.alepo.statemachine.activities;

import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_INVALID_VALUE;
import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberEvents;
import com.alepo.se.crm.subscriber.constants.SubscriberState;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.portal.kernel.exception.SystemException;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class BankAdjustmentTransition performs the bank adjustments i.e bank credit or debit operations. 
 */
public class BankAdjustmentTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    /* (non-Javadoc)
     * @see com.alepo.stateful.TransitionAction#process(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, com.alepo.stateful.context.StateFullContext)
     */
    @Override
    public void process(Subscriber subscriber, SubscriberState fromState, SubscriberState toState, SubscriberEvents event, StateFullContext ctx)
            throws Exception
    {
        String bankName = (String) ctx.getValue("BankName");
        if (!StringUtils.isNotBlank(bankName))
        {
            throw new AlepoRollBackException(KEY_MANDATORY_PARAMETER_MISSING, "BankName");
        }
        try
        {
            BankInstances bankInstances = BankInstancesLocalServiceUtil.getBankInstancesByBankTypeName(bankName, subscriber.getSubscriberIndex());
            ctx.overRideOldObjectValue("oldObject", bankInstances.clone());
            bankInstances = BankInstancesLocalServiceUtil.adjustBank(bankName, subscriber.getSubscriberIndex(),
                    (String) ctx.getValue("TransactionType"), Double.parseDouble((String) ctx.getValue("transactionValue")));
            ctx.setValue("newObject", bankInstances);
        }
        catch (NumberFormatException e)
        {
            throw new AlepoRollBackException(ctx.getOperationCode(), KEY_INVALID_VALUE, "BankName");
        }
        catch (SystemException e)
        {
            throw new AlepoRollBackException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_ADJUST_BANK);
        }
    }


    /**
     * Gets the single instance of bank adjustment transition.
     *
     * @return single instance of BankAdjustmentTransition
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new BankAdjustmentTransition();
    }
}