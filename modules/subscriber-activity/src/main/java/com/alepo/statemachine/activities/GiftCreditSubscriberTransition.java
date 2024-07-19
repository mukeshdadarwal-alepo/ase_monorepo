package com.alepo.statemachine.activities;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberEvents;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;


/**
 * Manages the transitions of subscriber states related to gifting credit in a
 * telecommunications system. This class implements the TransitionAction interface and is
 * responsible for the business logic associated with subscriber credit gifting events.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class GiftCreditSubscriberTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private String pcrfDataBank = "";


    /**
     * Processes the state transition for a subscriber based on the given event and
     * context. This method handles the business logic associated with changing a
     * subscriber's state and performs necessary actions.
     *
     * @param sourceSubscriber The subscriber whose state is to be transitioned.
     * @param sourceState The current state of the subscriber.
     * @param targetState The target state to transition to.
     * @param event The event that triggered the state transition.
     * @param context The context providing additional information for the transition.
     * @throws Exception if there is an error during the processing of the state
     *             transition.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void process(Subscriber sourceSubscriber, SubscriberState sourceState, SubscriberState targetState, SubscriberEvents event,
            StateFullContext context) throws Exception
    {
        pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");
        String destSubscriberId = (String) context.getValue("gifteeSubscriberId");
        validateAndFetchDestinationSubscriber(sourceSubscriber.getSubscriberId(), destSubscriberId);
        String unlimitedToken = ConfUtil.getInstance().getKeyValue("GiftAllowanceGuard", "unlimitedToken", "Message.properties");
        String giftDataPassTagName = ConfUtil.getInstance().getKeyValue("GiftAllowanceGuard", "giftDataPassTagName", "Message.properties");
        logger_.info(sourceSubscriber.getSubscriberId() + " transfering credit to " + destSubscriberId);
        Map<String, List<String>> changeBankInstancesMap = getBankInstancesMapToCredit(
                (String) context.getValue("bankTypeToCredit", StringPool.BLANK));
        if (changeBankInstancesMap.isEmpty())
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "bankTypeToCredit");
        }
        if (isUnLimittedPlan(changeBankInstancesMap, unlimitedToken, sourceSubscriber.getSubscriberIndex()))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_UNLIMITED_PASS, "bankTypeToCredit");
        }
        if (isGiftDataPass(changeBankInstancesMap, giftDataPassTagName))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_GIFTED_DATAPASS_NOT_ALLOWED, "bankTypeToCredit");
        }
    }


    /**
     * Checks if the specified tag name in the change bank instances map represents a gift
     * data pass. This method is typically used to determine if certain promotional
     * features apply to a subscriber's plan.
     *
     * @param changeBankInstancesMap The map of bank instances to their associated data.
     * @param tagName The tag name to check against the gift data pass criteria.
     * @return True if the tag name corresponds to a gift data pass, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isGiftDataPass(Map<String, List<String>> changeBankInstancesMap, String tagName)
    {
        for (Entry<String, List<String>> entry : changeBankInstancesMap.entrySet())
        {
            if (entry.getValue().size() >= 2 && entry.getKey().equals(pcrfDataBank))
            {
                logger_.debug("CRMTAG:=" + tagName + "value:=" + entry.getValue().get(2));
                if (entry.getValue().get(2).equalsIgnoreCase(tagName))
                {
                    return true;
                }
            }
        }
        return false;
    }


    /**
     * Determines if the plan associated with the given tag name is an unlimited plan for
     * the subscriber. This method uses the change bank instances map and subscriber's
     * index to check for unlimited plan status.
     *
     * @param changeBankInstancesMap The map containing bank instances and their
     *            associated data.
     * @param tagName The tag name associated with the plan.
     * @param subscriberIndex The index of the subscriber in question.
     * @return True if the plan is unlimited, false otherwise.
     * @throws SystemException if there is an error processing the plan data.
     *
     * @AIGeneratedComment.
     */
    private boolean isUnLimittedPlan(Map<String, List<String>> changeBankInstancesMap, String tagName, Long subscriberIndex) throws SystemException
    {
        for (Entry<String, List<String>> entry : changeBankInstancesMap.entrySet())
        {
            // This check is added for Unlimited dataPass
            if (entry.getValue().size() >= 5 && entry.getKey().equals(pcrfDataBank) && tagName.equalsIgnoreCase(entry.getValue().get(4).toString()))
            {
                logger_.debug("unlimited tagName:" + tagName);
                return true;
            }
            // This check is added for Unlimited OCS Bank
            else if (!entry.getKey().equals(pcrfDataBank))
            {
                try
                {
                    BankInstances bankInstances = BankInstancesLocalServiceUtil.getBankInstancesByBankTypeName(entry.getKey(), subscriberIndex);
                    if (bankInstances.getIsUnlimitedBank() == 1)
                    {
                        logger_.debug("OCS Bank is unlimited :" + entry.getKey());
                        return true;
                    }
                }
                catch (AlepoRollBackException e)
                {
                    logger_.debug("Fail to fatch bank Insatance :" + e.getErrorMessage());
                    logger_.error("Error occurred: " + e.getMessage());
                }
            }
        }
        return false;
    }


    /**
     * Validates the existence of the destination subscriber and retrieves it. The method
     * checks if the destination subscriber ID is valid and throws an exception if not.
     *
     * @param sourceSubscriberId The ID of the source subscriber initiating the action.
     * @param destSubscriberId The ID of the destination subscriber to validate and fetch.
     * @return The destination subscriber object if validation is successful.
     * @throws AlepoRollBackException if the destination subscriber ID is not valid.
     *
     * @AIGeneratedComment.
     */
    private Subscriber validateAndFetchDestinationSubscriber(String sourceSubscriberId, String destSubscriberId) throws AlepoRollBackException
    {
        if (StringUtils.isEmpty(destSubscriberId))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "destSubscriberId");
        }
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(destSubscriberId);
            if (subscriber.getState() != SubscriberState.ACTIVE)
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_CREDIT_SHARING_DESTINATION_USER_NOT_ACTIVE);
            }
            return subscriber;
        }
        catch (NoSuchSubscriberException e)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND, e, destSubscriberId);
        }
        catch (SystemException e)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e, e.getMessage());
        }
    }


    /**
     * Provides a singleton instance of the TransitionAction for handling subscriber state
     * transitions. This method ensures that only one instance of the transition action is
     * used throughout the application.
     *
     * @return The singleton instance of the TransitionAction.
     *
     * @AIGeneratedComment.
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new GiftCreditSubscriberTransition();
    }


    /**
     * Parses the provided string representing bank instances into a map structure. This
     * method is used to map bank instance identifiers to their respective credit values.
     *
     * @param changeBankInstancesStr The string containing bank instance information.
     * @return A map where the key is a bank instance identifier and the value is a list
     *         of strings representing credit values.
     *
     * @AIGeneratedComment.
     */
    private Map<String, List<String>> getBankInstancesMapToCredit(String changeBankInstancesStr)
    {
        Map<String, List<String>> changedBankInstancesMap = new HashMap();
        String[] bankInstancesArr = changeBankInstancesStr.split(",", -1);
        if (bankInstancesArr.length > 0)
        {
            for (int i = 0; i < bankInstancesArr.length; i++)
            {
                List<String> bankAttributes = new ArrayList<String>();
                if (StringUtils.isNotBlank(bankInstancesArr[i]))
                {
                    String bankAttribute[] = bankInstancesArr[i].split(";;");
                    String bankName = bankAttribute.length >= 1 ? bankAttribute[0] : null;
                    for (int j = 1; j < bankAttribute.length; j++)
                    {
                        logger_.debug("j" + bankAttribute[j]);
                        bankAttributes.add(bankAttribute[j]);
                    }
                    if (bankName != null)
                    {
                        changedBankInstancesMap.put(bankName, bankAttributes);
                    }
                }
            }
        }
        return changedBankInstancesMap;
    }
}
