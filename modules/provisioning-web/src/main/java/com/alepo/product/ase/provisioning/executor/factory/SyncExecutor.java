package com.alepo.product.ase.provisioning.executor.factory;

import org.apache.log4j.MDC;

import com.alepo.delegate.handler.Subsystem;
import com.alepo.product.ase.provisioning.executor.ScriptExecutor;
import com.alepo.product.ase.provisioning.model.ProvisioningCommandVO;
import com.alepo.product.ase.provisioning.model.ProvisioningList;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.StringPool;


public class SyncExecutor implements IExecutor
{

    private static Log logger = LogFactoryUtil.getLog(SyncExecutor.class);

    @Override
    public void execute(ProvisioningCommandVO provisioningCommandVO)
    {
        logger.info("Executing script for provisioningCommandVO :" + provisioningCommandVO);
        try
        {
            ScriptExecutor.getInstance(provisioningCommandVO.getScriptFilePath()).executeProvisioning(provisioningCommandVO);
        }
        catch (RuntimeException e)
        {
            logger.error(e);
        }
    }


    @Override
    public void execute(ProvisioningList commandList)
    {
        while (!commandList.isEmpty())
        {
            try
            {
                ProvisioningCommandVO provisioningCommandVO = commandList.poll();
                MDC.put("instanceId", Subsystem.INSTANCE_ID + StringPool.DASH + provisioningCommandVO.getProvisioningTargetName());
                logger.debug("Triggering script for command, provisioningCommandVO :" + provisioningCommandVO);
                ScriptExecutor.getInstance(provisioningCommandVO.getScriptFilePath()).executeProvisioning(provisioningCommandVO);
                MDC.put("instanceId", Subsystem.INSTANCE_ID);
            }
            catch (RuntimeException e)
            {
                logger.error(e);
            }
        }
    }
}
