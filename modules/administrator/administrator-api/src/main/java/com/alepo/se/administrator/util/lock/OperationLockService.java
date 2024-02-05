package com.alepo.se.administrator.util.lock;

import com.alepo.se.workflow.handler.DelegateContext;


public interface OperationLockService
{

    void createLockObject(DelegateContext ctx);


    void getUserOperationLock(DelegateContext ctx);
}
