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


/**
 * Provides helper methods to manage provisioning advice for service transactions.
 *
 * The ProvisioningAdviceHelper class contains static methods that assist in handling the
 * provisioning logic for subscribers and services. It is designed to encapsulate the
 * complexity of provisioning operations and provide a clear interface for the business
 * logic to interact with provisioning systems.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningAdviceHelper
{

    private static final Log logger = LogFactoryUtil.getLog(ProvisioningAdviceHelper.class);


    /**
     * Checks if provisioning is necessary for an update operation on a Subscriber object.
     * This method compares the current state of the subscriber with the desired state and
     * determines if a provisioning update is required. The results of the comparison are
     * provided in the detailedCompareResult map.
     *
     * @param subscriber The subscriber object to be checked for provisioning
     *            requirements.
     * @param detailedCompareResult A map containing the results of the detailed
     *            comparison between current and desired states.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Wraps the provisioning advice logic for a given service transaction and
     * provisioning command. This method is intended to apply provisioning advice to the
     * service transaction based on the command. It acts as an intermediary to abstract
     * the complexity of the provisioning operations.
     *
     * @param servicesTransactions The service transaction object that requires
     *            provisioning advice.
     * @param provisioningCommand The specific provisioning command to be applied to the
     *            service transaction.
     *
     * @AIGeneratedComment.
     */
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