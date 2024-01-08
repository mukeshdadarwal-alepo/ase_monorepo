/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.billing;

import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.se.crm.subscriber.activity.billing.impl.BillingCommandLineExecutorImpl;
import com.alepo.se.crm.subscriber.activity.billing.impl.BillingSoapExecutorImpl;


// TODO: Auto-generated Javadoc
/**
 * The class BillingExecutorFactory acts as a factory for creating billing executor objects.
 */
public final class BillingExecutorFactory
{

    /**
     * Instantiates a new billing executor factory.
     */
    private BillingExecutorFactory()
    {
    }

    /**
     * The Class BillingCommandLineSingletonHelper.
     */
    private static class BillingCommandLineSingletonHelper
    {

        /** The Constant INSTANCE. */
        private static final BillingExecutor INSTANCE = new BillingCommandLineExecutorImpl();
    }
    
    /**
     * The Class BillingSoapSingletonHelper.
     */
    private static class BillingSoapSingletonHelper
    {

        /** The Constant INSTANCE. */
        private static final BillingExecutor INSTANCE = new BillingSoapExecutorImpl();
    }


    /**
     * Returns the billing executor instance.
     *
     * @return the billing executor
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
     * Checks and calls billing through Soap request.
     *
     * @return true, if successful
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
