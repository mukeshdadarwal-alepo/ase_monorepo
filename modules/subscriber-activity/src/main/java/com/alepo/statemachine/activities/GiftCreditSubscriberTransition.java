/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class GiftCreditSubscriberTransition is used to perform the gift credit operation
 * for a subscriber.
 */
public class GiftCreditSubscriberTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    /** The logger_. */
    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private String pcrfDataBank = "";


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.stateful.TransitionAction#process(java.lang.Object,
     * java.lang.Object, java.lang.Object, java.lang.Object,
     * com.alepo.stateful.context.StateFullContext)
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
     * Based on datapass tag this method will check whether the data pass is giftDataPass
     * or not.
     * 
     * @param changeBankInstancesMap
     * @param tagName
     * @return
     */
    private boolean isGiftDataPass(Map<String, List<String>> changeBankInstancesMap, String tagName)
    {
        // TODO Auto-generated method stub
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
     * Based on plan tag this method will check whether the plan used is unlimited or not.
     * 
     * @param SubscriberIndex
     * 
     * @param productIndex
     * @param unlimittedToken
     * @return
     * @throws SystemException
     */
    private boolean isUnLimittedPlan(Map<String, List<String>> changeBankInstancesMap, String tagName, Long subscriberIndex) throws SystemException
    {
        // TODO Auto-generated method stub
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
                    logger_.error("Error occurred: "+e.getMessage());
                }
            }
        }
        return false;
    }


    /**
     * Validates and fetches the destination subscriber.
     *
     * @param sourceSubscriberId the source subscriber id
     * @param destSubscriberId the dest subscriber id
     * @return the subscriber
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Returns the single instance of gift credit subscriber transition.
     *
     * @return single instance of GiftCreditSubscriberTransition
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new GiftCreditSubscriberTransition();
    }


    /**
     * Returns the changed bank instance map.
     *
     * @param changeBankInstancesStr the change bank instances str
     * @return the bank instances map to credit changeBankInstancesStr = comma seperated
     *         bank datails bankdetails=
     *         banktype-amountTransferedtransfered-dataPassvalidity-dataPasstagname-datapassname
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
