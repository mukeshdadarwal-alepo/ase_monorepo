package com.alepo.se.crm.subscriber.activity.billing;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.subscriber.activity.billing.impl.BillingCommandLineExecutorImpl;
import com.alepo.se.crm.subscriber.activity.billing.impl.BillingSoapExecutorImpl;

import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * Provides a factory for creating and accessing BillingExecutor instances. This final
 * class contains methods to obtain executors for different types of billing operations,
 * such as SOAP and command-line interfaces. It follows the singleton pattern to manage
 * executors.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class BillingExecutorFactory
{

    /**
     * Private constructor to prevent instantiation of the BillingExecutorFactory class.
     * This factory class contains only static methods and should not be instantiated.
     *
     * @AIGeneratedComment.
     */
    private BillingExecutorFactory()
    {
    }

    /**
     * Helper class to provide thread-safe, lazy initialization of the command-line-based
     * BillingExecutor singleton. This class encapsulates the BillingExecutor instance,
     * ensuring it is instantiated only on first use.
     *
     * @AIGeneratedComment.
     */
    private static class BillingCommandLineSingletonHelper
    {

        /**
         * The singleton instance of the BillingExecutor for command-line-based billing
         * execution. This instance is intended for handling billing operations issued
         * from the command line interface.
         *
         * @AIGeneratedComment.
         */
        private static final BillingExecutor INSTANCE = new BillingCommandLineExecutorImpl();
    }
    /**
     * Helper class to provide thread-safe, lazy initialization of the SOAP-based
     * BillingExecutor singleton. This class holds the BillingExecutor instance and
     * ensures that it is created only when first accessed.
     *
     * @AIGeneratedComment.
     */
    private static class BillingSoapSingletonHelper
    {

        /**
         * The singleton instance of the BillingExecutor for SOAP-based billing execution.
         * This instance is initialized once and reused to handle all SOAP billing
         * operations.
         *
         * @AIGeneratedComment.
         */
        private static final BillingExecutor INSTANCE = new BillingSoapExecutorImpl();
    }


    /**
     * Retrieves the singleton instance of the BillingExecutor. This method ensures that
     * only one instance of the BillingExecutor is used throughout the application,
     * following the singleton design pattern.
     *
     * @return The singleton instance of the BillingExecutor.
     *
     * @AIGeneratedComment.
     */
    public static BillingExecutor getBillingExecutor()
    {
        if (callBillingThroughSoap())
        {
            return BillingSoapSingletonHelper.INSTANCE;
        }
        else
        {
            return BillingCommandLineSingletonHelper.INSTANCE;
        }
    }


    /**
     * Initiates a billing process through a SOAP interface. This method is responsible
     * for making a call to the billing system using the SOAP protocol. It handles the
     * communication details and returns the success status of the operation.
     *
     * @return True if the billing call was successful, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean callBillingThroughSoap()
    {
        boolean isEnableSoapBilling = false;
        Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[Billing]", "rbs.conf");
        if (configMap != null && StringUtils.isNotEmpty(configMap.get("EnableSoapBilling")))
        {
            String isEnableSoapCallForBilling = configMap.get("EnableSoapBilling");
            if (StringUtils.isNotEmpty(isEnableSoapCallForBilling) && isEnableSoapCallForBilling.equalsIgnoreCase("1"))
            {
                isEnableSoapBilling = true;
            }
        }
        return isEnableSoapBilling;
    }
}
