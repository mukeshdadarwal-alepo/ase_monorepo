package com.alepo.se.crm.provisioning.executor.factory;

import com.alepo.crm.provisioning.client.threadlocal.TokenObjectThreadLocal;
import com.alepo.crm.provisioning.client.threadlocal.TokenThreadObject;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningList;
import com.alepo.se.crm.provisioning.executor.ScriptExecutor;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.apache.log4j.MDC;


public class AsyncProvisioningThreadExecutor implements Runnable
{

    ProvisioningList commandList;
    String requestId;
    UserThreadObject userThreadObject;
    private static Log logger = LogFactoryUtil.getLog(AsyncProvisioningThreadExecutor.class);
    TokenThreadObject tokenThreadObject;


    public AsyncProvisioningThreadExecutor(ProvisioningList commandList, String requestId, TokenThreadObject tokenThreadObject)
    {
        this.commandList = commandList;
        this.requestId = requestId;
        this.tokenThreadObject = tokenThreadObject;
    }


    @Override
    public void run()
    {
        try
        {
            MDC.put("RequestId", requestId);
            TokenObjectThreadLocal.setObject(this.tokenThreadObject);
            while (!commandList.isEmpty())
            {
                ProvisioningCommandVO provisioningCommandVO = null;
                try
                {
                    provisioningCommandVO = commandList.poll();
                    MDC.put("subscriberIndex", provisioningCommandVO.getSubscriberIndex());
                    MDC.put("instanceId", Subsystem.INSTANCE_ID + StringPool.DASH + provisioningCommandVO.getProvisioningTargetName());
                    logger.debug("Triggering script for command, provisioningCommandVO :" + provisioningCommandVO);
                    ScriptExecutor.getInstance(provisioningCommandVO.getScriptFilePath()).executeProvisioning(provisioningCommandVO);
                    MDC.remove("instanceId");
                    MDC.remove("subscriberIndex");
                }
                catch (RuntimeException e)
                {
                    logger.error(e);
                }
                finally
                {
                    provisioningCommandVO = null;
                }
            }
        }
        finally
        {
            MDC.remove("RequestId");
            requestId = null;
            commandList = null;
            tokenThreadObject = null;
            TokenObjectThreadLocal.remove();
        }
    }
}
