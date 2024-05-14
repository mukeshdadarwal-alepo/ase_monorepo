package com.alepo.se.crm.provisioning.executor.factory;

import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningList;
import com.alepo.se.crm.provisioning.executor.ScriptExecutor;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.apache.log4j.MDC;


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
