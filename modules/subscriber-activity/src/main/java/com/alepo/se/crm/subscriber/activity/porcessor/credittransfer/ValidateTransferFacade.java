package com.alepo.se.crm.subscriber.activity.porcessor.credittransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.CreditTransferPolicy;
import com.alepo.se.crm.pc.service.CreditTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.rc.utils.BankTypesHelper;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;


// TODO: Auto-generated Javadoc
/**
 * The class ValidateTransferFacade is used to validate the transfer and check the
 * subscriber banks before allowing any transfer of balance to other subscriber banks.
 */
public class ValidateTransferFacade
{

    /** The logger_. */
    private static Log logger_ = LogFactoryUtil.getLog(ValidateTransferFacade.class);
    /** The operation. */
    final private String operation;


    /**
     * Instantiates a new validate transfer facade.
     * 
     * @param operation the operation
     */
    public ValidateTransferFacade(String operation)
    {
        this.operation = operation;
    }


    /**
     * Returns the subscriber.
     * 
     * @param subscriberId the subscriber id
     * @return the subscriber
     * @throws AlepoCustomException the alepo custom exception
     */
    public Subscriber getSubscriber(String subscriberId) throws AlepoCustomException
    {
        try
        {
            return SubscriberLocalServiceUtil.getSubscriber(subscriberId);
        }
        catch (NoSuchSubscriberException e)
        {
            logger_.error("Subscriber not found : " + subscriberId);
            logger_.trace(e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND, e, subscriberId);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND, e, subscriberId);
        }
    }


    /**
     * Fetches the subscriber banks details.
     * 
     * @param subscriber the subscriber
     * @return the list
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public List<Map<String, String>> fetchSubscriberBanksDetails(Subscriber subscriber, boolean allowedToTransferAmount)
            throws SystemException, PortalException
    {
        BankTypesHelper bTypeHelper = new BankTypesHelper();
        List<BankInstances> listUserBankInstances = BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(subscriber.getSubscriberIndex());
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        for (BankInstances bankInstancesObj : listUserBankInstances)
        {
            // get credit limit from banks
            BankTypes bankType = BankTypesLocalServiceUtil.getBankTypes(bankInstancesObj.getBankTypeIndex());
            String categoryValue = bTypeHelper.getCategoryValue(String.valueOf(bankType.getBankCategory()));
            String[] unitArray = bTypeHelper.getBankTypeUnitAndValue(categoryValue);
            Map<String, String> parameterMap = createParemeterMap();
            String subscriptionIdentifierValue = SubscriptionIdentifierLocalServiceUtil
                    .getSubscriptionIdentifier(bankInstancesObj.getSubscriptionIdentifierIndex()).getIdentifierValue();
            if (bankType.getIsActive() == 1 && bankInstancesObj.getIsUnlimitedBank() != 1)
            {
                parameterMap.put("bankInstanceIndex", String.valueOf(bankInstancesObj.getBankInstanceIndex()));
                parameterMap.put("bankName", bankType.getBankName());
                parameterMap.put("bankTypeIndex", String.valueOf(bankType.getBankTypeIndex()));
                parameterMap.put("bankCategoryIndex", String.valueOf(bankType.getBankCategory()));
                parameterMap.put("bankCategoryUnit", unitArray[0]);
                double totalBankWithCreditLimit = bankInstancesObj.getCreditLimit() + bankInstancesObj.getBalance();
                logger_.debug("Total balance including bank-defined credit limit: " + totalBankWithCreditLimit);
                parameterMap.put("bankBalanceValue", totalBankWithCreditLimit + "");
                parameterMap.put("bankDefaultValue", unitArray[1]);
                parameterMap.put("bankSubscriptionIdentifier", subscriptionIdentifierValue);
                mapObj.add(parameterMap);
            }
        }
        if (allowedToTransferAmount)
        {
            double userBalance = subscriber.getUserPaymentBalance();
            logger_.debug("Balance of user " + subscriber.getSubscriberId() + ": " + userBalance);
            Map<String, String> parameter = new HashMap<String, String>();
            parameter.put("User PaymentBalance", String.valueOf(userBalance));
            mapObj.add(parameter);
        }
        else
        {
            logger_.debug("Allowed transfer amount in gifting policy: " + allowedToTransferAmount);
        }
        return mapObj;
    }


    private Map<String, String> createParemeterMap()
    {
        return new HashMap<String, String>();
    }


    /**
     * Fetches the subscriber bank instance.
     * 
     * @param subscriberIndex the subscriber index
     * @param allowedTransfer the allowed transfer
     * @return the string
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public String fetchSubscriberBankInstances(long subscriberIndex, String allowedTransfer) throws SystemException, PortalException
    {
        StringBuilder userBankInstances = new StringBuilder();
        boolean first = true;
        List<BankInstances> listUserBankInstances = BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(subscriberIndex);
        for (BankInstances bankInstancesObj : listUserBankInstances)
        {
            BankTypes bankType = BankTypesLocalServiceUtil.getBankTypes(bankInstancesObj.getBankTypeIndex());
            if (bankType.getIsActive() == 1)
            {
                if (allowedTransfer.contains(String.valueOf(bankInstancesObj.getBankTypeIndex())) && first)
                {
                    userBankInstances.append(bankInstancesObj.getBankInstanceIndex());
                    first = false;
                }
                else
                {
                    userBankInstances.append(StringPool.COMMA);
                    userBankInstances.append(bankInstancesObj.getBankInstanceIndex());
                }
            }
        }
        return userBankInstances.toString();
    }


    /**
     * Fetches the destination subscriber bank instance.
     * 
     * @param subscriberIndex the subscriber index
     * @param allowedTransfer the allowed transfer
     * @return the string
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public String fetchDestSubscriberBankInstances(long subscriberIndex, String allowedTransfer) throws SystemException, PortalException
    {
        StringBuilder userBankInstances = new StringBuilder();
        boolean first = true;
        List<BankInstances> listUserBankInstances = BankInstancesLocalServiceUtil.getAllBanksOfSubscriber(subscriberIndex);
        for (BankInstances bankInstancesObj : listUserBankInstances)
        {
            BankTypes bankType = BankTypesLocalServiceUtil.getBankTypes(bankInstancesObj.getBankTypeIndex());
            if (bankType.getIsActive() == 1)
            {
                if (allowedTransfer.contains(String.valueOf(bankInstancesObj.getBankTypeIndex())) && first)
                {
                    userBankInstances.append(bankInstancesObj.getBankInstanceIndex());
                    first = false;
                }
                else
                {
                    userBankInstances.append(StringPool.COMMA);
                    userBankInstances.append(bankInstancesObj.getBankInstanceIndex());
                }
            }
        }
        return userBankInstances.toString();
    }


    /**
     * Validates the source subscriber state.
     * 
     * @param sourceSubscriber the source subscriber
     * @throws AlepoCustomException the alepo custom exception
     */
    public void validateSourceSubscriberState(Subscriber sourceSubscriber) throws AlepoCustomException
    {
        if (!sourceSubscriber.getState().equals(SubscriberState.ACTIVE))
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_IN_THIS_STATE_NOT_ALLOWED_TO_TRANSFER_GIFT,
                    sourceSubscriber.getState().toString());
        }
    }


    /**
     * Validates the subscriber destination state.
     * 
     * @param destSubscriber the dest subscriber
     * @throws AlepoCustomException the alepo custom exception
     */
    public void validateDestSubscriberState(Subscriber destSubscriber) throws AlepoCustomException
    {
        if (!destSubscriber.getState().equals(SubscriberState.ACTIVE) && !destSubscriber.getState().equals(SubscriberState.EXPIRED)
                && !destSubscriber.getState().equals(SubscriberState.SUSPENDED))
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_IN_THIS_STATE_NOT_ALLOWED_TO_ACCEPT_GIFT,
                    destSubscriber.getState().toString());
        }
    }


    /**
     * Validates the gift transfer policy for a given source and destination plan index.
     *
     * @param srcPlanIndex The index of the source plan.
     * @param destPlanIndex The index of the destination plan.
     * @return The credit transfer policy for the transaction.
     * @throws SystemException If an error occurs during the process.
     */
    public CreditTransferPolicy validateGiftTransferPolicy(long srcPlanIndex, long destPlanIndex) throws SystemException
    {
        return CreditTransferPolicyLocalServiceUtil.getGiftPolicyForTransaction(String.valueOf(srcPlanIndex), String.valueOf(destPlanIndex));
    }
}
