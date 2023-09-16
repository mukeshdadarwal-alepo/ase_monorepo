package com.alepo.se.administrator.utils;

import com.alepo.se.administrator.utils.CRMOperationLockImpl;
import com.alepo.se.administrator.utils.OperationLockService;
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
