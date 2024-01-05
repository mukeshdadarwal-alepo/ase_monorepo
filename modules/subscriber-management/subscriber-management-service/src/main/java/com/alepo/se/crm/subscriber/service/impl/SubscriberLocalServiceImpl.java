/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.service.base.SubscriberLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the subscriber local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.SubscriberLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.Subscriber", service = AopService.class)
public class SubscriberLocalServiceImpl extends SubscriberLocalServiceBaseImpl
{

    /** The delete subscriber sql util. */
    @BeanReference(name = "com.alpeo.product.ase.custom")
    private DeleteSubscriberSQLUtil deleteSubscriberSQLUtil;
    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(SubscriberLocalServiceImpl.class);
    /** The legal numbers. */
    private final char[] LEGAL_NUMBERS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    /** The Constant BARRED. */
    private static final int BARRED = 1;
    /** The Constant UNBARRED. */
    private static final int UNBARRED = 0;
    SubscriberIndexer subscriberIndexer = new SubscriberIndexer();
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
     * Add subscriber method is overridden to perform various validations before adding
     * the subscriber to the database.
     * <ul>
     * <li>validate alepo license</li>
     * <li>validate subscriber Id</li>
     * <li>validate referred by subscriber</li>
     * <li>validate product</li>
     * <li>validate discount policy</li> If all these validations are performed
     * successfully we enable self care access to subscriber.
     * 
     * @param subscriber the subscriber
     * @return subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public Subscriber addSubscriber(Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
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
     * Returns the list of child subscriber id's which are associated with the parent
     * subscribers.
     * 
     * @param subscriberIndex the subscriber index
     * @return the child subscribers for parent subscriber
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Returns the subscriber via subscriber id.
     * 
     * @param subscriberID the subscriber id
     * @return subscriber
     * @throws SystemException the system exception
     * @throws NoSuchSubscriberException the no such subscriber exception
     */
    public Subscriber getSubscriber(String subscriberID) throws SystemException, NoSuchSubscriberException
    {
        return this.subscriberPersistence.findBysubscriberId(subscriberID);
    }


    /**
     * Returns the list of subscribers associated with plan index.
     * 
     * @param planIndex the plan index
     * @return list of subscribers
     * @throws SystemException the system exception
     * @throws NoSuchSubscriberException the no such subscriber exception
     */
    public List<Subscriber> getSubscriberAssociatedWithPlan(int planIndex) throws SystemException, NoSuchSubscriberException
    {
        return this.subscriberPersistence.findBySubscriberAssociatedWithPlan(planIndex);
    }


    public Subscriber getSubscriberAssociatedWithToken(String token) throws SystemException, NoSuchSubscriberException
    {
        return this.subscriberPersistence.findBySubscriberAssociatedWithToken(token);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.SubscriberLocalService#giftPaymentBalance(com.alepo
     * .product.ase.model.Subscriber, com.alepo.product.ase.model.Subscriber, float)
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
     * Returns the list of active services of a subscriber.
     * 
     * @param subscriberID the subscriber id
     * @return list of active services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
    @Deprecated
    public List<ServicesTransactions> getActiveOrPendingServicesOfSubscriber(long subscriberIndex, long productIndex)
            throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServicesTransactions> listOfActiveServiceTransaction = ServicesTransactionsLocalServiceUtil
                .getSubscriberServiceTransactionsForToken(subscriberIndex, productIndex);
        return listOfActiveServiceTransaction;
    }


    /**
     * Return true when subscriber has active perpetual service available.
     * 
     * @param subscriberID
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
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
     * Returns the list of expired services of a subscriber.
     * 
     * @param subscriberID the subscriber id
     * @return list of expire services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Returns the list of suspended services of a subscriber.
     * 
     * @param subscriberID the subscriber id
     * @return list of suspended services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Returns the list of cancelled services of a subscriber.
     * 
     * @param subscriberID the subscriber id
     * @return list of cancel services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Returns the list of active banks of a subscriber.
     * 
     * @param subscriberID the subscriber id
     * @return List of Subscriber Active banks
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public List<BankInstances> getActiveBankOfSubscriber(String subscriberID) throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = getSubscriber(subscriberID);
        logger.debug("subscriber:" + subscriber);
        return BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(subscriber.getSubscriberIndex());
    }


    /**
     * Returns the total count of subscribers.
     * 
     * @return Count of total subscribers
     * @throws SystemException the system exception
     */
    public Long getTotalSubscribers() throws SystemException
    {
        Long totalSubscriberCount = (long) getSubscribersCount();
        return totalSubscriberCount;
    }


    /**
     * Returns the total count of active subscribers.
     * 
     * @return Count of Active total subscribers
     * @throws SystemException the system exception
     */
    public Long getTotalActiveSubscribers() throws SystemException
    {
        List<Subscriber> listOfActiveSubscriber = this.subscriberPersistence.findByActiveSubscriber(true);
        return (long) listOfActiveSubscriber.size();
    }


    /**
     * Sets and/or updates the tokens.
     * 
     * @param subscriber the new tokens
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Sets and/or updates the tokens.
     * 
     * @param subscriber
     * @param serviceOption the new tokens
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Returns the plan name.
     * 
     * @param productIndex the product index
     * @return subscriber plan name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public String getPlan(long productIndex) throws PortalException, SystemException
    {
        return PlanLocalServiceUtil.getPlanName(productIndex);
    }


    /**
     * Returns the billing policy name.
     * 
     * @param billingPolicyIndex the billing policy index
     * @return subscriber billing policy name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public String getBillingPolicy(long billingPolicyIndex) throws PortalException, SystemException
    {
        return BillingPolicyLocalServiceUtil.getBillingPolicyName(billingPolicyIndex);
    }


    /**
     * Returns the device type.
     * 
     * @param subscriberIndex the subscriber index
     * @return Map of subscriber devices with there categories
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public Map<String, String> getDevices(long subscriberIndex) throws PortalException, SystemException
    {
        return InventoryRepositoryLocalServiceUtil.getAllSubscriberInvetories(subscriberIndex);
    }


    /**
     * Deletes all the user entries. The doNotTakeBackUp is a flag to decide whether to
     * store the user history or not.
     * 
     * @param subscriberIndex the subscriber index
     * @param doNotTakeBackUp the do not take back up
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public AlepoUsers deleteAlepoUsers(long subscriberIndex, Boolean doNotTakeBackUp) throws PortalException, SystemException, AlepoRollBackException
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
            deleteEntry(deleteSubscriber);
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


    private void removeAllReferenceByMappings(long subscriberIndex)
            throws SystemException, AlepoRollBackException, NumberFormatException, PortalException
    {
        Integer index = (int) subscriberIndex;
        List<Object> listUserIndex;
        listUserIndex = dynamicQuery(SubscriberLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("referredByUserIndex").eq(index)).setProjection(ProjectionFactoryUtil.property("subscriberIndex")));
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


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.SubscriberLocalService#checkIfSubscriberIsMBR(com
     * .alepo.product.ase.model.SubscriberDetail)
     */
    public void checkIfSubscriberIsMBR(SubscriberDetail subscriberDetail) throws SystemException, AlepoRollBackException
    {
        if (subscriberDetail.isIsMbr())
        {
            List<Object> userMbrList = SubscriberDetailLocalServiceUtil.dynamicQuery(SubscriberDetailLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("mbrUserIndex").eq(subscriberDetail.getUserIndex().intValue())));
            if (userMbrList.size() > 0)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_SUBSCRIBER_DELETE_FAILED_IS_MBR_USER);
            }
        }
    }


    /**
     * Deletes the tokens of a subscriber.
     * 
     * @param subscriber the subscriber
     * @param serviceOption the service option
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Updates the subscriber, validates Alepo license and discount policy and sets the
     * new date for each update.
     * 
     * @param subscriber the subscriber
     * @return the subscriber
     * @throws SystemException the system exception
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public Subscriber updateSubscriber(Subscriber subscriber) throws SystemException, NumberFormatException, PortalException, AlepoRollBackException
    {
        subscriber.setLastModify(new Date());
        return return super.updateSubscriber(subscriber);
    }


    /**
     * Updates the subscriber and roll back the details.
     * 
     * @param subscriber
     * @return
     * @throws SystemException
     * @throws NumberFormatException
     * @throws PortalException
     * @throws AlepoRollBackException
     */
    public Subscriber rollBackSubscriber(Subscriber subscriber) throws SystemException, NumberFormatException, PortalException, AlepoRollBackException
    {
        return super.updateSubscriber(subscriber);
    }


    /**
     * Renews the token for the subscriber.
     * 
     * @param serviceTransaction the service transaction
     * @param subscriber the subscriber
     * @return the subscriber
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.SubscriberLocalService#adjustValidity(com.alepo.
     * product .ase.model.Subscriber, java.util.Date)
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
     * 
     * Extend the subscriber expire date with freeze interval.
     * 
     * @param subscriber
     * @param intervalPeriod
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     * 
     * @see com.alepo.product.ase.service.SubscriberLocalService#freezeSubscriber
     *      (com.alepo.product.ase.model.Subscriber, int)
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
     * Set the subscriber expire date with unfreeze interval.
     * 
     * @param subscriber
     * @param intervalPeriod
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     * 
     * @see com.alepo.product.ase.service.SubscriberLocalService#unfreezeSubscriber
     *      (com.alepo.product.ase.model.Subscriber, int)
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


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.SubscriberLocalService#updateSubscriberPaymentBalance
     * (com.alepo.product.ase.model.Subscriber, float)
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


    public void revokePaymentPendingInCaseOfOnboarding(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException
    {
        DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
        if (subscriber.getUserPaymentBalance() >= 0 && ("addsubscriber".equalsIgnoreCase(context.getStringValue("forOperation"))
                || "approvePaymentPending".equalsIgnoreCase(context.getOperationCode())))
        {
            subscriber.updatePaymentStatus();
            subscriber.activateAccountAndSetDates(subscriber.fetchPlan());
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.SubscriberLocalService#unSuspendSubscriber(com.alepo
     * .product.ase.model.Subscriber)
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
        return updatedSubscriber;
    }


    /**
     * @param subscriber
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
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


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.SubscriberLocalService#suspendSubscriber(com.alepo
     * .product.ase.model.Subscriber, java.util.Date)
     */
    public Subscriber suspendSubscriber(Subscriber subscriber, Date suspendDate) throws PortalException, SystemException, AlepoRollBackException
    {
        subscriber.setSuspendDate(suspendDate);
        subscriber.setBarringStatus(1);
        ServicesTransactionsLocalServiceUtil.suspendSubscriberServices(subscriber, suspendDate);
        return updateSubscriber(subscriber);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.SubscriberLocalService#blockSubscriber(com.alepo.
     * product.ase.model.Subscriber, java.util.Date)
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


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.SubscriberLocalService#unblockSubscriber(com.alepo
     * .product.ase.model.Subscriber)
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


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.SubscriberLocalService#blockInventories(com.alepo
     * .product.ase.model.Subscriber)
     */
    public void blockInventories(Subscriber subscriber) throws SystemException, PortalException
    {
        List<InventoryRepository> inventories = subscriber.fetchAllocatedInventories();
        for (InventoryRepository repository : inventories)
        {
            InventoryRepositoryLocalServiceUtil.blockInventory(repository);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.SubscriberLocalService#unblockInventories(com.alepo
     * .product.ase.model.Subscriber)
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
     * Adds the affiliate entry in subscriber table.
     * 
     * @param subscriber the subscriber
     * @return the subscriber
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public Subscriber addAffiliateAsSubscriber(Subscriber subscriber) throws SystemException, PortalException, AlepoRollBackException
    {
        return super.addSubscriber(subscriber);
    }


    /**
     * Updates the affiliate entry in subscriber table.
     * 
     * @param subscriber the subscriber
     * @return the subscriber
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public Subscriber updateAffiliateAsSubscriber(Subscriber subscriber) throws SystemException, PortalException, AlepoRollBackException
    {
        return super.updateSubscriber(subscriber);
    }


    /**
     * Generates the auto subscriber id and checks for duplicate entry.
     * 
     * @param pattern the pattern
     * @param checkForDuplicate the check for duplicate
     * @return the string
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
            /* check if newly created random User is duplicate */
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
     * Checks for duplicate subscriber.
     * 
     * @param subscriberId the subscriber id
     * @return true, if successful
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
     * Sets and approves the subscriber as active, unbars the subscriber and sets new user
     * flag to 0. Recalculates service and the associated bank service end date.
     * 
     * @param subscriber the subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Expires the subscriber.
     * 
     * @param subscriber the subscriber
     * @param serviceOption the service option
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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


    /*
     * Charge deduct from subscribers Account.
     * 
     * @see
     * com.alepo.product.ase.service.SubscriberLocalService#debitAccount(com.alepo.product
     * .ase.model.Subscriber, double)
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


    public void reIndex(long entryId) throws SystemException
    {
        if (SearchEngineUtil.isIndexReadOnly())
        {
            return;
        }
        Subscriber entry = subscriberPersistence.fetchByPrimaryKey(entryId);
        if (entry == null)
        {
            return;
        }
        reIndex(entry);
    }


    /**
     * This method is used in case of insufficient balance.Charge Amount gets deducted
     * from UPB.
     * 
     * @param subscriber
     * @param charge
     * @return
     * @throws NumberFormatException
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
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


    public void reIndex(Subscriber entry) throws SystemException
    {
        try
        {
            if (entry.isAffilaiteSubscriber())
            {
                return;
            }
            ExpandoBridge expandoBridge = null;
            subscriberIndexer.updateEntry(entry, expandoBridge);
        }
        catch (AlepoRollBackException | SearchException se)
        {
            logger.fatal(se.getMessage());
            logger.debug(se);
        }
        catch (PortalException se)
        {
            logger.fatal(se.getMessage());
            logger.debug(se);
        }
    }


    public void reIndex(String[] ids) throws SystemException
    {
        if (SearchEngineUtil.isIndexReadOnly())
        {
            return;
        }
        try
        {
            for (String id : ids)
            {
                Subscriber subscriberObject;
                subscriberObject = getSubscriber(Long.parseLong(id));
                reIndex(subscriberObject);
            }
        }
        catch (NumberFormatException | PortalException e)
        {
            logger.fatal(e.getMessage());
            logger.debug(e);
        }
    }


    public void reIndexAllEntries() throws SystemException
    {
        List<Subscriber> entries = subscriberPersistence.findAll(0, getSubscribersCount());
        for (Subscriber entry : entries)
        {
            reIndex(entry);
        }
    }


    public Hits search(long companyIndex, long groupIndex, long userIndex, String keywords, int start, int end) throws SystemException
    {
        try
        {
            logger.debug("Search Document Company Group User Index : " + companyIndex + "  " + groupIndex + "  " + userIndex);
            BooleanQuery contextQuery = BooleanQueryFactoryUtil.create();
            contextQuery.addRequiredTerm(Field.PORTLET_ID, SubscriberIndexer.PORTLET_ID);
            contextQuery.addRequiredTerm(Field.GROUP_ID, groupIndex);
            // contextQuery.addRequiredTerm(Field.USER_ID, userIndex);
            BooleanQuery searchQuery = BooleanQueryFactoryUtil.create();
            if (Validator.isNotNull(keywords))
            {
                searchQuery.addTerm(Field.TITLE, keywords, true);
                searchQuery.addTerm(Field.CONTENT, keywords, true);
                searchQuery.addTerm(PLANNAME, keywords, true);
                searchQuery.addTerm(FIRSTNAME, keywords, true);
                searchQuery.addTerm(LASTNAME, keywords, true);
                searchQuery.addTerm(MOBILENUMBER, keywords, true);
                searchQuery.addTerm(SUBSCRIBER_STATE, keywords, true);
                searchQuery.addTerm(EMAIL, keywords, true);
                searchQuery.addTerm(PASSPORT, keywords, true);
                searchQuery.addTerm(CONTRACT_TYPE, keywords, true);
                searchQuery = getSearchQueryWithConfiguredField(searchQuery, keywords);
                searchQuery = getSearchQueryWithConfiguredSearchField(searchQuery, keywords);
            }
            BooleanQuery fullQuery = BooleanQueryFactoryUtil.create();
            fullQuery.add(contextQuery, BooleanClauseOccur.MUST);
            if (searchQuery.clauses().size() > 0)
            {
                fullQuery.add(searchQuery, BooleanClauseOccur.MUST);
            }
            long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
            if (loggedInAffiliateIndex <= 0)
            {
                userIndex = 0;
            }
            return SearchEngineUtil.search(companyIndex, groupIndex, userIndex, Subscriber.class.getName(), fullQuery, start, end);
        }
        catch (Exception e)
        {
            throw new SystemException(e);
        }
    }


    private BooleanQuery getSearchQueryWithConfiguredField(BooleanQuery searchQuery, final String keywords)
    {
        BooleanQuery tempSearchQuery = searchQuery;
        try
        {
            List<String> configuredFields = SubscriberIndexerHelper.getInstance().getConfiguredFields();
            if (configuredFields != null)
            {
                for (String field : configuredFields)
                {
                    logger.debug("Configured Field : " + field);
                    tempSearchQuery.addTerm(field, keywords, true);
                }
            }
        }
        catch (Exception e)
        {
            logger.debug("Unable to add configured field " + e.getMessage());
        }
        return tempSearchQuery;
    }


    /*
     * This creates a search query for the Subscription identifier configured in System
     * Config
     */
    private BooleanQuery getSearchQueryWithConfiguredSearchField(BooleanQuery searchQuery, final String keywords)
    {
        List<String> searchColumns = Arrays.asList(SubscriberIndexerHelper.getSearchColumns());
        BooleanQuery tempSearchQuery = searchQuery;
        try
        {
            if (searchColumns != null)
            {
                for (String field : searchColumns)
                {
                    logger.info("Configured Search Field : " + searchColumns);
                    tempSearchQuery.addTerm(field, keywords, true);
                }
            }
        }
        catch (Exception e)
        {
            logger.debug("Unable to add configured Search field " + e.getMessage());
        }
        return tempSearchQuery;
    }


    @Override
    public Entry deleteEntry(Subscriber entry) throws PortalException, SystemException
    {
        // Indexer
        try
        {
            subscriberIndexer.deleteEntry(entry.getSubscriberIndex());
        }
        catch (SearchException se)
        {
            logger.error("Deleting index " + entry.getSubscriberIndex(), se);
        }
    }


    public Entry deleteEntry(long subscriberIndex) throws PortalException, SystemException
    {
        // Indexer
        try
        {
            subscriberIndexer.deleteEntry(subscriberIndex);
        }
        catch (SearchException se)
        {
            logger.error("Deleting index " + subscriberIndex, se);
        }
    }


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
     * The setProductIndex has other functional updates on other column that's why it is
     * moved from SubscriberImpl.java
     * 
     * @param subscriber
     * @param productIndex
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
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
     * update subscribers state to dunning
     * 
     * @param subscriber
     * @throws NumberFormatException
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public void setDunningStatus(Subscriber subscriber) throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        subscriber.setAccountStatus(SubscriberState.DUNNING.getIntValue());
        subscriber.setAccountStatusDate(ContextHelperUtil.getContextDate());
        updateSubscriber(subscriber);
    }


    public void finalizedSubscriber(Subscriber subscriber) throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        subscriber.setAccountStatus(SubscriberState.FINALIZED.getIntValue());
        updateSubscriber(subscriber);
    }
}