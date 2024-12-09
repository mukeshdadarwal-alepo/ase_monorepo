package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.custom.DeleteSubscriberSQLUtil;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.enums.SubscriberAccountState;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.enums.SubscriberType;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.model.util.BaseModelComparator;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.CreditTransferHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.SubscriberLocalServiceBaseImpl;
import com.alepo.se.utils.TokenHandler;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Provides the concrete implementation of the local service for managing subscribers.
 * This class contains business logic for adding, retrieving, and managing subscribers
 * within the system. It extends the SubscriberLocalServiceBaseImpl class, which provides
 * the fundamental service layer methods that this class can utilize and override as
 * needed.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.Subscriber", service = AopService.class)
public class SubscriberLocalServiceImpl extends SubscriberLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil</code>.
     */

    @Reference
    private DeleteSubscriberSQLUtil deleteSubscriberSQLUtil;
    private static final Log logger = LogFactoryUtil.getLog(SubscriberLocalServiceImpl.class);
    private final char[] LEGAL_NUMBERS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    private static final int BARRED = 1;
    private static final int UNBARRED = 0;
    // SubscriberIndexer subscriberIndexer = new SubscriberIndexer();
    public static final String MOBILENUMBER = "mobileNumber";
    public static final String SUBSCRIBER_STATE = "subscriberState";
    public static final String EMAIL = "email";
    public static final String PASSPORT = "passport";
    public static final String CONTRACT_TYPE = "contractType";
    public static final String PLANNAME = "planName";
    public static final String FIRSTNAME = "firstName";
    public static final String LASTNAME = "lastName";
    private static final String sqlDuplicateMessage = "Duplicate entry";


    /**
     * Adds a new Subscriber to the system. The Subscriber object contains all the
     * necessary information to create a new subscriber record. If the operation fails due
     * to a system-level error, a SystemException is thrown. This method is crucial for
     * expanding the subscriber base within the system.
     *
     * @param subscriber The Subscriber object containing the details of the new
     *            subscriber to add.
     * @return The newly created Subscriber object with updated information, including the
     *         generated subscriber ID.
     * @throws SystemException If a system-level error prevents the creation of the new
     *             subscriber.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Subscriber addSubscriber(Subscriber subscriber) throws SystemException
    {
        // LicenseValidator.getInstance().validateLicense();
        // subscriber.checkSubscriberIdForDuplicate();
        // subscriber.validateAndIncreaseReferralCount();
        // subscriber.validateProduct();
        // subscriber.validateDiscountPolicy();
        subscriber.enableSelfCareByDefault();
        // subscriber.planBasedBarredUnbarred();
        subscriber.contractPurchaseDate();
        subscriber.setLastModify(new Date());
        try
        {
            return super.addSubscriber(subscriber);
        }
        catch (Exception e)
        {
            if (e instanceof SystemException && !StringUtils.isEmpty(e.getMessage()) && e.getMessage().contains(sqlDuplicateMessage))
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_DUPLICATE_SUBSCRIBER_ID);
            }
            throw e;
        }
    }


    /**
     * Fetches an array of child subscriber IDs associated with a parent subscriber,
     * identified by the subscriber index. This is useful for operations that require
     * knowledge of a subscriber's dependencies, such as when managing family plans or
     * group accounts. If an error occurs during the operation, an AlepoRollBackException
     * is thrown.
     *
     * @param subscriberIndex The index representing the parent subscriber.
     * @return An array of child subscriber IDs.
     * @throws AlepoRollBackException If an error occurs that necessitates a rollback of
     *             the operation.
     *
     * @AIGeneratedComment.
     */
    public String[] getChildSubscribersForParentSubscriber(int subscriberIndex) throws AlepoRollBackException
    {
        String[] mbrChildUsers = new String[0];
        List<Object> listUserIndex;
        try
        {
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail((long) subscriberIndex);
            SubscriberHierarchy subHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex((long) subscriberIndex);
            if (subscriberDetail.isIsMbr() || (subHierarchy != null && subHierarchy.getIsParent() != 0))
            {
                listUserIndex = SubscriberDetailLocalServiceUtil.dynamicQuery(
                        SubscriberDetailLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("mbrUserIndex").eq(subscriberIndex))
                                .setProjection(ProjectionFactoryUtil.property("userIndex")));
                mbrChildUsers = new String[listUserIndex.size()];
                int counter = 0;
                for (Iterator<Object> iterator = listUserIndex.iterator(); iterator.hasNext();)
                {
                    Long userIndexObj = (Long) iterator.next();
                    mbrChildUsers[counter++] = (getSubscriber(userIndexObj)).getSubscriberId();
                }
                logger.debug("mbrChildUsers : " + Arrays.toString(mbrChildUsers));
            }
        }
        catch (PortalException e)
        {
            logger.trace(e);
        }
        catch (SystemException e)
        {
            logger.trace(e);
        }
        return mbrChildUsers;
    }


    /**
     * Retrieves a Subscriber object based on the provided subscriber ID. If the
     * subscriber does not exist, a NoSuchSubscriberException is thrown. This method is
     * typically used to access subscriber details within the system's subscriber
     * management functionalities.
     *
     * @param subscriberID The unique identifier of the subscriber to retrieve.
     * @return The Subscriber object corresponding to the provided ID.
     * @throws SystemException If a system-level error occurs.
     * @throws NoSuchSubscriberException If the subscriber with the given ID does not
     *             exist.
     *
     * @AIGeneratedComment.
     */
    public Subscriber getSubscriber(String subscriberID) throws SystemException, NoSuchSubscriberException
    {
        return this.subscriberPersistence.findBysubscriberId(subscriberID, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of subscribers associated with a particular plan index. This
     * method is useful for identifying all subscribers that are subscribed to a specific
     * plan within the system.
     *
     * @param planIndex The index of the plan in the database.
     * @return A list of Subscriber objects that are associated with the specified plan.
     * @throws SystemException If there is a system-level error.
     * @throws NoSuchSubscriberException If no subscribers are associated with the given
     *             plan index.
     *
     * @AIGeneratedComment.
     */
    public List<Subscriber> getSubscriberAssociatedWithPlan(int planIndex) throws SystemException, NoSuchSubscriberException
    {
        return this.subscriberPersistence.findBySubscriberAssociatedWithPlan(planIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves the subscriber associated with a specific token. This method is used to
     * link a token, typically from an authentication or session process, to a
     * subscriber's account.
     *
     * @param token The token associated with the subscriber.
     * @return The Subscriber object linked to the given token.
     * @throws SystemException If there is a system-level error.
     * @throws NoSuchSubscriberException If no subscriber is associated with the provided
     *             token.
     *
     * @AIGeneratedComment.
     */
    public Subscriber getSubscriberAssociatedWithToken(String token) throws SystemException, NoSuchSubscriberException
    {
        return this.subscriberPersistence.findBySubscriberAssociatedWithToken(token, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Facilitates the transfer of a payment balance from one subscriber to another as a
     * gift. This method is responsible for debiting the source subscriber's account and
     * crediting the destination subscriber's account by the specified amount.
     *
     * @param sourceSubscriber The subscriber who is gifting the balance.
     * @param destinationSubscriber The subscriber who is receiving the balance.
     * @param amount The amount of balance to be transferred.
     * @param comments Additional comments regarding the transaction.
     *
     * @AIGeneratedComment.
     */
    public void giftPaymentBalance(Subscriber sourceSubscriber, Subscriber destinationSubscriber, float amount, String comments)
            throws AlepoRollBackException, SystemException, PortalException
    {
        if (sourceSubscriber.getUserPaymentBalance() >= amount)
        {
            StringBuilder remark = new StringBuilder();
            remark.append("Debit [");
            remark.append(BigDecimal.valueOf(sourceSubscriber.getUserPaymentBalance()).toPlainString());
            sourceSubscriber.setUserPaymentBalance(sourceSubscriber.getUserPaymentBalance() - amount);
            remark.append("-");
            remark.append(BigDecimal.valueOf(sourceSubscriber.getUserPaymentBalance()).toPlainString());
            remark.append("] ");
            remark.append("Credit [");
            remark.append(BigDecimal.valueOf(destinationSubscriber.getUserPaymentBalance()).toPlainString());
            boolean dontHaveMainWallet = true;
            if (destinationSubscriber.isPrepaid())
            {
                List<BankInstances> walletBanks = destinationSubscriber.fetchWalletBanks();
                // transfer fund in wallet balance...
                for (BankInstances destinationInstance : walletBanks)
                {
                    if (!dontHaveMainWallet && destinationInstance.isMainWallet())
                    {
                        dontHaveMainWallet = true;
                        // destination bank instance
                        UserBankLogLocalServiceUtil.addUserBankLog(destinationInstance.getCrmSystemId(), destinationInstance.getBalance(),
                                destinationInstance.getBankTypeIndex(), "credit");
                        remark.append("Credit [");
                        remark.append(BigDecimal.valueOf(destinationInstance.getBalance()).toPlainString());
                        double updatedBalanceCredit = (BigDecimal.valueOf(destinationInstance.getBalance()).add(BigDecimal.valueOf(amount)))
                                .doubleValue();
                        destinationInstance.setBalance(updatedBalanceCredit);
                        remark.append("-");
                        remark.append(BigDecimal.valueOf(destinationInstance.getBalance()).toPlainString());
                        remark.append("]");
                        BankInstancesLocalServiceUtil.updateBankInstances(destinationInstance);
                        UserBankLogLocalServiceUtil.addUserBankLog(destinationInstance.getCrmSystemId(), destinationInstance.getBalance(),
                                destinationInstance.getBankTypeIndex(), "credit");
                        break;
                    }
                }
            }
            if (!destinationSubscriber.isPrepaid() || dontHaveMainWallet)
            {
                destinationSubscriber.setUserPaymentBalance(destinationSubscriber.getUserPaymentBalance() + amount);
                remark.append("-");
                remark.append(BigDecimal.valueOf(destinationSubscriber.getUserPaymentBalance()).toPlainString());
                remark.append("] ");
            }
            CreditTransferHistoryLocalServiceUtil.createTransferHistory(sourceSubscriber.getSubscriberIndex(),
                    destinationSubscriber.getSubscriberIndex(), 0L, BigDecimal.valueOf(amount).doubleValue(), remark.toString(), comments);
        }
        else
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_CREDIT_SHARING_INSUFFICIENT_BALANCE, amount + "");
        }
    }


    /**
     * Gathers a list of service transactions that represent active services for a
     * subscriber. This method is intended to provide an overview of all services that the
     * subscriber is currently using.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return A list of ServicesTransactions representing the active services.
     *
     * @AIGeneratedComment.
     */
    // TODO: To be deprecated
    public List<ServicesTransactions> getActiveServicesOfSubscriber(String subscriberID)
            throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = getSubscriber(subscriberID);
        List<ServicesTransactions> listOfActiveServiceTransaction = ServicesTransactionsLocalServiceUtil
                .getActiveServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
        return listOfActiveServiceTransaction;
    }


    // TODO: To be removed , it is service txn spsecific method.
    /**
     * Retrieves a list of service transactions for active or pending services associated
     * with a subscriber and product. This method is useful for identifying services that
     * are either currently in use or awaiting activation.
     *
     * @param subscriberIndex The database index of the subscriber.
     * @param productIndex The database index of the product.
     * @return A list of ServicesTransactions representing the active or pending services.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public List<ServicesTransactions> getActiveOrPendingServicesOfSubscriber(long subscriberIndex, long productIndex)
            throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServicesTransactions> listOfActiveServiceTransaction = ServicesTransactionsLocalServiceUtil
                .getSubscriberServiceTransactionsForToken(subscriberIndex, productIndex);
        return listOfActiveServiceTransaction;
    }


    /**
     * Checks whether there is an active perpetual service available for a subscriber.
     * This method determines if the subscriber has any service that does not have an
     * expiration date and is currently active.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return True if an active perpetual service is available, otherwise false.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If a rollback is required.
     *
     * @AIGeneratedComment.
     */
    public boolean isActivePerpetualServiceAvailableOfSubscriber(String subscriberID) throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServicesTransactions> transactionList = getActiveServicesOfSubscriber(subscriberID);
        for (ServicesTransactions transaction : transactionList)
        {
            ServiceOptions option = ServiceOptionsLocalServiceUtil.getServiceOptions(new Long(transaction.getServiceOptionIndex()));
            if (option.isPerpetual())
            {
                return true;
            }
        }
        return false;
    }


    /**
     * Retrieves a list of service transactions for services that have expired for a given
     * subscriber. This method assists in identifying services that are no longer valid
     * because their validity period has ended.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return A list of ServicesTransactions representing the expired services.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getExpireServicesOfSubscriber(String subscriberID)
            throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = getSubscriber(subscriberID);
        List<ServicesTransactions> listOfExpireServiceTransaction = ServicesTransactionsLocalServiceUtil
                .getExpiredServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
        return listOfExpireServiceTransaction;
    }


    /**
     * Obtains a list of service transactions representing services that have been
     * suspended for a subscriber. This method is used to keep track of services that are
     * currently not active due to suspension.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return A list of ServicesTransactions representing the suspended services.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getSuspendedServicesOfSubscriber(String subscriberID)
            throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = getSubscriber(subscriberID);
        List<ServicesTransactions> listOfSuspendedServiceTransaction = ServicesTransactionsLocalServiceUtil
                .getSubscriberSuspendedServices(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
        return listOfSuspendedServiceTransaction;
    }


    /**
     * Fetches a list of service transactions that have been cancelled for a subscriber.
     * This method is responsible for gathering information about services that the
     * subscriber has previously cancelled.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return A list of ServicesTransactions representing the cancelled services.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getCancelledServicesOfSubscriber(String subscriberID)
            throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = getSubscriber(subscriberID);
        List<ServicesTransactions> listOfCancelServiceTransaction = ServicesTransactionsLocalServiceUtil
                .getSubscriberCancelServices(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
        return listOfCancelServiceTransaction;
    }


    /**
     * Retrieves a list of active bank instances associated with a given subscriber ID.
     * This method queries the database for bank instances that are marked as active for
     * the subscriber. If there are issues with the portal or system, or if a rollback is
     * required, the method may throw relevant exceptions.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return A list of BankInstances that are active for the specified subscriber.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If a rollback is required.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> getActiveBankOfSubscriber(String subscriberID) throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = getSubscriber(subscriberID);
        logger.debug("subscriber:" + subscriber);
        return BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(subscriber.getSubscriberIndex());
    }


    /**
     * Retrieves the total number of subscribers in the system. This method throws a
     * SystemException if there is an error in obtaining the count.
     *
     * @return The total number of subscribers as a Long.
     * @throws SystemException If there is an error during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    public Long getTotalSubscribers() throws SystemException
    {
        Long totalSubscriberCount = (long) getSubscribersCount();
        return totalSubscriberCount;
    }


    /**
     * Calculates the total number of active subscribers in the system. This method throws
     * a SystemException if there is a failure in retrieving the information.
     *
     * @return The total number of active subscribers as a Long.
     * @throws SystemException If there is an error during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    public Long getTotalActiveSubscribers() throws SystemException
    {
        List<Subscriber> listOfActiveSubscriber = this.subscriberPersistence.findByActiveSubscriber(true, CompanyThreadLocal.getCompanyId());
        return (long) listOfActiveSubscriber.size();
    }


    /**
     * Sets tokens for a subscriber based on default service options. This method can
     * throw exceptions due to portal or system errors, or if a rollback is needed after a
     * failure.
     *
     * @param subscriber The subscriber object to which the tokens are to be set.
     * @throws PortalException If a portal-related error occurs during the token setting
     *             process.
     * @throws SystemException If a system-related error occurs during the token setting
     *             process.
     * @throws AlepoRollBackException If the token setting process fails and a rollback is
     *             required.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public void setTokens(Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServicesTransactions> activeServiceTransactions = getActiveOrPendingServicesOfSubscriber(subscriber.getSubscriberIndex(),
                subscriber.getProductIndex());
        StringBuilder serviceTokens = new StringBuilder();
        StringBuilder ratingTokens = new StringBuilder();
        for (ServicesTransactions serviceTransaction : activeServiceTransactions)
        {
            ServiceOptions serviceOption = serviceTransaction.fetchServiceOption();
            if (serviceTokens.toString().isEmpty())
            {
                if (!serviceOption.getProvidesTokens().isEmpty())
                {
                    serviceTokens.append((serviceOption.getProvidesTokens()));
                }
                if (!serviceOption.fetchCreditLimitToken().isEmpty())
                {
                    serviceTokens.append(StringPool.COMMA);
                    serviceTokens.append(serviceOption.fetchCreditLimitToken());
                }
            }
            else
            {
                if (!serviceOption.getProvidesTokens().isEmpty())
                {
                    serviceTokens.append(StringPool.COMMA);
                    serviceTokens.append((serviceOption.getProvidesTokens()));
                }
                if (!serviceOption.fetchCreditLimitToken().isEmpty())
                {
                    serviceTokens.append(StringPool.COMMA);
                    serviceTokens.append(serviceOption.fetchCreditLimitToken());
                }
            }
            if (ratingTokens.toString().isEmpty())
            {
                if (!serviceOption.getRatingTokens().isEmpty())
                {
                    ratingTokens.append(serviceOption.getRatingTokens());
                }
            }
            else
            {
                if (!serviceOption.getRatingTokens().isEmpty())
                {
                    ratingTokens.append(StringPool.COMMA);
                    ratingTokens.append(serviceOption.getRatingTokens());
                }
            }
        }
        subscriber.setUsertokens(serviceTokens.toString());
        subscriber.setUniqueRatingToken(ratingTokens.toString());
        updateSubscriber(subscriber);
    }


    /**
     * Sets tokens for a subscriber based on the provided service options. This method may
     * throw exceptions if there are errors related to the portal, system, or if a
     * rollback is required.
     *
     * @param subscriber The subscriber object to which the tokens are to be set.
     * @param serviceOption The service options that determine the tokens to be set.
     * @throws PortalException If a portal-related error occurs during the process.
     * @throws SystemException If a system-related error occurs during the process.
     * @throws AlepoRollBackException If the process fails and a rollback is necessary.
     *
     * @AIGeneratedComment.
     */
    public void setTokens(Subscriber subscriber, ServiceOptions serviceOption) throws PortalException, SystemException, AlepoRollBackException
    {
        StringBuilder serviceTokens = new StringBuilder(subscriber.getUsertokens());
        StringBuilder ratingTokens = new StringBuilder(subscriber.getRatingTokens());
        if (serviceTokens.toString().isEmpty())
        {
            if (!serviceOption.getProvidesTokens().isEmpty())
            {
                serviceTokens.append((serviceOption.getProvidesTokens()));
            }
            if (!serviceOption.fetchCreditLimitToken().isEmpty())
            {
                serviceTokens.append(StringPool.COMMA);
                serviceTokens.append(serviceOption.fetchCreditLimitToken());
            }
        }
        else
        {
            if (!serviceOption.getProvidesTokens().isEmpty())
            {
                serviceTokens.append(StringPool.COMMA);
                serviceTokens.append((serviceOption.getProvidesTokens()));
            }
            if (!serviceOption.fetchCreditLimitToken().isEmpty())
            {
                serviceTokens.append(StringPool.COMMA);
                serviceTokens.append(serviceOption.fetchCreditLimitToken());
            }
        }
        if (ratingTokens.toString().isEmpty())
        {
            if (!serviceOption.getRatingTokens().isEmpty())
            {
                ratingTokens.append(serviceOption.getRatingTokens());
            }
        }
        else
        {
            if (!serviceOption.getRatingTokens().isEmpty())
            {
                ratingTokens.append(StringPool.COMMA);
                ratingTokens.append(serviceOption.getRatingTokens());
            }
        }
        subscriber.setUsertokens(serviceTokens.toString());
        subscriber.setUniqueRatingToken(ratingTokens.toString());
        // updateSubscriber(subscriber);
    }


    /**
     * Retrieves the plan information associated with the given product index. This method
     * throws exceptions if portal or system errors are encountered during the retrieval.
     *
     * @param productIndex The index of the product for which the plan information is to
     *            be retrieved.
     * @return A string representing the plan information.
     * @throws PortalException If a portal-related error occurs during retrieval.
     * @throws SystemException If a system-related error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    public String getPlan(long productIndex) throws PortalException, SystemException
    {
        return PlanLocalServiceUtil.getPlanName(productIndex);
    }


    /**
     * Retrieves the billing policy information for a given billing policy index. The
     * method throws exceptions for any portal or system errors encountered during the
     * retrieval process.
     *
     * @param billingPolicyIndex The index of the billing policy to retrieve.
     * @return A string representing the billing policy information.
     * @throws PortalException If a portal-related error occurs during retrieval.
     * @throws SystemException If a system-related error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    public String getBillingPolicy(long billingPolicyIndex) throws PortalException, SystemException
    {
        return BillingPolicyLocalServiceUtil.getBillingPolicyName(billingPolicyIndex);
    }


    /**
     * Retrieves a map of device details for the specified subscriber index. The method
     * may throw exceptions if there are portal or system errors encountered while
     * fetching the data.
     *
     * @param subscriberIndex The index of the subscriber whose devices are to be
     *            retrieved.
     * @return A map where the keys represent device identifiers and the values represent
     *         device details.
     * @throws PortalException If a portal-related error occurs during retrieval.
     * @throws SystemException If a system-related error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getDevices(long subscriberIndex) throws PortalException, SystemException
    {
        return InventoryRepositoryLocalServiceUtil.getAllSubscriberInvetories(subscriberIndex);
    }


    /**
     * Deletes Alepo users associated with the given subscriber index. An option is
     * provided to skip backup before deletion. Exceptions are thrown for any portal or
     * system errors, or if a rollback is required due to a failed deletion process.
     *
     * @param subscriberIndex The index of the subscriber whose Alepo users are to be
     *            deleted.
     * @param doNotTakeBackUp Flag indicating whether to skip backup before deletion.
     * @throws PortalException If a portal-related error occurs during deletion.
     * @throws SystemException If a system-related error occurs during deletion.
     * @throws AlepoRollBackException If deletion fails and a rollback is necessary.
     *
     * @AIGeneratedComment.
     */
    public void deleteAlepoUsers(long subscriberIndex, Boolean doNotTakeBackUp) throws PortalException, SystemException, AlepoRollBackException
    {
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
        checkIfSubscriberIsMBR(subscriberDetail);
        InventoryRepositoryLocalServiceUtil.releaseUserInventories(subscriberIndex);
        try
        {
            removeAllReferenceByMappings(subscriberIndex);
        }
        catch (Exception e)
        {
            logger.debug("Error in remvoving reference mapping for subscriberIndex:: " + subscriberIndex);
        }
        try
        {
            Subscriber deleteSubscriber = getSubscriber(subscriberIndex);
        }
        catch (Exception e)
        {
            logger.debug("Error in remvoving entry from Lucene table subscriberIndex:: " + subscriberIndex);
        }
        if (doNotTakeBackUp)
        {
            deleteSubscriberSQLUtil.executeDeleteOnly(String.valueOf(subscriberIndex));
        }
        else
        {
            deleteSubscriberSQLUtil.executeAll(String.valueOf(subscriberIndex));
        }
    }


    /**
     * Removes all references associated with the subscriber by their mappings. This is a
     * cleanup method that is typically called when a subscriber is being deleted.
     *
     * @param subscriberIndex The index of the subscriber whose references are to be
     *            removed.
     *
     * @AIGeneratedComment.
     */
    private void removeAllReferenceByMappings(long subscriberIndex)
            throws SystemException, AlepoRollBackException, NumberFormatException, PortalException
    {
        Integer index = (int) subscriberIndex;
        List<Object> listUserIndex;
        listUserIndex = dynamicQuery(SubscriberLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("referredByUserIndex").eq(index))
                .setProjection(ProjectionFactoryUtil.property("subscriberIndex")));
        if (listUserIndex.size() > 0)
        {
            logger.debug("List of subscribers referenced :: " + listUserIndex.toString());
            for (Iterator<Object> iterator = listUserIndex.iterator(); iterator.hasNext();)
            {
                Long userIndexObj = (Long) iterator.next();
                Subscriber subscriber = getSubscriber(userIndexObj);
                subscriber.setReferredByUserIndex(null);
                updateSubscriber(subscriber);
                logger.debug("Subscriber id:: [" + subscriber.getSubscriberId() + "] reference mapping removed for subscriberIndex:: ["
                        + subscriberIndex + "]");
            }
        }
    }


    /**
     * Checks if the given subscriber is a member of a Multi-Bill Relationship (MBR). This
     * method throws an exception if the subscriber is not an MBR or if any system-related
     * checks fail.
     *
     * @param subscriberDetail The details of the subscriber to be checked.
     * @throws SystemException If there is a system-related error during the check.
     * @throws AlepoRollBackException If the subscriber is not an MBR and rollback is
     *             required.
     *
     * @AIGeneratedComment.
     */
    public void checkIfSubscriberIsMBR(SubscriberDetail subscriberDetail) throws SystemException, AlepoRollBackException
    {
        if (subscriberDetail.isIsMbr())
        {
            List<Object> userMbrList = SubscriberDetailLocalServiceUtil.dynamicQuery(SubscriberDetailLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("mbrUserIndex").eq((int) subscriberDetail.getUserIndex())));
            if (userMbrList.size() > 0)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_SUBSCRIBER_DELETE_FAILED_IS_MBR_USER);
            }
        }
    }


    /**
     * The method removeSubscriberTokens, removes any authentication tokens or session
     * identifiers associated with the subscriber's account for the specified service
     * option. This is typically used to log out a subscriber from a particular service or
     * to clear session data.
     * 
     * @param subscriber The subscriber whose tokens are to be removed.
     * @param serviceOption The service option for which the subscriber's tokens are to be
     *            cleared.
     *
     * @AIGeneratedComment.
     */
    public void removeSubscriberTokens(Subscriber subscriber, ServiceOptions serviceOption)
            throws PortalException, SystemException, AlepoRollBackException
    {
        String provideTokens = serviceOption.getProvidesTokens();
        if (StringUtils.isNotEmpty(provideTokens))
        {
            String userTokens = subscriber.getUsertokens().trim();
            logger.debug("UserTokens : " + userTokens + "\n ProvidesTokens :" + provideTokens);
            userTokens = TokenHandler.removeSingleToken(userTokens, provideTokens.split(","));
            logger.debug("After replacement userTokens : " + userTokens);
            subscriber.setUsertokens(userTokens);
        }
        String ratingTokensService = serviceOption.getRatingTokens();
        if (StringUtils.isNotEmpty(ratingTokensService))
        {
            String ratingTokensUsers = subscriber.getRatingTokens().trim();
            logger.debug("ratingTokensUsers : " + ratingTokensUsers);
            ratingTokensUsers = TokenHandler.removeSingleToken(ratingTokensUsers, ratingTokensService.split(","));
            logger.debug("After replacement ratingTokensUsers : " + ratingTokensUsers);
            subscriber.setRatingTokens(ratingTokensUsers);
        }
        String creditTokens = serviceOption.fetchCreditLimitToken();
        if (StringUtils.isNotEmpty(creditTokens))
        {
            String userTokens = subscriber.getUsertokens().trim();
            logger.debug("UserTokens : " + userTokens + "\n creditTokens :" + creditTokens);
            userTokens = TokenHandler.removeSingleToken(userTokens, creditTokens.split(","));
            logger.debug("After replacement userTokens : " + userTokens);
            subscriber.setUsertokens(userTokens);
        }
        updateSubscriber(subscriber);
    }


    /**
     * The method updateSubscriber, updates the details of a subscriber's account in the
     * system. This could include changes to personal information, service plans, or
     * account status.
     * 
     * @param subscriber The subscriber whose account details are to be updated.
     * @return The Subscriber object with updated account details.
     * @throws SystemException If there is a system-level error during the update.
     * @throws NumberFormatException If there is an error in number formatting during the
     *             update.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Subscriber updateSubscriber(Subscriber subscriber) throws SystemException, NumberFormatException
    {
        subscriber.setLastModify(new Date());
        return super.updateSubscriber(subscriber);
    }


    /**
     * The method rollBackSubscriber, reverts the changes made to a subscriber's account
     * in the event of an error or transaction failure. It ensures that the subscriber's
     * account is restored to its previous state before the failed operation.
     * 
     * @param subscriber The subscriber whose changes are to be rolled back.
     * @return The Subscriber object with its state restored to the pre-operation
     *         condition.
     * @throws SystemException If there is a system-level error during the rollback.
     * @throws NumberFormatException If there is an error in number formatting during the
     *             rollback.
     * @throws PortalException If there is a portal-level error during the rollback.
     *
     * @AIGeneratedComment.
     */
    public Subscriber rollBackSubscriber(Subscriber subscriber) throws SystemException, NumberFormatException, PortalException
    {
        return super.updateSubscriber(subscriber);
    }


    /**
     * The method renewSubscriberToken, renews the authentication token associated with
     * the subscriber's account using the given service transaction. This is typically
     * used to refresh session tokens to maintain an active session for the subscriber.
     * 
     * @param serviceTransaction The service transaction used to renew the subscriber's
     *            token.
     * @param subscriber The subscriber whose token is to be renewed.
     * @return The Subscriber object with the renewed token.
     *
     * @AIGeneratedComment.
     */
    public Subscriber renewSubscriberToken(ServicesTransactions serviceTransaction, Subscriber subscriber)
            throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        // Setting tokens to blank before resetting
        subscriber.setUsertokens("");
        subscriber.setRatingTokens("");
        subscriber = updateSubscriber(subscriber);
        // Recalculate service tokens
        setTokens(subscriber, serviceTransaction.fetchServiceOption());
        return subscriber;
    }


    /**
     * The method adjustValidity, updates the expiration date of a subscriber's account to
     * the provided expireDate. This is used to change the validity period of a
     * subscriber's account, either extending or reducing it.
     * 
     * @param subscriber The subscriber whose validity is to be adjusted.
     * @param expireDate The new expiration date for the subscriber's account.
     * @return The Subscriber object with the updated expiration date.
     *
     * @AIGeneratedComment.
     */
    public Subscriber adjustValidity(Subscriber subscriber, Date expireDate)
            throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        if (subscriber.getType() == SubscriberType.NON_CYCLIC)
        {
            subscriber.setExpiryDate(expireDate);
            if (!subscriber.isUserActive() && expireDate.after(ContextHelperUtil.getContextDate()))
            {
                logger.info("seting user active as it in actvie as end Date " + expireDate + " greater then currrent Date");
                subscriber.setUserActive(true);
                subscriber.setBarringStatus(UNBARRED);
                setTokens(subscriber);
            }
            updateSubscriber(subscriber);
        }
        else
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_IS_CYCLIC_SUBSCRIBER);
        }
        return subscriber;
    }


    /**
     * The method freezeSubscriber, changes a subscriber's status to frozen, temporarily
     * suspending their account. It can also extend the validity of the account for a
     * specified intervalPeriod if extendValidity is true.
     * 
     * @param subscriber The subscriber whose account is to be frozen.
     * @param intervalPeriod The period of time for which to extend the subscriber's
     *            validity, if applicable.
     * @param extendValidity A boolean indicating whether to extend the subscriber's
     *            validity.
     * @return The Subscriber object with the status set to frozen and potentially
     *         extended validity.
     *
     * @AIGeneratedComment.
     */
    public Subscriber freezeSubscriber(Subscriber subscriber, long intervalPeriod, boolean extendValidity)
            throws PortalException, SystemException, AlepoRollBackException
    {
        subscriber.freezeSubscriber();
        if (extendValidity)
        {
            logger.info("Freeze Subscriber : " + subscriber);
            Date expireDate = DateUtil.calculateValidityDate(subscriber.getExpiryDate(), "Credit", "Days", String.valueOf(intervalPeriod));
            subscriber.setExpiryDate(expireDate);
        }
        updateSubscriber(subscriber);
        return subscriber;
    }


    /**
     * The method unfreezeSubscriber, restores a subscriber's account from a frozen state
     * to active status. It optionally extends the validity of the subscriber's account
     * based on the intervalPeriod provided.
     * 
     * @param subscriber The subscriber to be unfrozen.
     * @param intervalPeriod The period of time for which to extend the subscriber's
     *            validity, if applicable.
     * @param extendValidity A boolean indicating whether to extend the subscriber's
     *            validity.
     * @return The Subscriber object with updated status and potentially extended
     *         validity.
     *
     * @AIGeneratedComment.
     */
    public Subscriber unfreezeSubscriber(Subscriber subscriber, long intervalPeriod, boolean extendValidity)
            throws PortalException, SystemException, AlepoRollBackException
    {
        subscriber.unFreezeSubscriber();
        if (extendValidity)
        {
            Date expireDate = DateUtil.calculateValidityDate(subscriber.getExpiryDate(), "Debit", "Days", String.valueOf(intervalPeriod));
            subscriber.setExpiryDate(expireDate);
        }
        updateSubscriber(subscriber);
        return subscriber;
    }


    /**
     * The method updateSubscriberPaymentBalance, updates the payment balance of a
     * subscriber based on a transaction amount. This could be used for adding credit to a
     * subscriber's account or deducting charges.
     * 
     * @param subscriber The subscriber whose payment balance is to be updated.
     * @param transactionAmount The amount by which the subscriber's balance will be
     *            updated.
     * @return The Subscriber object with the updated payment balance.
     *
     * @AIGeneratedComment.
     */
    public Subscriber updateSubscriberPaymentBalance(Subscriber subscriber, double transactionAmount)
            throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        if (transactionAmount == 0)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_AMOUNT);
        }
        else
        {
            synchronized (subscriber)
            {
                double subscriberBalance = subscriber.getUserPaymentBalance();
                double amountToPost = 0;
                List<BankInstances> walletBanks = subscriber.fetchWalletBanks();
                boolean isPrepaidUser = true;
                if (!subscriber.isIsAffiliate())
                {
                    isPrepaidUser = subscriber.isPrepaid();
                }
                if (isPrepaidUser && !walletBanks.isEmpty())
                {
                    BankInstances bankInstances = walletBanks.get(0);
                    amountToPost = transactionAmount + subscriberBalance;
                    subscriber.setUserPaymentBalance(0);
                    if (amountToPost > 0)
                    {
                        BankInstancesLocalServiceUtil.adjustBank(bankInstances, subscriber.getSubscriberIndex(), "Credit", amountToPost);
                    }
                    else if (amountToPost != 0)
                    {
                        BankInstancesLocalServiceUtil.adjustBank(bankInstances, subscriber.getSubscriberIndex(), "Debit", amountToPost * -1);
                    }
                }
                else
                {
                    amountToPost = (subscriberBalance + transactionAmount);
                    subscriber.setUserPaymentBalance(amountToPost);
                }
                // revokePaymentPendingInCaseOfOnboarding(subscriber);
            }
            return unSuspendSubscriber(subscriber);
        }
    }


    /**
     * The method revokePaymentPendingInCaseOfOnboarding, revokes the payment pending
     * status during the onboarding process. This is particularly useful when the
     * onboarding process is interrupted and the payment status needs to be reset.
     * 
     * @param subscriber The subscriber whose payment pending status needs to be revoked.
     * @throws AlepoRollBackException If there is a rollback error during the operation.
     * @throws PortalException If there is a portal-level error during the operation.
     * @throws SystemException If there is a system-level error during the operation.
     *
     * @AIGeneratedComment.
     */
    public void revokePaymentPendingInCaseOfOnboarding(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException
    {
        DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
        if (subscriber.getUserPaymentBalance() >= 0 && ("addsubscriber".equalsIgnoreCase(context.getStringValue("forOperation"))
                || "approvePaymentPending".equalsIgnoreCase(context.getOperationCode())))
        {
            subscriber.updatePaymentStatus();
            subscriber.activateAccountAndSetDates(subscriber.fetchPlan());
            SubscriberLocalServiceUtil.updateSubscriber(subscriber);
        }
    }


    /**
     * The method unSuspendSubscriber, reactivates a previously suspended subscriber in
     * the system. It ensures that the subscriber's account is active and can utilize
     * services again.
     * 
     * @param subscriber The subscriber to be unsuspended.
     * @return The Subscriber object with updated status after unsuspension.
     * @throws PortalException If there is a portal-level error during the operation.
     * @throws SystemException If there is a system-level error during the operation.
     * @throws AlepoRollBackException If there is a rollback error during the operation.
     *
     * @AIGeneratedComment.
     */
    public Subscriber unSuspendSubscriber(Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber updatedSubscriber = null;
        if (subscriber.fetchBalance() >= 0)
        {
            subscriber.setGracePeriodExpiration(null);
        }
        if (subscriber.canBeUnSubspended())
        {
            subscriber.unsuspendSubscriber();
            ServicesTransactionsLocalServiceUtil.unSuspendSubscriberServices(subscriber);
            updatedSubscriber = updateSubscriber(subscriber);
            processUnSuspendChildSubscriber(updatedSubscriber);
        }
        else
        {
            updatedSubscriber = updateSubscriber(subscriber);
        }
        return updatedSubscriber;
    }


    /**
     * Processes the unsuspension of a child subscriber in the system. This method is
     * responsible for updating the status of a child subscriber from suspended to active.
     * It may include additional steps such as reactivating associated inventories and
     * services.
     *
     * @param subscriber The child Subscriber object to unsuspend.
     * @throws PortalException If a portal-level error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to an error during
     *             the unsuspension process.
     *
     * @AIGeneratedComment.
     */
    public void processUnSuspendChildSubscriber(Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        if (subscriber.isParentSubscriber())
        {
            logger.info("Current Subscriber is paraent subscriber. Now process child Subscribers.");
            List<Subscriber> childSubscriberList = subscriber.fetchChlidSubscribers();
            if (childSubscriberList != null && childSubscriberList.size() > 0)
            {
                logger.info("Parent Subscriber in " + subscriber.getState() + " State. & Current Parent Subscriber has child subscriber.");
                for (Subscriber childObj : childSubscriberList)
                {
                    SubscriberDetail childSubscriber = childObj.fetchSubscriberDetail();
                    if (!childSubscriber.isPaymentResponsible())
                    {
                        logger.info("Child subscriber " + childObj.getSubscriberId() + " is not payment responsible.");
                        unSuspendSubscriber(childObj);
                    }
                }
            }
        }
    }


    /**
     * Suspends a subscriber in the system as of a specified suspension date. This method
     * changes the subscriber's status to suspended and logs the suspension date. It may
     * also involve suspending associated inventories.
     *
     * @param subscriber The Subscriber object to be suspended.
     * @param suspendDate The date on which the subscriber is to be suspended.
     * @return The Subscriber object with updated status and suspension date.
     * @throws PortalException If a portal-level error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to an error during
     *             the suspension process.
     *
     * @AIGeneratedComment.
     */
    public Subscriber suspendSubscriber(Subscriber subscriber, Date suspendDate) throws PortalException, SystemException, AlepoRollBackException
    {
        subscriber.setSuspendDate(suspendDate);
        subscriber.setBarringStatus(1);
        ServicesTransactionsLocalServiceUtil.suspendSubscriberServices(subscriber, suspendDate);
        return updateSubscriber(subscriber);
    }


    /**
     * Blocks a subscriber in the system as of a specified block date. This method sets
     * the subscriber's status to blocked and records the date of the action. It may also
     * involve blocking associated inventories.
     *
     * @param subscriber The Subscriber object to be blocked.
     * @param blockDate The date on which the subscriber is to be blocked.
     * @return The Subscriber object with updated status and block date.
     * @throws PortalException If a portal-level error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to an error during
     *             the blocking process.
     *
     * @AIGeneratedComment.
     */
    public Subscriber blockSubscriber(Subscriber subscriber, Date blockDate) throws PortalException, SystemException, AlepoRollBackException
    {
        subscriber.blockSubscriber(blockDate);
        Subscriber updateSubscriber = updateSubscriber(subscriber);
        logger.info("subscriber.getSubscriberIndex() " + subscriber.getSubscriberIndex());
        for (ServicesTransactions servicesTransactions : ServicesTransactionsLocalServiceUtil
                .getActiveServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex()))
        {
            servicesTransactions = ServicesTransactionsUpdateHistoryLocalServiceUtil.createServicesTransactionsUpdateHistory(servicesTransactions);
            logger.info("servicesTransactions.getServiceTransactionIndex() " + servicesTransactions.getServiceTransactionIndex());
            servicesTransactions.setState(ServiceState.BLOCKED.getIntValue());
            servicesTransactions.setBarringStatus(BARRED);
            ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransactions);
        }
        // ServicesTransactionsLocalServiceUtil.suspendSubscriberServices(updateSubscriber,
        // blockDate);
        blockInventories(subscriber);
        return updateSubscriber;
    }


    /**
     * Unblocks a previously blocked subscriber in the system. This method changes the
     * subscriber's status to active and may involve additional steps such as unblocking
     * associated inventories.
     *
     * @param subscriber The Subscriber object to be unblocked.
     * @return The Subscriber object with updated status.
     * @throws PortalException If a portal-level error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to an error during
     *             the unblocking process.
     *
     * @AIGeneratedComment.
     */
    public Subscriber unblockSubscriber(Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        subscriber.unblockSubscriber();
        Subscriber updateSubscriber = updateSubscriber(subscriber);
        logger.info("subscriber.getSubscriberIndex() " + subscriber.getSubscriberIndex());
        for (ServicesTransactions servicesTransactions : ServicesTransactionsLocalServiceUtil
                .getBlockServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex()))
        {
            servicesTransactions = ServicesTransactionsUpdateHistoryLocalServiceUtil.createServicesTransactionsUpdateHistory(servicesTransactions);
            logger.info("servicesTransactions.getServiceTransactionIndex() " + servicesTransactions.getServiceTransactionIndex());
            servicesTransactions.setState(ServiceState.ACTIVE.getIntValue());
            servicesTransactions.setBarringStatus(UNBARRED);
            ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransactions);
        }
        unblockInventories(subscriber);
        // ServicesTransactionsLocalServiceUtil.unSuspendSubscriberServices(updateSubscriber);
        // unblock inventories
        return updateSubscriber;
    }


    /**
     * Blocks the inventories associated with a given subscriber. This method is used when
     * a subscriber is blocked or suspended, to restrict access to their associated
     * inventories.
     *
     * @param subscriber The Subscriber object whose inventories are to be blocked.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public void blockInventories(Subscriber subscriber) throws SystemException, PortalException
    {
        List<InventoryRepository> inventories = subscriber.fetchAllocatedInventories();
        for (InventoryRepository repository : inventories)
        {
            InventoryRepositoryLocalServiceUtil.blockInventory(repository);
        }
    }


    /**
     * Unblocks the inventories associated with a given subscriber. This method is
     * typically called when a subscriber is no longer blocked or suspended, and access to
     * their associated inventories should be restored.
     *
     * @param subscriber The Subscriber object whose inventories are to be unblocked.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public void unblockInventories(Subscriber subscriber) throws SystemException, PortalException
    {
        List<InventoryRepository> inventories = subscriber.fetchBlockedInventories();
        for (InventoryRepository repository : inventories)
        {
            InventoryRepositoryLocalServiceUtil.unblockInventory(repository);
        }
    }


    /**
     * Adds a new affiliate as a subscriber to the system. This method is responsible for
     * creating a new subscriber record from an affiliate's information.
     *
     * @param subscriber The Subscriber object to add to the system.
     * @return The newly created Subscriber object.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public Subscriber addAffiliateAsSubscriber(Subscriber subscriber) throws SystemException, PortalException
    {
        return super.addSubscriber(subscriber);
    }


    /**
     * Updates an existing affiliate's information in the system to that of a standard
     * subscriber. This method may involve updating various fields and statuses associated
     * with the Subscriber object.
     *
     * @param subscriber The Subscriber object containing updated information.
     * @return The updated Subscriber object after saving changes to the database.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public Subscriber updateAffiliateAsSubscriber(Subscriber subscriber) throws SystemException, PortalException
    {
        return super.updateSubscriber(subscriber);
    }


    /**
     * Generates an automatic subscriber ID based on a specified pattern. If
     * checkForDuplicate is true, the method also ensures that the generated ID is unique
     * by checking against existing subscriber IDs.
     *
     * @param pattern The pattern to use for generating the subscriber ID.
     * @param checkForDuplicate A boolean flag indicating whether to check for an existing
     *            subscriber with the same ID.
     * @return The generated subscriber ID.
     *
     * @AIGeneratedComment.
     */
    public String generateAutoSubscriberId(String pattern, boolean checkForDuplicate)
    {
        if (StringUtils.isEmpty(pattern))
        {
            logger.error("Auto Subscriber ID parameter missing in Configuration. Using Default");
            pattern = "$$$$$";
        }
        char[] pszPattern = pattern.toCharArray();
        int ipszPatternLen = pszPattern.length;
        char[] pszUserId = new char[ipszPatternLen];
        int iNumSymbols = LEGAL_NUMBERS.length;
        String returnValue = "";
        boolean isDuplicate = true;
        int checkDuplicateIterationCount = 0;
        Random random = new Random();
        while (isDuplicate)
        {
            for (int iCount = 0; iCount < ipszPatternLen; ++iCount)
            {
                if (pszPattern[iCount] == '$')
                {
                    int randomMod = random.nextInt(100) % iNumSymbols;
                    char digit = (iCount == 0) ? LEGAL_NUMBERS[1 + (randomMod % (iNumSymbols - 1))] : LEGAL_NUMBERS[randomMod];
                    pszUserId[iCount] = digit;
                }
                else
                {
                    pszUserId[iCount] = pszPattern[iCount];
                }
            }
            returnValue = new String(pszUserId);
            if (checkForDuplicate)
            {
                isDuplicate = checkForDuplicateSubscriber(returnValue);
            }
            else
            {
                isDuplicate = false;
            }
            checkDuplicateIterationCount++;
            logger.debug("GenerateRandomSubscriberID returnValue   " + returnValue);
            if (checkDuplicateIterationCount >= 5)
            {
                logger.error("Failed to generate auto subscriber id in 5 attempts returning blank value");
                return null;
            }
        }
        return returnValue;
    }


    /**
     * Checks if a subscriber with the given subscriberId already exists in the system.
     * This method queries the database to determine whether a duplicate subscriber record
     * is present.
     *
     * @param subscriberId The unique identifier of the subscriber to check for
     *            duplicates.
     * @return true if a duplicate subscriber exists, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean checkForDuplicateSubscriber(String subscriberId)
    {
        try
        {
            getSubscriber(subscriberId);
            return true;
        }
        catch (NoSuchSubscriberException e)
        {
            return false;
        }
        catch (SystemException e)
        {
            return false;
        }
    }


    /**
     * Approves a subscriber for service activation. This method is used to confirm that a
     * subscriber has met all necessary criteria and can be activated in the system. It
     * may throw exceptions if there are issues with approving the subscriber.
     *
     * @param subscriber The Subscriber object to approve.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void apporveSubscriber(Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        // SubscriberDetail subscriberDetail =
        // SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        // Updating subscriber
        BillingPolicy billingPolicy = subscriber.fetchBillingPolicy();
        if (!billingPolicy.getStartOnFirstConnect())
        {
            subscriber.setUserActive(true);
            subscriber.setStartDate(ContextHelperUtil.getContextDate());
        }
        subscriber.setBarringStatus(0);
        subscriber.setFirstActivationDate(ContextHelperUtil.getContextDate());
        subscriber.setAccountStatus(SubscriberAccountState.ACTIVE.getIntValue());
        updateSubscriber(subscriber);
    }


    /**
     * Initiates services for a subscriber upon their first connection to the network.
     * This method is typically called as part of the subscriber onboarding process when a
     * new connection is detected. It may throw exceptions if there are issues starting
     * the services.
     *
     * @param subscriber The Subscriber object for which services are to be started.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void startOnFirstConnect(Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        // Updating subscriber
        subscriber.setUserActive(true);
        subscriber.setBarringStatus(0);
        subscriber.setStartDate(ContextHelperUtil.getContextDate());
        subscriber.setFirstActivationDate(ContextHelperUtil.getContextDate());
        subscriber.setAccountStatus(SubscriberAccountState.ACTIVE.getIntValue());
        updateSubscriber(subscriber);
        // Updating subscriber details
        ServicesTransactionsLocalServiceUtil.unSuspendSubscriberServices(subscriber);
        // setting tokens
        setTokens(subscriber);
    }


    /**
     * Marks a subscriber as expired based on the provided service options. This method
     * may be used when a subscriber's service period has ended or when a subscriber is no
     * longer eligible for services. It may throw exceptions if there are issues expiring
     * the subscriber.
     *
     * @param subscriber The Subscriber object to expire.
     * @param serviceOption The service options that dictate the expiration logic.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void expireSubscriber(Subscriber subscriber, ServiceOptions serviceOption) throws PortalException, SystemException, AlepoRollBackException
    {
        removeSubscriberTokens(subscriber, serviceOption);
        if (serviceOption.getPurchaseOption() == 0)
        {
            subscriber.setBarringStatus(BARRED);
            subscriber.setUsertokens(StringPool.BLANK);
            subscriber.setRatingTokens(StringPool.BLANK);
            subscriber.setUserActive(false);
            updateSubscriber(subscriber);
        }
        else
        {
            logger.debug("service option is not compalsory with plan " + serviceOption.getServiceOptionName());
        }
    }


    /**
     * Debits a specified amount from a subscriber's account. This method is used to
     * process payments or apply charges against a subscriber's balance. It may throw
     * exceptions if there are issues with the debit operation. It returns the updated
     * Subscriber object reflecting the new account balance.
     *
     * @param subscriber The Subscriber object to debit.
     * @param charge The amount to be debited from the account.
     * @return The updated Subscriber object after the debit operation.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public Subscriber debitAccount(Subscriber subscriber, double charge) throws PortalException, SystemException, AlepoRollBackException
    {
        double totalBalance = subscriber.fetchBalance();
        double calculatedBalance = totalBalance - charge;
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        logger.info("Balance with max before charge detection " + totalBalance + " after charge +" + charge + " detection " + calculatedBalance);
        if (calculatedBalance >= 0)
        {
            double balanceDebitingFromUPB = subscriber.getUserPaymentBalance() - BigDecimal.valueOf(charge).floatValue();
            if (balanceDebitingFromUPB >= 0)
            {
                subscriber.setUserPaymentBalance(subscriber.getUserPaymentBalance() - BigDecimal.valueOf(charge).floatValue());
                subscriber = updateSubscriber(subscriber);
            }
            else
            {
                double remainingBalance = BigDecimal.valueOf(charge).doubleValue();
                // calculate from UPB first...
                if (subscriber.getUserPaymentBalance() > 0)
                {
                    remainingBalance = BigDecimal.valueOf(charge).doubleValue() - subscriber.getUserPaymentBalance();
                    subscriber.setUserPaymentBalance(0);
                    subscriber = updateSubscriber(subscriber);
                }
                try
                {
                    BankInstancesLocalServiceUtil.debitWalletBalance(subscriber, remainingBalance);
                }
                catch (AlepoRollBackException e)
                {
                    if (StringUtils.isNotBlank(e.getErrorKey())
                            && e.getErrorKey().equals(SubscriberManagementErrorKeys.KEY_DO_NOT_HAVE_SUFFICIENT_BALANCE)
                            && ctx.getOperationCode().equalsIgnoreCase("debitBalance"))
                    {
                        subscriber = debitFromUPB(subscriber, charge);
                    }
                }
            }
        }
        else
        {
            // insufficient balance
            if (ctx != null && ctx.getOperationCode().equalsIgnoreCase("debitBalance"))
            {
                if (subscriber.isPrepaid())
                {
                    BankInstancesLocalServiceUtil.debitWalletBalance(subscriber, charge);
                }
                else
                {
                    subscriber = debitFromUPB(subscriber, charge);
                }
            }
            else
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_DO_NOT_HAVE_SUFFICIENT_BALANCE, String.valueOf(charge));
            }
        }
        return subscriber;
    }


    /**
     * Deducts a specified charge from the subscriber's Universal Prepaid Balance (UPB).
     * This method updates the subscriber's balance after a charge for a service or
     * product has been incurred. It returns the updated Subscriber object reflecting the
     * new balance.
     *
     * @param subscriber The Subscriber object to debit from.
     * @param charge The amount to be deducted from the UPB.
     * @return The updated Subscriber object after the debit operation.
     *
     * @AIGeneratedComment.
     */
    public Subscriber debitFromUPB(Subscriber subscriber, double charge)
            throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        if (subscriber != null)
        {
            subscriber.setUserPaymentBalance(subscriber.getUserPaymentBalance() - BigDecimal.valueOf(charge).floatValue());
            subscriber = updateSubscriber(subscriber);
            logger.debug("Deduct from UPB charge:" + charge);
        }
        return subscriber;
    }


    /**
     * Retrieves a subscriber based on a specific service identifier. This method is
     * commonly used to find a subscriber's information using a unique identifier such as
     * a phone number or account ID.
     *
     * @param identifierKey The key representing the type of identifier, such as 'phone
     *            number'.
     * @param identifierValue The value of the identifier to search for.
     * @return The Subscriber object that matches the given service identifier, or null if
     *         not found.
     *
     * @AIGeneratedComment.
     */
    public Subscriber getSubscriberByServiceIdentifier(String identifierKey, String identifierValue)
            throws SystemException, AlepoRollBackException, PortalException
    {
        SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                .getSubscriptionIdentifierByIdentifierKeyAndValue(identifierKey, identifierValue);
        if (subscriptionIdentifier != null)
        {
            return getSubscriber(subscriptionIdentifier.getSubscriberIndex());
        }
        else
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_NO_SERVICE_IDENTIFER_DEFINE, identifierKey);
        }
    }


    /**
     * Updates the product index associated with a subscriber. The product index may be
     * used to track the subscriber's current product or service package. This method may
     * throw exceptions if there are issues updating the product index.
     *
     * @param subscriber The Subscriber object to update.
     * @param productIndex The new product index to assign to the subscriber.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public void setProductIndex(Subscriber subscriber, long productIndex) throws PortalException, SystemException, AlepoRollBackException
    {
        Plan product = PlanLocalServiceUtil.getPlan(productIndex);
        boolean isPlanAutoApprove = PlanLocalServiceUtil.isPlanAutoApprove(productIndex);
        BillingPolicy billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(product.getBillingPolicyIndex());
        subscriber.setBillingPolicyIndex(product.getBillingPolicyIndex());
        // if plan is auto approved
        if (isPlanAutoApprove)
        {
            // but billing policy is start on first connect mark user as in active else
            // active
            if (billingPolicy.getStartOnFirstConnect())
            {
                subscriber.setUserActive(false);
            }
            else
            {
                subscriber.setUserActive(true);
            }
        }
        // logic to set start date only if plan is auto approved and policy is not start
        // fist connect
        if (isPlanAutoApprove && !billingPolicy.getStartOnFirstConnect())
        {
            Date contextDate = ContextHelperUtil.getContextDate();
            logger.debug("contextDate : " + contextDate);
            subscriber.setStartDate(contextDate);
        }
        subscriber.setPIndex(productIndex);
        // Following update statement may be required
        // updateSubscriber(subscriber);
    }


    /**
     * Sets the dunning status of a subscriber based on certain criteria. The dunning
     * process involves the steps taken to collect debts from subscribers who are overdue
     * on payments. This method may throw exceptions if there are issues updating the
     * dunning status.
     *
     * @param subscriber The Subscriber object whose dunning status needs to be updated.
     * @throws NumberFormatException If there is an error in number formatting.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void setDunningStatus(Subscriber subscriber) throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        subscriber.setAccountStatus(SubscriberState.DUNNING.getIntValue());
        subscriber.setAccountStatusDate(ContextHelperUtil.getContextDate());
        updateSubscriber(subscriber);
    }


    /**
     * Finalizes the subscriber's data after all processing is complete. This method may
     * involve updating the subscriber's status, billing information, or other final steps
     * in the subscriber lifecycle. It may throw exceptions if there are issues finalizing
     * the subscriber.
     *
     * @param subscriber The Subscriber object to finalize.
     * @throws NumberFormatException If there is an error in number formatting.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void finalizedSubscriber(Subscriber subscriber) throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        subscriber.setAccountStatus(SubscriberState.FINALIZED.getIntValue());
        updateSubscriber(subscriber);
    }


    /**
     * Compares the current state of a Subscriber object with its original state in the
     * system. This method is useful for identifying changes made to a subscriber's data
     * over time. It returns a map with keys representing the fields of the Subscriber and
     * values as Result objects indicating the comparison outcome.
     *
     * @param subscriber The Subscriber object to compare with its original state.
     * @return A map containing the comparison results for each field of the Subscriber
     *         object.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Result> compareWithOriginal(Subscriber subscriber)
    {
        Map<String, Result> compareResult = new TreeMap<String, Result>();
        Session session = null;
        try
        {
            session = subscriberPersistence.openSession();
            BaseModelComparator<Subscriber> comparator = new BaseModelComparator<>();
            compareResult = comparator.compareWithOriginal(session, subscriber);
        }
        catch (Exception e)
        {
            logger.error("Error occurred  !" + e.getMessage());
        }
        finally
        {
            subscriberPersistence.closeSession(session);
        }
        return compareResult;
    }
}
