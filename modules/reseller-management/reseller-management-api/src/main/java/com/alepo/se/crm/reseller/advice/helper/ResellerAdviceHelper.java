package com.alepo.se.crm.reseller.advice.helper;

import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriber;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.aspectj.lang.JoinPoint;


// TODO: Auto-generated Javadoc
/**
 * The class ProvisioningQueueUtil contains utility methods which stores the command for
 * performing the provisioning queue operation.
 */
public class ResellerAdviceHelper
{

    private static final Log logger = LogFactoryUtil.getLog(ResellerAdviceHelper.class);


    public static void addSubscriberAffiliate(Affiliates affiliate, AffiliateSubscriber affiliateSubscriber,
            AffiliateSubscriberDetail affiliateSubscriberDetail)
    {
        try
        {
            Class<?> clazz = Class.forName("com.alepo.se.crm.subscriber.aspect.AffiliateSubscriberAdviceUtil");
            Method method = clazz.getMethod("addSubscriberAffiliate", Affiliates.class, AffiliateSubscriber.class,
                    AffiliateSubscriberDetail.class);
            method.invoke(null, affiliate, affiliateSubscriber, affiliateSubscriberDetail);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException
                | InvocationTargetException e)
        {
            logger.debug("User provisioning queue failed to initiate addSubscriberAffiliate" + e.getMessage());
        }
    }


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