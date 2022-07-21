/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.custom.exception.ErrorCodeProcessorException;
import com.alepo.se.administrator.custom.exception.TransactionCommitExeception;
import com.alepo.se.administrator.pojo.TransactionCommitHandlerVO;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.base.TransactionHandlerLocalServiceBaseImpl;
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
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the transaction handler local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.TransactionHandlerLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TransactionHandlerLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.TransactionHandler", service = AopService.class)
public class TransactionHandlerLocalServiceImpl extends TransactionHandlerLocalServiceBaseImpl
{

    /** The _logger. */
    private static final Log _logger = LogFactoryUtil.getLog(TransactionHandlerLocalServiceImpl.class);


    /**
     * Processes the request.
     * 
     * @param handlerObject the handler object
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws TransactionCommitExeception the transaction commit exeception
     * @throws ErrorCodeProcessorException the error code processor exception
     */
    public void process(TransactionCommitHandlerVO handlerObject)
            throws AlepoRollBackException, TransactionCommitExeception, ErrorCodeProcessorException
    {
        DelegateThreadObject object = DelegateHandlerThreadLocal.getThreadObect();
        DelegateResponse oldResponse = null;
        try
        {
            DelegateContext ctx = object.getContext();
            // TODO: Implement operation lock service after subscriber module resolution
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
                    if (!oldResponse.getSuccessStatusCodes().contains(oldResponse.getStatusCode()))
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
                if (!oldResponse.getSuccessStatusCodes().contains(oldResponse.getStatusCode())
                        && ((PipelineLoopExecutor) handlerObject.getCurrentProcessor()).isBreakLoopOnError())
                {
                    throw new ErrorCodeProcessorException(oldResponse.getStatusCode(), oldResponse.getStatusMessage());
                }
            }
            else if (!oldResponse.getSuccessStatusCodes().contains(oldResponse.getStatusCode()))
            {
                Map<String, String> notToRollBackCodes = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "notToRollBackCodes");
                if (!oldResponse.getSuccessStatusCodes().contains(oldResponse.getStatusCode())
                        && !notToRollBackCodes.containsKey(oldResponse.getStatusCode() + ""))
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