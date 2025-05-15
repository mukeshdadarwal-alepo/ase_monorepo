package com.alepo.se.crm.provisioning.producer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandLocalThreadObject;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandThreadObject;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.util.ProvisioningUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;
import java.util.Map;
import java.util.UUID;


/**
 * Manages the production and queuing of provisioning commands for various operations.
 *
 * The ProvisioningCommandProducer class is responsible for creating provisioning command
 * objects and queuing them for execution. It handles the details of command creation
 * based on service parameters, subscriber updates, and work order processing. The class
 * ensures that provisioning operations are queued and executed in a consistent and
 * controlled manner.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningCommandProducer
{

    long subscriberIndex;
    long serviceTransactionIndex;
    String provisioningHook;
    String operationName;
    ProvisioningTargets provisioningTargets;
    Map<String, Object> entityMap;
    DelegateContext context;
    ProvisioningCommandThreadObject provisioningItemThreadObject;
    private static Log logger = LogFactoryUtil.getLog(ProvisioningCommandProducer.class);


    /**
     * Constructs a new ProvisioningCommandProducer with the specified configuration. This
     * constructor initializes a new instance of ProvisioningCommandProducer with the
     * provided subscriber index, service transaction index, entity map, provisioning
     * hook, and provisioning targets. It sets up the necessary state for the producer to
     * function correctly.
     *
     * @param subscriberIndex The subscriber index for the producer.
     * @param serviceTransactionIndex The service transaction index for the producer.
     * @param entityMap A map containing entities related to provisioning.
     * @param provisioningHook The provisioning hook used to identify the type of
     *            provisioning.
     * @param provisioningTargets The targets to which provisioning commands are sent.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a singleton instance of ProvisioningCommandProducer with the specified
     * configuration. This static method ensures that only one instance of
     * ProvisioningCommandProducer is created with the given parameters, adhering to the
     * singleton design pattern. The instance is configured with the necessary indexes,
     * entity map, provisioning hook, and targets for provisioning operations.
     *
     * @param subscriberIndex The subscriber index to be used in the producer.
     * @param serviceTransactionIndex The service transaction index to be used in the
     *            producer.
     * @param entityMap A map of entities involved in provisioning.
     * @param provisioningHook The provisioning hook identifier.
     * @param provisioningTargets The targets for provisioning.
     * @return An instance of ProvisioningCommandProducer configured with the given
     *         parameters.
     *
     * @AIGeneratedComment.
     */
    public static ProvisioningCommandProducer getInstance(long subscriberIndex, long serviceTransactionIndex, Map<String, Object> entityMap,
            String provisioningHook, ProvisioningTargets provisioningTargets)
    {
        return new ProvisioningCommandProducer(subscriberIndex, serviceTransactionIndex, entityMap, provisioningHook, provisioningTargets);
    }


    /**
     * Queues provisioning commands based on a list of service parameters. This method
     * takes a list of service parameters and queues the corresponding commands for
     * provisioning operations. It encapsulates the logic for command creation and
     * queuing.
     *
     * @param serviceParametersList A list of service parameters to create provisioning
     *            commands from.
     * @throws AlepoCustomException If queuing the commands encounters an error.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Queues commands for updating a subscriber based on the provided service parameters.
     * This method is used when subscriber information needs to be updated. It processes
     * the service parameters and queues the appropriate commands for execution.
     *
     * @param serviceParametersList A list of service parameters related to the subscriber
     *            update.
     * @throws AlepoCustomException If there is an error queuing the commands.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Queues a work order command for provisioning using the provided parameters and
     * script. This public method is responsible for taking the provisioning parameters
     * and script file path, creating a ProvisioningCommandVO, and adding it to the queue
     * for execution.
     *
     * @param provisioningParameterMap A map containing provisioning parameters.
     * @param scriptFilePath The file path for the provisioning script.
     * @throws AlepoCustomException If the command cannot be queued due to an error.
     *
     * @AIGeneratedComment.
     */
    public void queueTTWorkOrderCommand(Map<String, String> provisioningParameterMap, String scriptFilePath) throws AlepoCustomException
    {
        // Check if scriptFilePath is empty
        if (scriptFilePath.isEmpty())
        {
            logger.info("Script file path is empty. Skipping command queueing.");
            return;
        }
        // Create a provisioning command VO
        ProvisioningCommandVO provisioningCommandVO = createProvisionigCommandVo(provisioningParameterMap, scriptFilePath);
        // Add the provisioning command to the queue
        addCommandToQueue(provisioningCommandVO);
        logger.debug("Command queued successfully for Trouble Ticket Work Order.");
    }


    /**
     * Creates and queues commands for provisioning based on service parameters. This
     * method processes a list of service parameters and determines whether the commands
     * are being created as part of an update to a subscriber operation. It then handles
     * the command creation and queuing logic accordingly.
     *
     * @param serviceParametersList A list of service parameters to create commands from.
     * @param fromUpdateSubscriberOperation A boolean flag indicating if the operation is
     *            an update to a subscriber.
     *
     * @AIGeneratedComment.
     */
    private void createQueueCommand(List<ServiceParameters> serviceParametersList, boolean fromUpdateSubscriberOperation)
            throws AlepoCustomException, PortalException, SystemException
    {
        ServicesTransactions servicesTransactions = (ServicesTransactions) entityMap.get(ServicesTransactions.class.getSimpleName());
        ProvisioningUtil util = new ProvisioningUtil(this.provisioningTargets, this.provisioningHook, servicesTransactions.getServiceIndex());
        // Get Command File Name
        String scriptFilePath = util.getScriptFilePath();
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


    /**
     * Adds a provisioning command to the processing queue. This method takes a
     * ProvisioningCommandVO object and enqueues it for processing. If the queue operation
     * fails, it throws an exception.
     *
     * @param provisioningCommandVO The ProvisioningCommandVO object to be enqueued.
     * @throws AlepoCustomException If queuing the command fails.
     *
     * @AIGeneratedComment.
     */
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
     * Creates a ProvisioningCommandVO object using the provided parameters and script
     * file path. This method constructs a command value object that encapsulates the
     * necessary data to execute a provisioning operation.
     *
     * @param provisioningParameterMap A map containing provisioning parameters.
     * @param scriptFilePath The file path of the provisioning script.
     * @return A ProvisioningCommandVO object populated with the data from the parameters
     *         and script file.
     *
     * @AIGeneratedComment.
     */
    private ProvisioningCommandVO createProvisionigCommandVo(Map<String, String> provisioningParameterMap, String scriptFilePath)
    {
        long companyId = CompanyThreadLocal.getCompanyId();
        logger.info("creating Provisioning CommandVO For Retry For CompanyId " + companyId);
        ProvisioningCommandVO ProvisioningCommandVO = new ProvisioningCommandVO(subscriberIndex, provisioningHook, serviceTransactionIndex,
                operationName, provisioningTargets.getProvisioningTargetIndex(), provisioningTargets.getProvisioningTargetName(), companyId);
        ProvisioningCommandVO.setAsync(provisioningTargets.getAsync());
        ProvisioningCommandVO.setProvisioningParameterMap(provisioningParameterMap);
        ProvisioningCommandVO.setProvisioningTransactionID(UUID.randomUUID().toString());
        ProvisioningCommandVO.setDateOfProvisioning(this.context.getDateStamp());
        ProvisioningCommandVO.setTargetServerUser(provisioningTargets.getWebServiceEndPointUser());
        ProvisioningCommandVO.setTargetServerPassword(provisioningTargets.getWebServiceEndPointPassword());
        ProvisioningCommandVO.setBasicAuth(provisioningTargets.getBasicAuth());
        ProvisioningCommandVO.setTargetServerURL(provisioningTargets.getWebServiceEndPoint());
        ProvisioningCommandVO.setScriptFilePath(scriptFilePath);
        ProvisioningCommandVO.setCompanyId(companyId);
        return ProvisioningCommandVO;
    }
}
