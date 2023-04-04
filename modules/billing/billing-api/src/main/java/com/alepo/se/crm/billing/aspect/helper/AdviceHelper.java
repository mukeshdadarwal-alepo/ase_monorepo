/*
 * Alepo Copyright
 */
package com.alepo.se.crm.billing.aspect.helper;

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
public class AdviceHelper
{

    private static final Log logger = LogFactoryUtil.getLog(AdviceHelper.class);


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
