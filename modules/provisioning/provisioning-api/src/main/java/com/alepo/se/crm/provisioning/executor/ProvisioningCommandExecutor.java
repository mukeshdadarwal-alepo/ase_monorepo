package com.alepo.se.crm.provisioning.executor;

import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandLocalThreadObject;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandThreadObject;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningList;
import com.alepo.se.crm.provisioning.executor.factory.ExecutorFactory;
import com.alepo.se.crm.provisioning.executor.factory.IExecutor;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.stream.Collectors;


/**
 * The ProvisioningCommandExecutor class is responsible for executing provisioning
 * commands that are essential for setting up or modifying services for customers. It
 * manages the command execution flow, ensuring that all provisioning activities are
 * performed in the correct sequence and handling any errors that may occur during the
 * process.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningCommandExecutor
{

    private static Log logger = LogFactoryUtil.getLog(ProvisioningCommandExecutor.class);


    /**
     * Processes the command represented by the statusCode. This method determines the
     * appropriate action to take based on the statusCode provided, which may involve
     * invoking different provisioning or error handling procedures.
     *
     * @param statusCode The status code that dictates the command processing logic.
     *
     * @AIGeneratedComment.
     */
    public void processCommand(long statusCode)
    {
        ProvisioningCommandThreadObject threadObject = ProvisioningCommandLocalThreadObject.getThreadObject();
        if (statusCode == 0)
        {
            executeProvisioning(threadObject);
        }
        else
        {
            threadObject.resetAndDeletePending();
        }
        ProvisioningCommandLocalThreadObject.setObject(null);
    }


    /**
     * Executes provisioning commands using the provided threadObject. This method is
     * responsible for handling the provisioning logic, which includes interpreting the
     * command, interacting with network elements, and updating the system state
     * accordingly.
     *
     * @param threadObject The object containing provisioning command details and context.
     *
     * @AIGeneratedComment.
     */
    public void executeProvisioning(ProvisioningCommandThreadObject threadObject)
    {
        ProvisioningList asyncCommandList = null;
        ProvisioningList syncCommandList = null;
        logger.debug("thread Object Command List : " + threadObject.getCommandList());
        if (!threadObject.getCommandList().isEmpty())
        {
            asyncCommandList = (ProvisioningList) threadObject.getCommandList().stream().filter(pro -> pro.isAsync())
                    .collect(Collectors.toCollection(ProvisioningList::new));
            syncCommandList = (ProvisioningList) threadObject.getCommandList().stream().filter(pro -> !pro.isAsync())
                    .collect(Collectors.toCollection(ProvisioningList::new));
            threadObject.resetCommandList();
            logger.debug("Thread Object async Command List : " + asyncCommandList);
            logger.debug("Thread Object sync Command List : " + syncCommandList);
            // Executing async provisioning command list
            IExecutor asyncExecutor = ExecutorFactory.getInstance(true);
            asyncExecutor.execute(asyncCommandList);
            // Executing sync provisioning command list
            IExecutor syncExecutor = ExecutorFactory.getInstance(false);
            syncExecutor.execute(syncCommandList);
            logger.info("async Command List size : " + asyncCommandList.size() + ", sync Command List size : " + syncCommandList.size());
        }
    }
}
