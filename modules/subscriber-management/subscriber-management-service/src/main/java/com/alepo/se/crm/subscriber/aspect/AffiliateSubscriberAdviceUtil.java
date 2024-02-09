/*
 * Alepo Copyright
 */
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
 * The class AffiliateSubscriberAdvice maintains the cross cutting concerns of affiliate
 * subscribers, manages addition, removal and update of affiliate subscribers.
 */
public class AffiliateSubscriberAdviceUtil
{

    /** The Constant LOGGER. */
    private static final Log LOGGER = LogFactoryUtil.getLog(AffiliateSubscriberAdviceUtil.class.getName());


    /**
     * Cross cutting concern to add a new subscriber affiliate.
     *
     * @param jp the jp
     * @param affiliate the affiliate
     * @param affiliateSubscriber the affiliate subscriber
     * @param affiliateSubscriberDetail the affiliate subscriber detail
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Cross cutting concern to update the affiliate subscriber.
     *
     * @param jp the jp
     * @param affiliate the affiliate
     * @param affiliateSubscriber the affiliate subscriber
     * @param affiliateSubscriberDetail the affiliate subscriber detail
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Cross cutting concern to delete an affiliate subscriber.
     *
     * @param jp the jp
     * @param affiliate the affiliate
     * @throws AlepoRollBackException the alepo roll back exception
     */
    //@AfterReturning(
    //        pointcut = "execution(* com.alepo.se.crm.reseller.service.impl.AffiliatesLocalServiceImpl.deleteAffiliates(com.alepo.se.crm.reseller.model.Affiliates))",
    //        returning = "affiliate")
    public static void deleteAffiliateSubscriber(Affiliates affiliate) throws AlepoRollBackException
    {
        LOGGER.info("Deleting Affiliate Subscriber of Subscriber Index" + affiliate.getUserIndex());
        try
        {
            SubscriberLocalServiceUtil.deleteSubscriber(SubscriberLocalServiceUtil.getSubscriber(affiliate.getUserIndex()));
            SubscriberDetailLocalServiceUtil.deleteSubscriberDetail(SubscriberDetailLocalServiceUtil.getSubscriberDetail(affiliate.getUserIndex()));
            CustomQueryLocalServiceUtil.queryExecute("DELETE FROM USERDOCUMENTS WHERE" + " SUBSCRIBERINDEX = " + affiliate.getUserIndex(), null);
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
