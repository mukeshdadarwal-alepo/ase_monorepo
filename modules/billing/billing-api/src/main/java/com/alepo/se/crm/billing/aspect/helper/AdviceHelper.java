package com.alepo.se.crm.billing.aspect.helper;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.aspectj.lang.JoinPoint;


/**
 * Serves as a utility class providing methods related to payment advice processing.
 *
 * This class contains helper methods that facilitate various tasks associated with
 * payment advice such as logging, notification, or data manipulation. It is typically
 * used in conjunction with aspects that handle cross-cutting concerns in the payment
 * process.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AdviceHelper
{

    private static final Log logger = LogFactoryUtil.getLog(AdviceHelper.class);


    /**
     * Intercepts the payment advice process after payment completion.
     *
     * This method is designed to work as an aspect, triggered after the execution of the
     * payment advice logic. It uses AOP (Aspect-Oriented Programming) to inject
     * additional behavior without modifying the actual payment advice logic. The
     * JoinPoint provides context information and can be used to log details or perform
     * audits.
     *
     * @param joinPoint The AOP join point providing context around the intercepted method
     *            call.
     *
     * @AIGeneratedComment.
     */
    public static void postPaymentAdvice(JoinPoint joinPoint)
    {
        try
        {
            Class<?> clazz = Class.forName("com.alepo.se.crm.subscriber.activity.aspect.helper.PostPaymentAdviceHelper");
            Method method = clazz.getMethod("postPaymentAdvice", JoinPoint.class);
            method.invoke(null, joinPoint);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException
                | InvocationTargetException e)
        {
            logger.debug("Provisioning queue failed to initiate checkProvisioningForUpdateOperation" + e.getMessage());
        }
    }
}
