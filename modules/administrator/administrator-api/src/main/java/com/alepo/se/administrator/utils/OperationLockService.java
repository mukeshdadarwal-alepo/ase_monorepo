package com.alepo.se.administrator.utils;

import com.alepo.se.workflow.handler.DelegateContext;

public interface OperationLockService
{

    void createLockObject(DelegateContext ctx);

    void getUserOperationLock(DelegateContext ctx);
}
