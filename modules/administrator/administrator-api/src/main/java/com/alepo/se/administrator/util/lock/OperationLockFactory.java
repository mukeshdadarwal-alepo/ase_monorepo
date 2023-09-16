package com.alepo.se.administrator.util.lock;

import com.alepo.se.administrator.util.lock.CRMOperationLockImpl;
import com.alepo.se.administrator.util.lock.OperationLockService;
import com.liferay.portal.kernel.util.PropsUtil;


public class OperationLockFactory
{

    public static OperationLockService getLockObject()
    {
        return "CRM".equalsIgnoreCase(PropsUtil.get("alepo.application.name"))
                ? CRMOperationLockImpl.getInstance()
                : EMSOperationLockImpl.getInstance();
    }
}
