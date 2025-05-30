package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.reseller.constants.AffiliateState;
import com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberType;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.model.util.BaseModelComparator;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.SubscriberDetailLocalServiceBaseImpl;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing subscriber details. This class
 * implements the business logic for adding, retrieving, and updating subscriber details
 * within the system. It extends the base service implementation to provide these services
 * locally without remote method calls.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberDetail", service = AopService.class)
public class SubscriberDetailLocalServiceImpl extends SubscriberDetailLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberDetailLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil</code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(SubscriberDetailLocalServiceImpl.class);


    /**
     * Adds a new subscriber's details to the system. This method persists a new
     * subscriber's information in the system's database. If an error occurs during the
     * process, a SystemException is thrown.
     *
     * @param subscriberDetail The SubscriberDetail object containing the information of
     *            the subscriber to add.
     * @return The SubscriberDetail object that was added to the system, including any
     *         generated identifiers.
     * @throws SystemException If a system-level error occurs while adding the
     *             subscriber's details.
     *
     * @AIGeneratedComment.
     */
    public SubscriberDetail addSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException
    {
        try
        {
            validateMBR(subscriberDetail);
            setAffiliateIndex(subscriberDetail);
            subscriberDetail = setDefaultValue(subscriberDetail);
            subscriberDetail.setLastModify(new Date());
        }
        catch (PortalException e)
        {
            throw new SystemException(e);
        }
        SubscriberDetail subscriberDetailDb = super.addSubscriberDetail(subscriberDetail);
        return subscriberDetailDb;
    }


    /**
     * Reverts changes to a subscriber's details in the event of a transaction failure.
     * This method is used to roll back any changes made to a subscriber's details if a
     * part of the transaction cannot be completed successfully. It helps maintain data
     * integrity by ensuring that partial updates do not persist.
     *
     * @param subscriberDetail The SubscriberDetail object containing the subscriber's
     *            information to revert.
     * @return The original SubscriberDetail object before the changes were applied.
     * @throws SystemException If a system-level error occurs during the rollback process.
     *
     * @AIGeneratedComment.
     */
    public SubscriberDetail rollBackSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException
    {
        return super.updateSubscriberDetail(subscriberDetail);
    }


    /**
     * Validates the Master Billing Record (MBR) for the given subscriber details. This
     * method ensures that the subscriber's MBR is correct and consistent with the
     * system's requirements. If the validation fails, a PortalException may be thrown
     * indicating an issue with the validation process.
     *
     * @param subscriberDetail The SubscriberDetail object containing the subscriber's
     *            information to validate.
     * @throws PortalException If the validation fails due to portal-specific constraints.
     * @throws SystemException If a system-level error occurs during validation.
     *
     * @AIGeneratedComment.
     */
    protected void validateMBR(SubscriberDetail subscriberDetail) throws PortalException, SystemException
    {
        if (StringUtils.isEmpty(subscriberDetail.getParentUserID()))
        {
            return;
        }
        SubscriberDetail mBRUserDetails = getSubscriberDetails(subscriberDetail.getParentUserID());
        if (mBRUserDetails.isIsMbr())
        {
            subscriberDetail.setMbrUserIndex((int) mBRUserDetails.getUserIndex());
        }
    }


    /**
     * Fetches subscriber details using the subscriber ID as a key. This method retrieves
     * the details of a subscriber from the system using their unique subscriber ID. If
     * the subscriber ID does not exist in the system, a NoSuchSubscriberException is
     * thrown.
     *
     * @param subscriberID The unique identifier for the subscriber.
     * @return The SubscriberDetail object containing the subscriber's information.
     * @throws NoSuchSubscriberException If the subscriber ID is not found.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public SubscriberDetail getSubscriberDetails(String subscriberID) throws NoSuchSubscriberException, PortalException, SystemException
    {
        Subscriber users = SubscriberLocalServiceUtil.getSubscriber(subscriberID);
        return getSubscriberDetail(users.getSubscriberIndex());
    }


    /**
     * Retrieves subscriber details based on the provided mobile number. This method
     * searches for a subscriber by their mobile number and returns the corresponding
     * details. If the mobile number does not match any subscriber, a
     * NoSuchSubscriberException is thrown.
     *
     * @param mobile The mobile number associated with the subscriber's account.
     * @return The SubscriberDetail object containing the subscriber's information.
     * @throws NoSuchSubscriberException If the subscriber cannot be found.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public SubscriberDetail getSubscriberDetailsByMobile(String mobile) throws NoSuchSubscriberException, PortalException, SystemException
    {
        return subscriberDetailPersistence.findByMobile(mobile, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves subscriber details based on the provided email address. This method looks
     * up the subscriber in the system using their email and returns the associated
     * details. If no subscriber is found with the given email, a
     * NoSuchSubscriberException is thrown.
     *
     * @param email The email address associated with the subscriber's account.
     * @return The SubscriberDetail object containing the subscriber's information.
     * @throws NoSuchSubscriberException If the subscriber cannot be found.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public SubscriberDetail getSubscriberDetailsByEmail(String email) throws NoSuchSubscriberException, PortalException, SystemException
    {
        return subscriberDetailPersistence.findByEmail(email, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Sets default values for a SubscriberDetail object. This method is used to
     * initialize or reset a subscriber's details to default values, which may be required
     * when creating a new subscriber record or restoring a subscriber's details to a
     * baseline state.
     *
     * @param subscriberDetail The SubscriberDetail object to initialize with default
     *            values.
     * @return The SubscriberDetail object after default values have been set.
     * @throws PortalException If there is an issue with the portal's internal processes
     *             during the initialization.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the initialization.
     *
     * @AIGeneratedComment.
     */
    protected SubscriberDetail setDefaultValue(SubscriberDetail subscriberDetail) throws PortalException, SystemException
    {
        Iterator<String> keys = ConfUtil.getInstance().getKeyValues("PreferredCurrency", "Message.properties").keySet().iterator();
        String preferredCurrency = String.valueOf(keys.next());
        if (subscriberDetail.getCreateDate() == null)
        {
            DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
            if (context.containsKey("createDate") && !StringUtils.isEmpty(context.getStringValue("createDate")))
            {
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String dateString = (String) context.getKeyparamMap().get("createDate");
                try
                {
                    Date createDate = dateFormat.parse(dateString);
                    subscriberDetail.setCreateDate(createDate);
                }
                catch (ParseException e)
                {
                    logger.error("Date Parsing Error : " + e.getMessage());
                }
            }
            else
            {
                java.sql.Date d = new java.sql.Date(System.currentTimeMillis());
                subscriberDetail.setCreateDate(d);
            }
        }
        if (subscriberDetail.getUserCategory() == null)
        {
            subscriberDetail.setUserFieldsUpdateFor("0");
        }
        if (StringUtils.isBlank(subscriberDetail.getPreferredCurrency()))
        {
            if (StringUtils.isNotEmpty(preferredCurrency))
            {
                subscriberDetail.setPreferredCurrency(preferredCurrency);
            }
            else
            {
                subscriberDetail.setPreferredCurrency("Dollar");
            }
        }
        return subscriberDetail;
    }


    /**
     * Retrieves a list of subscribers associated with a given affiliate index. This
     * method is used to obtain all subscribers that are linked to a specific affiliate,
     * which may be necessary for reporting, commission calculations, or tracking
     * affiliate performance.
     *
     * @param affiliateIndex The index of the affiliate whose subscribers are to be
     *            retrieved.
     * @return A list of SubscriberDetail objects representing the subscribers associated
     *         with the affiliate.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the retrieval.
     *
     * @AIGeneratedComment.
     */
    public List<SubscriberDetail> getAffiliateSubscribers(Long affiliateIndex) throws SystemException
    {
        return this.subscriberDetailPersistence.findByAffiliateIndex(affiliateIndex.intValue(), CompanyThreadLocal.getCompanyId());
    }


    /**
     * Adds a new subscriber's details as an affiliate in the system. This method creates
     * a new affiliate record for the subscriber, which can be used for managing affiliate
     * relationships, tracking commissions, or other affiliate-related activities.
     *
     * @param subscriberDetail The SubscriberDetail object to be added as an affiliate.
     * @return The SubscriberDetail object after it has been successfully added as an
     *         affiliate.
     * @throws PortalException If there is an issue with the portal's internal processes
     *             during the addition.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the addition.
     *
     * @AIGeneratedComment.
     */
    public SubscriberDetail addSubscriberDetailAsAffiliate(SubscriberDetail subscriberDetail) throws PortalException, SystemException
    {
        // Subscriber subscriber =
        // SubscriberLocalServiceUtil.getSubscriber(subscriberDetail.getUserIndex());
        setDefaultValue(subscriberDetail);
        return super.addSubscriberDetail(subscriberDetail);
    }


    /**
     * Sets the affiliate index for a given subscriber's details. This method updates the
     * subscriber's detail record to associate it with an affiliate, which may be used for
     * tracking referrals, commissions, or other affiliate-related activities.
     *
     * @param subscriberDetail The SubscriberDetail object to update with an affiliate
     *            index.
     * @throws AlepoRollBackException If there is a transaction rollback due to an error
     *             during the update process.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the update.
     * @throws PortalException If there is an issue with the portal's internal processes
     *             during the update.
     *
     * @AIGeneratedComment.
     */
    public void setAffiliateIndex(SubscriberDetail subscriberDetail) throws AlepoRollBackException, SystemException, PortalException
    {
        if (StringUtils.isNotEmpty(subscriberDetail.getAffiliateName()))
        {
            try
            {
                Long affiliateIndex = AffiliatesLocalServiceUtil.validateAffiliate(subscriberDetail.getAffiliateName());
                int currentStatus = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex).getAccountStatus();
                if (currentStatus != AffiliateState.Active.getIntValue())
                {
                    throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_OPERATION_NOT_ALLOWED_AFFILIATE_NOT_ACTIVE,
                            subscriberDetail.getAffiliateName());
                }
                subscriberDetail.setAffiliateIndex(affiliateIndex.intValue());
            }
            catch (NoSuchAffiliatesException e)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.AFFILIATE_NOT_PRESENT_FOR_GIVEN_NAME,
                        subscriberDetail.getAffiliateName());
            }
        }
    }


    /**
     * Retrieves a list of SubscriberDetail objects that represent the child accounts of a
     * given parent subscriber. This method is used in scenarios where subscriber accounts
     * are hierarchically organized and it is necessary to obtain the details of all child
     * accounts under a specific parent account.
     *
     * @param parentSubscriberIndex The index of the parent subscriber whose child account
     *            details are to be retrieved.
     * @return A list of SubscriberDetail objects corresponding to the child subscribers.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the retrieval.
     *
     * @AIGeneratedComment.
     */
    public List<SubscriberDetail> getChlidSubscriberDetails(int parentSubscriberIndex) throws SystemException
    {
        return subscriberDetailPersistence.findByChlidSubscribers(parentSubscriberIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Sets a new product plan index for a subscriber at the end of the current plan
     * (EOP). This method is typically called to transition a subscriber to a new plan
     * upon the completion or expiration of their current plan. It handles the necessary
     * updates to the subscriber's plan index.
     *
     * @param subscriberIndex The unique index of the subscriber whose plan index is to be
     *            updated.
     * @param productIndex The index of the new product plan to assign to the subscriber.
     * @throws PortalException If there is an issue with the portal's internal processes
     *             during the plan update.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the plan update.
     * @throws AlepoRollBackException If there is a transaction rollback due to an error
     *             during the update process.
     *
     * @AIGeneratedComment.
     */
    public void setNewPlanIndexForEOP(long subscriberIndex, int productIndex) throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        SubscriberType subscriberType = subscriber.getType();
        if (subscriberType == SubscriberType.NON_CYCLIC)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_EOP_NOT_ALLOEWD_FOR_PREPAID_SUBSCRIBER);
        }
        else
        {
            SubscriberDetail subscriberDetail = getSubscriberDetail(subscriberIndex);
            subscriberDetail.setNewPlanIndex(productIndex);
            subscriberDetail.setOnExpireAction(1);
            updateSubscriberDetail(subscriberDetail);
        }
    }


    /**
     * Updates the subscriber's details in the system with the provided SubscriberDetail
     * object. This method ensures that the latest information provided for a subscriber
     * is accurately recorded and stored, replacing any previous details.
     *
     * @param subscriberDetail The SubscriberDetail object containing the updated
     *            information.
     * @return The updated SubscriberDetail object after the changes have been
     *         successfully applied.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the update.
     *
     * @AIGeneratedComment.
     */
    @Override
    public SubscriberDetail updateSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException
    {
        subscriberDetail.setLastModify(new Date());
        SubscriberDetail updateSubscriberDetail = super.updateSubscriberDetail(subscriberDetail);
        return updateSubscriberDetail;
    }


    /**
     * Performs the necessary reset actions on a subscriber's account when it reaches
     * expiration. This method may involve resetting account balances, usage counters, or
     * other relevant data that needs to be cleared or set to a default state at the end
     * of a billing cycle or subscription period.
     *
     * @param subscriberIndex The unique index of the subscriber whose account needs to be
     *            reset upon expiration.
     * @throws PortalException If there is an issue with the portal's internal processes
     *             during the reset action.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the reset action.
     *
     * @AIGeneratedComment.
     */
    public void resetOnExpirationAction(long subscriberIndex) throws PortalException, SystemException
    {
        SubscriberDetail subscriberDetail = getSubscriberDetail(subscriberIndex);
        subscriberDetail.setOnExpireAction(0);
        updateSubscriberDetail(subscriberDetail);
    }


    /**
     * Retrieves the type of user account based on the subscriber index provided. This
     * method is used to determine the category or classification of a user's account such
     * as personal, business, or any other predefined type within the system.
     *
     * @param subscriberIndex The unique index of the subscriber to find the account type
     *            for.
     * @return The account type as a String.
     *
     * @AIGeneratedComment.
     */
    public String getUserAccountType(long subscriberIndex)
    {
        Locale locale = CommonUtils.getUserLocale();
        String statusMessage = LanguageUtil.get(locale, "ACCOUNT_TYPE_LEVEL1");
        SubscriberHierarchy subHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(subscriberIndex);
        if (subHierarchy != null)
        {
            statusMessage = "Level " + subHierarchy.getLevel();
        }
        return statusMessage;
    }


    /**
     * Compares the given SubscriberDetail object with its original data in the system.
     * This method is used to identify any discrepancies or changes between the current
     * state of the subscriber's details and the original state when first recorded.
     *
     * @param subscriberDetail The SubscriberDetail object to compare with the original.
     * @return A map with keys representing the fields compared and values as Result
     *         objects indicating the comparison outcome.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Result> compareWithOriginal(SubscriberDetail subscriberDetail)
    {
        Map<String, Result> compareResult = new TreeMap<String, Result>();
        Session session = null;
        try
        {
            session = subscriberDetailPersistence.openSession();
            BaseModelComparator<SubscriberDetail> comparator = new BaseModelComparator<>();
            compareResult = comparator.compareWithOriginal(session, subscriberDetail);
        }
        catch (Exception e)
        {
            logger.error("Error occurred  !" + e.getMessage());
        }
        finally
        {
            subscriberDetailPersistence.closeSession(session);
        }
        return compareResult;
    }
}
