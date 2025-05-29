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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The PipelineOperationsLocalServiceImpl class provides a concrete implementation for the
 * operations related to managing pipeline operations within the system. This class
 * includes methods to save, update, delete, and retrieve pipeline operation records. It
 * serves as a local service layer that interacts with the underlying data storage
 * mechanism.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.PipelineOperations", service = AopService.class)
public class PipelineOperationsLocalServiceImpl extends PipelineOperationsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.administrator.service.PipelineOperationsLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.administrator.service.PipelineOperationsLocalServiceUtil</code>.
     */

    protected static final Log logger = LogFactoryUtil.getLog(PipelineOperationsLocalServiceImpl.class);
    @Reference
    ClusteredCacheManager clusteredCacheManager;


    /**
     * Overloaded method to save or update a PipelineOperations object without the need to
     * specify export mode, as it defaults to a non-export operation. This method will
     * either create a new entry or update an existing entry for a pipeline operation
     * based on the addMode flag.
     *
     * @param pipelineOperations The PipelineOperations object to save or update.
     * @param addMode True to add a new operation, false to update an existing one.
     * @param processorData Additional data for the operation in JSON format.
     * @return The saved or updated PipelineOperations object.
     * @throws SystemException If there is an error during the save or update process.
     *
     * @AIGeneratedComment.
     */
    public PipelineOperations savePipelineOperations(PipelineOperations pipelineOperations, boolean addMode, JSONObject processorData)
            throws SystemException
    {
        return savePipelineOperations(pipelineOperations, addMode, processorData, false);
    }


    /**
     * Saves or updates a PipelineOperations object in the system. The behavior of the
     * method changes based on the addMode flag, which determines whether to add a new
     * operation or update an existing one. The processorData JSONObject contains
     * additional data required for the operation, and the exportMode flag indicates if
     * this is part of an export process.
     *
     * @param pipelineOperations The PipelineOperations object to save or update.
     * @param addMode True to add a new operation, false to update an existing one.
     * @param processorData Additional data for the operation in JSON format.
     * @param exportMode True if the operation is being saved as part of an export
     *            process.
     * @return The saved or updated PipelineOperations object.
     * @throws SystemException If there is an error during the save or update process.
     *
     * @AIGeneratedComment.
     */
    public PipelineOperations savePipelineOperations(PipelineOperations pipelineOperations, boolean addMode, JSONObject processorData,
            boolean exportMode) throws SystemException
    {
        if (addMode)
        {
            if (pipelineOperations.getOperationIndex() == 0)
            {
                logger.info("OperationIndex is 0 so Setting OperationIndex in the PipelineOperations from the Counter table ");
                pipelineOperations.setOperationIndex(
                        CounterLocalServiceUtil.increment(CompanyThreadLocal.getCompanyId() + "_" + PipelineOperations.class.getName()));
            }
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
     * Deletes a pipeline operation based on its index. Throws exceptions if the operation
     * cannot be found or if there are issues during the deletion process.
     *
     * @param operationIndex The index of the pipeline operation to delete.
     * @return The PipelineOperations object that was deleted.
     * @throws PortalException If the specified operation index does not correspond to a
     *             valid operation.
     * @throws SystemException If there is an error during the deletion process.
     *
     * @AIGeneratedComment.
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
     * Deletes the provided PipelineOperations object from the system. If the operation
     * cannot be deleted due to system constraints or dependencies, a SystemException is
     * thrown.
     *
     * @param pipelineOperations The PipelineOperations object to be deleted.
     * @return The deleted PipelineOperations object.
     * @throws SystemException If there is an error during the deletion process.
     *
     * @AIGeneratedComment.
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
     * Clears all data related to a specific pipeline operation. This is typically used to
     * remove obsolete or redundant information from the system.
     *
     * @param operationIndex The index of the operation for which data should be cleared.
     * @throws SystemException If there is an error during the cleaning process.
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
     * Persists processor data from a JSONArray into the system. This method is used
     * internally to save the details of processors associated with a particular pipeline
     * operation.
     *
     * @param processorArrays The JSONArray containing processor data to be saved.
     * @param operationIndex The index of the operation to which the processor data
     *            belongs.
     * @param parentProcessorIndex The index of the parent processor, if any.
     * @throws SystemException If there is an error while saving the processor data.
     *
     * @AIGeneratedComment.
     */
    private void saveProcessorData(JSONArray processorArrays, long operationIndex, long parentProcessorIndex) throws SystemException
    {
        for (int i = 0; i < processorArrays.length(); i++)
        {
            PipelineProcessors processor = PipelineProcessorsLocalServiceUtil.createPipelineProcessors(
                    CounterLocalServiceUtil.increment(CompanyThreadLocal.getCompanyId() + "_" + PipelineProcessors.class.getName()));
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
     * Retrieves a PipelineOperations object based on the operation name provided. If the
     * operation name does not correspond to an existing PipelineOperations, a
     * SystemException is thrown.
     *
     * @param operationName The name of the operation to retrieve.
     * @return The PipelineOperations object associated with the given operation name.
     * @throws SystemException If no operation is found with the given name or if there is
     *             an issue accessing the data.
     *
     * @AIGeneratedComment.
     */
    public PipelineOperations getPipelineOperation(String operationName) throws SystemException
    {
        try
        {
            return this.pipelineOperationsPersistence.findByOperationName(operationName, CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchPipelineOperationsException e)
        {
            return null;
        }
    }
}
