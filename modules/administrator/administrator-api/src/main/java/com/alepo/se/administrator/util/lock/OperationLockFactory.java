package com.alepo.se.administrator.util.lock;

import com.alepo.se.administrator.util.lock.CRMOperationLockImpl;
import com.alepo.se.administrator.util.lock.OperationLockService;
import com.liferay.portal.kernel.util.PropsUtil;


/**
 * The OperationLockFactory class is a factory for creating and managing
 * OperationLockService instances. It encapsulates the logic for ensuring that a single
 * instance of OperationLockService is created and reused throughout the application,
 * providing a centralized point of control for operation locks.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class OperationLockFactory
{

    /**
     * Provides a singleton instance of OperationLockService which is responsible for
     * managing operation locks. This method ensures that only one lock object is used
     * across the application, thereby preventing concurrent execution of critical
     * sections that could lead to data corruption.
     *
     * @return A singleton instance of OperationLockService.
     *
     * @AIGeneratedComment.
     */
    public static OperationLockService getLockObject()
    {
        return "CRM".equalsIgnoreCase(PropsUtil.get("alepo.application.name"))
                ? CRMOperationLockImpl.getInstance()
                : EMSOperationLockImpl.getInstance();
    }
}
