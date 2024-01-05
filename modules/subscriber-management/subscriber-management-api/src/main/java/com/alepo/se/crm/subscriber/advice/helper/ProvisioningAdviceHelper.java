package com.alepo.se.crm.subscriber.advice.helper;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;


public class ProvisioningAdviceHelper
{

    private static final Log logger = LogFactoryUtil.getLog(ProvisioningAdviceHelper.class);


    public static void checkProvisioningForUpdateOperation(Subscriber subscriber, Map<String, Result> detailedCompareResult)
            throws AlepoCustomException
    {
        try
        {
            Class<?> clazz = Class.forName("com.alepo.se.crm.provisioning.advice.ProvisioningAdviceUtil");
            Method method = clazz.getMethod("checkProvisioningForUpdateOperation", Subscriber.class, Map.class);
            method.invoke(null, subscriber, detailedCompareResult);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException
                | InvocationTargetException e)
        {
            logger.debug("Provisioning queue failed to initiate checkProvisioningForUpdateOperation" + e.getMessage());
        }
    }


    public static void serviceTransactionProvisioningAdviceWrapper(ServicesTransactions servicesTransactions, String provisioningCommand)
            throws AlepoCustomException
    {
        try
        {
            Class<?> clazz = Class.forName("com.alepo.se.crm.provisioning.advice.ProvisioningAdviceUtil");
            Method method = clazz.getMethod("serviceTransactionProvisioningAdviceWrapper", ServicesTransactions.class, String.class);
            method.invoke(clazz, servicesTransactions, provisioningCommand);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException
                | InvocationTargetException e)
        {
            logger.debug("Provisioning queue failed to initiate checkProvisioningForUpdateOperation" + e.getMessage());
        }
    }
}