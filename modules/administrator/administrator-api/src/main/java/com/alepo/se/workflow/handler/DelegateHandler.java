package com.alepo.se.workflow.handler;

import com.alepo.se.administrator.cache.ClusteredCacheManager;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.custom.exception.ErrorCodeProcessorException;
import com.alepo.se.administrator.custom.exception.LicenseValidationException;
import com.alepo.se.administrator.custom.exception.TransactionCommitExeception;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.model.PipelineOperations;
import com.alepo.se.administrator.pojo.TransactionCommitHandlerVO;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.TransactionHandlerLocalService;
import com.alepo.se.administrator.service.TransactionHandlerLocalServiceUtil;
import com.alepo.se.administrator.util.lock.OperationLockFactory;
import com.alepo.se.administrator.util.lock.OperationLockService;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.logger.PerformanceLogger;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.annotations.Loggable;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.alepo.se.workflow.handler.listener.DelegatePreOperationListener;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;
import com.alepo.se.workflow.helper.PipelineImportHelper;
import com.alepo.se.workflow.license.LicenseValidator;
import com.alepo.se.workflow.pojo.PipelineOperationVO;
import com.alepo.se.workflow.service.PipelineWorkflowUtil;
import com.alepo.se.workflow.service.executor.PipelineOperationExecutor;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.expando.kernel.model.ExpandoColumnConstants;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.util.PropsValues;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;
import org.hibernate.exception.ConstraintViolationException;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


/**
 * The DelegateHandler class, implements the DelegateHandlerService interface to manage
 * delegate operations.
 *
 * This class is responsible for orchestrating the execution of delegate operations,
 * maintaining listeners, and ensuring that operations are performed within the correct
 * transactional context. It serves as a central point for delegate operation management
 * within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = {"service.ranking:Integer=0"}, service = DelegateHandlerService.class)
public class DelegateHandler implements DelegateHandlerService
{

    private static Log _logger = LogFactoryUtil.getLog(DelegateHandler.class);
    /**
     * A map that holds the association between delegate operation names and their
     * corresponding executors. The TreeMap is case-insensitive, allowing operation names
     * to be matched without considering their case. This facilitates the execution of
     * delegate operations by name.
     *
     * @AIGeneratedComment.
     */
    private Map<String, PipelineOperationExecutor> delegateOperationMap = new TreeMap<String, PipelineOperationExecutor>(
            String.CASE_INSENSITIVE_ORDER);
    /**
     * A list of pre-operation listeners for delegate operations. These listeners are
     * notified before a delegate operation is executed, allowing for preliminary checks
     * or setup tasks.
     *
     * @AIGeneratedComment.
     */
    private List<DelegatePreOperationListener> delegatePreOperationListeners = new ArrayList<DelegatePreOperationListener>();
    /**
     * A list of post-operation listeners for delegate operations. These listeners are
     * notified after a delegate operation is executed, allowing for post-processing or
     * cleanup tasks.
     *
     * @AIGeneratedComment.
     */
    private List<DelegatePostOperationListener> delegatePostOperationListeners = new ArrayList<DelegatePostOperationListener>();
    private static DelegateHandler delegateHandlerSingleTon;
    @Reference
    ClusteredCacheManager clusteredCacheManager;
    /**
     * A static map to support backward compatibility by mapping old keys to new ones in a
     * case-insensitive manner. This TreeMap ensures that lookups are not affected by the
     * case sensitivity of the keys, allowing for more flexible key matching.
     *
     * @AIGeneratedComment.
     */
    //
    private static final Map<String, String> BACKWORD_COMPATIBILITY_KEYMAPPING = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
    //
    private static boolean PROCESS_BACKWARD_COMPATIBILITY = false;
    private static Set<Long> initializedCompanies = new HashSet<>();


    // Following dependancy is required for initializing the module and initializing
    // the
    // pipeline, if this is removed then pipeline will not initialize automatically
    /**
     * Sets the pipeline workflow process service with the provided transaction handler
     * service. This method is typically used for dependency injection in the context of a
     * transactional workflow. It allows for the setting or updating of the transaction
     * handler that will be used for pipeline operations.
     *
     * @param transactionHandlerLocalService The transaction handler local service to set.
     *
     * @AIGeneratedComment.
     */
    @Reference(unbind = "-")
    protected void setPipelineWorkflowProcessService(TransactionHandlerLocalService transactionHandlerLocalService)
    {
        _transactionHandlerLocalService = transactionHandlerLocalService;
    }

    private TransactionHandlerLocalService _transactionHandlerLocalService;


    /**
     * Activates the DelegateHandler, preparing it to handle delegate operations. This may
     * involve initializing resources or starting background processes required for
     * operation execution.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        _logger.info("DelegateHandler initialized!" + _transactionHandlerLocalService);
    }


    /**
     * Performs cleanup activities for the DelegateHandler, such as releasing resources or
     * resetting states. This method should be called when the DelegateHandler is no
     * longer needed, typically at application shutdown.
     *
     * @AIGeneratedComment.
     */
    @Deactivate
    public void destroy()
    {
        _logger.info("Destroying DelegateHandler and related thread local object!");
        UserObjectThreadLocal.remove();
        AuditTrailThreadLocal.remove();
    }


    /**
     * Constructor for the DelegateHandler. Initializes the handler with necessary data
     * structures or resources needed for delegate management. This is typically invoked
     * only once due to the Singleton pattern implementation.
     *
     * @AIGeneratedComment.
     */
    //
    public DelegateHandler()
    {
        _logger.info("DelegateHandler constructor!");
        delegateHandlerSingleTon = this;
    }


    /**
     * Provides access to the singleton instance of the DelegateHandler. This method
     * ensures that the same instance is used throughout the application, implementing the
     * Singleton design pattern.
     *
     * @return The single instance of the DelegateHandler.
     *
     * @AIGeneratedComment.
     */
    public static DelegateHandler getInstance()
    {
        if (delegateHandlerSingleTon == null || delegateHandlerSingleTon.delegateOperationMap.isEmpty()
                || !initializedCompanies.contains(CompanyThreadLocal.getCompanyId()))
        {
            synchronized (DelegateHandler.class)
            {
                if (delegateHandlerSingleTon == null || delegateHandlerSingleTon.delegateOperationMap.isEmpty()
                        || !initializedCompanies.contains(CompanyThreadLocal.getCompanyId()))
                {
                    initializedCompanies.add(CompanyThreadLocal.getCompanyId());
                    delegateHandlerSingleTon.initializePipeline();
                }
            }
        }
        PROCESS_BACKWARD_COMPATIBILITY = GetterUtil.getBoolean(SystemConfigurationsLocalServiceUtil.get("processBackwardCompatibility"), false);
        if (PROCESS_BACKWARD_COMPATIBILITY)
        {
            BACKWORD_COMPATIBILITY_KEYMAPPING.put("userIndex", "subscriberIndex");
            BACKWORD_COMPATIBILITY_KEYMAPPING.put("userId", "subscriberId");
            BACKWORD_COMPATIBILITY_KEYMAPPING.put("subscriberIndex", "userIndex");
            BACKWORD_COMPATIBILITY_KEYMAPPING.put("subscriberId", "userId");
        }
        return delegateHandlerSingleTon;
    }


    /**
     * Registers a listener that will be notified before a delegate operation is executed.
     * This can be used for pre-processing or setup activities.
     *
     * @param delegatePreOperationListener The listener to register for pre operation
     *            events.
     *
     * @AIGeneratedComment.
     */
    public void registerPreListener(DelegatePreOperationListener delegatePreOperationListener)
    {
        this.delegatePreOperationListeners.add(delegatePreOperationListener);
    }


    /**
     * Registers a listener that will be notified after a delegate operation is executed.
     * This can be used for post-processing or cleanup activities.
     *
     * @param delegatePostOperationListener The listener to register for post operation
     *            events.
     *
     * @AIGeneratedComment.
     */
    public void registerPostListener(DelegatePostOperationListener delegatePostOperationListener)
    {
        this.delegatePostOperationListeners.add(delegatePostOperationListener);
    }


    /**
     * Adds a new delegate to the pipeline using the information provided in the
     * operationVO object. This method typically involves validating and storing the
     * delegate for later execution.
     *
     * @param operationVO The operation value object containing details necessary to
     *            create and register the delegate.
     * @throws Exception If there are any issues during the delegate registration process.
     *
     * @AIGeneratedComment.
     */
    public void addDelegates(PipelineOperationVO operationVO) throws Exception
    {
        PipelineOperationExecutor pipelineOperationExecutor = new PipelineOperationExecutor(operationVO);
        delegateOperationMap.put(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + operationVO.getOperationName(),
                pipelineOperationExecutor);
    }


    /**
     * Registers or replaces a delegate with the given operation name. If a delegate with
     * the same operation name already exists, it will be replaced.
     *
     * @param operationName The name of the operation to associate the delegate with.
     * @param pipelineOperationExecutor The PipelineOperationExecutor to register as a
     *            delegate.
     *
     * @AIGeneratedComment.
     */
    public void putDelegates(String operationName, PipelineOperationExecutor pipelineOperationExecutor)
    {
        delegateOperationMap.put(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + operationName, pipelineOperationExecutor);
    }


    /**
     * Removes the delegate associated with the specified operation name. This method is
     * used to unregister a delegate to prevent it from being executed in the pipeline.
     *
     * @param operationName The name of the operation whose delegate is to be deleted.
     *
     * @AIGeneratedComment.
     */
    public void deleteDelegates(String operationName)
    {
        if (delegateOperationMap.containsKey(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + operationName))
        {
            delegateOperationMap.remove(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + operationName);
        }
    }


    /**
     * Retrieves an instance of PipelineOperationExecutor associated with the given
     * operation name. If the operation is not registered, this method will return null.
     *
     * @param operationName The name of the operation for which the executor is to be
     *            retrieved.
     * @return The PipelineOperationExecutor instance if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public PipelineOperationExecutor getOperation(String operationName)
    {
        if (delegateOperationMap.containsKey(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + operationName))
        {
            return delegateOperationMap.get(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + operationName);
        }
        return null;
    }


    /**
     * Initializes the pipeline for processing delegate operations. This method sets up
     * the necessary components and configurations needed to start processing operations.
     * It is typically called once during system initialization.
     *
     * @AIGeneratedComment.
     */
    public void initializePipeline()
    {
        _logger.info("Initializing pipeline on request !");
        Map<String, PipelineOperationVO> allOperations = PipelineWorkflowUtil.getInstance().getAllOperations();
        // Importing file if not already imported
        if (allOperations.size() == 0)
        {
            importPipeline(allOperations);
        }
        initializeProcessors(allOperations);
    }


    /**
     * Imports the pipeline configuration from the provided map of operations. This method
     * loads the operation configurations into the system, preparing the pipeline for
     * execution of the operations.
     *
     * @param allOperations A map of operation names to their corresponding configuration
     *            objects.
     *
     * @AIGeneratedComment.
     */
    private void importPipeline(Map<String, PipelineOperationVO> allOperations)
    {
        PipelineImportHelper helper = new PipelineImportHelper();
        helper.importPipeline();
    }


    /**
     * Initializes the processors for each operation defined in the pipeline. This method
     * sets up the necessary infrastructure to handle the execution of operations based on
     * the configuration provided in the allOperations map.
     *
     * @param allOperations A map of operation names to their corresponding configuration
     *            objects.
     *
     * @AIGeneratedComment.
     */
    private void initializeProcessors(Map<String, PipelineOperationVO> allOperations)
    {
        for (Map.Entry<String, PipelineOperationVO> entry : allOperations.entrySet())
        {
            PipelineOperationVO operationVO = entry.getValue();
            try
            {
                addDelegates(operationVO);
            }
            catch (Throwable e)
            {
                _logger.error("Failed To Initialize Operation [" + operationVO.getOperationName() + "] - " + e.getMessage());
            }
        }
        _logger.info("cleaning processor map for future garbage collection of dynamically created operations");
        DelegateFactory.getInstance().cleanProcessorMap();
    }


    /**
     * Processes a delegate operation with the given context using a default operation
     * name. This method delegates to the main process method, providing a streamlined way
     * to execute operations without specifying the operation name explicitly.
     *
     * @param ctx The delegate context containing the state and data for the operation.
     * @return The response of the executed delegate operation.
     *
     * @AIGeneratedComment.
     */
    @Loggable(level = "INFO")
    public DelegateResponse process(DelegateContext ctx)
    {
        return process(ctx, ctx.getOperationCode());
    }


    /**
     * Processes a delegate operation with the specified context and operation name. This
     * is the main entry point for executing delegate operations, which coordinates the
     * execution flow, including pre-processing, actual operation execution, and
     * post-processing.
     *
     * @param ctx The delegate context containing the state and data for the operation.
     * @param operation The name of the operation to be executed.
     * @return The response of the executed delegate operation.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse process(DelegateContext ctx, String operation)
    {
        long startTime = System.currentTimeMillis();
        DelegateResponse response = new DelegateResponse();
        try
        {
            // Checking if the pipeline cache is empty. If it empty then reinitialize.
            // Pipeline cache might can be empty as a result of pipeline re-intialization
            // on the other node in the cluster
            if (PropsValues.CLUSTER_LINK_ENABLED && clusteredCacheManager.isCacheRefreshed(PipelineOperations.class.getName()))
            {
                delegateHandlerSingleTon.delegateOperationMap.clear();
                initializedCompanies.clear();
                initializedCompanies.add(CompanyThreadLocal.getCompanyId());
                initializePipeline();
                clusteredCacheManager.put(PipelineOperations.class.getName(), PipelineOperations.class.getName());
            }
            if (!initializedCompanies.contains(CompanyThreadLocal.getCompanyId()))
            {
                initializedCompanies.add(CompanyThreadLocal.getCompanyId());
                initializePipeline();
            }
            if (delegateOperationMap.containsKey(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + operation))
            {
                processContextBeforeExecutingRequest(operation, ctx);
                response = executeOperationRequest(operation, ctx);
            }
            else
            {
                _logger.error("Operation [" + operation + "] Not Supported");
                response.setStatusKey(operation, BasicErrorCodes.KEY_OPERATION_NOT_SUPPORTED, operation);
            }
        }
        catch (LicenseValidationException ex)
        {
            _logger.error("Failed to perform operation :" + ex.getMessage());
            _logger.trace(ex);
            response.setStatusKey(operation, BasicErrorCodes.KEY_LICENSE_EXPIRED, ex.getMessage());
        }
        catch (ErrorCodeProcessorException ae)
        {
            response.setStatus(ae);
            _logger.error("Failed to perform operation :" + ae.getErrorMessage());
        }
        catch (AlepoRollBackException ae)
        {
            response.setStatus(ae);
            _logger.error("Failed to perform operation :" + ae.getErrorMessage());
        }
        catch (Exception e)
        {
            if (e instanceof AlepoCustomException)
            {
                response.setStatus((AlepoCustomException) e);
            }
            else if (e instanceof ConstraintViolationException)
            {
                ConstraintViolationException exception = (ConstraintViolationException) e;
                SQLException sqlException = exception.getSQLException();
                
                // Check SQL error code for duplicate entry
                // MySQL/MariaDB: 1062, Oracle: 1 (with unique constraint message)
                int errorCode = sqlException.getErrorCode();
                
                if (errorCode == 1062 || errorCode == 1) {
                    response.setStatusKey(operation, BasicErrorCodes.KEY_DUPLICATE_ENTRY);
                } else {
                    response.setStatusKey(operation, BasicErrorCodes.KEY_DATABASE_ERROR, sqlException.getLocalizedMessage());
                }
            }
            else
            {
                response.setStatusKey(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR);
            }
            _logger.error("Failed to perform operation :" + e.getMessage());
        }
        finally
        {
            if (DelegateHandlerThreadLocal.getThreadObect().getErrorResponse() != null)
            {
                response = DelegateHandlerThreadLocal.getThreadObect().getErrorResponse();
            }
            decrementRecurrence();
            _logger.info("Operation completed with message: " + response.getStatusMessage());
        }
        // if thread object queue is not empty, execute provisioning executor
        if (DelegateHandlerThreadLocal.getThreadObect().isInitialState() && !"OPERATION_NOT_SUPPORTED".equalsIgnoreCase(response.getStatusKey()))
        {
            // invoke notifiers here...
            executePostListeners(ctx, response);
            _logger.trace("DelegateHandler thread is in its original state [" + DelegateHandlerThreadLocal.getThreadObect().getRecurrence() + "]");
            long processTime = System.currentTimeMillis() - startTime;
            PerformanceLogger.logPerformance(this.getClass(), ctx.getOperationCode(), ctx.getValue("subscriberIndex"), processTime,
                    response.getStatusCode(), response.getStatusMessage(), response.getStatusKey());
            DelegateHandlerThreadLocal.getThreadObect().reset();
            DelegateHandlerThreadLocal.setObject(null);
            UserObjectThreadLocal.remove();
            AuditTrailThreadLocal.remove();
        }
        return response;
    }


    /**
     * Prepares the delegate context before executing the operation request. This method
     * performs any necessary setup or adjustment to the context based on the specific
     * operation to be executed.
     *
     * @param operation The name of the operation to be executed.
     * @param ctx The delegate context to be processed before executing the operation.
     *
     * @AIGeneratedComment.
     */
    private void processContextBeforeExecutingRequest(String operation, DelegateContext ctx)
            throws PortalException, SystemException, AlepoCustomException
    {
        processBackwardCompatibility(ctx);
        // Setting operation event in context
        addOperationEventInContext(ctx);
        setDataStampInContext(ctx);
        addUserInContext(ctx);
        // LicenseValidator check added to check user limit throws
        if (!ctx.containsKey("skipLicenceCheck"))
            validateLicence(ctx);
        // execute prelisteners
        executePreListeners(ctx);
        // create record for taking operation lock
        if (!ctx.containsKey("skipOperationLockCheck"))
            createOperationLockRecord(ctx);
        // increment operation recurrence
        incrementRecurrence();
    }


    /**
     * Processes any backward compatibility issues for the delegate operation. This method
     * checks and handles any potential incompatibilities between different versions of
     * the operation's implementation, ensuring smooth transitions.
     *
     * @param ctx The delegate context containing the state and data for the operation.
     *
     * @AIGeneratedComment.
     */
    private void processBackwardCompatibility(DelegateContext ctx)
    {
        for (Entry<String, String> entry : BACKWORD_COMPATIBILITY_KEYMAPPING.entrySet())
        {
            if (ctx.getKeyparamMap().containsKey(entry.getKey()))
            {
                ctx.getKeyparamMap().put(entry.getValue(), ctx.getKeyparamMap().get(entry.getKey()));
                // ctx.getKeyparamMap().remove(entry.getKey());
            }
        }
    }


    /**
     * Adds an operation event to the delegate context. This method tracks the occurrence
     * of a specific event during the operation's execution, which can be used for
     * auditing or debugging purposes.
     *
     * @param ctx The delegate context to which the operation event will be added.
     *
     * @AIGeneratedComment.
     */
    private void addOperationEventInContext(DelegateContext ctx)
    {
        try
        {
            OperationsEvent operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent(ctx.getOperationCode());
            ctx.setOperationEvent(operationsEvent);
        }
        catch (PortalException | SystemException pe)
        {
            _logger.warn("No operation event exist with name :" + ctx.getOperationCode()
                    + " in OperationsEvent table , will skip to write operation history");
        }
    }


    /**
     * Creates a lock record for the current operation to prevent concurrent executions.
     * This method ensures that the delegate operation being processed is synchronized to
     * avoid race conditions and data inconsistencies.
     *
     * @param ctx The delegate context containing the state and data for the operation.
     *
     * @AIGeneratedComment.
     */
    private void createOperationLockRecord(DelegateContext ctx)
    {
        OperationLockService lockService = OperationLockFactory.getLockObject();
        lockService.createLockObject(ctx);
    }


    /**
     * Executes the post-listeners after the delegate operation has completed. This method
     * is called to perform any necessary cleanup or additional processing required after
     * the main operation logic has been executed.
     *
     * @param ctx The delegate context containing the state and data for the operation.
     * @param response The response from the delegate operation that might be used by the
     *            post-listeners.
     *
     * @AIGeneratedComment.
     */
    private void executePostListeners(DelegateContext ctx, DelegateResponse response)
    {
        // if thread object queue is not empty, execute provisioning executor
        if (DelegateHandlerThreadLocal.getThreadObect().isInitialState() && this.delegatePostOperationListeners != null)
        {
            for (DelegatePostOperationListener listener : delegatePostOperationListeners)
            {
                try
                {
                    listener.processResponse(ctx, response);
                }
                catch (RuntimeException ex)
                {
                    _logger.error("Error in executing post response", ex);
                }
            }
        }
    }


    /**
     * Executes pre-operation listeners in the given DelegateContext. This method is
     * called before an operation is executed to run any configured listeners that may
     * perform checks or setup necessary for the operation. If an error occurs, an
     * AlepoCustomException is thrown.
     *
     * @param ctx The DelegateContext in which pre-operation listeners should be executed.
     * @throws AlepoCustomException If an error occurs during the execution of
     *             pre-listeners.
     *
     * @AIGeneratedComment.
     */
    private void executePreListeners(DelegateContext ctx) throws AlepoCustomException
    {
        // if thread object queue is not empty, execute provisioning executor
        if (DelegateHandlerThreadLocal.getThreadObect().isInitialState() && this.delegatePreOperationListeners != null)
        {
            for (DelegatePreOperationListener listener : delegatePreOperationListeners)
            {
                listener.processContext(ctx);
            }
        }
    }


    /**
     * Executes an operation request within the given DelegateContext. This method handles
     * the execution of a specified operation and returns the result as a
     * DelegateResponse. It throws specific exceptions if the operation cannot be
     * completed or if an error occurs.
     *
     * @param operation The operation to be executed.
     * @param ctx The DelegateContext in which the operation should be executed.
     * @return The result of the operation as a DelegateResponse object.
     * @throws AlepoRollBackException If a rollback is required due to a failure in the
     *             operation.
     * @throws ErrorCodeProcessorException If an error code is encountered that needs to
     *             be processed.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse executeOperationRequest(String operation, DelegateContext ctx) throws AlepoRollBackException, ErrorCodeProcessorException
    {
        DelegateResponse response = new DelegateResponse();
        TransactionCommitHandlerVO commitHandlerVO = new TransactionCommitHandlerVO();
        PipelineOperationExecutor pipelineOperationExecutor = delegateOperationMap
                .get(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + operation);
        DelegateThreadObject object = DelegateHandlerThreadLocal.getThreadObect();
        object.setContext(ctx);
        commitHandlerVO.setProcessorIterator(pipelineOperationExecutor.getProcesssors().iterator());
        boolean commitException = false;
        do
        {
            try
            {
                object = DelegateHandlerThreadLocal.getThreadObect();
                object.setContext(ctx);
                commitException = false;
                TransactionHandlerLocalServiceUtil.process(commitHandlerVO);
                if (object.getErrorResponse() != null)
                {
                    response = object.getErrorResponse();
                }
                else
                {
                    response = object.getResponse();
                }
            }
            catch (TransactionCommitExeception ex)
            {
                commitException = true;
                _logger.info("Transaction committed");
            }
        }
        while (commitException);
        return response;
    }


    /**
     * Decrements the recurrence counter. This method is used for decrementing the count
     * of an operation or event's recurrence. It is typically called when an operation is
     * completed or canceled.
     *
     * @AIGeneratedComment.
     */
    private void decrementRecurrence()
    {
        DelegateHandlerThreadLocal.getThreadObect().decrementRecurrence();
        _logger.trace(
                "Current Recurrence state of the processor After Decrementing [" + DelegateHandlerThreadLocal.getThreadObect().getRecurrence() + "]");
    }


    /**
     * Increments the recurrence counter. This method is used to track the number of times
     * a certain operation or event has recurred. It increments an internal counter that
     * represents this recurrence count.
     *
     * @AIGeneratedComment.
     */
    private void incrementRecurrence()
    {
        DelegateHandlerThreadLocal.getThreadObect().incrementRecurrence();
        _logger.trace(
                "Current Recurrence state of the processor After Incrementing [" + DelegateHandlerThreadLocal.getThreadObect().getRecurrence() + "]");
    }


    /**
     * Sets a data timestamp in the provided DelegateContext. This method records the
     * current time as a data stamp in the context for tracking or auditing purposes.
     *
     * @param ctx The DelegateContext where the data stamp will be set.
     *
     * @AIGeneratedComment.
     */
    private void setDataStampInContext(DelegateContext ctx)
    {
        if (!ctx.containsKey("process_dateStamp"))
        {
            ctx.setValue("process_dateStamp", AjaxHelper.formatDate(new Date()));
            _logger.debug("Date Time not passed in request so setting it to current date : " + ctx.getValue("process_dateStamp"));
        }
    }


    /**
     * Validates the license within the given DelegateContext. This method checks the
     * validity of the license present in the context. If the license is invalid or
     * expired, a LicenseValidationException is thrown.
     *
     * @param ctx The DelegateContext containing the license to validate.
     * @throws LicenseValidationException If the license is invalid or expired.
     *
     * @AIGeneratedComment.
     */
    private void validateLicence(DelegateContext ctx) throws LicenseValidationException
    {
        try
        {
            LicenseValidator.getInstance().validateExpiryDate();
        }
        catch (LicenseValidationException ve)
        {
            if (!LicenseValidator.getInstance().checklicenseForAfterExpirey(ctx.getOperationCode()))
            {
                throw ve;
            }
        }
    }


    /**
     * Adds the current user to the provided DelegateContext. This method is responsible
     * for populating the DelegateContext with user-related information. It throws
     * exceptions if the user cannot be added due to portal or system issues.
     *
     * @param ctx The DelegateContext to which the user should be added.
     * @throws PortalException If there is an issue with the portal during user addition.
     * @throws SystemException If there is a system-level problem preventing user
     *             addition.
     *
     * @AIGeneratedComment.
     */
    private void addUserInContext(DelegateContext ctx) throws PortalException, SystemException
    {
        User user = null;
        UserThreadObject userThreadObject = null;
        try
        {
            userThreadObject = UserObjectThreadLocal.getObject();
            if (userThreadObject != null)
            {
                user = userThreadObject.getUser();
            }
            else
            {
                user = UserLocalServiceUtil.getDefaultUser(CompanyThreadLocal.getCompanyId());
                UserObjectThreadLocal.setObject(new UserThreadObject(user));
            }
            ctx.setUser(user);
            ctx.setPerformedBy(user.getUserId());
            ctx.setSource(deriveSourceFromUser(user));
        }
        finally
        {
            user = null;
            userThreadObject = null;
        }
    }


    /**
     * Checks if the specified operation is supported by the system. This method
     * determines whether a given operation code corresponds to a valid and supported
     * operation within the system's context.
     *
     * @param operationCode The code of the operation to check.
     * @return true if the operation is supported; false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isOperationSupported(String operationCode)
    {
        return delegateOperationMap.containsKey(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + operationCode);
    }


    /**
     * Retrieves the value of a property based on the given key. This method looks up a
     * property in the system's configuration and returns its value. If the property is
     * not found or if an error occurs during retrieval, a SystemException is thrown.
     *
     * @param key The key of the property to retrieve.
     * @return The value of the property as a String.
     * @throws SystemException If there is an error accessing the property or if the key
     *             is not found.
     *
     * @AIGeneratedComment.
     */
    public String getProperty(String key) throws SystemException
    {
        String value = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PipelineConfig", key);
        if (value.startsWith("config."))
        {
            String[] groupKey = value.replace("config.", "").split("\\.");
            value = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", groupKey[0], groupKey[1]);
        }
        return value;
    }


    /**
     * Derives the source attribute from the provided User object. This method extracts
     * source information from the user's profile or settings and returns it as a string.
     * It is typically used for auditing or logging purposes.
     *
     * @param user The User object from which to derive the source attribute.
     * @return The derived source as a String.
     *
     * @AIGeneratedComment.
     */
    private String deriveSourceFromUser(User user)
    {
        String source = StringPool.BLANK;
        try
        {
            Map<String, String> headers = ServiceContextThreadLocal.getServiceContext().getHeaders();
            if (headers.containsKey("user-agent") && headers.get("user-agent").contains("Mozilla"))
            {
                source = StringPoolExt.SOURCE_ADMIN;
            }
            else
            {
                int type = user.getExpandoBridge().getAttributeType("source");
                if (type == ExpandoColumnConstants.STRING_ARRAY)
                {
                    String[] value = (String[]) user.getExpandoBridge().getAttribute("source");
                    String[] defaultValue = (String[]) user.getExpandoBridge().getAttributeDefault("source");
                    Optional<String> sourceOptional = Arrays.stream(defaultValue).filter(item -> value[0].equalsIgnoreCase(item)).findFirst();
                    source = sourceOptional.isPresent() ? sourceOptional.get() : user.getFullName();
                }
                if (StringUtils.isEmpty(source))
                {
                    source = user.getFullName();
                }
            }
        }
        catch (RuntimeException e)
        {
            source = user.getFullName();
        }
        return source;
    }
}
