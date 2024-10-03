package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.custom.exception.ErrorCodeProcessorException;
import com.alepo.se.administrator.custom.exception.TransactionCommitExeception;
import com.alepo.se.administrator.pojo.TransactionCommitHandlerVO;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.base.TransactionHandlerLocalServiceBaseImpl;
import com.alepo.se.administrator.specs.PipelineExecutorIntf;
import com.alepo.se.administrator.util.lock.OperationLockFactory;
import com.alepo.se.administrator.util.lock.OperationLockService;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.DelegateThreadObject;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.processor.base.TransactionCommitProcessor;
import com.alepo.se.workflow.service.executor.BeanShellExecutionProcessor;
import com.alepo.se.workflow.service.executor.PipelineBeanshellExecutor;
import com.alepo.se.workflow.service.executor.PipelineErrorCodeExecutor;
import com.alepo.se.workflow.service.executor.PipelineJavaProcessorExecutor;
import com.alepo.se.workflow.service.executor.PipelineLoopExecutor;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;
import java.util.regex.Pattern;

import org.osgi.service.component.annotations.Component;


/**
 * The TransactionHandlerLocalServiceImpl class extends the base implementation for the
 * transaction handler local service.
 *
 * This class is responsible for providing a concrete implementation of the local
 * transaction handling services. It typically interacts with the data access layer to
 * manage transactions, ensuring consistency and integrity of the data throughout the
 * transaction lifecycle.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.TransactionHandler", service = AopService.class)
public class TransactionHandlerLocalServiceImpl extends TransactionHandlerLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.administrator.service.TransactionHandlerLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.administrator.service.TransactionHandlerLocalServiceUtil</code>.
     */

    private static final Log _logger = LogFactoryUtil.getLog(TransactionHandlerLocalServiceImpl.class);


    /**
     * Processes the given transaction commit handler object. This method is responsible
     * for executing the business logic associated with the transaction commit. It may
     * involve committing a transaction, performing cleanup, or triggering further actions
     * based on the transaction's outcome.
     *
     * @param handlerObject The transaction commit handler value object containing the
     *            necessary data to process the transaction.
     *
     * @AIGeneratedComment.
     */
    public void process(TransactionCommitHandlerVO handlerObject)
            throws AlepoRollBackException, TransactionCommitExeception, ErrorCodeProcessorException
    {
        DelegateThreadObject object = DelegateHandlerThreadLocal.getThreadObect();
        DelegateResponse oldResponse = null;
        try
        {
            DelegateContext ctx = object.getContext();
            OperationLockService lockService = OperationLockFactory.getLockObject();
            lockService.getUserOperationLock(ctx);
            if (handlerObject.getNextHandler() != null)
            {
                if (handlerObject.getNextHandler().getProcessorIterator().hasNext())
                {
                    process(handlerObject.getNextHandler());
                    DelegateResponse response = object.getResponse();
                    oldResponse = response;
                    PipelineExecutorIntf currentProcessor = handlerObject.getCurrentProcessor();
                    if (currentProcessor != null && currentProcessor instanceof PipelineErrorCodeExecutor)
                    {
                        PipelineErrorCodeExecutor instanceObj = (PipelineErrorCodeExecutor) currentProcessor;
                        if (instanceObj.isReturnExecution())
                        {
                            throw new ErrorCodeProcessorException(response.getStatusCode(), response.getStatusMessage());
                        }
                    }
                }
                else
                {
                    if (object.getErrorResponse() != null)
                    {
                        throw new ErrorCodeProcessorException(object.getErrorResponse().getStatusCode(),
                                object.getErrorResponse().getStatusMessage());
                    }
                    else
                    {
                        throw new ErrorCodeProcessorException(0, "Request processed successfully");
                    }
                }
            }
            while (handlerObject.getProcessorIterator().hasNext())
            {
                DelegateResponse response = null;
                PipelineExecutorIntf procObj = handlerObject.getProcessorIterator().next();
                if (oldResponse != null)
                {
                    if (!oldResponse.isSucceeded())
                    {
                        if (procObj instanceof PipelineErrorCodeExecutor)
                        {
                            PipelineErrorCodeExecutor instanceObj = (PipelineErrorCodeExecutor) procObj;
                            if (!instanceObj.getErrorcode().equalsIgnoreCase(String.valueOf(oldResponse.getStatusCode())))
                            {
                                throw new AlepoRollBackException(oldResponse);
                            }
                        }
                        else
                        {
                            throw new AlepoRollBackException(oldResponse);
                        }
                    }
                }
                if (procObj instanceof PipelineBeanshellExecutor)
                {
                    PipelineBeanshellExecutor instanceObj = (PipelineBeanshellExecutor) procObj;
                    BeanShellExecutionProcessor executionProcessor = instanceObj.getProcessor();
                    response = executionProcessor.process(ctx);
                    oldResponse = response;
                }
                else if (procObj instanceof PipelineLoopExecutor)
                {
                    PipelineLoopExecutor instanceObj = (PipelineLoopExecutor) procObj;
                    String iterator = instanceObj.getIterator();
                    String arr[] = iterator.split(Pattern.quote("|"));
                    String iteratorKey = arr[0];
                    String objKey = arr[1];
                    Iterable it = (Iterable) ctx.getValue(iteratorKey);
                    try
                    {
                        for (Object obj : it)
                        {
                            ctx.getKeyparamMap().putAll(oldResponse.getKeyparamMap());
                            ctx.setValue(objKey, obj);
                            boolean breakLoopOnError = instanceObj.isBreakLoopOnError();
                            TransactionCommitHandlerVO errorHandlerVO = new TransactionCommitHandlerVO();
                            errorHandlerVO.setCurrentProcessor((PipelineExecutorIntf) instanceObj);
                            errorHandlerVO.setProcessorIterator(instanceObj.getProcessors().iterator());
                            handlerObject.setNextHandler(errorHandlerVO);
                            process(errorHandlerVO);
                            response = object.getResponse();
                            // object.setErrorResponse(null);
                            oldResponse = response;
                        }
                    }
                    catch (ErrorCodeProcessorException ecpr)
                    {
                        oldResponse.setStatus(ecpr);
                    }
                }
                else if (procObj instanceof PipelineErrorCodeExecutor)
                {
                    PipelineErrorCodeExecutor instanceObj = (PipelineErrorCodeExecutor) procObj;
                    if (oldResponse != null && instanceObj.getErrorcode().equalsIgnoreCase(String.valueOf(oldResponse.getStatusCode())))
                    {
                        if (object.getErrorResponse() == null)
                        {
                            object.setErrorResponse(oldResponse);
                        }
                        boolean returnOnLastProcessor = instanceObj.isReturnExecution();
                        TransactionCommitHandlerVO errorHandlerVO = new TransactionCommitHandlerVO();
                        errorHandlerVO.setCurrentProcessor((PipelineExecutorIntf) instanceObj);
                        errorHandlerVO.setProcessorIterator(instanceObj.getProcessors().iterator());
                        handlerObject.setNextHandler(errorHandlerVO);
                        process(errorHandlerVO);
                        response = object.getResponse();
                        if (returnOnLastProcessor)
                        {
                            throw new ErrorCodeProcessorException(oldResponse.getStatusCode(), oldResponse.getStatusMessage());
                        }
                        else
                        {
                            object.setErrorResponse(null);
                            oldResponse = response;
                        }
                    }
                }
                else if (procObj instanceof PipelineJavaProcessorExecutor)
                {
                    PipelineJavaProcessorExecutor instanceObj = (PipelineJavaProcessorExecutor) procObj;
                    RequestProcessorAbstract executionProcessor = instanceObj.getProcessor();
                    if (executionProcessor instanceof TransactionCommitProcessor)
                    {
                        throw new TransactionCommitExeception("going for committing transaction");
                    }
                    response = executionProcessor.process(ctx);
                    oldResponse = response;
                }
                if (oldResponse != null)
                {
                    ctx.getKeyparamMap().putAll(oldResponse.getKeyparamMap());
                }
            }
            if (handlerObject.getCurrentProcessor() instanceof PipelineLoopExecutor)
            {
                if (!oldResponse.isSucceeded() && ((PipelineLoopExecutor) handlerObject.getCurrentProcessor()).isBreakLoopOnError())
                {
                    throw new ErrorCodeProcessorException(oldResponse.getStatusCode(), oldResponse.getStatusMessage());
                }
            }
            else if (!oldResponse.isSucceeded())
            {
                Map<String, String> notToRollBackCodes = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "notToRollBackCodes");
                if (!oldResponse.isSucceeded() && !notToRollBackCodes.containsKey(oldResponse.getStatusCode() + ""))
                {
                    throw new AlepoRollBackException(oldResponse);
                }
            }
            handlerObject.setNextHandler(null);
        }
        catch (AlepoRollBackException ae)
        {
            _logger.error("Request Failed. Transaction will be Rollbacked.");
            throw ae;
        }
        catch (TransactionCommitExeception ae)
        {
            _logger.info("Committing Transaction.");
            throw ae;
        }
        catch (ErrorCodeProcessorException ae)
        {
            _logger.info("Returning after error condition execution.");
            throw ae;
        }
        catch (com.liferay.portal.kernel.dao.orm.ORMException e)
        {
            if (e.getMessage() != null && e.getMessage().startsWith("Lock"))
            {
                throw new AlepoRollBackException(BasicErrorCodes.KEY_OPERATION_INPROGRESS_ERROR);
            }
        }
        catch (Exception e)
        {
            _logger.error(e);
            _logger.error("Request Failed. Transaction will be Rollbacked.");
            throw new AlepoRollBackException(BasicErrorCodes.KEY_INTERNAL_ERROR_IN_PROCESSING_REQUEST);
        }
        object.setResponse(oldResponse);
    }


    /**
     * Retrieves the current session associated with the transaction handler. This session
     * is used to interact with the persistent store (e.g., database). If no session is
     * available, a new one is created.
     *
     * @return The current session object.
     *
     * @AIGeneratedComment.
     */
    public Session getSession()
    {
        return transactionHandlerPersistence.openSession();
    }
}
