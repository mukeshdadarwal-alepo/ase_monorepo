package com.alepo.se.crm.subscriber.aspect;

import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.subscriber.advice.helper.ProvisioningAdviceHelper;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * Provides aspect-oriented logic around subscriber provisioning operations.
 *
 * This class is designed to encapsulate cross-cutting concerns related to subscriber
 * provisioning, such as logging, security checks, or transaction management, separate
 * from the main business logic. It enhances modularity and reduces code duplication.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class SubscriberProvisioningAspect
{

    private static final Log logger = LogFactoryUtil.getLog(SubscriberProvisioningAspect.class);


    /**
     * Intercepts subscriber update operations to apply additional business logic or
     * validations. The method wraps around the join point where subscriber update is
     * being executed. It can modify the execution or perform actions before and after the
     * core logic.
     *
     * @param joinPoint The join point representing the subscriber update method call.
     * @return The result object from the proceeding join point method execution.
     * @throws Throwable if any exception is thrown during the advice execution.
     *
     * @AIGeneratedComment.
     */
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
        DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
        context.setValue(Subscriber.class.getName(), subscriber);
        context.setValue("detailedCompareResult", detailedCompareResult);
        context.setValue("event.update", !detailedCompareResult.isEmpty());
        return proceed;
    }
}