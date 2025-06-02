package com.alepo.se.crm.provisioning.custom.model;

import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.utils.UIHelper;


/**
 * Manages thread-local instances of ProvisioningCommandThreadObject.
 *
 * The ProvisioningCommandLocalThreadObject class is responsible for providing a
 * thread-local storage mechanism for ProvisioningCommandThreadObject instances. This
 * ensures that each thread handling a provisioning command has its own isolated state,
 * preventing interference between threads and maintaining thread safety in a concurrent
 * processing environment.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningCommandLocalThreadObject
{

    /**
     * Retrieves the ProvisioningCommandThreadObject associated with the current thread.
     * This method is designed to provide access to the thread-specific
     * ProvisioningCommandThreadObject stored in the ThreadLocal container. It ensures
     * that the provisioning state is managed on a per-thread basis, allowing for safe
     * concurrent operations.
     *
     * @return The ProvisioningCommandThreadObject associated with the current thread.
     *
     * @AIGeneratedComment.
     */
    public static ProvisioningCommandThreadObject getThreadObject()
    {
        ProvisioningCommandThreadObject object = provisioningItemThreadObject.get();
        if (object == null)
        {
            ProvisioningCommandThreadObject provisioningItemObj = new ProvisioningCommandThreadObject(
                    UIHelper.getNonNullStringValue(MDCHelper.get("RequestId")));
            provisioningItemThreadObject.set(provisioningItemObj);
        }
        return provisioningItemThreadObject.get();
    }


    /**
     * Sets the ProvisioningCommandThreadObject for the current thread. This method is
     * used to store a ProvisioningCommandThreadObject specific to the current thread in
     * the ThreadLocal container. It is important for maintaining thread confinement of
     * the provisioning process state.
     *
     * @param provisioningItemObj The ProvisioningCommandThreadObject to be associated
     *            with the current thread.
     *
     * @AIGeneratedComment.
     */
    public static void setObject(ProvisioningCommandThreadObject provisioningItemObj)
    {
        provisioningItemThreadObject.set(provisioningItemObj);
    }

    /**
     * ThreadLocal container for ProvisioningCommandThreadObject instances. This static
     * member holds a reference to a ThreadLocal object that ensures each thread has its
     * own instance of ProvisioningCommandThreadObject, providing thread-safe operations
     * when handling provisioning commands.
     *
     * @AIGeneratedComment.
     */
    private static ThreadLocal<ProvisioningCommandThreadObject> provisioningItemThreadObject = new ThreadLocal<ProvisioningCommandThreadObject>();
}
