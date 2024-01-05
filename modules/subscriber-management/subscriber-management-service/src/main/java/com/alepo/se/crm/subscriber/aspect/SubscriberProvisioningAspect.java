package com.alepo.se.crm.subscriber.aspect;

import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.subscriber.advice.helper.ProvisioningAdviceHelper;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class SubscriberProvisioningAspect
{

    private static final Log logger = LogFactoryUtil.getLog(SubscriberProvisioningAspect.class);


    @Around("within(com.alepo.se.crm.subscriber.service.base.*) && (execution(* com.alepo.se.crm.subscriber.service.base.SubscriberLocalServiceBaseImpl.updateSubscriber(..)) || execution(* com.alepo.se.crm.subscriber.service.base.SubscriberDetailLocalServiceBaseImpl.updateSubscriberDetail(..)))")
    public Object subscriberUpdateAdvice(ProceedingJoinPoint joinPoint) throws Throwable
    {
        logger.debug("Provisioning queue initiated for subscriber update operation!");
        Subscriber subscriber = null;
        SubscriberDetail userDetails = null;
        long subscriberIndex = 0;
        //
        if (joinPoint.getArgs()[0] instanceof Subscriber)
        {
            subscriber = (Subscriber) joinPoint.getArgs()[0];
            subscriberIndex = subscriber.getSubscriberIndex();
            userDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        }
        if (joinPoint.getArgs()[0] instanceof SubscriberDetail)
        {
            userDetails = (SubscriberDetail) joinPoint.getArgs()[0];
            subscriberIndex = userDetails.getUserIndex();
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        }
        Map<String, Result> usersCompareResult = SubscriberLocalServiceUtil.compareWithOriginal(subscriber);
        Map<String, Result> detailedCompareResult = SubscriberDetailLocalServiceUtil.compareWithOriginal(userDetails);
        Object proceed = joinPoint.proceed();
        if (MapUtils.isNotEmpty(usersCompareResult))
        {
            detailedCompareResult.putAll(usersCompareResult);
        }
        if (MapUtils.isNotEmpty(detailedCompareResult))
        {
            logger.info("Compare modal object result [" + detailedCompareResult + "]");
            ProvisioningAdviceHelper.checkProvisioningForUpdateOperation(subscriber, detailedCompareResult);
            logger.info(" provisioningService 2");
        }
        return proceed;
    }
}