/*
 * Alepo Copyright
 */
package com.alepo.product.ase.provisioning.advice;

import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.aspectj.lang.ProceedingJoinPoint;

import com.alepo.ase.util.BaseModalComparator;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class CustomerUpdateProvisioningAdvice provides advice on operation that updates
 * the customer provisioning.
 */
public class CustomerUpdateProvisioningAdvice
{

    /** The _log. */
    static Log logger = LogFactoryUtil.getLog(CustomerUpdateProvisioningAdvice.class);

    /**
     * Advices around the customer update provisioning.
     * 
     * @param joinPoint the join point
     * @return the object
     * @throws Throwable the throwable
     */
    public Object aroundCustomerUpdateProvisioningAdvice(ProceedingJoinPoint joinPoint) throws Throwable
    {
        logger.debug("Provisioning queue initiated for subscriber update operation!");
        Subscriber subscriber = null;
        SubscriberDetail userDetails = null;
        long subscriberIndex = 0;
        //
        if (joinPoint.getArgs()[0] instanceof com.alepo.product.ase.model.Subscriber)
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
        Map<String, BaseModalComparator.Result> usersCompareResult = BaseModalComparator.compareWithOriginal(subscriber, "Subscriber");
        Map<String, BaseModalComparator.Result> detailedCompareResult = BaseModalComparator.compareWithOriginal(userDetails, "SubscriberDetail");
        Object proceed = joinPoint.proceed();
        if (MapUtils.isNotEmpty(usersCompareResult))
        {
            detailedCompareResult.putAll(usersCompareResult);
        }
        if (MapUtils.isNotEmpty(detailedCompareResult))
        {
            logger.info("Compare modal object result [" + detailedCompareResult + "]");
            ProvisioningAdviceUtil.checkProvisioningForUpdateOperation(subscriber, detailedCompareResult);
        }
        return proceed;
    }
}
