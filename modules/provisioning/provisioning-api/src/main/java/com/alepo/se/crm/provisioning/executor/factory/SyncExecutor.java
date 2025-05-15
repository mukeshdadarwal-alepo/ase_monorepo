package com.alepo.se.crm.provisioning.executor.factory;

import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningList;
import com.alepo.se.crm.provisioning.executor.ScriptExecutor;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The SyncExecutor class, responsible for synchronous execution of provisioning commands.
 *
 * This class implements the IExecutor interface and provides mechanisms to execute
 * provisioning commands either individually or in a batch. It ensures that commands are
 * executed in the order they are received, and maintains consistency and integrity during
 * the execution.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SyncExecutor implements IExecutor
{

    private static Log logger = LogFactoryUtil.getLog(SyncExecutor.class);


    /**
     * Executes a single provisioning command represented by a ProvisioningCommandVO
     * object. This method processes the command and applies the necessary changes to the
     * system as per the command's specifications. It is used for individual provisioning
     * operations.
     *
     * @param provisioningCommandVO The provisioning command value object containing the
     *            details of the command to be executed.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Executes a batch of provisioning commands provided in the form of a
     * ProvisioningList. Each command in the list is processed in sequence. This method is
     * typically used for bulk operations where multiple provisioning commands need to be
     * executed as a single transactional operation.
     *
     * @param commandList The list of provisioning commands to be executed.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void execute(ProvisioningList commandList)
    {
        while (!commandList.isEmpty())
        {
            try
            {
                ProvisioningCommandVO provisioningCommandVO = commandList.poll();
                MDCHelper.put("instanceId", Subsystem.INSTANCE_ID + StringPool.DASH + provisioningCommandVO.getProvisioningTargetName());
                logger.debug("Triggering script for command, provisioningCommandVO :" + provisioningCommandVO);
                ScriptExecutor.getInstance(provisioningCommandVO.getScriptFilePath()).executeProvisioning(provisioningCommandVO);
                MDCHelper.put("instanceId", Subsystem.INSTANCE_ID);
            }
            catch (RuntimeException e)
            {
                logger.error(e);
            }
        }
    }
}
