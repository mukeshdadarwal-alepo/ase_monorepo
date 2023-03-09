package com.alepo.product.ase.provisioning.producer;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.PipelineOperationsConstants;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandlerThreadLocal;
import com.alepo.delegate.processor.base.ProvisioningErrorKeys;
import com.alepo.product.ase.model.ProvisioningTargets;
import com.alepo.product.ase.model.ServiceParameters;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.provisioning.model.ProvisioningCommandLocalThreadObject;
import com.alepo.product.ase.provisioning.model.ProvisioningCommandThreadObject;
import com.alepo.product.ase.provisioning.model.ProvisioningCommandVO;
import com.alepo.product.ase.provisioning.util.ProvisioningUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.StringPool;


public class ProvisioningCommandProducer
{

    long subscriberIndex;
    long serviceTransactionIndex;
    String provisioningHook;
    String operationName;
    ProvisioningTargets provisioningTargets;
    Map<String, Object> entityMap;
    DelegateContext context;
    //
    ProvisioningCommandThreadObject provisioningItemThreadObject;
    //
    private static Log logger = LogFactoryUtil.getLog(ProvisioningCommandProducer.class);

    public ProvisioningCommandProducer(long subscriberIndex, long serviceTransactionIndex, Map<String, Object> entityMap, String provisioningHook,
            ProvisioningTargets provisioningTargets)
    {
        this.subscriberIndex = subscriberIndex;
        this.serviceTransactionIndex = serviceTransactionIndex;
        this.provisioningHook = provisioningHook;
        this.provisioningTargets = provisioningTargets;
        this.entityMap = entityMap;
        this.context = DelegateHandlerThreadLocal.getThreadObect().getContext();
        this.operationName = context.getOperationCode();
        provisioningItemThreadObject = ProvisioningCommandLocalThreadObject.getThreadObject();
    }


    public static ProvisioningCommandProducer getInstance(long subscriberIndex, long serviceTransactionIndex, Map<String, Object> entityMap,
            String provisioningHook, ProvisioningTargets provisioningTargets)
    {
        return new ProvisioningCommandProducer(subscriberIndex, serviceTransactionIndex, entityMap, provisioningHook, provisioningTargets);
    }


    public void queueCommand(List<ServiceParameters> serviceParametersList) throws AlepoCustomException
    {
        try
        {
            createQueueCommand(serviceParametersList, false);
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Failed to create provisioning queue " + e.getMessage());
            throw new AlepoCustomException("queueCommand", ProvisioningErrorKeys.KEY_FAILED_TO_CREATE_QUEUE);
        }
    }


    public void queueCommandForSubscriberUpdate(List<ServiceParameters> serviceParametersList) throws AlepoCustomException
    {
        try
        {
            createQueueCommand(serviceParametersList, true);
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Failed to create provisioning queue " + e.getMessage());
            throw new AlepoCustomException("queueCommand", ProvisioningErrorKeys.KEY_FAILED_TO_CREATE_QUEUE);
        }
    }


    private void createQueueCommand(List<ServiceParameters> serviceParametersList, boolean fromUpdateSubscriberOperation)
            throws AlepoCustomException, PortalException, SystemException
    {
        ProvisioningUtil util = new ProvisioningUtil(this.provisioningTargets, this.provisioningHook);
        //
        ServicesTransactions servicesTransactions = (ServicesTransactions) entityMap.get(ServicesTransactions.class.getSimpleName());
        // Get Command File Name
        String scriptFilePath = util.getScriptFilePath(servicesTransactions.getServiceIndex());
        if (scriptFilePath.isEmpty())
        {
            return;
        }
        // Skip queue for some Operations
        if (util.skipProvisioningForOperation())
        {
            return;
        }
        // Add subscriber to context
        Subscriber subscriber = util.addSubscriberToContext(subscriberIndex, entityMap);
        // Create default required parameter map to context
        Map<String, String> provisioningParameterMap = util.addRequiredParametersToContext(entityMap, servicesTransactions, operationName);
        // Add parent Subscriber to context
        util.addParentSubscriberIDsToContextIfExists(subscriber, entityMap, provisioningParameterMap);
        // Add external system identifier to context
        util.addExternalSystemIdentifierToContextIfExists(servicesTransactions.getServiceTransactionIndex(), provisioningParameterMap);
        //
        if (util.shouldPreParseTransformServiceParameter())
        {
            util.populateEntityMap(entityMap, provisioningParameterMap, serviceParametersList);
        }
        //
        util.transformServiceParameters(provisioningTargets, entityMap, provisioningParameterMap, serviceParametersList, false);
        // Create Provisioning Item Object
        ProvisioningCommandVO ProvisioningCommandVO = createProvisionigCommandVo(provisioningParameterMap, scriptFilePath);
        // Add non-duplicate Command In Queue
        addCommandToQueue(ProvisioningCommandVO);
    }


    private void addCommandToQueue(ProvisioningCommandVO provisioningCommandVO) throws AlepoCustomException
    {
        try
        {
            int statusCode = -1;
            String statusMessage = "Pending";
            // Provisioning can be skipped in case of serviceOptionChange for
            // cancellation old services OR in plan change for old service
            // cancellation.
            if (context.getKeyparamMap().containsKey("skipResettingIdentifier")
                    && context.getOperationCode().equals(PipelineOperationsConstants.CANCELSERVICE))
            {
                statusCode = 0;
                statusMessage = "Skipping Provisoining old service in service option change!";
                provisioningCommandVO.setSkipProvisioning(true);
            }
            boolean added = provisioningItemThreadObject.addToCommandList(provisioningCommandVO);
            if (added)
            {
                ProvisioningUtil.createProvisioningLog(provisioningCommandVO, statusCode, statusMessage, StringPool.BLANK, context.getDateStamp());
            }
            else
            {
                ProvisioningUtil.updateProvisioningLog(provisioningCommandVO, statusCode, statusMessage, StringPool.BLANK, context.getDateStamp());
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error while Writing privisioning log for tracking [" + e.getMessage() + "]");
            logger.debug(e);
            throw new AlepoCustomException("provisoininglogcreation", ProvisioningErrorKeys.KEY_FAILED_TO_UPDATE_PROVISIONINGLOG);
        }
    }


    /**
     * 
     * @param provisioningParameterMap
     * @param scriptFilePath
     * @return
     */
    private ProvisioningCommandVO createProvisionigCommandVo(Map<String, String> provisioningParameterMap, String scriptFilePath)
    {
        ProvisioningCommandVO ProvisioningCommandVO = new ProvisioningCommandVO(subscriberIndex, provisioningHook, serviceTransactionIndex,
                operationName, provisioningTargets.getProvisioningTargetIndex(), provisioningTargets.getProvisioningTargetName());
        ProvisioningCommandVO.setAsync(provisioningTargets.getAsync());
        ProvisioningCommandVO.setProvisioningParameterMap(provisioningParameterMap);
        ProvisioningCommandVO.setProvisioningTransactionID(UUID.randomUUID().toString());
        ProvisioningCommandVO.setDateOfProvisioning(this.context.getDateStamp());
        ProvisioningCommandVO.setTargetServerUser(provisioningTargets.getWebServiceEndPointUser());
        ProvisioningCommandVO.setTargetServerPassword(provisioningTargets.getWebServiceEndPointPassword());
        ProvisioningCommandVO.setTargetServerURL(provisioningTargets.getWebServiceEndPoint());
        ProvisioningCommandVO.setScriptFilePath(scriptFilePath);
        return ProvisioningCommandVO;
    }
}
