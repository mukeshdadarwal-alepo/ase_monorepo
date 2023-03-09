package com.alepo.product.ase.provisioning.executor.factory;

import org.apache.log4j.MDC;

import com.alepo.delegate.handler.Subsystem;
import com.alepo.product.ase.provisioning.executor.ScriptExecutor;
import com.alepo.product.ase.provisioning.model.ProvisioningCommandVO;
import com.alepo.product.ase.provisioning.model.ProvisioningList;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.StringPool;


public class AsyncProvisioningThreadExecutor implements Runnable
{

    ProvisioningList commandList;
    String requestId;
    private static Log logger = LogFactoryUtil.getLog(AsyncProvisioningThreadExecutor.class);

    public AsyncProvisioningThreadExecutor(ProvisioningList commandList, String requestId)
    {
        this.commandList = commandList;
        this.requestId = requestId;
    }


    @Override
    public void run()
    {
        MDC.put("RequestId", requestId);
        while (!commandList.isEmpty())
        {
            try
            {
                ProvisioningCommandVO provisioningCommandVO = commandList.poll();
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
        }
        MDC.remove("RequestId");
        requestId = null;
    }
}
