package com.alepo.se.workflow.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.custom.exception.ErrorCodeProcessorException;
import com.alepo.se.administrator.custom.exception.TransactionCommitExeception;
import com.alepo.se.administrator.pojo.TransactionCommitHandlerVO;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.specs.PipelineExecutorIntf;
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
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;
import java.util.regex.Pattern;

import org.osgi.service.component.annotations.Component;


/**
 * The PipelineWorkflowProcessImpl class, implements the PipelineWorkflowProcessService
 * interface.
 *
 * This class provides the concrete implementation for processing workflow pipelines. It
 * defines the methods required to handle the execution flow of various tasks that form
 * part of a pipeline, ensuring that each task is executed in the correct order and
 * managing any dependencies between tasks. It is designed to be flexible and extensible
 * to support different types of workflows.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = PipelineWorkflowProcessService.class)
public class PipelineWorkflowProcessImpl implements PipelineWorkflowProcessService
{

    private static final Log _logger = LogFactoryUtil.getLog(PipelineWorkflowProcessImpl.class);


    /**
     * Constructor for PipelineWorkflowProcessImpl. Initializes a new instance of the
     * PipelineWorkflowProcessImpl class. This may involve setting up any necessary
     * internal data structures or resources required for the pipeline workflow process.
     *
     * @AIGeneratedComment.
     */
    public PipelineWorkflowProcessImpl()
    {
        _logger.info("PipelineWorkflowProcessImpl construcotr!");
    }


    /**
     * Processes the given transaction by executing the commit handler logic. The method
     * takes a handler object which encapsulates the transaction information and the
     * necessary steps to commit the transaction to the database. It ensures that the
     * transaction is processed in a structured manner according to the business rules
     * defined in the handler.
     *
     * @param handlerObject The transaction commit handler object containing all necessary
     *            data.
     * @return void
     * @throws IllegalStateException if the transaction cannot be
     *             processed @AIGeneratedComment.
     */
    public void process(TransactionCommitHandlerVO handlerObject)
            throws AlepoRollBackException, TransactionCommitExeception, ErrorCodeProcessorException
    {
        DelegateThreadObject object = DelegateHandlerThreadLocal.getThreadObect();
        DelegateResponse oldResponse = null;
        try
        {
            DelegateContext ctx = object.getContext();
            // TODO: CRM:Implement operation lock service after subscriber module
            // resolution
            // CustomerOperationLockService lockService =
            // CustomerOperationLockService.getInstance();
            // lockService.getUserOperationLock(ctx);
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
                    if (oldResponse.getStatusCode() != 0)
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
                if (oldResponse.getStatusCode() != 0 && ((PipelineLoopExecutor) handlerObject.getCurrentProcessor()).isBreakLoopOnError())
                {
                    throw new ErrorCodeProcessorException(oldResponse.getStatusCode(), oldResponse.getStatusMessage());
                }
            }
            else if (oldResponse.getStatusCode() != 0)
            {
                Map<String, String> notToRollBackCodes = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "notToRollBackCodes");
                if (oldResponse.getStatusCode() != 0 && !notToRollBackCodes.containsKey(oldResponse.getStatusCode() + ""))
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
}