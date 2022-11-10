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

import com.alepo.se.administrator.cache.ClusteredCacheManager;
import com.alepo.se.administrator.exception.NoSuchPipelineOperationsException;
import com.alepo.se.administrator.model.PipelineBeanShells;
import com.alepo.se.administrator.model.PipelineOperations;
import com.alepo.se.administrator.model.PipelineProcessors;
import com.alepo.se.administrator.service.PipelineBeanShellsLocalServiceUtil;
import com.alepo.se.administrator.service.PipelineOperationsLocalServiceUtil;
import com.alepo.se.administrator.service.PipelineProcessorsLocalServiceUtil;
import com.alepo.se.administrator.service.base.PipelineOperationsLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The implementation of the pipeline operations local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.PipelineOperationsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PipelineOperationsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.PipelineOperations", service = AopService.class)
public class PipelineOperationsLocalServiceImpl extends PipelineOperationsLocalServiceBaseImpl
{

    /** The logger. */
    protected static final Log logger = LogFactoryUtil.getLog(PipelineOperationsLocalServiceImpl.class);
    @Reference
    ClusteredCacheManager clusteredCacheManager;


    /**
     * Saves the pipeline operation.
     * 
     * @param pipelineOperations the pipeline operations
     * @param addMode the add mode
     * @param processorData the processor data
     * @return the pipeline operations
     * @throws SystemException the system exception
     */
    public PipelineOperations savePipelineOperations(PipelineOperations pipelineOperations, boolean addMode, JSONObject processorData)
            throws SystemException
    {
        return savePipelineOperations(pipelineOperations, addMode, processorData, false);
    }


    /**
     * Saves the pipeline operation.
     * 
     * @param pipelineOperations the pipeline operations
     * @param addMode the add mode
     * @param processorData the processor data
     * @param exportMode the export mode
     * @return the pipeline operations
     * @throws SystemException the system exception
     */
    public PipelineOperations savePipelineOperations(PipelineOperations pipelineOperations, boolean addMode, JSONObject processorData,
            boolean exportMode) throws SystemException
    {
        if (addMode)
        {
            pipelineOperations.setOperationIndex(CounterLocalServiceUtil.increment(PipelineOperations.class.getName()));
            pipelineOperations = addPipelineOperations(pipelineOperations);
        }
        else
        {
            pipelineOperations = updatePipelineOperations(pipelineOperations);
            cleanPipelineOperationsData(pipelineOperations.getOperationIndex());
        }
        JSONArray processorArrays = processorData.getJSONArray("objectData");
        saveProcessorData(processorArrays, pipelineOperations.getOperationIndex(), 0L);
        return pipelineOperations;
    }


    /**
     * Deletes the pipeline operation.
     * 
     * @param operationIndex the operation index
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public PipelineOperations deletePipelineOperations(long operationIndex) throws PortalException, SystemException
    {
        PipelineOperations operation = PipelineOperationsLocalServiceUtil.getPipelineOperations(operationIndex);
        this.deletePipelineOperations(operation);
        clusteredCacheManager.delete(PipelineOperations.class.getName());
        return operation;
    }


    /**
     * Deletes the pipeline operation.
     * 
     * @param pipelineOperations the pipeline operations
     * @throws SystemException the system exception
     */
    @Override
    public PipelineOperations deletePipelineOperations(PipelineOperations pipelineOperations) throws SystemException
    {
        DynamicQuery query = PipelineProcessorsLocalServiceUtil.dynamicQuery();
        query.add(RestrictionsFactoryUtil.eq("processorType", "Operation"));
        query.add(RestrictionsFactoryUtil.eq("processorData", pipelineOperations.getOperationName()));
        query.setLimit(0, 1);
        List<Object> data = PipelineProcessorsLocalServiceUtil.dynamicQuery(query);
        if (data.size() > 0)
        {
            try
            {
                PipelineProcessors obj = (PipelineProcessors) data.get(0);
                PipelineOperations pOpration = PipelineOperationsLocalServiceUtil.getPipelineOperations(obj.getOperationIndex());
                throw new SystemException(String.format("Operation [%s] is referenced in operation [%s], can not be deleted",
                        pipelineOperations.getOperationName(), pOpration.getOperationName()));
            }
            catch (Exception ex)
            {
                throw new SystemException(ex.getMessage());
            }
        }
        cleanPipelineOperationsData(pipelineOperations.getOperationIndex());
        super.deletePipelineOperations(pipelineOperations);
        clusteredCacheManager.delete(PipelineOperations.class.getName());
        return pipelineOperations;
    }


    /**
     * Cleans the pipeline operation data.
     * 
     * @param operationIndex the operation index
     * @throws SystemException the system exception
     */
    public void cleanPipelineOperationsData(long operationIndex) throws SystemException
    {
        try
        {
            // clean opereations processors
            DynamicQuery query = PipelineProcessorsLocalServiceUtil.dynamicQuery();
            query.add(RestrictionsFactoryUtil.eq("operationIndex", operationIndex));
            List<Object> prossorData = PipelineProcessorsLocalServiceUtil.dynamicQuery(query);
            for (Object tmpProcessor : prossorData)
            {
                PipelineProcessors proc = (PipelineProcessors) tmpProcessor;
                if (proc.getProcessorType().equalsIgnoreCase("BeanShell"))
                {
                    PipelineBeanShellsLocalServiceUtil.deletePipelineBeanShells(proc.getProcessorIndex());
                }
                PipelineProcessorsLocalServiceUtil.deletePipelineProcessors(proc);
            }
            clusteredCacheManager.delete(PipelineOperations.class.getName());
        }
        catch (Throwable t)
        {
            t.printStackTrace();
            logger.error(t);
            throw new SystemException(t);
        }
    }


    /**
     * Saves the processor data.
     * 
     * @param processorArrays the processor arrays
     * @param operationIndex the operation index
     * @param parentProcessorIndex the parent processor index
     * @throws SystemException the system exception
     */
    private void saveProcessorData(JSONArray processorArrays, long operationIndex, long parentProcessorIndex) throws SystemException
    {
        for (int i = 0; i < processorArrays.length(); i++)
        {
            PipelineProcessors processor = PipelineProcessorsLocalServiceUtil
                    .createPipelineProcessors(CounterLocalServiceUtil.increment(PipelineProcessors.class.getName()));
            long parentProcessorIndexTmp = processor.getProcessorIndex();
            JSONObject obj = processorArrays.getJSONObject(i);
            String processorType = obj.getString("processor");
            processor.setParentProcessorIndex(parentProcessorIndex);
            processor.setProcessorType(processorType);
            processor.setOperationIndex(operationIndex);
            if (processorType.equalsIgnoreCase("BeanShell"))
            {
                processor.setProcessorData("BeanShellProcessor");
                PipelineBeanShells beanShell = PipelineBeanShellsLocalServiceUtil.createPipelineBeanShells(parentProcessorIndexTmp);
                beanShell.setBeanShellScript(obj.getString("value"));
                PipelineBeanShellsLocalServiceUtil.addPipelineBeanShells(beanShell);
            }
            else if (processorType.equalsIgnoreCase("JavaProcessor"))
            {
                processor.setProcessorData(obj.getString("className"));
                processor.setProcessorArguments(obj.getString("classArgument"));
            }
            else if (processorType.equalsIgnoreCase("Operation"))
            {
                processor.setProcessorData(obj.getString("operationName"));
            }
            else if (processorType.equalsIgnoreCase("ErrorCondition"))
            {
                processor.setProcessorData(obj.getString("errorCode"));
                processor.setReturnExecution(GetterUtil.getBoolean(obj.getString("returnOnExection")));
                saveProcessorData(obj.getJSONArray("errorProcessors"), operationIndex, parentProcessorIndexTmp);
            }
            else if (processorType.equalsIgnoreCase("LoopProcessor"))
            {
                processor.setProcessorData(obj.getString("iterator"));
                processor.setReturnExecution(GetterUtil.getBoolean(obj.getString("breakLoopOnError")));
                saveProcessorData(obj.getJSONArray("loopProcessors"), operationIndex, parentProcessorIndexTmp);
            }
            PipelineProcessorsLocalServiceUtil.addPipelineProcessors(processor);
            clusteredCacheManager.delete(PipelineOperations.class.getName());
        }
    }


    /**
     * Returns the pipeline operation.
     * 
     * @param operationName the operation name
     * @return the pipeline operation
     * @throws SystemException the system exception
     */
    public PipelineOperations getPipelineOperation(String operationName) throws SystemException
    {
        try
        {
            return this.pipelineOperationsPersistence.findByOperationName(operationName);
        }
        catch (NoSuchPipelineOperationsException e)
        {
            return null;
        }
    }
}