/*
 * Alepo Copyright
 */
package com.alepo.se.crm.provisioning.custom.model;

import com.alepo.se.workflow.utils.UIHelper;

import org.apache.log4j.MDC;


/**
 * The class ProvisioningLocalThreadObject allows to implement the local provisioning
 * thread objects for different systems.
 */
public class ProvisioningCommandLocalThreadObject
{

    /**
     * Returns the provisioning thread object.
     *
     * @return the thread object
     */
    public static ProvisioningCommandThreadObject getThreadObject()
    {
        ProvisioningCommandThreadObject object = provisioningItemThreadObject.get();
        if (object == null)
        {
            ProvisioningCommandThreadObject provisioningItemObj = new ProvisioningCommandThreadObject(
                    UIHelper.getNonNullStringValue(MDC.get("RequestId")));
            provisioningItemThreadObject.set(provisioningItemObj);
        }
        return provisioningItemThreadObject.get();
    }


    /**
     * Sets the provisioning thread object.
     *
     * @param threadObject the new object
     */
    public static void setObject(ProvisioningCommandThreadObject provisioningItemObj)
    {
        provisioningItemThreadObject.set(provisioningItemObj);
    }

    /** The _thread local. */
    private static ThreadLocal<ProvisioningCommandThreadObject> provisioningItemThreadObject = new ThreadLocal<ProvisioningCommandThreadObject>();
}
