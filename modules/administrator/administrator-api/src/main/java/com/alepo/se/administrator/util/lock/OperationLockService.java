package com.alepo.se.administrator.util.lock;

import com.alepo.se.workflow.handler.DelegateContext;


/**
 * The OperationLockService interface declares methods for managing operation locks within
 * the system.
 *
 * It provides the ability to lock and unlock resources to prevent concurrent
 * modifications and ensure data consistency during operations. Implementing classes are
 * expected to handle the logic for acquiring and releasing locks on resources identified
 * by unique keys.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public interface OperationLockService
{

    void createLockObject(DelegateContext ctx);


    void getUserOperationLock(DelegateContext ctx);
}
