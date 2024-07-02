package com.alepo.se.crm.reseller.advice.helper;

import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriber;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.aspectj.lang.JoinPoint;


/**
 * The ResellerAdviceHelper class provides static methods to manage affiliate subscribers.
 * It includes operations to add, update, and delete subscribers for affiliates.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ResellerAdviceHelper
{

    private static final Log logger = LogFactoryUtil.getLog(ResellerAdviceHelper.class);


    /**
     * Adds a new subscriber to an affiliate in the system.
     *
     * @param affiliate The affiliate under which the new subscriber will be registered.
     * @param affiliateSubscriber The subscriber to be added.
     * @param affiliateSubscriberDetail The details of the new subscriber.
     *
     * @AIGeneratedComment.
     */
    public static void addSubscriberAffiliate(Affiliates affiliate, AffiliateSubscriber affiliateSubscriber,
            AffiliateSubscriberDetail affiliateSubscriberDetail)
    {
        try
        {
            Class<?> clazz = Class.forName("com.alepo.se.crm.subscriber.aspect.AffiliateSubscriberAdviceUtil");
            Method method = clazz.getMethod("addSubscriberAffiliate", Affiliates.class, AffiliateSubscriber.class, AffiliateSubscriberDetail.class);
            method.invoke(null, affiliate, affiliateSubscriber, affiliateSubscriberDetail);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException
                | InvocationTargetException e)
        {
            logger.debug("User provisioning queue failed to initiate addSubscriberAffiliate" + e.getMessage());
        }
    }


    /**
     * Updates the details of an existing affiliate subscriber in the system.
     *
     * @param affiliate The affiliate to which the subscriber belongs.
     * @param affiliateSubscriber The subscriber whose information is to be updated.
     * @param affiliateSubscriberDetail The new details to be applied to the subscriber.
     *
     * @AIGeneratedComment.
     */
    public static void updateAffiliateSubscriber(Affiliates affiliate, AffiliateSubscriber affiliateSubscriber,
            AffiliateSubscriberDetail affiliateSubscriberDetail)
    {
        try
        {
            Class<?> clazz = Class.forName("com.alepo.se.crm.subscriber.aspect.AffiliateSubscriberAdviceUtil");
            Method method = clazz.getMethod("updateAffiliateSubscriber", Affiliates.class, AffiliateSubscriber.class,
                    AffiliateSubscriberDetail.class);
            method.invoke(null, affiliate, affiliateSubscriber, affiliateSubscriberDetail);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException
                | InvocationTargetException e)
        {
            logger.debug("User provisioning queue failed to initiate addSubscriberAffiliate" + e.getMessage());
        }
    }


    /**
     * Removes an affiliate's subscriber from the system.
     *
     * @param affiliate The affiliate whose subscriber is to be deleted.
     *
     * @AIGeneratedComment.
     */
    public static void deleteAffiliateSubscriber(Affiliates affiliate)
    {
        try
        {
            Class<?> clazz = Class.forName("com.alepo.se.crm.subscriber.aspect.AffiliateSubscriberAdviceUtil");
            Method method = clazz.getMethod("deleteAffiliateSubscriber", Affiliates.class);
            method.invoke(null, affiliate);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException
                | InvocationTargetException e)
        {
            logger.debug("Provisioning queue failed to initiate checkProvisioningForUpdateOperation" + e.getMessage());
        }
    }
}