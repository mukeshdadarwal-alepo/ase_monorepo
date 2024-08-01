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
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.util.PropsValues;
import org.osgi.service.component.annotations.ReferenceCardinality;
import org.osgi.service.component.annotations.ReferencePolicy;
import com.alepo.se.workflow.handler.listener.ActivationListener;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;

import org.apache.commons.lang.StringUtils;
import org.hibernate.exception.ConstraintViolationException;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


@Component(property = {"service.ranking:Integer=10"}, service = DelegateHandlerService.class)
public class DelegateHandler implements DelegateHandlerService
{

    /** The _logger. */
    private static Log _logger = LogFactoryUtil.getLog(DelegateHandler.class);
    /** The delegate map_. */
    private Map<String, PipelineOperationExecutor> delegateOperationMap = new TreeMap<String, PipelineOperationExecutor>(
            String.CASE_INSENSITIVE_ORDER);
    /** The delegate pre operation listeners. */
    private List<DelegatePreOperationListener> delegatePreOperationListeners = new ArrayList<DelegatePreOperationListener>();
    /** The delegate post operation listeners. */
    private List<DelegatePostOperationListener> delegatePostOperationListeners = new ArrayList<DelegatePostOperationListener>();
    private static DelegateHandler delegateHandlerSingleTon;
    /** Clustered Cache Manager **/
    @Reference
    ClusteredCacheManager clusteredCacheManager;
    //
    private static final Map<String, String> BACKWORD_COMPATIBILITY_KEYMAPPING = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
    //
    private static boolean PROCESS_BACKWARD_COMPATIBILITY = false;

    private final List<ActivationListener> listeners = new CopyOnWriteArrayList<>();

    @Reference(
        cardinality = ReferenceCardinality.MULTIPLE,
        policy = ReferencePolicy.DYNAMIC,
        unbind = "removeActivationListener"
    )
    public void addActivationListener(ActivationListener listener) {
        listeners.add(listener);
    }

    public void removeActivationListener(ActivationListener listener) {
        listeners.remove(listener);
    }


    // Following dependancy is required for initializing the module and initializing the
    // pipeline, if this is removed then pipeline will not initialize automatically
    @Reference(unbind = "-")
    protected void setPipelineWorkflowProcessService(TransactionHandlerLocalService transactionHandlerLocalService)
    {
        _transactionHandlerLocalService = transactionHandlerLocalService;
    }

    private TransactionHandlerLocalService _transactionHandlerLocalService;


    @Activate
    public void activate()
    {
        _logger.info("DelegateHandler initialized!" + _transactionHandlerLocalService);
        DelegateHandler.getInstance();

        for (ActivationListener listener : listeners) {
            listener.onActivation();
        }
    }


    @Deactivate
    public void destroy()
    {
        _logger.info("Destroying DelegateHandler and related thread local object!");
        UserObjectThreadLocal.remove();
        AuditTrailThreadLocal.remove();
    }


    //
    public DelegateHandler()
    {
        _logger.info("DelegateHandler constructor!");
        delegateHandlerSingleTon = this;
        delegateHandlerSingleTon.initializePipeline();
    }


    /**
     * Returns the single instance of delegate handler.
     * 
     * @return single instance of DelegateHandler
     */
    public static DelegateHandler getInstance()
    {
        if (delegateHandlerSingleTon == null || delegateHandlerSingleTon.delegateOperationMap.isEmpty())
        {
            synchronized (DelegateHandler.class)
            {
                if (delegateHandlerSingleTon == null || delegateHandlerSingleTon.delegateOperationMap.isEmpty())
                {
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
     * Registers the pre listener.
     * 
     * @param delegatePreOperationListener the delegate pre operation listener
     */
    public void registerPreListener(DelegatePreOperationListener delegatePreOperationListener)
    {
        this.delegatePreOperationListeners.add(delegatePreOperationListener);
    }


    /**
     * Registers the post listener.
     * 
     * @param delegatePostOperationListener the delegate post operation listener
     */
    public void registerPostListener(DelegatePostOperationListener delegatePostOperationListener)
    {
        this.delegatePostOperationListeners.add(delegatePostOperationListener);
    }


    /**
     * Adds the delegate.
     * 
     * @param operationVO the operation vo
     * @throws Exception the exception
     */
    public void addDelegates(PipelineOperationVO operationVO) throws Exception
    {
        PipelineOperationExecutor pipelineOperationExecutor = new PipelineOperationExecutor(operationVO);
        delegateOperationMap.put(operationVO.getOperationName(), pipelineOperationExecutor);
    }


    /**
     * Puts the delegate.
     * 
     * @param operationName the operation name
     * @param pipelineOperationExecutor the pipeline operation executor
     */
    public void putDelegates(String operationName, PipelineOperationExecutor pipelineOperationExecutor)
    {
        delegateOperationMap.put(operationName, pipelineOperationExecutor);
    }


    /**
     * Deletes the delegate.
     * 
     * @param operationName the operation name
     */
    public void deleteDelegates(String operationName)
    {
        if (delegateOperationMap.containsKey(operationName))
        {
            delegateOperationMap.remove(operationName);
        }
    }


    /**
     * Returns the operation.
     * 
     * @param operationName the operation name
     * @return the operation
     */
    public PipelineOperationExecutor getOperation(String operationName)
    {
        if (delegateOperationMap.containsKey(operationName))
        {
            return delegateOperationMap.get(operationName);
        }
        return null;
    }


    /**
     * Initializes the processor.
     * 
     * @throws Exception the exception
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
     * Initializes the processor.
     * 
     * @throws Exception the exception
     */
    private void importPipeline(Map<String, PipelineOperationVO> allOperations)
    {
        PipelineImportHelper helper = new PipelineImportHelper();
        helper.importPipeline();
    }


    /**
     * Initializes the processor.
     * 
     * @throws Exception the exception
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
     * Processes the response.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    @Loggable(level = "INFO")
    public DelegateResponse process(DelegateContext ctx)
    {
        return process(ctx, ctx.getOperationCode());
    }


    /**
     * Processes the response.
     * 
     * @param ctx the ctx
     * @param operation the operation
     * @return the delegate response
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
                initializePipeline();
                clusteredCacheManager.put(PipelineOperations.class.getName(), PipelineOperations.class.getName());
            }
            if (delegateOperationMap.containsKey(operation))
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
                response.setStatusKey(operation, BasicErrorCodes.KEY_DATABASE_ERROR, sqlException.getLocalizedMessage());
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
            _logger.info("Operation successfully!" + response.getStatusMessage());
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
     * Processes the context before executing request.
     * 
     * @param operation the operation
     * @param ctx the ctx
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoCustomException the alepo custom exception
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
        validateLicence(ctx);
        // execute prelisteners
        executePreListeners(ctx);
        // create record for taking operation lock
        createOperationLockRecord(ctx);
        // increment operation recurrence
        incrementRecurrence();
    }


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
     * Adds the operation event in context.
     * 
     * @param ctx the ctx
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
     * Creates the operation lock record.
     * 
     * @param ctx the ctx
     */
    private void createOperationLockRecord(DelegateContext ctx)
    {
        OperationLockService lockService = OperationLockFactory.getLockObject();
        lockService.createLockObject(ctx);
    }


    /**
     * Executes the post listeners.
     * 
     * @param ctx the ctx
     * @param response the response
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
     * Executes the pre listeners.
     * 
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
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
     * Executes the operation request.
     * 
     * @param operation the operation
     * @param ctx the ctx
     * @return the delegate response
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws ErrorCodeProcessorException the error code processor exception
     */
    private DelegateResponse executeOperationRequest(String operation, DelegateContext ctx) throws AlepoRollBackException, ErrorCodeProcessorException
    {
        DelegateResponse response = new DelegateResponse();
        TransactionCommitHandlerVO commitHandlerVO = new TransactionCommitHandlerVO();
        PipelineOperationExecutor pipelineOperationExecutor = delegateOperationMap.get(operation);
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
     * Decrements the recurrence.
     */
    private void decrementRecurrence()
    {
        DelegateHandlerThreadLocal.getThreadObect().decrementRecurrence();
        _logger.trace(
                "Current Recurrence state of the processor After Decrementing [" + DelegateHandlerThreadLocal.getThreadObect().getRecurrence() + "]");
    }


    /**
     * Increments the recurrence.
     */
    private void incrementRecurrence()
    {
        DelegateHandlerThreadLocal.getThreadObect().incrementRecurrence();
        _logger.trace(
                "Current Recurrence state of the processor After Incrementing [" + DelegateHandlerThreadLocal.getThreadObect().getRecurrence() + "]");
    }


    /**
     * Sets the data stamp in context.
     * 
     * @param ctx the new data stamp in context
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
     * Validates the licence.
     * 
     * @throws LicenseValidationException the license validation exception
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
     * Adds the user in context.
     * 
     * @param ctx the ctx
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    private void addUserInContext(DelegateContext ctx) throws PortalException, SystemException
    {
        User user = null;
        if (UserObjectThreadLocal.getObject() != null)
        {
            user = UserObjectThreadLocal.getObject().getUser();
        }
        else
        {
            user = UserLocalServiceUtil.getDefaultUser(PortalUtil.getDefaultCompanyId());
        }
        ctx.setUser(user);
        ctx.setPerformedBy(user.getUserId());
        ctx.setSource(deriveSourceFromUser(user));
    }


    /**
     * Checks whether its operation supported.
     * 
     * @param operationCode the operation code
     * @return true, if is operation supported
     */
    public boolean isOperationSupported(String operationCode)
    {
        return delegateOperationMap.containsKey(operationCode);
    }


    /**
     * Returns the property.
     * 
     * @param key the key
     * @return the property
     * @throws SystemException the system exception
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
