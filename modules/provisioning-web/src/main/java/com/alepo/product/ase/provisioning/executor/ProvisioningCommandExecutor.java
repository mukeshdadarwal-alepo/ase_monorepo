package com.alepo.product.ase.provisioning.executor;

import java.util.stream.Collectors;

import com.alepo.product.ase.provisioning.executor.factory.ExecutorFactory;
import com.alepo.product.ase.provisioning.executor.factory.IExecutor;
import com.alepo.product.ase.provisioning.model.ProvisioningCommandLocalThreadObject;
import com.alepo.product.ase.provisioning.model.ProvisioningCommandThreadObject;
import com.alepo.product.ase.provisioning.model.ProvisioningList;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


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
        logger.debug("threadObject.getCommandList :" + threadObject.getCommandList());
        if (!threadObject.getCommandList().isEmpty())
        {
            asyncCommandList = (ProvisioningList) threadObject.getCommandList().stream().filter(pro -> pro.isAsync())
                    .collect(Collectors.toCollection(ProvisioningList::new));
            syncCommandList = (ProvisioningList) threadObject.getCommandList().stream().filter(pro -> !pro.isAsync())
                    .collect(Collectors.toCollection(ProvisioningList::new));
            threadObject.resetCommandList();
            logger.debug("threadObject.asyncCommandList  :" + asyncCommandList);
            logger.debug("threadObject.syncCommandList  :" + syncCommandList);
            // Executing async provisioning command list
            IExecutor asyncExecutor = ExecutorFactory.getInstance(true);
            asyncExecutor.execute(asyncCommandList);
            // Executing sync provisioning command list
            IExecutor syncExecutor = ExecutorFactory.getInstance(false);
            syncExecutor.execute(syncCommandList);
            logger.info("asyncCommandList size :" + asyncCommandList.size() + ", syncCommandList size :" + syncCommandList.size());
        }
    }
}
