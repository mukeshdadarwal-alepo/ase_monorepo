package com.alepo.se.crm.provisioning.executor;

import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandLocalThreadObject;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandThreadObject;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningList;
import com.alepo.se.crm.provisioning.executor.factory.ExecutorFactory;
import com.alepo.se.crm.provisioning.executor.factory.IExecutor;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.stream.Collectors;


public class ProvisioningCommandExecutor
{

    private static Log logger = LogFactoryUtil.getLog(ProvisioningCommandExecutor.class);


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
     * Executes the provisioning.
     * 
     * @param threadObject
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
