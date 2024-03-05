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
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.stateful.definer.SubscriberExtendedStateDefiner;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.stateful.StateFul;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.stateful.exception.NoTransitionDefinedException;
import com.alepo.stateful.exception.NoTransitionPossibleExeption;
import com.alepo.stateful.exception.TargetStateMisMatchException;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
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

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;


/**
 * The extended model implementation for the Subscriber service. Represents a row in the
 * &quot;users&quot; database table, with each column mapped to a property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.model.Subscriber</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class SubscriberImpl extends SubscriberBaseImpl
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    /** The Constant log_. */
    private static final Log log_ = LogFactoryUtil.getLog(SubscriberImpl.class);
    /** The Constant STATE_DEFINERS. */
    private final static List<SubscriberExtendedStateDefiner> STATE_DEFINERS = new ArrayList<SubscriberExtendedStateDefiner>();
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    protected DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));
    protected String currencySymbol = constantsMap.get("CurrencySymbol");
    /** The Constant BARRED. */
    private static final int BARRED = 1;
    /** The Constant UNBARRED. */
    private static final int UNBARRED = 0;


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#setPassword(java.lang.String)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#getPassword()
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#matches(java.lang.String)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#getProductName()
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#unsuspendSubscriber()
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#blockSubscriber(java.util.Date)
     */
    public void blockSubscriber(Date blockDate)
    {
        setBarringStatus(1);
        setAccountStatus(6);
        setAccountStatusDate(blockDate);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#blockSubscriber(java.util.Date)
     */
    public void freezeSubscriber()
    {
        setBarringStatus(1);
        setAccountStatus(8);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#unsuspendSubscriber()
     */
    public void unFreezeSubscriber() throws PortalException, SystemException, AlepoRollBackException
    {
        if (getState() == SubscriberState.FREEZE)
        {
            setBarringStatus(0);
        }
        setAccountStatus(0);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#unblockSubscriber()
     */
    public void unblockSubscriber()
    {
        setBarringStatus(0);
        setAccountStatusDate(null);
        setAccountStatus(0);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#getBalance()
     */
    // sum of user payment balance + wallet bank
    public double fetchBalance() throws PortalException, SystemException
    {
        double userPaymentBalance = getUserPaymentBalance();
        double walletBalance = fetchWalletBalance();
        return walletBalance + userPaymentBalance;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#getBalance()
     */
    // sum of user payment balance + wallet bank +max debt
    public double fetchTotalBalanceWithMaxDebt() throws PortalException, SystemException
    {
        double userPaymentBalance = getUserPaymentBalance();
        float walletBalance = fetchWalletBalance();
        return walletBalance + userPaymentBalance + getMaxDebt();
    }


    public double balanceWithMaxDebt() throws PortalException, SystemException
    {
        return getMaxDebt() + getUserPaymentBalance();
    }


    /**
     * Returns the wallet balance.
     * 
     * @return the wallet balance
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Method will fetch all the wallet bank to for a subscriber.
     * 
     * @return
     * @throws PortalException
     * @throws SystemException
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#subscriberBanks()
     */
    public List<BankInstances> subscriberBanks() throws PortalException, SystemException
    {
        return BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(getSubscriberIndex());
    }


    /*
     * (non-Javadoc) this method is introduced to get all banks of the subscriber
     * nonactive also so in case of expired prepaid user we can see userbalance with
     * wallet amount
     * 
     * @see com.alepo.product.ase.model.Subscriber#subscriberAllBanks()
     */
    public List<BankInstances> subscriberAllBanks() throws PortalException, SystemException
    {
        return BankInstancesLocalServiceUtil.getAllBanksOfSubscriber(getSubscriberIndex());
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#canBeUnSubspended()
     */
    public boolean canBeUnSubspended() throws PortalException, SystemException
    {
        if (fetchBalance() >= 0 && getSuspendDate() != null)
        {
            return true;
        }
        return false;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#fetchChildSubscribersDetails()
     */
    @SuppressWarnings("unchecked")
    public List<SubscriberDetail> fetchChildSubscribersDetails() throws SystemException
    {
        List<?> userMbrList = SubscriberDetailLocalServiceUtil.dynamicQuery(
                SubscriberDetailLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("mbrUserIndex").eq((int) getSubscriberIndex())));
        return (List<SubscriberDetail>) userMbrList;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#fetchAllocatedInventories()
     */
    public List<InventoryRepository> fetchAllocatedInventories()
    {
        return InventoryRepositoryLocalServiceUtil.getListOfAllocatedSubscriberInventories(getSubscriberIndex());
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#fetchBlockedInventories()
     */
    public List<InventoryRepository> fetchBlockedInventories()
    {
        return InventoryRepositoryLocalServiceUtil.getListOfBlockedSubscriberInventories(getSubscriberIndex());
    }


    /**
     * Checks the old provisioning status of a subscriber.
     * 
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Validates whether the product index is set in the request subscriber object.
     * 
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Deprecated
    public void validateProduct() throws AlepoRollBackException, SystemException, PortalException
    {
        Plan product = PlanLocalServiceUtil.getPlan(getProductIndex());
        product.validatePlanForPurchase();
    }


    /**
     * Set Barred / Unbarred on the basis of Plan Autoapprove or not
     * 
     * @throws PortalException
     * @throws SystemException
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
     * Validates whether the referred subscriber exists in the system. If it exists, the
     * referral count is incremented for the referred subscriber.
     * 
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NumberFormatException the number format exception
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
     * Validates whether the referred subscriber exists in the system. If it exists, the
     * referral count is decrement for the referred subscriber.
     * 
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NumberFormatException the number format exception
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
     * Validates the discount policy and checks for discount type which can be referral or
     * flat.
     * 
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Checks whether the subscriber ID is in use.
     * 
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#enableSelfCareByDefault()
     */
    public void enableSelfCareByDefault()
    {
        if (getEnableSelfCare() == null)
        {
            setEnableSelfCare(true);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#getProductIndex()
     */
    public long getProductIndex()
    {
        return super.getPIndex();
    }


    /*
     * (non-Javadoc) * @see com.alepo.product.ase.model.Subscriber#deepClone()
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#getUserTokenSet()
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#setUserTokenSet(java.util.Set)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#appendUserTokens(java.util.Set)
     */
    public void appendUserTokens(Set<String> set)
    {
        Set<String> currentSet = getUserTokenSet();
        currentSet.addAll(set);
        setUserTokenSet(currentSet);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#removeUserTokens(java.util.Set)
     */
    public void removeUserTokens(Set<String> set)
    {
        Set<String> currentSet = getUserTokenSet();
        currentSet.removeAll(set);
        setUserTokenSet(currentSet);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.model.Subscriber#calculateAndSetSubscriberRatingTokens(com
     * .alepo.product.ase.model.ServiceOptions)
     */
    public void calculateAndSetSubscriberRatingTokens(ServiceOptions serviceOption)
    {
        calculateAndSetSubscriberRatingTokens(serviceOption.getRatingTokens());
    }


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
     * Method objective to to store and provision only unique set of rating token
     * SER-4824:CRM Tables Columns Lengths are insufficient .
     * 
     * @param ratingTokens
     */
    public void setUniqueRatingToken(String ratingTokens)
    {
        Subscriber subscriber = this;
        subscriber.setRatingTokens(removeDuplicateToken(ratingTokens.replaceAll(StringPool.QUOTE, StringPool.BLANK)));
    }


    public String removeDuplicateToken(String s)
    {
        return Arrays.stream(s.split(",")).distinct().collect(Collectors.joining(","));
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.model.Subscriber#calculateAndSetSubscriberTokens(com.alepo
     * .product.ase.model.ServiceOptions)
     */
    public void calculateAndSetSubscriberTokens(ServiceOptions serviceOption) throws PortalException, SystemException
    {
        calculateAndSetSubscriberTokens(serviceOption.getProvidesTokens(), serviceOption.fetchCreditLimitToken());
    }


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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.impl.SubscriberModelImpl#toString()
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
     * Returns the subscriber state.
     * 
     * @return subscriber state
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
     * Evaluates the extended state of a subscriber.
     * 
     * @param subscriber the subscriber
     * @return the subscriber state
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
     * Registers the state evaluator.
     * 
     * @param definer the definer
     */
    public static void registerStateEvaluator(SubscriberExtendedStateDefiner definer)
    {
        STATE_DEFINERS.add(definer);
    }


    /**
     * Returns the subscriber type i.e cyclic or non cyclic.
     * 
     * @return subscriber type
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Triggers the state machine event on subscriber entity.
     * 
     * @param event the event
     * @param context the context
     * @return void
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Triggers the state machine event on subscriber entity.
     * 
     * @param event the event
     * @return void
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void trigger(SubscriberEvents event) throws AlepoRollBackException
    {
        trigger(event, null);
    }

    /**
     * subscriber state machine class.
     */
    class SubscriberStatefulWrapper extends StateFul<Subscriber, SubscriberState, SubscriberEvents>
    {

        /** The subscriber. */
        private Subscriber subscriber;


        /**
         * Instantiates a new subscriber stateful wrapper.
         * 
         * @param s the s
         */
        SubscriberStatefulWrapper(Subscriber s)
        {
            super(s);
            subscriber = s;
        }


        /*
         * (non-Javadoc)
         * 
         * @see com.alepo.stateful.StateFul#getCurrentState()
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


        /*
         * (non-Javadoc)
         * 
         * @see com.alepo.stateful.StateFul#getEntity()
         */
        @Override
        public Subscriber getEntity()
        {
            return subscriber;
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#fetchBillingPolicy()
     */
    public BillingPolicy fetchBillingPolicy() throws PortalException, SystemException
    {
        return BillingPolicyLocalServiceUtil.getBillingPolicy(this.getBillingPolicyIndex());
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#isPrepaid()
     */
    public boolean isPrepaid() throws PortalException, SystemException
    {
        return this.fetchBillingPolicy().isIsPrepaid();
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#fetchPlan()
     */
    public Plan fetchPlan() throws PortalException, SystemException
    {
        return PlanLocalServiceUtil.getPlan(this.getProductIndex());
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#getPaymentDueDate()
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#fetchChlidSubscribers()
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#fetchParentSubscriber()
     */
    public Subscriber fetchParentSubscriber() throws PortalException, SystemException
    {
        return SubscriberLocalServiceUtil.getSubscriber((long) this.fetchSubscriberDetail().getMbrUserIndex());
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#fetchSubscriberDetail()
     */
    public SubscriberDetail fetchSubscriberDetail() throws PortalException, SystemException
    {
        return SubscriberDetailLocalServiceUtil.getSubscriberDetail(this.getSubscriberIndex());
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#getDaysToExpire()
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


    public String getLockOutTimeString()
    {
        if (getLockoutTime() != null)
        {
            return AjaxHelper.formatDate(getLockoutTime());
        }
        return "";
    }


    public String getFirstLogonString()
    {
        if (getFirstLogon() != null)
        {
            return AjaxHelper.formatDate(getFirstLogon());
        }
        return "";
    }


    public String getLastModifyString()
    {
        String displayDate = "";
        try
        {
            long usersTime = 0;
            long usersDetailTime = 0;
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(getSubscriberIndex());
            if (null != getLastModify())
            {
                usersTime = getLastModify().getTime();
            }
            if (null != subscriberDetail.getLastModify())
            {
                usersDetailTime = subscriberDetail.getLastModify().getTime();
            }
            if (usersTime >= usersDetailTime)
            {
                displayDate = AjaxHelper.formatDate(getLastModify());
            }
            else if (usersDetailTime >= usersTime)
            {
                displayDate = AjaxHelper.formatDate(getLastModify());
            }
        }
        catch (Exception ex)
        {
            log_.error("This seems to be deleteSubscriber operation , returning currentdate " + ex.getMessage());
            displayDate = AjaxHelper.formatDate(new Date());
        }
        return displayDate;
    }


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


    public String getExpiryDateString()
    {
        if (getExpiryDate() != null)
        {
            return AjaxHelper.formatDate(super.getExpiryDate());
        }
        return "";
    }


    public String getGracePeriodExpirationString()
    {
        if (getGracePeriodExpiration() != null)
        {
            return AjaxHelper.formatDate(getGracePeriodExpiration());
        }
        return "";
    }


    public String getAccountStatusDateString()
    {
        if (getAccountStatusDate() != null)
        {
            return AjaxHelper.formatDate(getAccountStatusDate());
        }
        return "";
    }


    public String getSuspendDateString()
    {
        if (getSuspendDate() != null)
        {
            return AjaxHelper.formatDate(getSuspendDate());
        }
        return "";
    }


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


    public String getMaxPaymentDebtString()
    {
        return currencySymbol + " " + getMaxPaymentDebt();
    }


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


    public String getMaxDebtString()
    {
        return currencySymbol + StringPool.SPACE + getMaxDebt();
    }


    public String getStartDateString()
    {
        return AjaxHelper.formatDate(getStartDate()).split(" ")[0];
    }


    public boolean getIsPrepaid() throws PortalException, SystemException
    {
        return isPrepaid();
    }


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


    public boolean getIsSubscriberBillingOnAnniversary() throws PortalException, SystemException
    {
        return isSubscriberBillingOnAnniversary();
    }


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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Subscriber#isParentSubscriber()
     */
    public boolean isParentSubscriber() throws PortalException, SystemException
    {
        return this.fetchSubscriberDetail().getIsMbr();
    }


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
     * Checks whether the parent subscriber is unapproved.
     * 
     * @throws AlepoCustomException
     * @throws PortalException
     * 
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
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


    public void contractPurchaseDate()
    {
        if (getContractIndex() != 0)
        {
            try
            {
                setPurchaseContractDate(AjaxHelper.convertStringToDate(AjaxHelper.formatDate(new Date())));
            }
            catch (AlepoCustomException e)
            {
                throw new SystemException(e.getMessage());
            }
        }
    }


    /**
     * Check billing policy associated with active freeze policy.
     * 
     * Return True if freeze associated with billing policy, otherwise false.
     * 
     * @return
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
     * Fetch freeze account policy associated with subscriber
     * 
     * Return if freeze policy is associated to billing policy than it will return
     * freezeAccountPolicyIndex otherwise 0
     * 
     * @return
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
     * Method to check if referral count can be decrement based on date.
     *
     * @return true if count can be decrement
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


    public List<Subscriber> getAllChildrenInHierarchy()
    {
        List<Subscriber> subscriberList = new ArrayList<Subscriber>();
        return subscriberList;
    }


    public String getPasswordExpiry()
    {
        String expiryDate = PasswordHistoryImpl.getPasswordExpiry(getSubscriberIndex());
        return expiryDate;
    }


    public String getPinExpiry()
    {
        String expiryDate = PinHistoryImpl.getPinExpiry(getSubscriberIndex());
        return expiryDate;
    }
}
