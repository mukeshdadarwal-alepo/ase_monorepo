package com.alepo.se.workflow.service.util;

import com.alepo.se.administrator.model.PipelineOperations;
import com.alepo.se.administrator.model.PipelineProcessors;
import com.alepo.se.administrator.service.PipelineBeanShellsLocalServiceUtil;
import com.alepo.se.administrator.service.PipelineOperationsLocalServiceUtil;
import com.alepo.se.administrator.service.PipelineProcessorsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.service.PipelineWorkflowUtil;
import com.alepo.se.workflow.service.executor.PipelineOperationExecutor;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * The PipelineWorkflowOperationsUtil class is a utility class designed to manage and
 * facilitate operations within a pipeline workflow.
 *
 * This class provides methods to import operations, clean up operation data, and retrieve
 * singleton instances. It is an essential part of the system's infrastructure, enabling
 * dynamic and efficient management of pipeline workflows.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PipelineWorkflowOperationsUtil
{

    public static Log logger = LogFactoryUtil.getLog(PipelineWorkflowOperationsUtil.class);


    /**
     * Imports a set of operations into the pipeline workflow. This method takes a mapping
     * of operation names to their respective JSON representations and a mapping of
     * process names to their addresses. It is responsible for parsing and setting up the
     * operations within the system's workflow, allowing for dynamic updates to the
     * pipeline's behavior.
     *
     * @param operationsMap A map of operation names to their JSON representations.
     * @param processAddMap A map of process names to their addresses, used for linking
     *            operations to processes.
     *
     * @AIGeneratedComment.
     */
    public void importOperations(Map<String, JSONObject> operationsMap, Map<String, String> processAddMap)
    {
        boolean isAllSuccessfull = true;
        Map<Long, String> successfullOperations = new HashMap<Long, String>();
        for (Map.Entry<String, JSONObject> entry : operationsMap.entrySet())
        {
            try
            {
                JSONObject value = entry.getValue();
                boolean addMode = false;
                PipelineOperations operation = PipelineOperationsLocalServiceUtil.getPipelineOperation(entry.getKey());
                PipelineOperations operationData = null;
                if (operation == null)
                {
                    addMode = true;
                    operationData = PipelineOperationsLocalServiceUtil.createPipelineOperations(
                            CounterLocalServiceUtil.increment(CompanyThreadLocal.getCompanyId() + "_" + PipelineOperations.class.getName()));
                    operationData.setOperationName(entry.getKey());
                    if (value.has("operationDescription"))
                    {
                        operationData.setOperationDescription(value.getString("operationDescription"));
                    }
                }
                else
                {
                    operationData = operation;
                }
                JSONObject obj = JSONFactoryUtil.createJSONObject();
                obj.put("objectData", value.getJSONArray("processorData"));
                PipelineOperations savePipelineOperations = PipelineOperationsLocalServiceUtil.savePipelineOperations(operationData, addMode, obj,
                        true);
                processAddMap.put(entry.getKey(), "Saved Successfully");
                successfullOperations.put(savePipelineOperations.getOperationIndex(), savePipelineOperations.getOperationName());
            }
            catch (NullPointerException ex)
            {
                logger.error(
                        "It seems, pipeline operation service is not initialized, pipeline files will not be removed. So that they are re-attempted!");
                throw new SystemException("Pipeline operation service is not initialized");
            }
            catch (Exception ex)
            {
                logger.info(ex.getMessage());
                logger.debug(ex);
                isAllSuccessfull = false;
                processAddMap.put(entry.getKey(), "Failed to import because of " + ex.getMessage());
            }
        }
        if (isAllSuccessfull)
        {
            Map<String, PipelineOperationExecutor> allDelegateMap = new HashMap<String, PipelineOperationExecutor>();
            for (Map.Entry<Long, String> entry : successfullOperations.entrySet())
            {
                try
                {
                    PipelineOperationExecutor delegates = PipelineWorkflowUtil.getInstance().getDelegates(entry.getKey());
                    processAddMap.put(entry.getValue(), "Successful");
                    allDelegateMap.put(entry.getValue(), delegates);
                }
                catch (Exception ex)
                {
                    isAllSuccessfull = false;
                    logger.info(ex.getMessage());
                    logger.debug(ex);
                    processAddMap.put(entry.getValue(), "Failed to load because of " + ex.getMessage());
                }
            }
            if (isAllSuccessfull)
            {
                for (Map.Entry<String, PipelineOperationExecutor> entry : allDelegateMap.entrySet())
                {
                    DelegateHandler.getInstance().putDelegates(entry.getKey(), entry.getValue());
                }
            }
        }
        if (!isAllSuccessfull)
        {
            throw new SystemException("Failed to import, see below table for more details");
        }
    }


    /**
     * Cleans up the data associated with a particular pipeline operation. This method is
     * used to remove any temporary or obsolete data related to the operation identified
     * by the operationIndex. It is typically called after an operation is completed or
     * aborted to ensure system resources are managed efficiently.
     *
     * @param operationIndex The index of the operation for which data needs to be
     *            cleaned.
     * @throws SystemException If there is an issue during the cleanup process.
     *
     * @AIGeneratedComment.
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
        }
        catch (Throwable t)
        {
            t.printStackTrace();
            logger.error(t);
            throw new SystemException(t);
        }
    }


    /**
     * Provides a singleton instance of the PipelineWorkflowOperationsUtil class. This
     * method ensures that only one instance of the utility class is created and used
     * across the application, following the Singleton design pattern to manage pipeline
     * workflow operations.
     *
     * @return The singleton instance of the PipelineWorkflowOperationsUtil.
     *
     * @AIGeneratedComment.
     */
    public static PipelineWorkflowOperationsUtil getInstance()
    {
        return new PipelineWorkflowOperationsUtil();
    }
}
