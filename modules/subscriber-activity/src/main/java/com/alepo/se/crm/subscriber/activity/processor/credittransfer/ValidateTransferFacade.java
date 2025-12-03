package com.alepo.se.crm.subscriber.activity.processor.credittransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.CreditTransferPolicy;
import com.alepo.se.crm.pc.service.CreditTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.rc.utils.BankTypesHelper;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * The ValidateTransferFacade class provides methods to validate various aspects of
 * subscriber transfer operations.
 *
 * This class encapsulates the logic required to ensure that transfer operations between
 * subscribers comply with system policies and rules. It includes methods for validating
 * subscriber states, credit transfer policies, and fetching bank details.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class ValidateTransferFacade
{

    private static Log logger_ = LogFactoryUtil.getLog(ValidateTransferFacade.class);
    final private String operation;


    /**
     * Constructs a new instance of ValidateTransferFacade with the specified operation.
     * This constructor initializes the facade with an operation code that determines the
     * type of transfer validation to be performed.
     *
     * @param operation A string representing the operation code for the transfer
     *            validation.
     *
     * @AIGeneratedComment.
     */
    public ValidateTransferFacade(String operation)
    {
        this.operation = operation;
    }


    /**
     * Retrieves a subscriber object based on the provided subscriber ID. This method
     * fetches the subscriber from the system using their unique identifier.
     *
     * @param subscriberId The unique identifier of the subscriber.
     * @return The Subscriber object if found, otherwise an exception is thrown.
     * @throws AlepoCustomException if the subscriber cannot be found or if there is an
     *             error during retrieval.
     *
     * @AIGeneratedComment.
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
     * Fetches details of the subscriber's banks that are eligible for amount transfer.
     * This method retrieves a list of banks with their details, filtered based on the
     * subscriber's permission to transfer amounts.
     *
     * @param subscriber The subscriber for whom the bank details are to be fetched.
     * @param allowedToTransferAmount A boolean indicating if the subscriber is allowed to
     *            transfer amounts.
     * @return A list of maps, each containing details of a bank associated with the
     *         subscriber.
     *
     * @AIGeneratedComment.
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


    /**
     * Creates a map of parameters used for various transfer operations. This private
     * method constructs a key-value pair map that can be used to pass parameters between
     * methods internally.
     *
     * @return A Map containing the parameters as key-value pairs.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> createParemeterMap()
    {
        return new HashMap<String, String>();
    }


    /**
     * Retrieves the bank instances associated with a subscriber that are permitted for
     * transfer operations. This method fetches the bank details based on the subscriber
     * index and the transfer permissions.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param allowedTransfer A string specifying transfer permissions.
     * @return A string containing the fetched bank instances.
     * @throws SystemException if a system-level error occurs during retrieval.
     * @throws PortalException if a portal-level error occurs during retrieval.
     *
     * @AIGeneratedComment.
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
     * Retrieves the bank instances associated with the destination subscriber that are
     * permitted for transfer operations. This method fetches the bank details based on
     * the subscriber index and the transfer permissions.
     *
     * @param subscriberIndex The index of the destination subscriber.
     * @param allowedTransfer A string specifying transfer permissions.
     * @return A string containing the fetched bank instances.
     * @throws SystemException if a system-level error occurs during retrieval.
     * @throws PortalException if a portal-level error occurs during retrieval.
     *
     * @AIGeneratedComment.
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
     * Validates the state of the source subscriber to ensure they are eligible for
     * initiating a transfer. This method checks the source subscriber's status against
     * business rules for transfer eligibility.
     *
     * @param sourceSubscriber The source subscriber to validate.
     * @throws AlepoCustomException if the source subscriber's state is not valid for
     *             initiating a transfer.
     *
     * @AIGeneratedComment.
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
     * Validates the state of the destination subscriber to ensure they are eligible for
     * receiving a transfer. This method checks the destination subscriber's status
     * against business rules for transfer eligibility.
     *
     * @param destSubscriber The destination subscriber to validate.
     * @throws AlepoCustomException if the destination subscriber's state is not valid for
     *             transfer.
     *
     * @AIGeneratedComment.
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
     * Validates the credit transfer policy between two plan indices for gifting purposes.
     * This method checks if a credit transfer from the source plan to the destination
     * plan adheres to the defined policies.
     *
     * @param srcPlanIndex The index of the source plan.
     * @param destPlanIndex The index of the destination plan.
     * @return The applicable CreditTransferPolicy if the transfer is valid.
     * @throws SystemException if there is a system-level error during policy validation.
     *
     * @AIGeneratedComment.
     */
    public CreditTransferPolicy validateGiftTransferPolicy(long srcPlanIndex, long destPlanIndex) throws SystemException
    {
        return CreditTransferPolicyLocalServiceUtil.getGiftPolicyForTransaction(String.valueOf(srcPlanIndex), String.valueOf(destPlanIndex));
    }
}
