/*
 * Alepo Copyright
 */
package com.alepo.statemachine.activities;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_INVALID_VALUE;
import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.RefillFacade;
import com.alepo.se.crm.subscriber.enums.SubscriberEvents;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.pojo.RefillBank;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class BankAdjustmentTransition performs the bank adjustments i.e bank credit or
 * debit operations.
 */
public class BankAdjustmentTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

	private static final Log logger = LogFactoryUtil.getLog(BankAdjustmentTransition.class.getName());
	
    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.stateful.TransitionAction#process(java.lang.Object,
     * java.lang.Object, java.lang.Object, java.lang.Object,
     * com.alepo.stateful.context.StateFullContext)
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
            RefillBank refillBank = new RefillBank();
            RefillFacade refillFacade = new RefillFacade();
            refillFacade.setAndValidateServiceIdentifier(ctx.getKeyparamMap(), refillBank);
            Map<String, String> serviceIdentifiers = ServicesTransactionsLocalServiceUtil.getServiceIdentifiers(subscriber);
            logger.info("Service Identifiers of the Subscriber"+serviceIdentifiers);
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
