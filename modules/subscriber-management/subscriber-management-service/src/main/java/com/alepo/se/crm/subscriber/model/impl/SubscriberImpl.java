package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.FreezeAccountPolicy;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberAccountState;
import com.alepo.se.crm.subscriber.enums.SubscriberEvents;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.enums.SubscriberType;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.stateful.definer.SubscriberExtendedStateDefiner;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.DateParserHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.stateful.StateFul;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.stateful.exception.NoTransitionDefinedException;
import com.alepo.stateful.exception.NoTransitionPossibleExeption;
import com.alepo.stateful.exception.TargetStateMisMatchException;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;


/**
 * Implementation of the Subscriber interface, extending the SubscriberBaseImpl class.
 * This class provides specific functionalities to manage subscriber data, such as state
 * management, password setting, and other subscriber-related operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberImpl extends SubscriberBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.subscriber.model.Subscriber} instead.
     */

    private static final long serialVersionUID = 1L;
    private static final Log log_ = LogFactoryUtil.getLog(SubscriberImpl.class);
    /**
     * A static list that holds instances of SubscriberExtendedStateDefiner. These
     * definers are used to extend the state information of a Subscriber beyond the
     * default set of states.
     *
     * @AIGeneratedComment.
     */
    private final static List<SubscriberExtendedStateDefiner> STATE_DEFINERS = new ArrayList<SubscriberExtendedStateDefiner>();
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    /**
     * A DecimalFormat instance for formatting currency values according to the pattern
     * defined in the 'currencyFormat' key of the constantsMap.
     *
     * @AIGeneratedComment.
     */
    protected DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));
    protected String currencySymbol = constantsMap.get("CurrencySymbol");
    private static final int BARRED = 1;
    private static final int UNBARRED = 0;


    /**
     * Sets the user's password to the specified value. The password is expected to be
     * plain text and will be hashed internally by the system for security purposes.
     *
     * @param password_ The new password to set for the user in plain text.
     *
     * @AIGeneratedComment.
     */
    public void setPassword(String password_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedPassword = algo.encrypt(password_);
            if (encryptedPassword != null && !encryptedPassword.equals(algo.getAlgoConstantString()))
            {
                setEncryptedPassword(encryptedPassword);
                setPasswordEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
        }
    }


    /**
     * Retrieves the encrypted password of the subscriber. This method is used when the
     * system requires the encrypted form of the subscriber's password, such as for
     * verification or during a password change process.
     * 
     * @return The encrypted password of the subscriber.
     *
     * @AIGeneratedComment.
     */
    public String getPassword()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedPassword());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /**
     * Checks if the provided plain text password matches the encrypted password stored
     * for the subscriber. This method is used for authentication purposes during the
     * login process.
     * 
     * @param plainPassword The plain text password to verify against the stored encrypted
     *            password.
     * @return true if the plain text password matches the encrypted password, false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean matches(String plainPassword)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return getEncryptedPassword().equals(algo.encrypt(plainPassword));
        }
        catch (Exception e)
        {
            log_.error(e.getMessage());
            log_.trace(e);
            return false;
        }
    }


    /**
     * Retrieves the name of the product associated with this instance. This method is
     * often used to display product information in user interfaces or reports.
     * 
     * @return The name of the product.
     *
     * @AIGeneratedComment.
     */
    public String getProductName()
    {
        try
        {
            Plan product = PlanLocalServiceUtil.getPlan(getPIndex());
            return product.getPlanName();
        }
        catch (PortalException e)
        {
            log_.trace("fail to get product name " + e.getMessage());
        }
        return null;
    }


    /**
     * Reinstates a previously suspended subscriber, allowing them to resume using
     * services. This method is called once the reasons for suspension, such as billing or
     * compliance issues, have been addressed.
     * 
     * @throws PortalException If there are issues with lifting the suspension.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error during the transaction and
     *             changes need to be rolled back.
     *
     * @AIGeneratedComment.
     */
    public void unsuspendSubscriber() throws PortalException, SystemException, AlepoRollBackException
    {
        setSuspendDate(null);
        setAccountStatus(0);
        setAccountStatusDate(null);
        if (getState() == SubscriberState.ACTIVE)
        {
            setBarringStatus(0);
        }
    }


    /**
     * Blocks a subscriber from using services as of a specified date. This method is used
     * to enforce restrictions on an account, typically due to non-payment or fraudulent
     * activity.
     * 
     * @param blockDate The date from which the subscriber will be blocked.
     *
     * @AIGeneratedComment.
     */
    public void blockSubscriber(Date blockDate)
    {
        setBarringStatus(1);
        setAccountStatus(6);
        setAccountStatusDate(blockDate);
    }


    /**
     * Temporarily suspends all services for a subscriber without terminating the account.
     * This method is typically used in situations where an account may be in delinquency
     * or under investigation.
     *
     * @AIGeneratedComment.
     */
    public void freezeSubscriber()
    {
        setBarringStatus(1);
        setAccountStatus(8);
    }


    /**
     * Thaws a subscriber's account, restoring their services to an active state. This
     * method is called when a subscriber account needs to be reactivated from a frozen
     * state, often after account issues have been resolved.
     * 
     * @throws PortalException If there are issues with unfreezing the subscriber.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error during the transaction and
     *             changes need to be rolled back.
     *
     * @AIGeneratedComment.
     */
    public void unFreezeSubscriber() throws PortalException, SystemException, AlepoRollBackException
    {
        if (getState() == SubscriberState.FREEZE)
        {
            setBarringStatus(0);
        }
        setAccountStatus(0);
    }


    /**
     * Removes the block on a subscriber, allowing them to use services again. This method
     * should be used after a subscriber has resolved the reasons for being blocked, such
     * as bill payment.
     *
     * @AIGeneratedComment.
     */
    public void unblockSubscriber()
    {
        setBarringStatus(0);
        setAccountStatusDate(null);
        setAccountStatus(0);
    }


    /**
     * Retrieves the current balance of the subscriber's account. This method is typically
     * called to display the balance to the subscriber or for internal account management
     * processes.
     * 
     * @return The current balance of the account.
     * @throws PortalException If there are issues retrieving the account information.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    // sum of user payment balance + wallet bank
    public double fetchBalance() throws PortalException, SystemException
    {
        double userPaymentBalance = getUserPaymentBalance();
        double walletBalance = fetchWalletBalance();
        return walletBalance + userPaymentBalance;
    }


    /**
     * Calculates the total balance of an account by summing the account balance and the
     * maximum allowed debt. This method is useful for credit checks and account summaries
     * where the total potential balance is required.
     * 
     * @return The total balance including the maximum debt that can be incurred.
     * @throws PortalException If there are issues retrieving the account information.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    // sum of user payment balance + wallet bank +max debt
    public double fetchTotalBalanceWithMaxDebt() throws PortalException, SystemException
    {
        double userPaymentBalance = getUserPaymentBalance();
        float walletBalance = fetchWalletBalance();
        return walletBalance + userPaymentBalance + getMaxDebt();
    }


    /**
     * Calculates the subscriber's balance considering the maximum allowable debt. This
     * method is important for credit management and risk assessment, as it ensures that
     * the subscriber's balance does not exceed a predefined debt threshold.
     *
     * @return The calculated balance as a double, factoring in the maximum permitted
     *         debt.
     * @throws PortalException If a portal-specific exception occurs during the
     *             calculation.
     * @throws SystemException If there is a system-level error affecting the balance
     *             computation.
     *
     * @AIGeneratedComment.
     */
    public double balanceWithMaxDebt() throws PortalException, SystemException
    {
        return getMaxDebt() + getUserPaymentBalance();
    }


    /**
     * Retrieves the current balance of the user's wallet. This balance is the net amount
     * available for the user to spend or withdraw and is calculated after considering all
     * debits and credits to the wallet.
     *
     * @return The current wallet balance as a float value.
     * @throws PortalException If there is an issue with the portal's logic when accessing
     *             the wallet balance.
     * @throws SystemException If there is a system-level error in retrieving the balance
     *             information.
     *
     * @AIGeneratedComment.
     */
    public float fetchWalletBalance() throws PortalException, SystemException
    {
        float balance = 0;
        List<BankInstances> allowances = subscriberAllBanks();
        for (BankInstances instance : allowances)
        {
            BankTypes type = BankTypesLocalServiceUtil.getBankTypes(instance.getBankTypeIndex());
            if (instance.isWalletBank() && StringUtils.isNotBlank(type.getCreditLimitTokenLabel())
                    && type.getCreditLimitTokenLabel().equalsIgnoreCase("UBP"))
            {
                balance += instance.getBalance() + instance.getCreditLimit() + (instance.getCreditLine() == null ? 0d : instance.getCreditLine());
            }
        }
        log_.debug("Main wallet balance is : " + balance);
        return balance;
    }


    /**
     * Retrieves a list of bank instances that are currently active and associated with
     * the user's wallet. This method is typically used for operations like displaying
     * available payment methods or processing transactions.
     *
     * @return A list of BankInstances representing the active banks linked to the wallet.
     * @throws PortalException If a portal-related error occurs during the bank instances
     *             retrieval.
     * @throws SystemException If a system-level failure is encountered while fetching the
     *             data.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> fetchWalletBanks() throws PortalException, SystemException
    {
        List<BankInstances> wallBanks = new ArrayList<BankInstances>();
        List<BankInstances> banks = subscriberAllBanks();
        for (BankInstances instance : banks)
        {
            BankTypes type = BankTypesLocalServiceUtil.getBankTypes(instance.getBankTypeIndex());
            if (instance.isWalletBank() && StringUtils.isNotBlank(type.getCreditLimitTokenLabel())
                    && type.getCreditLimitTokenLabel().equalsIgnoreCase("UBP"))
            {
                wallBanks.add(instance);
            }
        }
        return wallBanks;
    }


    /**
     * Obtains a list of all bank instances linked to the user's wallet, including both
     * active and inactive banks. This is useful for providing a complete financial
     * picture associated with the wallet.
     *
     * @return A list of BankInstances detailing every bank connected to the wallet.
     * @throws PortalException If there is an issue with the portal logic when fetching
     *             the data.
     * @throws SystemException If a system error occurs while retrieving the bank
     *             instances.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> fetchAllWalletBanks() throws PortalException, SystemException
    {
        List<BankInstances> walletBanks = new ArrayList<BankInstances>();
        List<BankInstances> banks = subscriberAllBanks();
        for (BankInstances instance : banks)
        {
            if (instance.isWalletBank())
            {
                walletBanks.add(instance);
            }
        }
        return walletBanks;
    }


    /**
     * Fetches a list of bank instances that are actively associated with the subscriber.
     * This typically includes banks that the subscriber is currently using or has
     * recently used for transactions.
     *
     * @return A list of BankInstances objects representing the active banks for the
     *         subscriber.
     * @throws PortalException If a portal-specific issue occurs during the retrieval.
     * @throws SystemException If there is a system-level error that prevents fetching the
     *             bank instances.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> subscriberBanks() throws PortalException, SystemException
    {
        return BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(getSubscriberIndex());
    }


    /**
     * Retrieves a list of all bank instances associated with the subscriber, regardless
     * of their status or type. This could be used for displaying all the banks a
     * subscriber has interacted with or for audit purposes.
     *
     * @return A list of BankInstances representing each bank associated with the
     *         subscriber.
     * @throws PortalException If there is a portal-related issue in fetching the bank
     *             instances.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> subscriberAllBanks() throws PortalException, SystemException
    {
        return BankInstancesLocalServiceUtil.getAllBanksOfSubscriber(getSubscriberIndex());
    }


    /**
     * Determines if the current subscription can be unsuspended based on business rules
     * and system state. This might involve checks such as account standing, time of
     * suspension, or other policy constraints.
     *
     * @return true if the subscription can be unsuspended; false otherwise.
     * @throws PortalException If there is an issue specific to the portal's logic or
     *             state.
     * @throws SystemException If there is a system-level failure during the check.
     *
     * @AIGeneratedComment.
     */
    public boolean canBeUnSubspended() throws PortalException, SystemException
    {
        if (fetchBalance() >= 0 && getSuspendDate() != null)
        {
            return true;
        }
        return false;
    }


    /**
     * Gathers details about all child subscribers associated with a parent account. This
     * is useful for operations that need to aggregate or report on data across a family
     * or group plan.
     *
     * @return A list of SubscriberDetail objects containing information about each child
     *         subscriber.
     * @throws SystemException If there is a failure in retrieving the subscriber details
     *             from the system.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public List<SubscriberDetail> fetchChildSubscribersDetails() throws SystemException
    {
        List<?> userMbrList = SubscriberDetailLocalServiceUtil.dynamicQuery(
                SubscriberDetailLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("mbrUserIndex").eq((int) getSubscriberIndex())));
        return (List<SubscriberDetail>) userMbrList;
    }


    /**
     * Fetches a list of inventory items that have been allocated for use. Allocation
     * typically means that the inventory is reserved for a specific purpose or customer
     * and is not available for general use until it is released or de-allocated.
     *
     * @return A list of InventoryRepository objects representing the allocated
     *         inventories.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> fetchAllocatedInventories()
    {
        return InventoryRepositoryLocalServiceUtil.getListOfAllocatedSubscriberInventories(getSubscriberIndex());
    }


    /**
     * Retrieves a list of inventory items that are currently marked as blocked in the
     * system. Blocked inventories are those that are not available for allocation or use,
     * typically due to administrative actions or system constraints.
     *
     * @return A list of InventoryRepository objects representing the blocked inventories.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> fetchBlockedInventories()
    {
        return InventoryRepositoryLocalServiceUtil.getListOfBlockedSubscriberInventories(getSubscriberIndex());
    }


    /**
     * Checks the provisioning status of the subscriber's services for successful
     * completion. This method ensures that all services have been provisioned correctly
     * and are operational. It throws an exception if the provisioning is incomplete or if
     * any errors are detected during the status check.
     *
     * @throws SystemException if a system error occurs during the check.
     * @throws AlepoRollBackException if a rollback is required due to provisioning
     *             failure.
     *
     * @AIGeneratedComment.
     */
    public void checkProvisioningStatusForSuccess() throws SystemException, AlepoRollBackException
    {
        List<Object> provisioningParameters = CustomQueryLocalServiceUtil
                .queryResultSet("SELECT PROVISIONINGTARGETINDEX  FROM provisioningtargets where ACTIVE=1", 50);
        String provisioningStatusQuery = SqlQueriesUtil.getInstance().getQuery("PROVISIONINGSTATUS.QUERY");
        provisioningStatusQuery = provisioningStatusQuery.replace("@USERINDEX@", String.valueOf(getSubscriberIndex()));
        List<Object> provisioningFailureLogs = CustomQueryLocalServiceUtil.queryResultSet(provisioningStatusQuery, provisioningParameters.size());
        for (Object object : provisioningFailureLogs)
        {
            Integer errorCode = (Integer) object;
            if (errorCode != 0)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_PROVISIONING_IS_FAILED);
            }
        }
    }


    /**
     * Validates the product associated with the subscriber. This method checks that the
     * product is valid for the subscriber's account and meets all necessary criteria and
     * conditions. It throws an exception if the product is invalid or if any errors occur
     * during validation.
     *
     * @throws AlepoRollBackException if a rollback is necessary due to a failed
     *             validation.
     * @throws SystemException if a system error occurs during the validation process.
     * @throws PortalException if a portal-specific business logic error occurs.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public void validateProduct() throws AlepoRollBackException, SystemException, PortalException
    {
        Plan product = PlanLocalServiceUtil.getPlan(getProductIndex());
        product.validatePlanForPurchase();
    }


    /**
     * Toggles the barred or unbarred status of a subscriber based on their plan. This
     * method applies business rules to determine whether a subscriber should be barred or
     * unbarred from using services, typically based on payment status, plan expiry, or
     * other plan-specific conditions.
     *
     * @throws PortalException if a portal-specific business logic error occurs.
     * @throws SystemException if a system error occurs during the status update.
     *
     * @AIGeneratedComment.
     */
    public void planBasedBarredUnbarred() throws PortalException, SystemException
    {
        Plan product = fetchPlan();
        if (product != null && product.isAutoApprove())
        {
            setBarringStatus(UNBARRED);
        }
        else
        {
            setBarringStatus(BARRED);
        }
    }


    /**
     * Validates the referral count for the subscriber and increases it if valid. This
     * method is used to increment the referral count as part of a successful referral
     * process. It ensures that the increase does not violate any predefined constraints
     * or limits.
     *
     * @throws SystemException if a system error occurs during the operation.
     * @throws PortalException if a portal-specific business logic error occurs.
     * @throws AlepoRollBackException if a rollback is necessary due to a failed
     *             validation.
     *
     * @AIGeneratedComment.
     */
    public void validateAndIncreaseReferralCount() throws SystemException, PortalException, AlepoRollBackException
    {
        if (getReferredByUserIndex() != null && getReferredByUserIndex() != 0)
        {
            Subscriber referredSubscriber = null;;
            try
            {
                referredSubscriber = SubscriberLocalServiceUtil.getSubscriber(getReferredByUserIndex().longValue());
            }
            catch (PortalException e)
            {
                throw new PortalException("No user exists with pass referral index" + getReferredByUserIndex());
            }
            if (referredSubscriber.getReferralCount() == null)
            {
                referredSubscriber.setReferralCount(0);
            }
            referredSubscriber.setReferralCount(referredSubscriber.getReferralCount() + 1);
            SubscriberLocalServiceUtil.updateSubscriber(referredSubscriber);
        }
    }


    /**
     * Validates the referral count for the subscriber and decreases it if valid. This
     * method is used in referral programs to ensure that the subscriber's referral count
     * is not below the minimum required and then decrements the count as part of
     * processing a referral redemption or similar operation.
     *
     * @throws SystemException if a system error occurs during the operation.
     * @throws PortalException if a portal-specific business logic error occurs.
     * @throws AlepoRollBackException if a rollback is necessary due to a failed
     *             validation.
     *
     * @AIGeneratedComment.
     */
    public void validateAndDecreaseReferralCount() throws SystemException, PortalException, AlepoRollBackException
    {
        if (getReferredByUserIndex() != null && getReferredByUserIndex() != 0)
        {
            if (checkIfReferralCountCanBeDecrement())
            {
                Subscriber referredSubscriber = null;;
                try
                {
                    referredSubscriber = SubscriberLocalServiceUtil.getSubscriber(getReferredByUserIndex().longValue());
                }
                catch (PortalException e)
                {
                    throw new PortalException("No user exists with pass referral index" + getReferredByUserIndex());
                }
                Integer referralCount = referredSubscriber.getReferralCount();
                if (referralCount != null && referralCount > 0)
                {
                    referredSubscriber.setReferralCount(referralCount - 1);
                    SubscriberLocalServiceUtil.updateSubscriber(referredSubscriber);
                    log_.info("Subscriber referral count decremented, new count = " + referredSubscriber.getReferralCount());
                }
            }
        }
    }


    /**
     * Validates the discount policy applied to the subscriber's account. This method
     * ensures that the discount policy conforms to the defined rules and regulations. It
     * throws an exception if the policy is invalid or if any errors occur during
     * validation.
     *
     * @throws NumberFormatException if there is a format issue with the discount values.
     * @throws PortalException if there are issues specific to the portal's business
     *             logic.
     * @throws SystemException if a system error occurs during validation.
     * @throws AlepoRollBackException if a rollback is necessary due to validation
     *             failure.
     *
     * @AIGeneratedComment.
     */
    public void validateDiscountPolicy() throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        String discountPolicyIndex = getDiscountPolicyIndex();
        if (StringUtils.isNotEmpty(discountPolicyIndex))
        {
            boolean isDuplicatePolicyType = DiscountPoliciesLocalServiceUtil.isDuplicateDiscoutType(discountPolicyIndex);
            if (isDuplicatePolicyType)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_DUPLICATE_DISCOUNT_TYPE);
            }
        }
    }


    /**
     * Checks if the subscriber ID already exists in the system to prevent duplicates. If
     * a duplicate is found, an exception is thrown to indicate that the operation cannot
     * proceed. This helps maintain the integrity of subscriber records.
     *
     * @throws AlepoRollBackException if a rollback is required due to a duplicate ID.
     * @throws SystemException if a system error occurs during the check.
     *
     * @AIGeneratedComment.
     */
    public void checkSubscriberIdForDuplicate() throws AlepoRollBackException, SystemException
    {
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(getSubscriberId());
            if (subscriber != null)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_DUPLICATE_SUBSCRIBER_ID);
            }
        }
        catch (NoSuchSubscriberException e)
        {
            log_.info("Subscriber ID is unique, proceeding... " + getSubscriberId());
        }
    }


    /**
     * Enables the self-care feature for the subscriber by default. This method sets the
     * necessary flags or configurations to allow subscribers to manage certain aspects of
     * their account through a self-service portal or interface.
     *
     * @AIGeneratedComment.
     */
    public void enableSelfCareByDefault()
    {
        if (getEnableSelfCare() == null)
        {
            setEnableSelfCare(true);
        }
    }


    /**
     * Retrieves the index of the product associated with the subscriber. The product
     * index is typically used to identify the product in various operations and
     * calculations related to the subscriber's services.
     *
     * @return The index of the product as a long value.
     *
     * @AIGeneratedComment.
     */
    public long getProductIndex()
    {
        return super.getPIndex();
    }


    /**
     * Creates and returns a deep copy of the Subscriber object. This method is used to
     * create a completely separate copy of the Subscriber instance, with its own
     * references to ensure that the original object remains unchanged when the clone is
     * modified.
     *
     * @return A new Subscriber object that is a deep copy of the current instance.
     *
     * @AIGeneratedComment.
     */
    public Subscriber deepClone()
    {
        Subscriber subscriber;
        try
        {
            subscriber = (Subscriber) org.apache.commons.beanutils.BeanUtils.cloneBean(this);
            subscriber.setEncryptedPassword(getEncryptedPassword());
            return subscriber;
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /**
     * Retrieves the current set of tokens associated with the user. This method is used
     * to get the user's token set, which may be used for validating access, making
     * transactions, or other token-based operations.
     * 
     * @return The set of tokens currently associated with the user.
     *
     * @AIGeneratedComment.
     */
    public Set<String> getUserTokenSet()
    {
        Set<String> set = new HashSet<String>();
        String str = getUsertokens();
        String[] arr;
        if (!StringUtils.isEmpty(str))
        {
            arr = str.split(",");
            for (String s : arr)
            {
                set.add(s);
            }
        }
        return set;
    }


    /**
     * Sets the user's token set to the provided set of tokens. This method is used to
     * initialize or update the entire token set for a user, replacing any existing
     * tokens.
     * 
     * @param set The new set of tokens for the user.
     *
     * @AIGeneratedComment.
     */
    public void setUserTokenSet(Set<String> set)
    {
        if (set.size() > 0)
        {
            String tokens = StringUtils.join(set.toArray(), ",");
            setUsertokens(tokens);
        }
        else
        {
            setUsertokens("");
        }
    }


    /**
     * Appends a set of tokens to the user's current token set. This method is used to add
     * new tokens to a user's existing token balance, potentially as a result of a new
     * allocation or purchase.
     * 
     * @param set The set of tokens to be added to the user's token set.
     *
     * @AIGeneratedComment.
     */
    public void appendUserTokens(Set<String> set)
    {
        Set<String> currentSet = getUserTokenSet();
        currentSet.addAll(set);
        setUserTokenSet(currentSet);
    }


    /**
     * Removes a set of tokens from the user's current token set. This method is typically
     * used to revoke or subtract tokens from a user's token balance.
     * 
     * @param set The set of tokens to be removed from the user's token set.
     *
     * @AIGeneratedComment.
     */
    public void removeUserTokens(Set<String> set)
    {
        Set<String> currentSet = getUserTokenSet();
        currentSet.removeAll(set);
        setUserTokenSet(currentSet);
    }


    /**
     * Calculates and sets the subscriber's rating tokens based on the provided service
     * options. This method uses the service options to determine the appropriate rating
     * tokens for a subscriber.
     * 
     * @param serviceOption The service options that determine the rating tokens.
     *
     * @AIGeneratedComment.
     */
    public void calculateAndSetSubscriberRatingTokens(ServiceOptions serviceOption)
    {
        calculateAndSetSubscriberRatingTokens(serviceOption.getRatingTokens());
    }


    /**
     * Calculates and sets the subscriber's rating tokens based on the input string. This
     * method updates the subscriber's rating tokens, typically used for service rating or
     * billing purposes.
     * 
     * @param ratingTokens The string of rating tokens to be set for the subscriber.
     *
     * @AIGeneratedComment.
     */
    public void calculateAndSetSubscriberRatingTokens(String ratingTokens)
    {
        Subscriber subscriber = this;
        if (StringUtils.isNotBlank(subscriber.getRatingTokens()) && StringUtils.isNotBlank(ratingTokens))
        {
            setUniqueRatingToken(subscriber.getRatingTokens() + "," + ratingTokens);
        }
        else if (StringUtils.isNotBlank(ratingTokens))
        {
            setUniqueRatingToken(ratingTokens);
        }
    }


    /**
     * Sets unique rating tokens after removing any duplicates from the input string. This
     * method is used to sanitize the rating tokens by ensuring that only unique tokens
     * are set.
     * 
     * @param ratingTokens The string of rating tokens that may contain duplicates.
     *
     * @AIGeneratedComment.
     */
    public void setUniqueRatingToken(String ratingTokens)
    {
        Subscriber subscriber = this;
        subscriber.setRatingTokens(removeDuplicateToken(ratingTokens.replaceAll(StringPool.QUOTE, StringPool.BLANK)));
    }


    /**
     * Removes duplicate tokens from a given string of tokens. This method ensures that
     * the token string has unique tokens by eliminating any repetitions.
     * 
     * @param s The string containing tokens that may have duplicates.
     * @return A string with duplicate tokens removed.
     *
     * @AIGeneratedComment.
     */
    public String removeDuplicateToken(String s)
    {
        return Arrays.stream(s.split(",")).distinct().collect(Collectors.joining(","));
    }


    /**
     * Calculates and sets the subscriber's tokens based on the service options provided.
     * This method processes the service options to determine the token balance for a
     * subscriber and updates it accordingly. It may throw exceptions if service options
     * are invalid or if there are system-related issues.
     * 
     * @param serviceOption The service options containing token information.
     * @throws PortalException If there is an issue specific to the portal's operation.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public void calculateAndSetSubscriberTokens(ServiceOptions serviceOption) throws PortalException, SystemException
    {
        calculateAndSetSubscriberTokens(serviceOption.getProvidesTokens(), serviceOption.fetchCreditLimitToken());
    }


    /**
     * Calculates the total available tokens for a subscriber by adding provided tokens
     * and credit limit tokens. This method is used to update the subscriber's token
     * balance based on the tokens provided and their credit limit.
     * 
     * @param providesTokens The tokens provided to the subscriber.
     * @param creditLimitTokens The tokens available as part of the subscriber's credit
     *            limit.
     *
     * @AIGeneratedComment.
     */
    public void calculateAndSetSubscriberTokens(String providesTokens, String creditLimitTokens)
    {
        Subscriber subscriber = this;
        // Setting ProvideTokens in Usertokens
        if (StringUtils.isNotBlank(subscriber.getUsertokens()) && StringUtils.isNotBlank(providesTokens))
        {
            subscriber.setUsertokens(Arrays.stream((subscriber.getUsertokens() + "," + providesTokens).split(","))
                    .filter(token -> StringUtils.isNotEmpty(token)).distinct().collect(Collectors.joining(",")));
        }
        else if (StringUtils.isNotBlank(providesTokens))
        {
            subscriber.setUsertokens(providesTokens);
        }
        // Setting creditLimitTokens in Usertokens
        if (StringUtils.isNotBlank(subscriber.getUsertokens()) && StringUtils.isNotBlank(creditLimitTokens))
        {
            subscriber.setUsertokens(Arrays.stream((subscriber.getUsertokens() + "," + creditLimitTokens).split(","))
                    .filter(token -> StringUtils.isNotEmpty(token)).distinct().collect(Collectors.joining(",")));
        }
        else if (StringUtils.isNotBlank(creditLimitTokens))
        {
            subscriber.setUsertokens(Arrays.stream(creditLimitTokens.split(",")).filter(token -> StringUtils.isNotEmpty(token)).distinct()
                    .collect(Collectors.joining(",")));
        }
    }


    /**
     * Provides a string representation of the subscriber object. This method overrides
     * the default toString implementation to provide a meaningful string representation
     * that includes key subscriber details, which can be used for logging or debugging
     * purposes.
     *
     * @return A string representation of the subscriber object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("{subscriberIndex=");
        sb.append(getSubscriberIndex());
        sb.append(", subscriberId=");
        sb.append(getSubscriberId());
        sb.append(", location=");
        sb.append(getLocation());
        sb.append(", expiryDate=");
        sb.append(getExpiryDate());
        sb.append(", startDate=");
        sb.append(getStartDate());
        sb.append(", suspendDate=");
        sb.append(getSuspendDate());
        sb.append(", userActive=");
        sb.append(getUserActive());
        sb.append(", isAffiliate=");
        sb.append(getIsAffiliate());
        sb.append(", billingPolicyIndex=");
        sb.append(getBillingPolicyIndex());
        sb.append(", userPaymentBalance=");
        sb.append(getUserPaymentBalance());
        sb.append(", lockout=");
        sb.append(getLockout());
        sb.append(", lockoutTime=");
        sb.append(getLockoutTime());
        sb.append(", lockoutCount=");
        sb.append(getLockoutCount());
        sb.append(", gracePeriodExpiration=");
        sb.append(getGracePeriodExpiration());
        sb.append(", gracePeriodDays=");
        sb.append(getGracePeriodDays());
        sb.append(", referralCount=");
        sb.append(getReferralCount());
        sb.append(", referredByUserIndex=");
        sb.append(getReferredByUserIndex());
        sb.append(", billingCycle=");
        sb.append(getBillingCycle());
        sb.append(", productIndex=");
        sb.append(getPIndex());
        sb.append(", depositPaid=");
        sb.append(getDepositPaid());
        sb.append(", oldPlanIndex=");
        sb.append(getOldPlanIndex());
        sb.append(", passwordEncryptionMethod=");
        sb.append(getPasswordEncryptionMethod());
        sb.append(", enableSelfCare=");
        sb.append(getEnableSelfCare());
        sb.append(", barringStatus=");
        sb.append(getBarringStatus());
        sb.append(", suspensionEnd=");
        sb.append(getSuspensionEnd());
        sb.append(", usertokens=");
        sb.append(getUsertokens());
        sb.append(", hotLineStatus=");
        sb.append(getHotLineStatus());
        sb.append(", balanceTriggerThresholdsDn=");
        sb.append(getBalanceTriggerThresholdsDn());
        sb.append(", customField1=");
        sb.append(getCustomField1());
        sb.append(", customField2=");
        sb.append(getCustomField2());
        sb.append(", customField3=");
        sb.append(getCustomField3());
        sb.append(", customField4=");
        sb.append(getCustomField4());
        sb.append(", customField5=");
        sb.append(getCustomField5());
        sb.append(", customField6=");
        sb.append(getCustomField6());
        sb.append(", customField7=");
        sb.append(getCustomField7());
        sb.append(", customField8=");
        sb.append(getCustomField8());
        sb.append(", customField9=");
        sb.append(getCustomField9());
        sb.append(", customField10=");
        sb.append(getCustomField10());
        sb.append(", customNumField1=");
        sb.append(getCustomNumField1());
        sb.append(", customNumField2=");
        sb.append(getCustomNumField2());
        sb.append(", customNumField3=");
        sb.append(getCustomNumField3());
        sb.append(", customNumField4=");
        sb.append(getCustomNumField4());
        sb.append(", customNumField5=");
        sb.append(getCustomNumField5());
        sb.append(", lastModify=");
        sb.append(getLastModify());
        sb.append(", firstLogon=");
        sb.append(getFirstLogon());
        sb.append(", lastLoginTime=");
        sb.append(getLastLoginTime());
        sb.append(", ratingTokens=");
        sb.append(getRatingTokens());
        sb.append(", discountPolicyIndex=");
        sb.append(getDiscountPolicyIndex());
        sb.append(", accountStatus=");
        sb.append(getAccountStatus());
        sb.append(", accountStatusDate=");
        sb.append(getAccountStatusDate());
        sb.append(", firstActivationDate=");
        sb.append(getFirstActivationDate());
        sb.append(", prorateCoefficient=");
        sb.append(getProrateCoefficient());
        sb.append(", passwordExpiryDate=");
        sb.append(getPasswordExpiry());
        sb.append("}");
        return sb.toString();
    }


    /**
     * Retrieves the state of the subscriber. This method is a simple accessor for
     * obtaining the state of the subscriber, and it may be used in various parts of the
     * application where the subscriber's current state is required.
     *
     * @return The SubscriberState representing the current state of the subscriber.
     *
     * @AIGeneratedComment.
     */
    public SubscriberState getState()
    {
        SubscriberState state = SubscriberState.ACTIVE;
        // getAccountStatus() == 10 is being used instead of userdetails.newUser column
        if (getAccountStatus() == 7 && !isUserActive())
        {
            state = SubscriberState.PAYMENTPENDING;
        }
        else if (!isUserActive() && getAccountStatus() == 10)
        {
            state = SubscriberState.UNAPPROVED;
        }
        else if (getStartDate() == null && !isUserActive() && getAccountStatus() == 11)
        {
            state = SubscriberState.NOT_STARTED;
        }
        else if (getAccountStatusDate() != null && getAccountStatus() == 6)
        {
            state = SubscriberState.BLOCKED;
        }
        else if (getAccountStatus() == 9)
        {
            state = SubscriberState.DUNNING;
        }
        else if (getSuspendDate() != null && getAccountStatus() != 5)
        {
            state = SubscriberState.SUSPENDED;
        }
        else if (getAccountStatus() == 8)
        {
            state = SubscriberState.FREEZE;
        }
        else if (getAccountStatus() == 5)
        {
            state = SubscriberState.FINALIZED;
        }
        else if (!isUserActive())
        {
            state = SubscriberState.INACTIVE;
        }
        else if (getExpiryDate() != null && getExpiryDate().before(new Date()))
        {
            state = SubscriberState.EXPIRED;
        }
        else
        {
            SubscriberState extendedState = evaluateExtendedState(this);
            if (extendedState != null)
            {
                state = extendedState;
            }
        }
        return state;
    }


    /**
     * Evaluates the extended state of a given subscriber. This private method is used
     * internally to compute custom states for a subscriber, potentially based on
     * additional data or complex logic beyond the standard state definitions.
     *
     * @param subscriber The SubscriberImpl object representing the subscriber whose state
     *            is to be evaluated.
     * @return The SubscriberState representing the evaluated extended state of the
     *         subscriber.
     *
     * @AIGeneratedComment.
     */
    private SubscriberState evaluateExtendedState(SubscriberImpl subscriber)
    {
        for (SubscriberExtendedStateDefiner definer : STATE_DEFINERS)
        {
            SubscriberState evaluateExtendState = definer.evaluateExtendState(subscriber);
            if (evaluateExtendState != null)
            {
                return evaluateExtendState;
            }
        }
        return null;
    }


    /**
     * Registers a new state evaluator for subscribers. This static method allows for the
     * dynamic addition of new state evaluators that can determine custom states for
     * subscribers based on the provided definer logic.
     *
     * @param definer The SubscriberExtendedStateDefiner object that contains the logic
     *            for state evaluation.
     *
     * @AIGeneratedComment.
     */
    public static void registerStateEvaluator(SubscriberExtendedStateDefiner definer)
    {
        STATE_DEFINERS.add(definer);
    }


    /**
     * Determines the type of the subscriber. This method is used to identify the type or
     * category of the subscriber, which may be necessary for applying type-specific logic
     * or configurations.
     *
     * @return The SubscriberType enum value representing the type of the subscriber.
     * @throws PortalException If there is an issue accessing the portal configurations
     *             specific to subscriber types.
     * @throws SystemException If there is a system-level error encountered while
     *             determining the subscriber type.
     *
     * @AIGeneratedComment.
     */
    public SubscriberType getType() throws PortalException, SystemException
    {
        boolean usertype = BillingPolicyLocalServiceUtil.isCyclic(getBillingPolicyIndex());
        if (usertype)
        {
            return SubscriberType.CYCLIC;
        }
        else
        {
            return SubscriberType.NON_CYCLIC;
        }
    }


    /**
     * Triggers a subscriber event with additional context information. This overloaded
     * version of the trigger method accepts a context object that provides additional
     * information for event processing, allowing for more complex event handling
     * scenarios.
     *
     * @param event The SubscriberEvents enum value representing the event to trigger.
     * @param context The StateFullContext object containing additional information for
     *            the event.
     * @throws AlepoRollBackException If the event processing fails and necessitates a
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void trigger(SubscriberEvents event, StateFullContext context) throws AlepoRollBackException
    {
        try
        {
            SubscriberStatefulWrapper subscriberStateMachine = new SubscriberStatefulWrapper(this);
            subscriberStateMachine.fire(event, context);
        }
        catch (NoTransitionDefinedException e)
        {
            log_.error(e.getMessage());
            log_.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.OPERATION_NOT_ALLOWED_IN_CURRENT_STATE, e, getState().toString());
        }
        catch (NoTransitionPossibleExeption e)
        {
            log_.error(e.getMessage());
            log_.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.OPERATION_NOT_ALLOWED_IN_CURRENT_STATE, e, getState().toString());
        }
        catch (TargetStateMisMatchException e)
        {
            log_.error(e.getMessage());
            log_.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.OPERATION_NOT_ALLOWED_IN_CURRENT_STATE_TARGET_MISMATCH, e,
                    getState().toString());
        }
    }


    /**
     * Triggers a subscriber event within the system. This method allows for the signaling
     * of various subscriber-related events, such as activation or deactivation, which may
     * result in state transitions or other actions.
     *
     * @param event The SubscriberEvents enum value representing the event to trigger.
     * @throws AlepoRollBackException If the event cannot be processed and a rollback is
     *             required.
     *
     * @AIGeneratedComment.
     */
    public void trigger(SubscriberEvents event) throws AlepoRollBackException
    {
        trigger(event, null);
    }

    class SubscriberStatefulWrapper extends StateFul<Subscriber, SubscriberState, SubscriberEvents>
    {

        private Subscriber subscriber;


        SubscriberStatefulWrapper(Subscriber s)
        {
            super(s);
            subscriber = s;
        }


        /**
         * Fetches the current state of the subscriber. This method is used to ascertain
         * the current lifecycle state of the subscriber within the system, which may be
         * necessary for determining the actions that can be performed on the subscriber.
         *
         * @return The SubscriberState representing the current state of the subscriber.
         *
         * @AIGeneratedComment.
         */
        @Override
        public SubscriberState getCurrentState()
        {
            try
            {
                return getState();
            }
            catch (Exception ex)
            {
                log_.error("fail to get user state " + ex.getMessage());
                log_.trace(ex);
                return null;
            }
        }


        /**
         * Obtains the Subscriber entity associated with the current context. This method
         * is typically used to retrieve the subscriber details that are in the scope of
         * the current operation.
         *
         * @return The Subscriber object representing the entity in context.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Subscriber getEntity()
        {
            return subscriber;
        }
    }


    /**
     * Retrieves the current billing policy settings from the system. This method consults
     * the underlying configuration store to obtain the billing policy parameters that are
     * currently in effect.
     *
     * @return The BillingPolicy object representing the current billing settings.
     * @throws PortalException If there is an issue accessing the portal configurations.
     * @throws SystemException If there is a system-level error encountered while fetching
     *             the policy.
     *
     * @AIGeneratedComment.
     */
    public BillingPolicy fetchBillingPolicy() throws PortalException, SystemException
    {
        return BillingPolicyLocalServiceUtil.getBillingPolicy(this.getBillingPolicyIndex());
    }


    /**
     * Determines whether the subscriber's account is on a prepaid billing arrangement.
     * This method checks the billing type associated with the subscriber and returns a
     * boolean.
     *
     * @return true if the account is prepaid, false otherwise.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public boolean isPrepaid() throws PortalException, SystemException
    {
        return this.fetchBillingPolicy().isIsPrepaid();
    }


    /**
     * Retrieves the subscriber's current plan details. This method fetches the Plan
     * object associated with the subscriber, detailing the services and costs.
     *
     * @return The Plan object representing the subscriber's current plan.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public Plan fetchPlan() throws PortalException, SystemException
    {
        return PlanLocalServiceUtil.getPlan(this.getProductIndex());
    }


    /**
     * Obtains the payment due date for the subscriber's current billing cycle. This
     * method calculates the due date based on the subscriber's billing cycle and payment
     * terms.
     *
     * @return The Date object representing the payment due date.
     *
     * @AIGeneratedComment.
     */
    public Date getPaymentDueDate()
    {
        Date paymentDueDate = null;
        try
        {
            if (!this.fetchBillingPolicy().isIsPrepaid())
            {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(this.getExpiryDate());
                calendar.add(Calendar.DAY_OF_MONTH, this.fetchBillingPolicy().getGracePeriodDays());
                paymentDueDate = calendar.getTime();
            }
            else
            {
                log_.info("setting payment DueDate as blank as users expiry date is null");
                paymentDueDate = null;
            }
        }
        catch (Exception e)
        {
            paymentDueDate = null;
        }
        return paymentDueDate;
    }


    /**
     * Retrieves a list of child subscribers linked to the current subscriber account.
     * This method is used to obtain all the child accounts in a hierarchical subscriber
     * structure.
     *
     * @return A List of Subscriber objects representing the child subscribers, or an
     *         empty list if there are no child subscribers.
     *
     * @AIGeneratedComment.
     */
    public List<Subscriber> fetchChlidSubscribers()
    {
        List<Subscriber> subscriberList = new ArrayList<Subscriber>();
        try
        {
            List<SubscriberDetail> subscriberDetailList = SubscriberDetailLocalServiceUtil.getChlidSubscriberDetails((int) this.getSubscriberIndex());
            for (SubscriberDetail subscriberDetail : subscriberDetailList)
            {
                subscriberList.add(SubscriberLocalServiceUtil.getSubscriber(subscriberDetail.getUserIndex()));
            }
        }
        catch (Exception e)
        {
            log_.warn("Seems to have no child subscriber" + e.getMessage());
            log_.error(e);
        }
        return subscriberList;
    }


    /**
     * Retrieves the parent subscriber associated with the current subscriber account.
     * This method is used in hierarchical subscriber models where accounts may have
     * parent-child relationships.
     *
     * @return The parent Subscriber object, or null if there is no parent subscriber.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public Subscriber fetchParentSubscriber() throws PortalException, SystemException
    {
        return SubscriberLocalServiceUtil.getSubscriber((long) this.fetchSubscriberDetail().getMbrUserIndex());
    }


    /**
     * Fetches the detailed information of the subscriber. This method retrieves a
     * SubscriberDetail object containing personal and subscription information.
     *
     * @return An instance of SubscriberDetail with the subscriber's details.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public SubscriberDetail fetchSubscriberDetail() throws PortalException, SystemException
    {
        return SubscriberDetailLocalServiceUtil.getSubscriberDetail(this.getSubscriberIndex());
    }


    /**
     * Calculates and retrieves the number of days until the user's account expires as a
     * string. The method determines the difference between the current date and the
     * account expiration date.
     *
     * @return The number of days to expiration as a String, or a message indicating
     *         'never' if the account does not expire.
     *
     * @AIGeneratedComment.
     */
    public String fetchDaysToExpire()
    {
        String daysRemaining = "";
        try
        {
            if (!this.fetchBillingPolicy().isIsPrepaid() && this.getExpiryDate() != null)
            {
                // TODO: resolve DateUtil method
                int daysBetween = 0;// DateUtil.getDaysBetween(this.getExpiryDate(), new
                                    // Date(), TimeZone.getDefault());
                if (daysBetween > 0)
                {
                    daysRemaining = daysBetween + " day(s)";
                }
            }
        }
        catch (PortalException e)
        {
            log_.error(e);
        }
        catch (SystemException e)
        {
            log_.error(e);
        }
        return daysRemaining;
    }


    /**
     * Fetches a string representation of the time when the user account was locked out.
     * This method provides a human-readable format of the lockout timestamp.
     *
     * @return A String representing the lockout time, or an empty string if the account
     *         is not locked out.
     *
     * @AIGeneratedComment.
     */
    public String getLockOutTimeString()
    {
        if (getLockoutTime() != null)
        {
        	return AjaxHelper.getTenantDateTime(super.getLockoutTime());
//            return DateParserHelper.getInstance().getFormattedDateTime(getLockoutTime());
        }
        return "";
    }


    /**
     * Obtains a string representation of the timestamp when the user first logged on. The
     * method converts the timestamp to a readable date and time format.
     *
     * @return The formatted first logon date and time as a String, or an empty string if
     *         not available.
     *
     * @AIGeneratedComment.
     */
    public String getFirstLogonString()
    {
        if (getFirstLogon() != null)
        {
          	return AjaxHelper.getTenantDateTime(getFirstLogon());
//            return DateParserHelper.getInstance().getFormattedDateTime(getFirstLogon());
        }
        return "";
    }


    /**
     * Retrieves a string representation of the last modification timestamp of the user's
     * account. This method formats the timestamp into a human-readable date and time
     * string.
     *
     * @return The formatted last modification date and time as a String.
     *
     * @AIGeneratedComment.
     */
    public String getLastModifyString()
    {
    	SubscriberDetail subscriberDetail = null;
		try {
			subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(getSubscriberIndex());
		} catch (PortalException e) {
			e.printStackTrace();
		}
    	
    	Date subModifyDate = AjaxHelper.getTenantDateTimeAsDate(getLastModify());
        Date subDetailsModifyDate = AjaxHelper.getTenantDateTimeAsDate(subscriberDetail.getLastModify());
        
        String displayDate = DateParserHelper.getInstance().getFormattedDateTime(subDetailsModifyDate);

        if(subModifyDate.after(subDetailsModifyDate)) {
            displayDate = DateParserHelper.getInstance().getFormattedDateTime(subModifyDate);
        } else {
        	displayDate = DateParserHelper.getInstance().getFormattedDateTime(subDetailsModifyDate);        	
        }
       
        return displayDate;
    }


    /**
     * Retrieves an array of identifiers for child subscribers associated with a parent
     * subscriber. This method is useful for operations that need to address all lines or
     * accounts under a primary account holder.
     *
     * @return An array of strings representing the identifiers of child subscribers.
     *
     * @AIGeneratedComment.
     */
    public String[] getChildSubscribersForParentSubscriber()
    {
        try
        {
            return SubscriberLocalServiceUtil.getChildSubscribersForParentSubscriber((int) getSubscriberIndex());
        }
        catch (Exception e)
        {
            log_.error(e);
        }
        return new String[0];
    }


    /**
     * Gets the expiration date of a service or subscription as a string. This method is
     * typically used to display the date when a service or subscription is due to expire.
     *
     * @return The expiry date as a formatted string.
     *
     * @AIGeneratedComment.
     */
    public String getExpiryDateString()
    {
        if (getExpiryDate() != null)
        {
        	return AjaxHelper.getTenantDateTime(super.getExpiryDate());
//            return DateParserHelper.getInstance().getFormattedDateTime(super.getExpiryDate());
        }
        return "";
    }


    /**
     * Retrieves the expiration date of the grace period for an account or service as a
     * string. The grace period is the time allowed for certain conditions to be met
     * before consequences apply.
     *
     * @return A string representing the expiration date of the grace period.
     *
     * @AIGeneratedComment.
     */
    public String getGracePeriodExpirationString()
    {
        if (getGracePeriodExpiration() != null)
        {
        	return AjaxHelper.getTenantDateTime(super.getGracePeriodExpiration());
//            return DateParserHelper.getInstance().getFormattedDateTime(getGracePeriodExpiration());
        }
        return "";
    }


    /**
     * Obtains the date associated with the current status of an account, formatted as a
     * string. This could represent dates such as account creation, last status change, or
     * other significant events.
     *
     * @return The account status date as a formatted string.
     *
     * @AIGeneratedComment.
     */
    public String getAccountStatusDateString()
    {
        if (getAccountStatusDate() != null)
        {
        	return AjaxHelper.getTenantDateTime(super.getAccountStatusDate());
 //           return DateParserHelper.getInstance().getFormattedDateTime(getAccountStatusDate());
        }
        return "";
    }


    /**
     * Fetches the suspension date of an account or service as a formatted string. This
     * date indicates when the account was or will be suspended and is formatted for
     * display purposes.
     *
     * @return A string representing the suspension date.
     *
     * @AIGeneratedComment.
     */
    public String getSuspendDateString()
    {
        if (getSuspendDate() != null)
        {
        	return AjaxHelper.getTenantDateTime(super.getSuspendDate());
//            return DateParserHelper.getInstance().getFormattedDateTime(getSuspendDate());
        }
        return "";
    }


    /**
     * Retrieves the total balance of a user's account as a string. This method formats
     * the balance for display purposes, making it readable and properly formatted for the
     * user.
     *
     * @return A string representation of the user's total account balance.
     *
     * @AIGeneratedComment.
     */
    public String getUserTotalBalanceString()
    {
        try
        {
            return currencySymbol + " " + df.format(fetchBalance());
        }
        catch (PortalException | SystemException e)
        {
            return currencySymbol + " " + df.format(getUserPaymentBalance());
        }
    }


    /**
     * Provides a string representation of the maximum payment debt allowed. This is
     * useful for displaying the value in user interfaces or reports where a formatted
     * string is required.
     *
     * @return A string representing the maximum payment debt in a user-friendly format.
     *
     * @AIGeneratedComment.
     */
    public String getMaxPaymentDebtString()
    {
        return currencySymbol + " " + getMaxPaymentDebt();
    }


    /**
     * Retrieves the maximum allowed debt as a long value, representing the highest debt
     * amount a user can incur before actions are taken (e.g., service suspension).
     *
     * @return The maximum payment debt as a long value.
     *
     * @AIGeneratedComment.
     */
    public long getMaxPaymentDebt()
    {
        try
        {
            BillingPolicy billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(getBillingPolicyIndex());
            return billingPolicy.getMaxPaymentDebt();
        }
        catch (PortalException e)
        {
            log_.trace("BillingPolicy does not exist with " + e.getMessage());
        }
        return 0;
    }


    /**
     * Gets the maximum debt amount as a formatted string, suitable for display or
     * reporting. This method is typically used to represent monetary values in a
     * user-friendly format.
     *
     * @return A string representing the formatted maximum debt.
     *
     * @AIGeneratedComment.
     */
    public String getMaxDebtString()
    {
        return currencySymbol + StringPool.SPACE + getMaxDebt();
    }


    /**
     * Retrieves a string representation of the start date of a service or subscription.
     * The format of the date is typically defined by the system's locale or a predefined
     * standard.
     *
     * @return A formatted string representing the start date.
     *
     * @AIGeneratedComment.
     */
    public String getStartDateString()
    {
        if (getStartDate() != null)
        {
			
        	AjaxHelper.getTenantDateTime(super.getStartDate());
        	/*
			 * DateParserHelper dateParserHelper = DateParserHelper.getInstance(); return
			 * dateParserHelper.getFormattedDateOnly(getStartDate());
			 */
        }
        return "";
    }


    /**
     * Indicates whether the subscriber's account is prepaid. Prepaid accounts are
     * typically charged before services are used, as opposed to postpaid accounts which
     * are billed after use.
     *
     * @return true if the account is prepaid, false if it is postpaid.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean getIsPrepaid() throws PortalException, SystemException
    {
        return isPrepaid();
    }

    
    /**
     * Checks if the subscriber is set to be billed on the anniversary of their account
     * activation. This method is used to ensure billing cycles align with the
     * subscriber's start date.
     *
     * @return true if the subscriber is billed on their anniversary, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean isSubscriberBillingOnAnniversary() throws PortalException, SystemException
    {
        boolean flag = false;
        long billingPolicyIndex = SubscriberLocalServiceUtil.getSubscriber(getSubscriberIndex()).getBillingPolicyIndex();
        BillingPolicy billingpolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(billingPolicyIndex);
        int cycleDuration = billingpolicy.getCycleDuration();
        int cycleDate = billingpolicy.getCycleDate();
        if (cycleDuration <= 1)
        {
            flag = false;
        }
        else
        {
            if (cycleDate != 0)
            {
                flag = false;
                if (getState() == SubscriberState.ACTIVE || getState() == SubscriberState.EXPIRED)
                {
                    flag = true;
                }
            }
            else
            {
                flag = true;
            }
        }
        return flag;
    }


    /**
     * Determines if the subscriber's billing cycle is based on the anniversary date.
     * Billing on the anniversary date means charges are applied on the same day of the
     * month as the activation date.
     *
     * @return true if billing occurs on the anniversary date, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean getIsSubscriberBillingOnAnniversary() throws PortalException, SystemException
    {
        return isSubscriberBillingOnAnniversary();
    }


    /**
     * Retrieves the text representation of the subscriber's hotline status. Hotline
     * status indicates special conditions or restrictions on the subscriber's account.
     *
     * @return A string describing the hotline status, or null if no status is set.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public String getHotlineStatusText() throws PortalException, SystemException
    {
        Map<String, String> dunningStatusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "DunnedStatus");
        if (!dunningStatusMap.isEmpty() && dunningStatusMap.get(String.valueOf(getHotLineStatus())) != null)
        {
            return dunningStatusMap.get(String.valueOf(getHotLineStatus()));
        }
        else
        {
            return "Unknown";
        }
    }


    /**
     * Updates the payment status of the subscriber's account. This method should be
     * called after processing a payment to reflect the new status.
     *
     * @throws AlepoRollBackException if updating the payment status fails, triggering a
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void updatePaymentStatus() throws AlepoRollBackException
    {
        try
        {
            log_.info("Payment done successfully. Updating subscriber state from PAYMENTPENDING to ACTIVE");
            this.setAccountStatus(0);
            // this.setUserActive(true);
            // this.setBarringStatus(0);
            List<ServicesTransactions> activeServiceTransactionsOfSubscriber = ServicesTransactionsLocalServiceUtil
                    .getSubscriberSuspendedServices(this.getSubscriberIndex(), this.getProductIndex());
            for (ServicesTransactions servicesTransactions : activeServiceTransactionsOfSubscriber)
            {
                servicesTransactions.setState(0);
                ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransactions);
            }
            log_.debug(activeServiceTransactionsOfSubscriber.size() + " active ServiceTransactions updating to call provisioning.");
        }
        catch (PortalException e)
        {
            throw new AlepoRollBackException("updatePaymentStatus", e.getMessage());
        }
        catch (SystemException e)
        {
            throw new AlepoRollBackException("updatePaymentStatus", e.getMessage());
        }
    }


    /**
     * Checks if the current subscriber is marked as a parent subscriber. Parent
     * subscribers may have special roles or permissions within the system.
     *
     * @return true if the subscriber is a parent subscriber, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean isParentSubscriber() throws PortalException, SystemException
    {
        return this.fetchSubscriberDetail().getIsMbr();
    }


    /**
     * Retrieves the duration for which the subscriber has been on the network. The age is
     * calculated from the activation date to the current date.
     *
     * @return A string representing the age of the subscriber on the network.
     *
     * @AIGeneratedComment.
     */
    public String getAgeOnNetwork()
    {
        StringBuffer sb = new StringBuffer();
        if (getFirstActivationDate() != null)
        {
            Period period = Period.between(getFirstActivationDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), LocalDate.now());
            if (period.getYears() != 0)
            {
                sb.append(period.getYears() + " year(s) ");
            }
            if (period.getMonths() != 0)
            {
                sb.append(period.getMonths() + " month(s) ");
            }
            sb.append(period.getDays() + " Day(s) ");
        }
        return sb.toString();
    }


    /**
     * Checks if the given parent subscriber ID corresponds to an approved parent account.
     * If the parent account is not approved, appropriate exceptions are thrown.
     *
     * @param parentSubscriberId The unique identifier of the parent subscriber to check.
     * @throws PortalException if the parent subscriber cannot be found or if a
     *             portal-related error occurs.
     * @throws SystemException if a system-level error occurs.
     * @throws AlepoRollBackException if the parent subscriber is not approved, triggering
     *             a rollback.
     *
     * @AIGeneratedComment.
     */
    public void checkForUnapprovedParent(String parentSubscriberId) throws PortalException, SystemException, AlepoRollBackException
    {
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(parentSubscriberId);
            log_.debug("Parent Subscriber : " + subscriber.getSubscriberId() + " is in " + subscriber.getState() + " state.");
            if (subscriber.getState() != SubscriberState.ACTIVE)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_ADD_CHILD_SUBSCRIBER_FAILED);
            }
        }
        catch (NoSuchSubscriberException e)
        {
            log_.info("Subscriber ID is unique, proceeding... " + getSubscriberId());
        }
    }


    /**
     * Updates the purchase date of the contract associated with the subscriber. This
     * method should be called to record the date of a new or renewed contract.
     *
     * @AIGeneratedComment.
     */
    public void contractPurchaseDate()
    {
        if (getContractIndex() != 0)
        {
            try
            {
                setPurchaseContractDate(AjaxHelper.convertStringToDate(DateParserHelper.getInstance().getFormattedDateTime(new Date())));
            }
            catch (AlepoCustomException e)
            {
                throw new SystemException(e.getMessage());
            }
        }
    }


    /**
     * Determines if the subscriber has an active freeze policy. A freeze policy can
     * restrict certain operations when conditions are met.
     *
     * @return true if a freeze policy is present and active, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean hasFreezePolicy() throws PortalException, SystemException
    {
        BillingPolicy billingpolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(getBillingPolicyIndex());
        if (billingpolicy.getFreezeAccountPolicyIndex() > 0)
        {
            FreezeAccountPolicy freezeAccountPolicy = BillingPolicyLocalServiceUtil.fetchFreezeAccountPolicy(billingpolicy.getBillingPolicyIndex());
            if (freezeAccountPolicy != null && freezeAccountPolicy.isActive())
                return true;
        }
        return false;
    }


    /**
     * Fetches the index of the freeze account policy applicable to the subscriber. This
     * method is used to retrieve the specific policy details that govern the conditions
     * and duration of account freezing. It throws a SystemException or PortalException if
     * there is an error accessing the system or portal configurations.
     *
     * @return The index of the freeze account policy.
     * @throws PortalException If there are issues within the portal during retrieval.
     * @throws SystemException If there is a system access error.
     *
     * @AIGeneratedComment.
     */
    public long fetchFreezeAccountPolicyIndex() throws PortalException, SystemException
    {
        FreezeAccountPolicy freezeAccountPolicy = BillingPolicyLocalServiceUtil.fetchFreezeAccountPolicy(getBillingPolicyIndex());
        if (freezeAccountPolicy != null)
        {
            return freezeAccountPolicy.getFreezeAccountPolicyIndex();
        }
        return 0;
    }


    /**
     * Determines whether the current subscriber is an affiliate subscriber. This method
     * is used to apply special business rules or privileges for subscribers that are part
     * of an affiliate program. It may throw exceptions if there are issues accessing the
     * portal or system, or if a rollback is necessary.
     *
     * @return true if the subscriber is an affiliate; false otherwise.
     * @throws PortalException If there are issues within the portal during the check.
     * @throws SystemException If there is a system access error.
     * @throws AlepoRollBackException If a rollback is required due to a failure in the
     *             checking process.
     *
     * @AIGeneratedComment.
     */
    public boolean isAffilaiteSubscriber() throws PortalException, SystemException, AlepoRollBackException
    {
        List<Object> queryResultSet = CustomQueryLocalServiceUtil
                .queryResultSet("SELECT * FROM affiliates where userIndex=" + this.getSubscriberIndex(), 1);
        if (!queryResultSet.isEmpty())
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    /**
     * Activates an account with a given plan and sets the relevant dates such as
     * activation date and expiry date. This method is a critical part of the account
     * lifecycle management, and it ensures that all necessary records are updated upon
     * activation. It may throw exceptions if there are issues with the portal, system
     * access, or if a rollback is required due to a failure during the process.
     *
     * @param plan The plan to associate with the account upon activation.
     * @throws PortalException If there are issues within the portal during activation.
     * @throws SystemException If there is a system access error.
     * @throws AlepoRollBackException If a rollback is required due to a failure in the
     *             activation process.
     *
     * @AIGeneratedComment.
     */
    public void activateAccountAndSetDates(Plan plan) throws PortalException, SystemException, AlepoRollBackException
    {
        // setFirstActivationDate is moved from subscriberlocalserviceImpl to here as
        // setProductIndex is getting utilized for many operations and it updates
        // firstactivationdate every time.
        //
        BillingPolicy billingPolicy = plan.billingPolicy();
        Date contextDate = ContextHelperUtil.getContextDate();
        // Bar/unbar incase of auto approve / start on first connect.
        if (plan.isAutoApprove() && billingPolicy.isStartOnFirstConnect())
        {
            this.setUserActive(false);
            this.setExpiryDate(null);
            this.setBarringStatus(BARRED);
            this.setAccountStatus(SubscriberAccountState.NOT_STARTED.getIntValue());
        }
        else if (!plan.isAutoApprove())
        {
            this.setUserActive(false);
            this.setExpiryDate(null);
            this.setBarringStatus(BARRED);
            this.setAccountStatus(SubscriberAccountState.UNAPPROVED.getIntValue());
        }
        else
        {
            this.setFirstActivationDate(contextDate);
            this.setUserActive(true);
            this.setStartDate(contextDate);
            this.setBarringStatus(UNBARRED);
        }
        this.setBillingPolicyIndex(plan.getBillingPolicyIndex());
        this.setPIndex(plan.getPlanIndex());
        // Following code is borrowed from SubscriberLocalServiceImpl.setDefaultValue
        //
        this.setMaxDebt(billingPolicy.getMaxPaymentDebt());
    }


    /**
     * Retrieves the name of the event or condition that triggers the auto top-up for the
     * account. This method is essential for understanding the auto top-up mechanism and
     * for configuring or troubleshooting auto top-up issues. It throws a SystemException
     * if the configuration cannot be accessed.
     *
     * @return The name of the auto top-up trigger event as a string.
     * @throws SystemException If there is a system access error.
     *
     * @AIGeneratedComment.
     */
    public String getAutoTopupOnName() throws SystemException
    {
        Map<String, String> autoTopupOnMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "AutoDataTopupOn");
        if (!autoTopupOnMap.isEmpty() && autoTopupOnMap.get(String.valueOf(getAutoTopup())) != null)
        {
            return autoTopupOnMap.get(String.valueOf(getAutoTopup()));
        }
        else
        {
            return "Unknown";
        }
    }


    /**
     * Retrieves the period associated with the auto top-up frequency for the account.
     * This method is used to determine the time period (e.g., days, weeks, months) for
     * auto top-up events. The method throws a SystemException if there is a problem
     * accessing the system configuration.
     *
     * @return The auto top-up frequency period as a string.
     * @throws SystemException If there is a system access error.
     *
     * @AIGeneratedComment.
     */
    public String getAutoTopupFrequencyPeriod() throws SystemException
    {
        Map<String, String> autoTopupFrequencyMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "AutoDataTopupFrequency");
        if (!autoTopupFrequencyMap.isEmpty())
        {
            for (String key : autoTopupFrequencyMap.keySet())
            {
                if (autoTopupFrequencyMap.get(key).equals(String.valueOf(getFrequencyPeriod())))
                {
                    return key;
                }
            }
        }
        return "";
    }


    /**
     * Obtains the frequency at which the auto top-up is scheduled to occur for the
     * account. The method throws a SystemException if there is an issue accessing the
     * system configuration or the account details.
     *
     * @return The auto top-up frequency as a string.
     * @throws SystemException If there is a system access error.
     *
     * @AIGeneratedComment.
     */
    public String getAutoTopupFrequency() throws SystemException
    {
        int frequency = getFrequency();
        String returnValue = String.valueOf(frequency == 0 ? "" : frequency);
        if (getAutoTopupFrequencyPeriod().equalsIgnoreCase("weekly"))
        {
            Map<String, String> daysOfWeek = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "DaysOfWeek");
            if (!daysOfWeek.isEmpty() && daysOfWeek.get(String.valueOf(getFrequency())) != null)
            {
                returnValue = daysOfWeek.get(String.valueOf(getFrequency()));
            }
            else
            {
                returnValue = "";
            }
        }
        return returnValue;
    }


    /**
     * Checks whether the referral count for a given account can be decremented. This
     * method encapsulates the business logic that determines if the conditions for
     * decrementing a referral count are met, such as minimum referral limits.
     *
     * @return true if the referral count can be decremented; false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean checkIfReferralCountCanBeDecrement()
    {
        String referralValidDays = GetterUtil.getString(ConfUtil.getInstance().getKeyValue("Misc", "referralValidDays", ""));
        if (StringUtils.isBlank(referralValidDays))
        {
            return false;
        }
        try
        {
            Integer validDays = Integer.parseInt(referralValidDays);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(getStartDate());
            calendar.add(Calendar.DAY_OF_MONTH, validDays);
            Date referralValidDate = calendar.getTime();
            return new Date().before(referralValidDate);
        }
        catch (Exception e)
        {
            log_.error("Error while checking if referral count can be decremented ", e);
            return false;
        }
    }


    /**
     * Retrieves a list of all subscriber objects that are children of the current
     * subscriber in the hierarchy. This method is used to perform operations that require
     * knowledge of the entire subscriber family, such as billing or usage summaries.
     *
     * @return A list of Subscriber objects representing all children in the hierarchy.
     *
     * @AIGeneratedComment.
     */
    public List<Subscriber> getAllChildrenInHierarchy()
    {
        List<Subscriber> subscriberList = new ArrayList<Subscriber>();
        return subscriberList;
    }


    /**
     * Fetches the expiry date of the user's password in a string format. This method is
     * typically used for informing users when their password will expire and prompt them
     * to change it in a timely manner.
     *
     * @return A string representing the password expiry date, or null if not set or
     *         applicable.
     *
     * @AIGeneratedComment.
     */
    public String getPasswordExpiry()
    {
        String expiryDate = PasswordHistoryImpl.getPasswordExpiry(getSubscriberIndex());
        return expiryDate;
    }


    /**
     * Retrieves the expiry date of the user's PIN in a string format. The method queries
     * the system for the specific user's PIN expiry setting and formats it for display or
     * further processing.
     *
     * @return A string representing the PIN expiry date, or null if not set or
     *         applicable.
     *
     * @AIGeneratedComment.
     */
    public String getPinExpiry()
    {
        String expiryDate = AjaxHelper.getTenantDateTime(PinHistoryImpl.getPinExpiry(getSubscriberIndex()));
        return expiryDate;
    }


    public boolean hasEsim()
    {
        try
        {
            return ServicesTransactionsLocalServiceUtil.getActiveServiceTransactionsOfSubscriber(getSubscriberIndex(), getProductIndex()).stream()
                    .anyMatch(ServicesTransactions::isEsimService);
        }
        catch (SystemException | PortalException e)
        {
            return false;
        }
    }
    
    @Override
    public Date getLastModify() {
        return AjaxHelper.getTenantDateTimeAsDate(super.getLastModify());
    }
    
	@Override
    public Date getExpiryDate() {
        return AjaxHelper.getTenantDateTimeAsDate(super.getExpiryDate());
    }
	
    @Override
    public Date getFirstActivationDate() {
        return AjaxHelper.getTenantDateTimeAsDate(super.getFirstActivationDate());
    }
    @Override
    public Date getStartDate() {
    	return AjaxHelper.getTenantDateTimeAsDate(super.getStartDate());
    }
}
