package com.alepo.se.crm.provisioning.executor.factory;

import com.alepo.crm.provisioning.client.threadlocal.TokenObjectThreadLocal;
import com.alepo.crm.provisioning.client.threadlocal.TokenThreadObject;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningList;
import com.alepo.se.crm.provisioning.executor.ScriptExecutor;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;


/**
 * The AsyncProvisioningThreadExecutor class is designed to handle asynchronous
 * provisioning tasks. It implements the Runnable interface, allowing instances of this
 * class to be executed by a thread. The class manages a list of provisioning commands and
 * executes them when the thread is run.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AsyncProvisioningThreadExecutor implements Runnable
{

    ProvisioningList commandList;
    String requestId;
    private UserThreadObject userThreadObject;
    private static Log logger = LogFactoryUtil.getLog(AsyncProvisioningThreadExecutor.class);
    TokenThreadObject tokenThreadObject;
    private ServiceContext serviceContext;
    private long companyId;

    /**
     * Constructs an AsyncProvisioningThreadExecutor with the specified list of
     * provisioning commands, request identifier, and token thread object. This
     * constructor is called to create a new executor that can run the provisioning
     * commands in a separate thread.
     *
     * @param commandList The list of provisioning commands to be executed.
     * @param requestId The unique identifier for the provisioning request.
     * @param tokenThreadObject The token object that manages thread synchronization and
     *            state.
     * @param serviceContext
     *
     * @AIGeneratedComment.
     */
    public AsyncProvisioningThreadExecutor(ProvisioningList commandList, String requestId, TokenThreadObject tokenThreadObject,
            UserThreadObject userThreadObject, ServiceContext serviceContext,long companyId)
    {
        this.commandList = commandList;
        this.requestId = requestId;
        this.tokenThreadObject = tokenThreadObject;
        this.userThreadObject = userThreadObject;
        this.serviceContext = serviceContext;
        this.companyId=companyId;
    }


    /**
     * Executes the provisioning commands contained within the commandList. This method is
     * invoked when the thread starts and iterates over the commands to process them
     * asynchronously.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
            MDCHelper.put("RequestId", requestId);
            TokenObjectThreadLocal.setObject(this.tokenThreadObject);
            UserObjectThreadLocal.setObject(userThreadObject);
            ServiceContextThreadLocal.pushServiceContext(serviceContext);
            while (!commandList.isEmpty())
            {
                ProvisioningCommandVO provisioningCommandVO = null;
                try
                {
                    provisioningCommandVO = commandList.poll();
                    MDCHelper.put("subscriberIndex", Long.toString(provisioningCommandVO.getSubscriberIndex()));
                    MDCHelper.put("instanceId", Subsystem.INSTANCE_ID + StringPool.DASH + provisioningCommandVO.getProvisioningTargetName());
                    logger.debug("Triggering script for command, provisioningCommandVO :" + provisioningCommandVO);
                    ScriptExecutor.getInstance(provisioningCommandVO.getScriptFilePath()).executeProvisioning(provisioningCommandVO);
                    MDCHelper.remove("instanceId");
                    MDCHelper.remove("subscriberIndex");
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
            MDCHelper.removeMDCValuesFromContext();
            requestId = null;
            commandList = null;
            tokenThreadObject = null;
            TokenObjectThreadLocal.remove();
            UserObjectThreadLocal.remove();
            ServiceContextThreadLocal.popServiceContext();
            CompanyThreadLocal.setCompanyId(0L);
            companyId=0;
            
        }
    }
}
