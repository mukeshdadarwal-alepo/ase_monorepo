package com.alepo.se.crm.subscriber.aspect;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriber;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;

import org.apache.commons.beanutils.BeanUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;


// TODO:CRM - Check if this advice is working for all the methods
/**
 * The AffiliateSubscriberAdviceUtil class provides utility methods for managing affiliate
 * subscribers within the system. It includes static methods to add, update, and delete
 * affiliate subscribers and their related details.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AffiliateSubscriberAdviceUtil
{

    private static final Log LOGGER = LogFactoryUtil.getLog(AffiliateSubscriberAdviceUtil.class.getName());


    /**
     * Adds a new subscriber to an affiliate. This method creates a new association
     * between an affiliate and a subscriber, including the subscriber's detailed
     * information. If the addition is unsuccessful, an AlepoRollBackException is thrown.
     *
     * @param affiliate The affiliate to which the new subscriber will be added.
     * @param affiliateSubscriber The new subscriber to be associated with the affiliate.
     * @param affiliateSubscriberDetail The detailed information of the new subscriber.
     * @throws AlepoRollBackException If the addition fails and requires a rollback.
     *
     * @AIGeneratedComment.
     */
    public static void addSubscriberAffiliate(Affiliates affiliate, AffiliateSubscriber affiliateSubscriber,
            AffiliateSubscriberDetail affiliateSubscriberDetail) throws AlepoRollBackException
    {
        Subscriber subscriber = SubscriberLocalServiceUtil.createSubscriber(0L);
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.createSubscriberDetail(0L);
        try
        {
            String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "associateAffiliateWithPlan");
            boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
            if (isAssociateAffiliateWithPlan)
            {
                BillingPolicy billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(affiliateSubscriber.getBillingPolicyIndex());
                subscriber.setBillingPolicyIndex(affiliateSubscriber.getBillingPolicyIndex());
                subscriber.setMaxDebt(billingPolicy.getMaxPaymentDebt());
                subscriber.setPIndex(affiliateSubscriber.getPlanIndex());
                subscriberDetail.setAddress1(affiliateSubscriberDetail.get_address1());
                subscriberDetail.setMobile(affiliateSubscriberDetail.get_mobile());
                subscriberDetail.setEmail(affiliateSubscriberDetail.get_email());
                subscriberDetail.setState(affiliateSubscriberDetail.get_state());
                subscriberDetail.setCountry(affiliateSubscriberDetail.get_country());
                subscriberDetail.setZip(affiliateSubscriberDetail.get_zip());
                subscriberDetail.setCity(affiliateSubscriberDetail.get_city());
            }
            BeanUtils.copyProperties(affiliateSubscriber, subscriber);
            subscriber.setUserActive(true);
            subscriber.setSubscriberId(affiliate.getAffiliateName());
            subscriber.checkSubscriberIdForDuplicate();
            subscriber.setSubscriberIndex(CounterLocalServiceUtil.increment(Subscriber.class.getName(), 1));
            subscriber.setEnableSelfCare(false);
            subscriber.setIsAffiliate(true);
            subscriber = SubscriberLocalServiceUtil.addAffiliateAsSubscriber(subscriber);
            LOGGER.info("Affiliate Subscriber : " + subscriber);
            subscriberDetail.setUserIndex(subscriber.getSubscriberIndex());
            affiliate.setUserIndex(subscriber.getSubscriberIndex());
            BeanUtils.copyProperties(affiliateSubscriberDetail, subscriberDetail);
            SubscriberDetailLocalServiceUtil.addSubscriberDetailAsAffiliate(subscriberDetail);
            LOGGER.info("Affiliate Subscriber Details : " + subscriberDetail);
        }
        catch (IllegalAccessException e)
        {
            LOGGER.error(e.getMessage());
            LOGGER.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_CREATE_AFFILATE_SUBSCRIBER, e, new String[0]);
        }
        catch (InvocationTargetException e)
        {
            LOGGER.error(e.getMessage());
            LOGGER.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_CREATE_AFFILATE_SUBSCRIBER, e, new String[0]);
        }
        catch (PortalException e)
        {
            LOGGER.error(e.getMessage());
            LOGGER.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_CREATE_AFFILATE_SUBSCRIBER, e, new String[0]);
        }
        catch (SystemException e)
        {
            LOGGER.error(e.getMessage());
            LOGGER.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_CREATE_AFFILATE_SUBSCRIBER, e, new String[0]);
        }
    }


    /**
     * Updates the details of an existing affiliate subscriber. This method applies
     * updates to the affiliate's subscriber and their detailed information. If the update
     * process encounters any issues, an AlepoRollBackException is thrown to indicate a
     * failure that requires a rollback.
     *
     * @param affiliate The affiliate associated with the subscriber to be updated.
     * @param affiliateSubscriber The subscriber whose information is to be updated.
     * @param affiliateSubscriberDetail The detailed information of the subscriber to be
     *            updated.
     * @throws AlepoRollBackException If an error occurs that necessitates a rollback of
     *             the update.
     *
     * @AIGeneratedComment.
     */
    public static void updateAffiliateSubscriber(Affiliates affiliate, AffiliateSubscriber affiliateSubscriber,
            AffiliateSubscriberDetail affiliateSubscriberDetail) throws AlepoRollBackException
    {
        try
        {
            String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "associateAffiliateWithPlan");
            boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
            LOGGER.info("Fetch Affiliate Subscriber of Subscriber Index : " + affiliate.getUserIndex());
            Subscriber actualSubscriber = SubscriberLocalServiceUtil.getSubscriber(affiliate.getUserIndex());
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(affiliate.getUserIndex());
            LOGGER.info("Affiliate Subscriber : " + actualSubscriber);
            LOGGER.info("Affiliate Subscriber Details : " + subscriberDetail);
            if (isAssociateAffiliateWithPlan)
            {
                BeanUtils.copyProperties(affiliateSubscriber, actualSubscriber);
                SubscriberLocalServiceUtil.updateAffiliateAsSubscriber(actualSubscriber);
                subscriberDetail.setAddress1(affiliateSubscriberDetail.get_address1());
                subscriberDetail.setMobile(affiliateSubscriberDetail.get_mobile());
                subscriberDetail.setEmail(affiliateSubscriberDetail.get_email());
                subscriberDetail.setState(affiliateSubscriberDetail.get_state());
                subscriberDetail.setCountry(affiliateSubscriberDetail.get_country());
                subscriberDetail.setZip(affiliateSubscriberDetail.get_zip());
                subscriberDetail.setCity(affiliateSubscriberDetail.get_city());
                SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
            }
        }
        catch (PortalException e)
        {
            LOGGER.error(e.getMessage());
            LOGGER.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_UPDATE_AFFILATE_SUBSCRIBER, e, new String[0]);
        }
        catch (SystemException e)
        {
            LOGGER.error(e.getMessage());
            LOGGER.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_UPDATE_AFFILATE_SUBSCRIBER, e, new String[0]);
        }
        catch (IllegalAccessException e)
        {
            LOGGER.error(e.getMessage());
            LOGGER.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_UPDATE_AFFILATE_SUBSCRIBER, e, new String[0]);
        }
        catch (InvocationTargetException e)
        {
            LOGGER.error(e.getMessage());
            LOGGER.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_UPDATE_AFFILATE_SUBSCRIBER, e, new String[0]);
        }
        catch (NumberFormatException e)
        {
            LOGGER.error(e.getMessage());
            LOGGER.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_UPDATE_AFFILATE_SUBSCRIBER, e, new String[0]);
        }
    }


    /**
     * Deletes an affiliate subscriber from the system. This method will remove the
     * subscriber's association with the provided affiliate. If the deletion process fails
     * due to a system error, an AlepoRollBackException is thrown.
     *
     * @param affiliate The affiliate from which the subscriber will be deleted.
     * @throws AlepoRollBackException If there is an error during the deletion process.
     *
     * @AIGeneratedComment.
     */
    // @AfterReturning(
    // pointcut = "execution(*
    // com.alepo.se.crm.reseller.service.impl.AffiliatesLocalServiceImpl.deleteAffiliates(com.alepo.se.crm.reseller.model.Affiliates))",
    // returning = "affiliate")
    public static void deleteAffiliateSubscriber(Affiliates affiliate) throws AlepoRollBackException
    {
        LOGGER.info("Deleting Affiliate Subscriber of Subscriber Index" + affiliate.getUserIndex());
        try
        {
            SubscriberLocalServiceUtil.deleteSubscriber(SubscriberLocalServiceUtil.getSubscriber(affiliate.getUserIndex()));
            SubscriberDetailLocalServiceUtil.deleteSubscriberDetail(SubscriberDetailLocalServiceUtil.getSubscriberDetail(affiliate.getUserIndex()));
            String deleteQuery = SqlQueriesUtil.getInstance().getQuery("AFFILIATE.USERDOCUMENTS.DELETE");
            deleteQuery = deleteQuery.replace("${SUBSCRIBERINDEX}", String.valueOf(affiliate.getUserIndex()));
            CustomQueryLocalServiceUtil.queryExecute(deleteQuery, null);
        }
        catch (PortalException e)
        {
            LOGGER.error(e.getMessage());
            LOGGER.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_UPDATE_AFFILATE_SUBSCRIBER, e, new String[0]);
        }
        catch (SystemException e)
        {
            LOGGER.error(e.getMessage());
            LOGGER.trace(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_UPDATE_AFFILATE_SUBSCRIBER, e, new String[0]);
        }
    }
}
