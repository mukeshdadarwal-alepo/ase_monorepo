/*
 * Alepo Copyright
 */
package com.alepo.statemachine.activities;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.crm.pc.model.CreditTransferPolicy;
import com.alepo.se.crm.pc.service.CreditTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberEvents;
import com.alepo.se.crm.subscriber.constants.SubscriberState;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class GiftCreditSubscriberTransition is used to perform the gift credit operation for a subscriber.
 */
public class GiftCreditSubscriberTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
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
        String destSubscriberId = (String) context.getValue("destSubscriberId");
        String comments = GetterUtil.getString((String) context.getValue("comments"));
        Subscriber destinationSubscriber = validateAndFetchDestinationSubscriber(sourceSubscriber.getSubscriberId(), destSubscriberId);
        Subscriber clonedDestSubscriber = cloneSubscriber(destinationSubscriber);
        logger_.info(sourceSubscriber.getSubscriberId() + " transfering credit to " + destSubscriberId);
        Map<String, Float> changeBankInstancesMap = getBankInstancesMapToCredit((String) context.getValue("bankTypeToCredit", StringPool.BLANK));
        if (changeBankInstancesMap.isEmpty())
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "bankTypeToCredit");
        }
        logger_.debug("input value for changed Bank Types Map " + changeBankInstancesMap);
        List<CreditTransferPolicy> transferPolicies = CreditTransferPolicyLocalServiceUtil
                .getTransferPolicyForTransaction((int) sourceSubscriber.getProductIndex(), (int) destinationSubscriber.getProductIndex());
        float chargeAmount = 0f;
        StringBuilder giftingRemark = new StringBuilder();
        for (Entry<String, Float> entry : changeBankInstancesMap.entrySet())
        {
            String bankType = entry.getKey();
            float valueToTransfer = entry.getValue();
            CreditTransferPolicy giftingPolicy = validateAndFetchGiftingPolicy(transferPolicies, sourceSubscriber, destinationSubscriber, bankType);
            logger_.info("Applying policy ===========" + giftingPolicy.toString());
            Long bankTypeIndex = 0L;
            if (bankType.equalsIgnoreCase("userPaymentBalance"))
            {
                SubscriberLocalServiceUtil.giftPaymentBalance(sourceSubscriber, destinationSubscriber, valueToTransfer, comments);
                writeOperationHistoryForDestinationSubscriber(destinationSubscriber, clonedDestSubscriber, context);
            }
            else
            {
                // gift Bank Instance...
                bankTypeIndex = getBankDefination(bankType).getBankTypeIndex();
                BankInstances sourceBankInstance = getBankInstance(sourceSubscriber.getSubscriberIndex(), bankTypeIndex);
                if (sourceBankInstance == null)
                {
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_SUBSCRIBER_DOESNOT_HAVE_BANK, sourceSubscriber.getSubscriberId(),
                            bankType);
                }
                BankInstances destinationBankInstance = getBankInstance(destinationSubscriber.getSubscriberIndex(), bankTypeIndex);
                if (destinationBankInstance == null)
                {
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_SUBSCRIBER_DOESNOT_HAVE_BANK,
                            destinationSubscriber.getSubscriberId(), bankType);
                }
                BankInstancesLocalServiceUtil.transferBanks(sourceBankInstance, destinationBankInstance, valueToTransfer, comments);
            }
            chargeAmount += giftingPolicy.getChargeAmount();
            giftingRemark.append(bankType);
            giftingRemark.append(StringPool.DASH);
            giftingRemark.append(valueToTransfer);
            giftingRemark.append(StringPool.EQUAL);
            giftingRemark.append(giftingPolicy.getChargeAmount());
            giftingRemark.append(StringPool.COMMA);
        }
        context.setValue("Remark", giftingRemark.toString());
        context.setValue("GLCode", ConfUtil.getInstance().getKeyFromValue("GLCode", "Gift Credit", ""));
        context.setValue("Charge", String.valueOf(chargeAmount));
    }


    /**
     * Clones the subscriber.
     *
     * @param destinationSubscriber the destination subscriber
     * @return the subscriber
     */
    private Subscriber cloneSubscriber(Subscriber destinationSubscriber)
    {
        try
        {
            return (Subscriber) BeanUtils.cloneBean(destinationSubscriber);
        }
        catch (IllegalAccessException e)
        {
            logger_.error(e.getMessage());
        }
        catch (InstantiationException e)
        {
            logger_.error(e.getMessage());
        }
        catch (InvocationTargetException e)
        {
            logger_.error(e.getMessage());
        }
        catch (NoSuchMethodException e)
        {
            logger_.error(e.getMessage());
        }
        return destinationSubscriber;
    }


    /**
     * Gets the bank instance.
     *
     * @param subscriberIndex the subscriber index
     * @param bankTypeIndex the bank type index
     * @return the bank instance
     */
    private BankInstances getBankInstance(Long subscriberIndex, Long bankTypeIndex)
    {
        BankInstances subscriberBankByBankType = BankInstancesLocalServiceUtil.getSubscriberBankByBankType(subscriberIndex, bankTypeIndex);
        return subscriberBankByBankType;
    }


    /**
     * Writes the operation history for destination subscriber.
     *
     * @param destinationSubscriber the destination subscriber
     * @param clonedDestSubscriber the cloned dest subscriber
     * @param context the context
     * @throws Exception the exception
     */
    private void writeOperationHistoryForDestinationSubscriber(Subscriber destinationSubscriber, Subscriber clonedDestSubscriber,
            StateFullContext context) throws Exception
    {
        DelegateContext ctx = new DelegateContext();
        ctx.setSource(context.getSource());
        ctx.setDateStamp(context.getDateStamp());
        ctx.setOperationCode(context.getOperationCode());
        OperationsEvent operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent(ctx.getOperationCode());
        ctx.setOperationEvent(operationsEvent);
        ctx.setValue("newObject", destinationSubscriber);
        ctx.setValue("oldObject", clonedDestSubscriber);
        SubscriberOperationsHistoryUtil.writeOperationsHistory(context.getOperationCode(), ctx);
    }


    /**
     * Validates and fetches the gifting policy.
     *
     * @param transferPolicies the transfer policies
     * @param sourceSubscriber the source subscriber
     * @param destinationSubscriber the destination subscriber
     * @param bankType the bank type
     * @return the credit transfer policy
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    private CreditTransferPolicy validateAndFetchGiftingPolicy(List<CreditTransferPolicy> transferPolicies, Subscriber sourceSubscriber,
            Subscriber destinationSubscriber, String bankType) throws AlepoRollBackException, PortalException, SystemException
    {
        boolean isBalanceTranfer = false;
        String bankTypeIndex = StringPool.BLANK;
        if (bankType.equalsIgnoreCase("userPaymentBalance"))
        {
            isBalanceTranfer = true;
        }
        else
        {
            try
            {
                bankTypeIndex = String.valueOf(getBankDefination(bankType).getBankTypeIndex());
            }
            catch (NoSuchBankTypesException exception)
            {
                throw new AlepoRollBackException(BasicErrorCodes.KEY_INVALID_DATA_RECEIVED, "bankTypeToCredit", bankType);
            }
        }
        Map<String, CreditTransferPolicy> policiesToApply = new HashMap<String, CreditTransferPolicy>();
        for (CreditTransferPolicy policy : transferPolicies)
        {
            if (isBalanceTranfer && policy.getAllowedToTransferAmount())
            {
                policiesToApply.put(policy.getSourcePlanIndex() + "_" + policy.getDestPlanIndex(), policy);
            }
            else if (policy.getAllowedToTransferBanks())
            {
                Set<String> allowedTransferTo = new HashSet<String>(Arrays.asList(StringUtils.split(policy.getAllowedTransfer(), StringPool.COMMA)));
                if (allowedTransferTo.contains(bankTypeIndex))
                {
                    policiesToApply.put(policy.getSourcePlanIndex() + "_" + policy.getDestPlanIndex(), policy);
                }
            }
        }
        // specific
        if (policiesToApply.containsKey((int) sourceSubscriber.getProductIndex() + "_" + (int) destinationSubscriber.getProductIndex()))
        {
            return policiesToApply.get((int) sourceSubscriber.getProductIndex() + "_" + (int) destinationSubscriber.getProductIndex());
        }
        // source - all
        else if (policiesToApply.containsKey((int) sourceSubscriber.getProductIndex() + "_0"))
        {
            return policiesToApply.get((int) sourceSubscriber.getProductIndex() + "_0");
        }
        // all - source
        else if (policiesToApply.containsKey("0_" + (int) destinationSubscriber.getProductIndex()))
        {
            return policiesToApply.get("0_" + (int) destinationSubscriber.getProductIndex());
        }// all - all
        else if (policiesToApply.containsKey("0_0"))
        {
            return policiesToApply.get("0_0");
        }
        throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_NO_GIFTING_POLICY_DEFINED);
    }


    /**
     * Returns the bank definition.
     *
     * @param bankType the bank type
     * @return the bank defination
     * @throws NoSuchBankTypesException the no such bank types exception
     * @throws SystemException the system exception
     */
    private BankTypes getBankDefination(String bankType) throws NoSuchBankTypesException, SystemException
    {
        BankTypes bankDefination = BankTypesLocalServiceUtil.getBankType(bankType);
        return bankDefination;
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
        if (destSubscriberId.equals(sourceSubscriberId))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_CREDIT_SHARING_SAME_USER);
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
     * @return the bank instances map to credit
     */
    private Map<String, Float> getBankInstancesMapToCredit(String changeBankInstancesStr)
    {
        Map<String, Float> changedBankInstancesMap = new HashMap();
        String[] bankInstancesArr = changeBankInstancesStr.split(",", -1);
        if (bankInstancesArr.length > 0) {
          for (int i = 0; i < bankInstancesArr.length; i++) {
            if (StringUtils.isNotBlank(bankInstancesArr[i]))
            {
              String bankName = bankInstancesArr[i].substring(0, bankInstancesArr[i].lastIndexOf("-"));
              String balance = bankInstancesArr[i].substring(bankInstancesArr[i].lastIndexOf("-") + 1);
              if (bankName != null) {
                changedBankInstancesMap.put(bankName, Float.valueOf(balance));
              }
            }
          }
        }
        return changedBankInstancesMap;
      }
}